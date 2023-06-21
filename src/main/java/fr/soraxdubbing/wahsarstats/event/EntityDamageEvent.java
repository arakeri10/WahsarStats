package fr.soraxdubbing.wahsarstats.event;

import de.tr7zw.nbtapi.NBTItem;
import fr.soraxdubbing.wahsarstats.ItemInformations;
import fr.soraxdubbing.wahsarstats.commands.DurabilityCommand;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

import static org.bukkit.Bukkit.getServer;

public class EntityDamageEvent implements Listener {

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event){

        Double damage = event.getDamage();

        if(!(event.getDamager() instanceof LivingEntity)){
            return;
        }

        LivingEntity damager = (LivingEntity) event.getDamager();
        LivingEntity damaged = (LivingEntity) event.getEntity();

        ItemStack item = damager.getEquipment().getItemInMainHand();

        if(!item.getType().isAir()){
            NBTItem nbtItem = new NBTItem(item);

            if(nbtItem.hasKey("ItemInformations")){
                ItemInformations itemInformations = nbtItem.getObject("ItemInformations",ItemInformations.class);

                if(itemInformations.hasIntAttribute("durability.actual")){
                    int actuel = itemInformations.getIntAttribute("durability.actual");

                    if(actuel > 0){
                        ItemDurabilityReduceEvent itemDurabilityReduceEvent = new ItemDurabilityReduceEvent(damager, item, itemInformations,1, actuel);
                        getServer().getPluginManager().callEvent(itemDurabilityReduceEvent);

                        actuel--;
                        itemInformations.addIntAttribute("durability.actual", actuel);
                        nbtItem.setObject("ItemInformations", itemInformations);

                        item = nbtItem.getItem();
                        DurabilityCommand.updateDurabilityLore(item);

                        damager.getEquipment().setItemInMainHand(item);

                        if(actuel == 0){
                            ItemBrokeEvent itemBrokeEvent = new ItemBrokeEvent(damager, item, itemInformations);
                            getServer().getPluginManager().callEvent(itemBrokeEvent);
                        }
                    }else{
                        // Dans le cas ou l'objet est cassé et dans la main du joueur on annule les dégats
                        event.setCancelled(true);
                    }
                }

                if(itemInformations.hasDoubleAttribute("damage.max") && itemInformations.hasDoubleAttribute("damage.min")){
                    double max = itemInformations.getDoubleAttribute("damage.max");
                    double min = itemInformations.getDoubleAttribute("damage.min");

                    damage = Math.random() * (max - min) + min;
                    ItemVariableGiveDamageEvent itemVariableGiveDamageEvent = new ItemVariableGiveDamageEvent(damager, item, itemInformations, damage, max, min);
                    getServer().getPluginManager().callEvent(itemVariableGiveDamageEvent);
                }
                else if (itemInformations.hasDoubleAttribute("damage.set")) {
                    double set = itemInformations.getDoubleAttribute("damage.set");
                    damage = set;
                    ItemFixGiveDamageEvent itemFixGiveDamageEvent = new ItemFixGiveDamageEvent(damager, item, itemInformations, damage);
                    getServer().getPluginManager().callEvent(itemFixGiveDamageEvent);
                }

                if(itemInformations.hasDoubleAttribute("critic.chance") && itemInformations.hasDoubleAttribute("critic.damage")){
                    double chances = itemInformations.getDoubleAttribute("critic.chance");
                    double damages = itemInformations.getDoubleAttribute("critic.damage");

                    if(Math.random() < chances){
                        damage *= damages;
                        ItemCriticGiveDamageEvent itemCriticGiveDamageEvent = new ItemCriticGiveDamageEvent(damager, item, itemInformations, damages, chances, damage, event.getEntity());
                        getServer().getPluginManager().callEvent(itemCriticGiveDamageEvent);
                    }
                }
            }
        }

        EntityEquipment equipement = damaged.getEquipment();
        if (equipement != null){
            ItemStack[] armors = equipement.getArmorContents();
            List<ItemStack> newarmors = new ArrayList<>(4);
            for (ItemStack armor : armors) {
                if(armor == null || armor.getType().isAir()) {
                    newarmors.add(armor);
                    continue;
                }

                NBTItem nbt = new NBTItem(armor);

                if(!nbt.hasKey("ItemInformations")){
                    newarmors.add(armor);
                    continue;
                }

                ItemInformations itemInformations = nbt.getObject("ItemInformations", ItemInformations.class);

                if (!itemInformations.hasIntAttribute("durability.actual")){
                    newarmors.add(armor);
                    continue;
                }

                int actuel = itemInformations.getIntAttribute("durability.actual");


                if(actuel > 0){
                    ItemDurabilityReduceEvent itemDurabilityReduceEvent = new ItemDurabilityReduceEvent(damaged, armor, itemInformations,1, actuel);
                    getServer().getPluginManager().callEvent(itemDurabilityReduceEvent);

                    actuel --;
                    itemInformations.addIntAttribute("durability.actual", actuel);
                    nbt.setObject("ItemInformations", itemInformations);

                    armor = nbt.getItem();
                    DurabilityCommand.updateDurabilityLore(armor);
                    newarmors.add(armor);

                }else if(actuel == 0){
                    Location location = damaged.getLocation();
                    damaged.getWorld().spawnParticle(org.bukkit.Particle.BLOCK_CRACK,location,10,0.5,0.5,0.5,0.5,location.getBlock().getBlockData());
                    damaged.getWorld().playSound(location,"minecraft:block.anvil.land",1,1);
                    newarmors.add(armor);
                    continue;
                } else {
                    newarmors.add(armor);
                    continue;
                }

                if(!itemInformations.hasDoubleAttribute("defense")){
                    continue;
                }

                double defense = itemInformations.getDoubleAttribute("defense");
                damage -= defense;
                if(damage < 0) damage = 0D;
            }
            damaged.getEquipment().setArmorContents(newarmors.toArray(ItemStack[]::new));
        }
        event.setDamage(damage);
    }
}

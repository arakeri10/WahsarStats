package fr.soraxdubbing.wahsarstats;

import app.ashcon.intake.bukkit.BukkitIntake;
import app.ashcon.intake.bukkit.graph.BasicBukkitCommandGraph;
import app.ashcon.intake.fluent.DispatcherNode;
import de.tr7zw.nbtapi.NBTItem;
import fr.soraxdubbing.wahsarstats.commands.*;
import fr.soraxdubbing.wahsarstats.event.*;
import fr.soraxdubbing.wahsarstats.module.MoreModule;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public final class WahsarStats extends JavaPlugin implements Listener {

    private static WahsarStats instance;

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(this, this);
        PotionThread potionThread = new PotionThread();
        potionThread.runTaskTimer(this,0,10);
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event){
        Entity damager = event.getDamager();
        Entity damaged = event.getEntity();

        Double damage = event.getDamage();

        if(!(damager instanceof LivingEntity)){
            return;
        }

        LivingEntity livingEntity = (LivingEntity) damager;

        ItemStack item = livingEntity.getEquipment().getItemInMainHand();

        if(!item.getType().isAir()){
            NBTItem nbtItem = new NBTItem(item);

            if(nbtItem.hasKey("ItemInformations")){
                ItemInformations itemInformations = nbtItem.getObject("ItemInformations",ItemInformations.class);

                if(itemInformations.hasIntAttribute("durability.actual")){
                    int actuel = itemInformations.getIntAttribute("durability.actual");

                    if(actuel > 0){
                        ItemDurabilityReduceEvent itemDurabilityReduceEvent = new ItemDurabilityReduceEvent(livingEntity,item,itemInformations,1,actuel);
                        getServer().getPluginManager().callEvent(itemDurabilityReduceEvent);

                        actuel--;
                        itemInformations.addIntAttribute("durability.actual",actuel);
                        nbtItem.setObject("ItemInformations",itemInformations);

                        item = nbtItem.getItem();
                        DurabilityCommand.updateDurabilityLore(item);
                        livingEntity.getEquipment().setItemInMainHand(item);
                        if(actuel == 0){
                            ItemBrokeEvent itemBrokeEvent = new ItemBrokeEvent(livingEntity,item,itemInformations);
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
                    ItemVariableGiveDamageEvent itemVariableGiveDamageEvent = new ItemVariableGiveDamageEvent(livingEntity,item,itemInformations,damage,max,min);
                    getServer().getPluginManager().callEvent(itemVariableGiveDamageEvent);
                }
                if (itemInformations.hasDoubleAttribute("damage.set")) {
                    double set = itemInformations.getDoubleAttribute("damage.set");
                    damage = set;
                    ItemFixGiveDamageEvent itemFixGiveDamageEvent = new ItemFixGiveDamageEvent(livingEntity,item,itemInformations,damage);
                    getServer().getPluginManager().callEvent(itemFixGiveDamageEvent);
                }

                if(itemInformations.hasDoubleAttribute("critic.chance") && itemInformations.hasDoubleAttribute("critic.damage")){
                    double chances = itemInformations.getDoubleAttribute("critic.chance");
                    double damages = itemInformations.getDoubleAttribute("critic.damage");

                    if(Math.random() < chances){
                        damage *= damages;
                        ItemCriticGiveDamageEvent itemCriticGiveDamageEvent = new ItemCriticGiveDamageEvent(livingEntity,item,itemInformations,damages,chances,damage,damaged);
                        getServer().getPluginManager().callEvent(itemCriticGiveDamageEvent);
                    }
                }
            }
        }

        EntityEquipment equipement = livingEntity.getEquipment();
        if (equipement != null){
            List<ItemStack> armors = new ArrayList<>(List.of(equipement.getArmorContents()));
            for (ItemStack armor : armors) {
                if(armor == null || armor.getType().isAir()) {
                    continue;
                }

                NBTItem nbt = new NBTItem(armor);

                if(!nbt.hasKey("ItemInformations")){
                    continue;
                }

                ItemInformations itemInformations = nbt.getObject("ItemInformations", ItemInformations.class);

                if (!itemInformations.hasIntAttribute("durability.actual")){
                    continue;
                }

                int actuel = itemInformations.getIntAttribute("durability.actual");

                if(actuel > 0 || actuel == 0){
                    continue;
                }

                actuel -= 1;
                itemInformations.removeIntAttribute("durability.actual");
                itemInformations.addIntAttribute("durability.actual",actuel);

                nbt.setObject("ItemInformations",itemInformations);
                armor = nbt.getItem();
                DurabilityCommand.updateDurabilityLore(armor);
                this.getLogger().info("Durabilité : " + actuel);

                if(actuel == 0){
                    Location location = livingEntity.getLocation();
                    livingEntity.getWorld().spawnParticle(org.bukkit.Particle.BLOCK_CRACK,location,10,0.5,0.5,0.5,0.5,location.getBlock().getBlockData());
                    livingEntity.getWorld().playSound(location,"minecraft:block.anvil.land",1,1);
                    continue;
                }

                if(!itemInformations.hasDoubleAttribute("defense")){
                    continue;
                }

                double defense = itemInformations.getDoubleAttribute("defense");
                damage -= (damage*defense);
                if(damage < 0) damage = 0D;
            }
            livingEntity.getEquipment().setArmorContents(armors.toArray(ItemStack[]::new));
        }
        event.setDamage(damage);
    }

    @Override
    public void onLoad() {
        BasicBukkitCommandGraph cmdGraph = new BasicBukkitCommandGraph();
        cmdGraph.getBuilder().getInjector().install(new MoreModule());

        // WahsarStats COMMANDS
        DispatcherNode attributeNode = cmdGraph.getRootDispatcherNode().registerNode("WahsarStats");
        attributeNode.registerNode("potion").registerCommands(new PotionCommand());
        attributeNode.registerNode("enchant").registerCommands(new EnchantCommand());
        attributeNode.registerNode("attribute").registerCommands(new AttributesCommand());

        // Stats COMMANDS
        DispatcherNode statsNode = attributeNode.registerNode("stats");
        statsNode.registerNode("damage").registerCommands(new DamageCommand());
        statsNode.registerNode("critic").registerCommands(new CriticCommand());
        statsNode.registerNode("durability").registerCommands(new DurabilityCommand());
        statsNode.registerNode("defense").registerCommands(new DefenseCommand());

        // Custom COMMANDS
        DispatcherNode customNode = attributeNode.registerNode("custom");
        customNode.registerNode("lore").registerCommands(new LoreCommand());
        customNode.registerNode("name").registerCommands(new NameCommand());
        customNode.registerNode("glow").registerCommands(new GlowingCommand());

        BukkitIntake bukkitIntake = new BukkitIntake(this, cmdGraph);
        bukkitIntake.register();
    }

    /**
     * Instance de la classe
     * @return WahsarStats
     */
    public static WahsarStats getInstance() {
        return instance;
    }

}

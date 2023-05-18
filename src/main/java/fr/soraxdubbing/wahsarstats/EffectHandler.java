package fr.soraxdubbing.wahsarstats;

import fr.soraxdubbing.wahsarstats.event.*;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class EffectHandler implements Listener {

    @EventHandler
    public void OnItemBroke(ItemBrokeEvent event){
        LivingEntity livingEntity = event.getEntity();
        Location location = livingEntity.getLocation();
        livingEntity.getWorld().spawnParticle(org.bukkit.Particle.BLOCK_CRACK,location,10,0.5,0.5,0.5,0.5,location.getBlock().getBlockData());
        livingEntity.getWorld().playSound(location,"minecraft:block.anvil.land",1,1);
    }

    @EventHandler
    public void OnItemDurabilityReduce(ItemDurabilityReduceEvent event){
    }

    @EventHandler
    public void OnItemCriticGiveDamage(ItemCriticGiveDamageEvent event){
        LivingEntity damager = event.getEntity();
        damager.spigot().sendMessage(new TextComponent("§c§lCRITIC !"));
        Location location = event.getTarget().getLocation();
        event.getTarget().getWorld().spawnParticle(org.bukkit.Particle.CRIT, location, 10);
    }

    @EventHandler
    public void ItemFixeGiveDamageEvent(ItemFixGiveDamageEvent event){
    }

    @EventHandler
    public void ItemVariableGiveDamage(ItemVariableGiveDamageEvent event){
    }
}

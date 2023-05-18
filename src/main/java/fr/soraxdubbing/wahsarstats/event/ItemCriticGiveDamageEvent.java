package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class ItemCriticGiveDamageEvent extends ItemEvent {

    private static final HandlerList handlers = new HandlerList();

    private double damagesRatio;
    private double chances;
    private double damage;
    private Entity target;

    /**
     * Event called when an entity use an item with ItemInformations
     *
     * @param entity           The entity who use the item
     * @param itemStack        The itemStack used
     * @param itemInformations The itemInformations of the item
     */
    public ItemCriticGiveDamageEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations, double damagesRatio, double chances, double damage, Entity target) {
        super(entity, itemStack, itemInformations);
        this.damagesRatio = damagesRatio;
        this.chances = chances;
        this.damage = damage;
        this.target = target;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public double getDamagesRatio() {
        return damagesRatio;
    }

    public double getChances() {
        return chances;
    }

    public double getDamage() {
        return damage;
    }

    public Entity getTarget() {
        return target;
    }
}

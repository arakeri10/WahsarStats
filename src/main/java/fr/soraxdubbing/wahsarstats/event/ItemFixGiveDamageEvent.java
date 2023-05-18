package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class ItemFixGiveDamageEvent extends ItemEvent {

    private static final HandlerList handlers = new HandlerList();

    private double damage;

    /**
     * Event called when an entity use an item with ItemInformations
     *
     * @param entity           The entity who use the item
     * @param itemStack        The itemStack used
     * @param itemInformations The itemInformations of the item
     */
    public ItemFixGiveDamageEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations, double damage) {
        super(entity, itemStack, itemInformations);
        this.damage = damage;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public double getDamage() {
        return damage;
    }
}

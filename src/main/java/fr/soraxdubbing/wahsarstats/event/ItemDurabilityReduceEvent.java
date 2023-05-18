package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class ItemDurabilityReduceEvent extends ItemEvent {

    private int amount;
    private int durability;

    private static final HandlerList handlers = new HandlerList();

    /**
     * Event called when a player use an item with ItemInformations
     *
     * @param entity The entity who use the item
     * @param itemStack The itemStack used
     * @param itemInformations The itemInformations of the item
     * @param amount The amount of durability reduced
     * @param durability The durability of the item before the reduction
     */
    public ItemDurabilityReduceEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations, int amount, int durability) {
        super(entity, itemStack, itemInformations);
        this.amount = amount;
        this.durability = durability;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    /**
     * Get the handlers
     *
     * @return The handlers
     */
    public static HandlerList getHandlerList() {
        return handlers;
    }

    /**
     * Get the amount of durability reduced
     *
     * @return The amount of durability reduced
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Get the durability of the item before the reduction
     *
     * @return The durability of the item before the reduction
     */
    public int getDurability() {
        return durability;
    }
}

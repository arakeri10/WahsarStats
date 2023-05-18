package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class ItemBrokeEvent extends ItemEvent {

    private static final HandlerList handlers = new HandlerList();

    /**
     * Event called when an entity use an item with ItemInformations
     *
     * @param entity           The entity who use the item
     * @param itemStack        The itemStack used
     * @param itemInformations The itemInformations of the item
     */
    public ItemBrokeEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations) {
        super(entity, itemStack, itemInformations);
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
}

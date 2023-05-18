package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

public abstract class ItemEvent extends Event{
    private ItemStack itemStack;
    private LivingEntity entity;
    private ItemInformations itemInformations;

    /**
     * Event called when an entity use an item with ItemInformations
     *
     * @param entity The entity who use the item
     * @param itemStack The itemStack used
     * @param itemInformations The itemInformations of the item
     */
    public ItemEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations) {
        this.entity = entity;
        this.itemStack = itemStack;
        this.itemInformations = itemInformations;
    }

    /**
     * Get the itemStack
     *
     * @return The itemStack
     */
    public ItemStack getItemStack() {
        return itemStack;
    }

    /**
     * Get the entity who use the item
     *
     * @return The entity who use the item
     */
    public LivingEntity getEntity() {
        return entity;
    }

    /**
     * Get the itemInformations
     *
     * @return The itemInformations
     */
    public ItemInformations getItemInformations() {
        return itemInformations;
    }
}

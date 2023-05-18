package fr.soraxdubbing.wahsarstats.event;

import fr.soraxdubbing.wahsarstats.ItemInformations;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class ItemVariableGiveDamageEvent extends ItemEvent {

    private static final HandlerList handlers = new HandlerList();

    private double damage;
    private double maxDamage;
    private double minDamage;

    /**
     * Event called when an entity use an item with ItemInformations
     *
     * @param entity           The entity who use the item
     * @param itemStack        The itemStack used
     * @param itemInformations The itemInformations of the item
     */
    public ItemVariableGiveDamageEvent(LivingEntity entity, ItemStack itemStack, ItemInformations itemInformations, double damage, double maxDamage, double minDamage) {
        super(entity, itemStack, itemInformations);
        this.damage = damage;
        this.maxDamage = maxDamage;
        this.minDamage = minDamage;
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

    public double getMaxDamage() {
        return maxDamage;
    }

    public double getMinDamage() {
        return minDamage;
    }
}

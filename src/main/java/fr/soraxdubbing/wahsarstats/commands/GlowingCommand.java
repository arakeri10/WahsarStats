package fr.soraxdubbing.wahsarstats.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import fr.soraxdubbing.wahsarstats.WahsarStats;
import fr.soraxdubbing.wahsarstats.enchant.Glow;
import fr.soraxdubbing.wahsarstats.module.annoted.Hand;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GlowingCommand {
    @Command(
            aliases = "set",
            desc = "Set the glowing of an item",
            perms = "WahsarStats.custom.glowing.set",
            usage = "[true/false]"
    )
    public void set(@Sender Player player, @Hand ItemStack item, Boolean glowing) {
        // faire en sorte que l'item a un effet de glowing comme les enchantements, mais sans les enchantements
        ItemMeta itemMeta = getItemMeta(item);

        if(glowing){
            itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
            itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);

        }
        else{
            itemMeta.removeEnchant(Enchantment.DURABILITY);
        }
        player.sendMessage("§aL'item a été défini à " + glowing);
        item.setItemMeta(itemMeta);
    }

    private ItemMeta getItemMeta(ItemStack item){
        ItemMeta itemMeta = item.getItemMeta();
        if(itemMeta == null){
            itemMeta = Bukkit.getItemFactory().getItemMeta(item.getType());
        }
        return itemMeta;
    }

}

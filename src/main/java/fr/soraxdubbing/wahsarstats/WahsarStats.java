package fr.soraxdubbing.wahsarstats;

import app.ashcon.intake.bukkit.BukkitIntake;
import app.ashcon.intake.bukkit.graph.BasicBukkitCommandGraph;
import app.ashcon.intake.fluent.DispatcherNode;
import fr.soraxdubbing.wahsarstats.commands.*;
import fr.soraxdubbing.wahsarstats.event.*;
import fr.soraxdubbing.wahsarstats.module.MoreModule;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class WahsarStats extends JavaPlugin implements Listener {

    private static WahsarStats instance;

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(new EntityDamageEvent(), this);
        PotionThread potionThread = new PotionThread();
        potionThread.runTaskTimer(this,0,10);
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

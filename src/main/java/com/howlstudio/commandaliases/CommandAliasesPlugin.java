package com.howlstudio.commandaliases;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
public final class CommandAliasesPlugin extends JavaPlugin {
    private AliasManager mgr;
    public CommandAliasesPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[CommandAliases] Loading...");
        mgr=new AliasManager(getDataDirectory());
        CommandManager.get().register(mgr.getAliasCommand());
        CommandManager.get().register(mgr.getAliasListCommand());
        System.out.println("[CommandAliases] Ready. "+mgr.getCount()+" aliases.");
    }
    @Override protected void shutdown(){if(mgr!=null)mgr.save();System.out.println("[CommandAliases] Stopped.");}
}

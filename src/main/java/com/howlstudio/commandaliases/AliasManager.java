package com.howlstudio.commandaliases;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.nio.file.*; import java.util.*;
public class AliasManager {
    private final Path dataDir;
    private final Map<String,String> aliases=new LinkedHashMap<>(); // alias → command
    public AliasManager(Path d){this.dataDir=d;try{Files.createDirectories(d);}catch(Exception e){}load();}
    public int getCount(){return aliases.size();}
    public String resolve(String cmd){return aliases.get(cmd.toLowerCase());}
    public void save(){try{StringBuilder sb=new StringBuilder();for(var e:aliases.entrySet())sb.append(e.getKey()+"="+e.getValue()+"\n");Files.writeString(dataDir.resolve("aliases.txt"),sb.toString());}catch(Exception e){}}
    private void load(){try{Path f=dataDir.resolve("aliases.txt");if(!Files.exists(f))return;for(String l:Files.readAllLines(f)){String[]p=l.split("=",2);if(p.length==2)aliases.put(p[0].trim(),p[1].trim());}}catch(Exception e){}}
    public AbstractPlayerCommand getAliasCommand(){
        return new AbstractPlayerCommand("alias","[Admin] Manage command aliases. /alias <name> <command> | del <name>"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String[]args=ctx.getInputString().trim().split("\\s+",3);
                if(args.length<1||args[0].isEmpty()){playerRef.sendMessage(Message.raw("Usage: /alias <name> <command> | /alias del <name>"));return;}
                if(args[0].equalsIgnoreCase("del")&&args.length>=2){String removed=aliases.remove(args[1].toLowerCase());save();playerRef.sendMessage(removed!=null?Message.raw("[Alias] Removed: "+args[1]):Message.raw("[Alias] Not found: "+args[1]));return;}
                if(args.length<2){playerRef.sendMessage(Message.raw("Usage: /alias <name> <command>"));return;}
                String name=args[0].toLowerCase();String cmd=args.length==3?args[1]+" "+args[2]:args[1];
                aliases.put(name,cmd);save();
                playerRef.sendMessage(Message.raw("[Alias] Set: §6/"+name+"§r → §e/"+cmd));
            }
        };
    }
    public AbstractPlayerCommand getAliasListCommand(){
        return new AbstractPlayerCommand("aliases","List all command aliases. /aliases"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                if(aliases.isEmpty()){playerRef.sendMessage(Message.raw("[Alias] No aliases defined."));return;}
                playerRef.sendMessage(Message.raw("=== Command Aliases ("+aliases.size()+") ==="));
                for(var e:aliases.entrySet())playerRef.sendMessage(Message.raw("  §6/"+e.getKey()+"§r → §e/"+e.getValue()));
            }
        };
    }
}

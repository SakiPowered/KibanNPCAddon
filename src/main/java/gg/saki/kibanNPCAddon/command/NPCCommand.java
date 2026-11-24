package gg.saki.kibanNPCAddon.command;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.command.data.command.Command;
import gg.saki.kiban.command.data.parameter.Parameter;
import gg.saki.kiban.entity.Entity;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kibanNPCAddon.menu.NPCEditorMenu;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import org.bukkit.entity.Player;

import java.util.UUID;

/**
 * @author ROH0N
 */
public class NPCCommand {

    @Command(names = {"npc editor", "npcs editor"}, permission = "kiban.command.npc.editor")
    public static void executeEditor(Player player) {
        new NPCEditorMenu().open(player);
    }

    @Command(names = {"npc create", "npcs create"}, permission = "kiban.command.npc.create")
    public static void executeCreate(Player player, @Parameter(name = "name") String name) {
        EntityModule module = Kiban.getInstance().getModule(EntityModule.class);

        if (module.getEntityByName(name) != null) {
            ChatUtil.send(player, "<red>An entity with the name <bold>" + name + "</bold><red> already exists.");
            return;
        }

        NPC npc = new NPC(UUID.randomUUID(), name, player.getLocation().clone());

        npc.flagForSave();

        module.register(npc);

        new NPCMenu(npc).open(player);

        ChatUtil.send(player, "<gold>Created npc <white>" + name + "<gold>.");
    }

    @Command(names = {"npc edit", "npcs edit"}, permission = "kiban.command.npc.edit")
    public static void executeEdit(Player player, @Parameter(name = "name") String name) {
        Entity entity = Kiban.getInstance().getModule(EntityModule.class).getEntityByName(name);

        if (!(entity instanceof NPC)) {
            ChatUtil.send(player, "<red>NPC <bold>" + name + "</bold><red> does not exist!");
            return;
        }

        new NPCMenu((NPC) entity).open(player);
    }
}

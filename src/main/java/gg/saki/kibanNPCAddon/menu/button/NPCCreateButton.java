package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

/**
 * @author ROH0N
 */
public class NPCCreateButton extends Button {

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.NETHER_STAR).name("<green><bold>Create NPC").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new InputPrompt(it -> {
            EntityModule module = Kiban.getInstance().getModule(EntityModule.class);

            if (module.getEntityByName(it) != null) {
                ChatUtil.send(player, "<red>An entity with the name <bold>" + it + "</bold><red> already exists.");
                return;
            }

            NPC npc = new NPC(UUID.randomUUID(), it, player.getLocation().clone());

            npc.flagForSave();

            module.register(npc);

            new NPCMenu(npc).open(player);
        }).withText("<green>Type a name for this npc!").withRestoreMenu(true).start(player);
    }
}

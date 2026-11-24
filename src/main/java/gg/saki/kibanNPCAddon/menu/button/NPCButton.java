package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.type.ConfirmMenu;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.NPCEditorMenu;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<dark_gray>#" + this.npc.getId());
        lore.add("");
        lore.add("<gray>Skin: <yellow>" + (this.npc.getSkinUsername() == null ? "N/A" : this.npc.getSkinUsername()));
        lore.add("<gray>Visibility: <yellow>" + this.npc.getVisibility().getDisplayName());
        lore.add("");
        lore.add("<green><bold>Click to edit npc.");

        ItemBuilder builder = ItemBuilder.of(Material.PLAYER_HEAD).name("<green><bold>" + this.npc.getName());

        if (this.npc.getSkinUsername() != null) {
            builder = builder.owner(this.npc.getSkinUsername());
        }

        return builder.lore(lore, true).build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (event.isRightClick()) {
            if (!event.isShiftClick()) {
                return;
            }

            new ConfirmMenu("Delete NPC?", it -> {
                this.npc.sendToAll(all -> this.npc.sendDestroyPacket(all));

                Kiban.getInstance().getModule(EntityModule.class).destroy(this.npc);

                new NPCEditorMenu().open(player);

                return true;
            }, new NPCEditorMenu()) {}.open(player);
            return;
        }

        if (!event.isLeftClick()) {
            return;
        }

        new NPCMenu(this.npc).open(player);
    }
}

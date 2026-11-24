package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.EntityVisibility;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCMoveButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.copyOf(this.npc.getMoveItem().clone()).build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (player.getInventory().firstEmpty() == -1) {
            ChatUtil.send(player, "<red>You have no space in your inventory.");
            return;
        }

        player.getInventory().addItem(this.npc.getMoveItem());
        player.closeInventory();

        this.npc.updateVisibility(EntityVisibility.HIDDEN);
    }
}

package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.equipment.NPCEquipmentMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCEquipmentButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.DIAMOND_HELMET).name("<gold><bold>Equipment").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCEquipmentMenu(this.npc).open(player);
    }
}

package gg.saki.kibanNPCAddon.menu.equipment.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemPart;
import gg.saki.kibanNPCAddon.menu.equipment.NPCEquipmentMenu;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCEquipmentSelectButton extends Button {

    private NPC npc;
    private ItemPart part;
    private ItemStack itemStack;

    @Override
    public ItemStack getItem(Player player) {
        return this.itemStack;
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setEquipment(this.part, this.itemStack.clone());

        this.npc.flagForSave();

        new NPCEquipmentMenu(this.npc).open(player);
    }
}

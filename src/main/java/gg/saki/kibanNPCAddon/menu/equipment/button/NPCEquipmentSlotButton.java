package gg.saki.kibanNPCAddon.menu.equipment.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.item.ItemPart;
import gg.saki.kibanNPCAddon.menu.equipment.NPCEquipmentMenu;
import gg.saki.kibanNPCAddon.menu.equipment.NPCEquipmentSelectMenu;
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
public class NPCEquipmentSlotButton extends Button {

    private NPC npc;
    private ItemPart part;

    @Override
    public ItemStack getItem(Player player) {
        ItemStack current = this.npc.getEquipment(this.part);

        List<String> lore = new ArrayList<>();

        if (current == null) {
            lore.add("<gray>Empty.");
            lore.add("");
            lore.add("<yellow>Click <gray>to choose an item.");

            return ItemBuilder.of(Material.MAP)
                    .name("<yellow><bold>" + this.part.name())
                    .lore(lore)
                    .build();
        }

        lore.add("");
        lore.add("<yellow>Click <gray>to change.");
        lore.add("<yellow>Right-click <gray>to clear.");

        return ItemBuilder.copyOf(current.clone())
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (event.isRightClick()) {
            this.npc.setEquipment(this.part, null);

            this.npc.flagForSave();

            new NPCEquipmentMenu(this.npc).open(player);
            return;
        }

        new NPCEquipmentSelectMenu(this.npc, this.part).open(player);
    }
}

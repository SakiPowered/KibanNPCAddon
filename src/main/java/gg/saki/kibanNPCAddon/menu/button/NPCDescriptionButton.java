package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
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
public class NPCDescriptionButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        String description = this.npc.getDescription();

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + (description == null ? "<dark_gray>Default" : description));
        lore.add("");
        lore.add("<gray>Vanilla text shown under the NPC's name.");
        lore.add("<gray>Hidden unless you turn the description on.");
        lore.add("");
        lore.add("<yellow>Click <gray>to set the text.");
        lore.add("<yellow>Shift-Click <gray>to clear it.");

        return ItemBuilder.of(Material.WRITABLE_BOOK)
                .name("<light_purple><bold>Description")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (event.isShiftClick()) {
            this.npc.setDescription(null);
            return;
        }

        new InputPrompt(it -> this.npc.setDescription(it))
                .withText("<green>Enter the NPC's description. <gray>(colour codes supported)")
                .start(player);
    }
}

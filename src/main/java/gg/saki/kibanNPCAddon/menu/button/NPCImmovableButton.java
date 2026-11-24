package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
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
public class NPCImmovableButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.npc.isImmovable() ? "<green>On" : "<red>Off"));
        lore.add("");
        lore.add("<gray>When on, nothing can push the NPC");
        lore.add("<gray>out of place — players, pistons or water.");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(Material.ANVIL)
                .name("<light_purple><bold>Immovable")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setImmovable(!this.npc.isImmovable());

        new NPCMenu(this.npc).open(player);
    }
}

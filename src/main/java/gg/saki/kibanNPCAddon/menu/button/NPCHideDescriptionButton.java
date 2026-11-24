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
public class NPCHideDescriptionButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.npc.isHideDescription() ? "<green>Hidden" : "<red>Shown"));
        lore.add("");
        lore.add("<gray>Hides the vanilla text above the NPC so");
        lore.add("<gray>only its hologram shows.");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(Material.BARRIER)
                .name("<light_purple><bold>Hide Description")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setHideDescription(!this.npc.isHideDescription());

        new NPCMenu(this.npc).open(player);
    }
}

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
public class NPCHitEffectsButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.npc.isHitEffects() ? "<green>On" : "<red>Off"));
        lore.add("");
        lore.add("<gray>When on, hitting the NPC plays the");
        lore.add("<gray>vanilla hit sound and red flash.");
        lore.add("<gray>Left clicks still work either way.");
        lore.add("<dark_gray>Creative-mode hits also do real damage.");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(Material.REDSTONE)
                .name("<red><bold>Hit Effects")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setHitEffects(!this.npc.isHitEffects());

        new NPCMenu(this.npc).open(player);
    }
}

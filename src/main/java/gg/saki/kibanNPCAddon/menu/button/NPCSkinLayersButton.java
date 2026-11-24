package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.entity.type.npc.NPCModelPart;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.skin.NPCSkinLayersMenu;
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
public class NPCSkinLayersButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        int shown = 0;

        for (NPCModelPart part : NPCModelPart.values()) {
            if (!this.npc.isModelPartShown(part)) {
                continue;
            }

            shown++;
        }

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Showing: <white>" + shown + "<gray>/<white>" + NPCModelPart.values().length);
        lore.add("");
        lore.add("<gray>The outer layers of the NPC's skin —");
        lore.add("<gray>hat, jacket, sleeves, trousers and cape.");
        lore.add("<yellow>Click <gray>to pick which ones render.");

        return ItemBuilder.of(Material.LEATHER_CHESTPLATE)
                .name("<light_purple><bold>Skin Layers")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCSkinLayersMenu(this.npc).open(player);
    }
}

package gg.saki.kibanNPCAddon.menu.skin.button;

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
public class NPCSkinLayerButton extends Button {

    private NPC npc;
    private NPCModelPart part;
    private Material material;
    private String displayName;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.npc.isModelPartShown(this.part) ? "<green>Shown" : "<red>Hidden"));
        lore.add("");
        lore.add("<yellow>Click <gray>to toggle.");

        return ItemBuilder.of(this.material)
                .name("<light_purple><bold>" + this.displayName)
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setModelPartShown(this.part, !this.npc.isModelPartShown(this.part));

        new NPCSkinLayersMenu(this.npc).open(player);
    }
}

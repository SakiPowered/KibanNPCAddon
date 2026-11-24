package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import lombok.AllArgsConstructor;
import net.kyori.adventure.text.format.NamedTextColor;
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
public class NPCGlowButton extends Button {

    private static final List<NamedTextColor> COLORS = new ArrayList<>(NamedTextColor.NAMES.values());

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        boolean glowing = this.npc.isGlowing();
        NamedTextColor color = this.npc.getGlowColor();

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (glowing ? "<green>On" : "<red>Off"));
        lore.add("<gray>Colour: " + color + color.examinableName());
        lore.add("");
        lore.add("<gray>Outlines the NPC for everyone");
        lore.add("<gray>who can see it, through walls.");
        lore.add("");
        lore.add("<yellow>Click <gray>to cycle the colour.");
        lore.add("<yellow>Right-click <gray>to turn it " + (glowing ? "off." : "on."));

        return ItemBuilder.of(Material.GLOWSTONE_DUST)
                .name(color + "<bold>Glow")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (event.isRightClick()) {
            this.npc.setGlowing(!this.npc.isGlowing());
        } else {
            this.npc.setGlowColor(this.getNextColor());
        }

        new NPCMenu(this.npc).open(player);
    }

    private NamedTextColor getNextColor() {
        int index = COLORS.indexOf(this.npc.getGlowColor());

        return COLORS.get((index + 1) % COLORS.size());
    }
}

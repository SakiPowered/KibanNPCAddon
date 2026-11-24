package gg.saki.kibanNPCAddon.menu.hologram.line.click;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramItemLineMenu;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramTextLineMenu;
import gg.saki.kibanNPCAddon.menu.hologram.line.click.button.NPCHologramClickCommandsButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.click.button.NPCHologramClickableButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.click.button.NPCHologramGrowOnHoverButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.click.button.NPCHologramHoverScaleButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramLineButtonMenu extends Menu {

    private HologramLine line;

    @Override
    public String getTitle(Player player) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return "Line #0 Button";
        }

        return parent.getName() + " #" + (parent.getLines().indexOf(this.line) + 1) + " Button";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(11, new NPCHologramClickableButton(this.line));
        toReturn.put(12, new NPCHologramClickCommandsButton(this, this.line));
        toReturn.put(14, new NPCHologramGrowOnHoverButton(this.line));
        toReturn.put(15, new NPCHologramHoverScaleButton(this.line));

        toReturn.put(22, new BackButton(this.line instanceof HologramItemLine ? new NPCHologramItemLineMenu((HologramItemLine) this.line) : new NPCHologramTextLineMenu((HologramTextLine) this.line)));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 3;
    }
}

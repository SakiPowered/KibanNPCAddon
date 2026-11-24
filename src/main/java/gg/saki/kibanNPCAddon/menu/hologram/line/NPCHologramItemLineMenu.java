package gg.saki.kibanNPCAddon.menu.hologram.line;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.NPCEditorMenu;
import gg.saki.kibanNPCAddon.menu.hologram.NPCHologramMenu;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramButtonSettingsButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramItemButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramItemTransformButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramMoveLineDownButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramMoveLineUpButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramOffsetButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramRemoveLineButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramRotationButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramScaleButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramItemLineMenu extends Menu {

    private HologramItemLine line;

    @Override
    public String getTitle(Player player) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return "Item #0";
        }

        return parent.getName() + " item #" + (parent.getLines().indexOf(this.line) + 1);
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new NPCHologramItemButton(this.line));
        toReturn.put(11, new NPCHologramScaleButton(this.line));
        toReturn.put(12, new NPCHologramRotationButton(this.line));
        toReturn.put(13, new NPCHologramItemTransformButton(this.line));
        toReturn.put(14, new NPCHologramOffsetButton(this.line));
        toReturn.put(15, new NPCHologramButtonSettingsButton(this.line));

        toReturn.put(19, new NPCHologramMoveLineUpButton(this.line));
        toReturn.put(20, new NPCHologramRemoveLineButton(this.line));
        toReturn.put(21, new NPCHologramMoveLineDownButton(this.line));

        toReturn.put(31, new BackButton(this.getBackMenu()));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 4;
    }

    private Menu getBackMenu() {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return new NPCEditorMenu();
        }

        return new NPCHologramMenu(parent);
    }
}

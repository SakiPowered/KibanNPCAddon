package gg.saki.kibanNPCAddon.menu.hologram.line;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.NPCEditorMenu;
import gg.saki.kibanNPCAddon.menu.hologram.NPCHologramMenu;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramAlignmentButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramButtonSettingsButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramLineWidthButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramMoveLineDownButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramMoveLineUpButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramOffsetButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramOpacityButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramRemoveLineButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramRotationButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramScaleButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramSeeThroughButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramShadowButton;
import gg.saki.kibanNPCAddon.menu.hologram.line.button.NPCHologramTextButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramTextLineMenu extends Menu {

    private HologramTextLine line;

    @Override
    public String getTitle(Player player) {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return "Line #0";
        }

        return parent.getName() + " #" + (parent.getLines().indexOf(this.line) + 1);
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new NPCHologramTextButton(this.line));
        toReturn.put(11, new NPCHologramScaleButton(this.line));
        toReturn.put(12, new NPCHologramRotationButton(this.line));
        toReturn.put(13, new NPCHologramAlignmentButton(this.line));
        toReturn.put(14, new NPCHologramOpacityButton(this.line));
        toReturn.put(15, new NPCHologramOffsetButton(this.line));

        toReturn.put(19, new NPCHologramShadowButton(this.line));
        toReturn.put(20, new NPCHologramSeeThroughButton(this.line));
        toReturn.put(21, new NPCHologramLineWidthButton(this.line));
        toReturn.put(23, new NPCHologramButtonSettingsButton(this.line));

        toReturn.put(30, new NPCHologramMoveLineUpButton(this.line));
        toReturn.put(31, new NPCHologramRemoveLineButton(this.line));
        toReturn.put(32, new NPCHologramMoveLineDownButton(this.line));

        toReturn.put(40, new BackButton(this.getBackMenu()));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 5;
    }

    private Menu getBackMenu() {
        Hologram parent = this.line.getParent();

        if (parent == null) {
            return new NPCEditorMenu();
        }

        return new NPCHologramMenu(parent);
    }
}

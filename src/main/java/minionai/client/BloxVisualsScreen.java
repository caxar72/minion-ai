package minionai.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import org.lwjgl.glfw.GLFW;

/**
 * Blox Visuals: standalone neon sword customizer UI.
 * The selected sword is previewed from the player's inventory.
 * Cosmetic selections are currently session-local UI settings.
 */
public final class BloxVisualsScreen extends Screen {
    private enum Page { HOME, SWORD }
    private Page page = Page.HOME;
    private final long openedAt = System.currentTimeMillis();
    private long closingAt;
    private float rotation;
    private int selectedSlot = -1;
    private int selectedColor;
    private int selectedEffect;
    private static final int[] COLORS = {
            0xFFFF7A18, 0xFF31D7FF, 0xFFB76BFF, 0xFF64F58D,
            0xFFFF4E70, 0xFFF4F1E8, 0xFF9AA4B2, 0xFF151515
    };
    private static final String[] COLOR_NAMES = {
            "Оранжевый", "Лёд", "Аметист", "Неон", "Рубин", "Свет", "Сталь", "Тень"
    };
    private static final String[] EFFECTS = {
            "Без эффекта", "Огненные частицы", "Лавовая грань", "Энергия"
    };

    public BloxVisualsScreen() {
        super(Component.literal("Blox Visuals"));
        selectedColor = 0;
        findFirstSword();
    }

    private void findFirstSword() {
        if (minecraft == null || minecraft.player == null) return;
        for (int i = 0; i < minecraft.player.getInventory().getContainerSize(); i++) {
            if (minecraft.player.getInventory().getItem(i).getItem() instanceof SwordItem) {
                selectedSlot = i;
                return;
            }
        }
    }

    private ItemStack selectedSword() {
        if (minecraft == null || minecraft.player == null || selectedSlot < 0
                || selectedSlot >= minecraft.player.getInventory().getContainerSize()) return ItemStack.EMPTY;
        ItemStack stack = minecraft.player.getInventory().getItem(selectedSlot);
        return stack.getItem() instanceof SwordItem ? stack : ItemStack.EMPTY;
    }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float delta) { }

    private float progress() {
        long now = System.currentTimeMillis();
        long start = closingAt == 0 ? openedAt : closingAt;
        float t = Math.min(1f, (now - start) / 260f);
        float eased = 1f - (1f - t) * (1f - t) * (1f - t);
        return closingAt == 0 ? eased : 1f - eased;
    }

    private int accent() { return COLORS[selectedColor]; }

    private void panel(GuiGraphics g, int x1, int y1, int x2, int y2, int fill, int edge) {
        g.fill(x1 - 2, y1 - 2, x2 + 2, y2 + 2, edge);
        g.fill(x1, y1, x2, y2, fill);
    }

    private boolean inside(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private void button(GuiGraphics g, int mx, int my, String label, int x, int y, int w, int h) {
        boolean over = inside(mx, my, x, y, w, h);
        int a = accent();
        g.fill(x - 2, y - 2, x + w + 2, y + h + 2, over ? a : (a & 0x66FFFFFF));
        g.fill(x, y, x + w, y + h, over ? 0xFF21140F : 0xFF100D0C);
        g.drawCenteredString(font, label, x + w / 2, y + (h - 8) / 2, over ? 0xFFFFFFFF : 0xFFE8DCD4);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        float p = progress();
        if (closingAt != 0 && p <= 0.001f) {
            minecraft.setScreen(null);
            return;
        }
        rotation += delta * 0.025f;
        int a = accent();
        int panelW = Math.min(520, width - 32);
        int panelH = Math.min(330, height - 32);
        int x = (width - panelW) / 2;
        int y = (height - panelH) / 2;
        int slide = (int) ((1f - p) * 28);
        g.fill(0, 0, width, height, 0xA9000000);
        g.pose().pushMatrix();
        g.pose().translate(0, slide);
        panel(g, x, y, x + panelW, y + panelH, 0xF20D0D12, a);
        g.fill(x + 1, y + 1, x + panelW - 1, y + 43, 0xFF17131A);
        g.drawString(font, "BLOX", x + 20, y + 15, a);
        g.drawString(font, "VISUALS", x + 58, y + 15, 0xFFFFFFFF);
        g.drawString(font, "NEON CUSTOMIZATION", x + 20, y + 31, 0xFF8F858B);

        // Modern close control, deliberately not Minecraft's standard button.
        int closeX = x + panelW - 38;
        g.fill(closeX, y + 10, closeX + 25, y + 34, 0xFF241719);
        g.drawCenteredString(font, "×", closeX + 12, y + 17, 0xFFFF806C);

        if (page == Page.HOME) {
            g.drawString(font, "МОДУЛИ", x + 24, y + 68, 0xFF9B9298);
            int bx = x + 24, by = y + 105;
            boolean hover = inside(mx, my - slide, bx, by, panelW - 48, 62);
            g.fill(bx - 2, by - 2, x + panelW - 22, by + 64, hover ? a : 0x884A2618);
            g.fill(bx, by, x + panelW - 24, by + 62, 0xFF100D0F);
            g.fill(bx + 12, by + 12, bx + 42, by + 50, a);
            g.drawCenteredString(font, "⚔", bx + 27, by + 25, 0xFF171014);
            g.drawString(font, "КАСТОМ МЕЧА", bx + 56, by + 16, 0xFFFFFFFF);
            g.drawString(font, "Вращение • цвет • эффекты", bx + 56, by + 34, 0xFF9E9298);
            g.drawString(font, "Скоро: новые визуальные модули", x + 24, y + panelH - 34, 0xFF665D63);
        } else {
            g.drawString(font, "КАСТОМ МЕЧА", x + 22, y + 58, 0xFFFFFFFF);
            g.drawString(font, "ПРЕДПРОСМОТР", x + 22, y + 82, 0xFF9B9298);

            int previewX = x + 28, previewY = y + 103;
            panel(g, previewX, previewY, x + 220, y + panelH - 26, 0xFF121116, a & 0x99FFFFFF);
            ItemStack sword = selectedSword();
            if (!sword.isEmpty()) {
                g.pose().pushMatrix();
                g.pose().translate(previewX + 94, previewY + 82);
                g.pose().rotate((float)Math.sin(rotation) * 0.25f);
                g.pose().scale(3.0f, 3.0f);
                g.renderItem(sword, -8, -8);
                g.pose().popMatrix();
                g.drawCenteredString(font, sword.getHoverName(), previewX + 96, previewY + 155, 0xFFEDE7E9);
                g.drawCenteredString(font, "Слот инвентаря: " + (selectedSlot + 1), previewX + 96, previewY + 171, 0xFF8F858B);
            } else {
                g.drawCenteredString(font, "МЕЧ НЕ НАЙДЕН", previewX + 96, previewY + 78, 0xFFFF806C);
                g.drawCenteredString(font, "Положи меч в инвентарь", previewX + 96, previewY + 94, 0xFFB6AAB0);
            }
            button(g, mx, my - slide, "‹", previewX + 16, y + panelH - 53, 38, 22);
            button(g, mx, my - slide, "›", previewX + 138, y + panelH - 53, 38, 22);

            int sx = x + 244;
            g.drawString(font, "ЦВЕТ КЛИНКА", sx, y + 83, 0xFFB8ADB3);
            for (int i = 0; i < COLORS.length; i++) {
                int cx = sx + (i % 4) * 43, cy = y + 101 + (i / 4) * 34;
                g.fill(cx - 2, cy - 2, cx + 25, cy + 25, selectedColor == i ? 0xFFFFFFFF : 0xFF393238);
                g.fill(cx, cy, cx + 21, cy + 21, COLORS[i]);
            }
            g.drawString(font, COLOR_NAMES[selectedColor], sx, y + 176, 0xFFFFFFFF);
            g.drawString(font, "ДЕТАЛИ И ЭФФЕКТЫ", sx, y + 204, 0xFFB8ADB3);
            for (int i = 0; i < EFFECTS.length; i++) {
                int ey = y + 222 + i * 22;
                g.fill(sx - 2, ey - 2, x + panelW - 22, ey + 17,
                        selectedEffect == i ? (a & 0x55333333) | 0x33000000 : 0x661A171A);
                g.drawString(font, (selectedEffect == i ? "◆ " : "◇ ") + EFFECTS[i], sx + 3, ey + 3,
                        selectedEffect == i ? 0xFFFFFFFF : 0xFFB6AAB0);
            }
            g.drawString(font, "Настройки пока применяются к предпросмотру.", sx, y + panelH - 29, 0xFF756B72);
        }
        g.pose().popMatrix();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int panelW = Math.min(520, width - 32);
        int panelH = Math.min(330, height - 32);
        int x = (width - panelW) / 2, y = (height - panelH) / 2;
        int mx = (int)event.x(), my = (int)event.y();
        if (closingAt != 0) return true;
        if (inside(mx, my, x + panelW - 38, y + 10, 25, 24)) {
            onClose();
            return true;
        }
        if (page == Page.HOME) {
            if (inside(mx, my, x + 22, y + 102, panelW - 44, 68)) {
                page = Page.SWORD;
                findFirstSword();
            }
        } else {
            int px = x + 28, py = y + 103;
            if (inside(mx, my, px + 14, y + panelH - 56, 42, 28)) {
                selectSword(-1);
                return true;
            }
            if (inside(mx, my, px + 136, y + panelH - 56, 42, 28)) {
                selectSword(1);
                return true;
            }
            int sx = x + 244;
            for (int i = 0; i < COLORS.length; i++) {
                int cx = sx + (i % 4) * 43, cy = y + 101 + (i / 4) * 34;
                if (inside(mx, my, cx - 2, cy - 2, 27, 27)) {
                    selectedColor = i;
                    return true;
                }
            }
            for (int i = 0; i < EFFECTS.length; i++) {
                int ey = y + 220 + i * 22;
                if (inside(mx, my, sx - 2, ey - 2, panelW - 264, 20)) {
                    selectedEffect = i;
                    return true;
                }
            }
        }
        return true;
    }

    private void selectSword(int direction) {
        if (minecraft == null || minecraft.player == null) return;
        int size = minecraft.player.getInventory().getContainerSize();
        int start = selectedSlot < 0 ? 0 : selectedSlot;
        for (int step = 1; step <= size; step++) {
            int slot = Math.floorMod(start + direction * step, size);
            if (minecraft.player.getInventory().getItem(slot).getItem() instanceof SwordItem) {
                selectedSlot = slot;
                return;
            }
        }
        selectedSlot = -1;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW.GLFW_KEY_ESCAPE || PanelClient.visualsKey.matches(event)) {
            onClose();
            return true;
        }
        if (page == Page.SWORD && event.key() == GLFW.GLFW_KEY_LEFT) selectSword(-1);
        if (page == Page.SWORD && event.key() == GLFW.GLFW_KEY_RIGHT) selectSword(1);
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        if (closingAt == 0) closingAt = System.currentTimeMillis();
    }

    @Override
    public boolean isPauseScreen() { return false; }
}

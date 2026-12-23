package minionai.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public class BloxScreen extends Screen {
    private static final String[] IDS = {"orange", "red", "blue", "green", "purple"};
    private static final int[] COLORS = {0xFFFF7A00, 0xFFE02828, 0xFF2D7CFF, 0xFF35C759, 0xFFA64BFF};
    private final Random random = new Random();
    private final List<float[]> sparks = new ArrayList<>(); // x, y, скорость x, скорость y, жизнь
    private boolean editor = false;
    private long changed = System.currentTimeMillis(), last = changed;
    private float hover = 0;
    private int dragged = -1, chosen = -1;

    public BloxScreen() { super(Component.literal("Blox Visuals")); }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float delta) { }

    private int left() { return width / 2 - 160; }
    private int top() { return height / 2 - 100; }
    private int slotX(int i) { return left() + 14 + (i % 9) * 20; }
    private int slotY(int i) { return i < 9 ? top() + 172 : top() + 108 + (i / 9 - 1) * 20; }

    private static boolean in(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private void box(GuiGraphics g, int x, int y, int w, int h, int edge) {
        g.fill(x - 2, y - 2, x + w + 2, y + h + 2, edge & 0x50FFFFFF);
        g.fill(x, y, x + w, y + h, edge);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, 0xF0080808);
    }

    private void sword(GuiGraphics g, int cx, int cy, int s, int color) {
        for (int i = 0; i < 9; i++) g.fill(cx + (i - 4) * s, cy + (3 - i) * s, cx + (i - 2) * s, cy + (5 - i) * s, color);
        for (int i = -2; i <= 2; i++) g.fill(cx + (i - 2) * s, cy + (i + 2) * s, cx + (i - 1) * s, cy + (i + 3) * s, color);
        g.fill(cx - 5 * s, cy + 4 * s, cx - 3 * s, cy + 6 * s, color);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        long now = System.currentTimeMillis();
        float dt = Math.min(50, now - last) / 1000f;
        last = now;
        float t = Math.min(1f, (now - changed) / 300f);
        float ease = 1 - (1 - t) * (1 - t) * (1 - t);
        g.fill(0, 0, width, height, (int) (170 * (editor ? 1 : ease)) << 24);
        var m = g.pose();
        m.pushMatrix();
        m.translate(width / 2f, height / 2f);
        m.scale(0.85f + 0.15f * ease, 0.85f + 0.15f * ease);
        m.translate(-width / 2f, -height / 2f);
        if (!editor) {
            boolean over = in(mx, my, width / 2 - 30, height / 2 - 30, 60, 60);
            hover += ((over ? 1 : 0) - hover) * Math.min(1f, dt * 12);
            box(g, width / 2 - 90, height / 2 - 60, 180, 120, 0xFF222222);
            int half = (int) (26 + 5 * hover);
            box(g, width / 2 - half, height / 2 - half, half * 2, half * 2, over ? 0xFFFF9A2E : 0xFF333333);
            sword(g, width / 2, height / 2, 3, 0xFFFF7A00);
            if (hover > 0.05f) g.drawCenteredString(font, "Кастом мечи", width / 2, height / 2 + 40,
                    (int) (255 * hover) << 24 | 0xFFB060);
        } else {
            drawEditor(g, mx, my, dt);
        }
        m.popMatrix();
        if (dragged >= 0) g.renderItem(minecraft.player.getInventory().getItem(dragged), mx - 8, my - 8);
    }

    private void drawEditor(GuiGraphics g, int mx, int my, float dt) {
        int x = left(), y = top();
        box(g, x, y, 320, 200, 0xFFFF7A00);
        g.drawString(font, "Кастом мечи", x + 14, y + 10, 0xFFFFB060);
        box(g, x + 14, y + 28, 64, 64, 0xFF555555);
        var inventory = minecraft.player.getInventory();
        for (int i = 0; i < 36; i++) {
            g.fill(slotX(i), slotY(i), slotX(i) + 18, slotY(i) + 18, 0xFF1C1C1C);
            if (i != dragged) g.renderItem(inventory.getItem(i), slotX(i) + 1, slotY(i) + 1);
        }
        int px = x + 210, py = y + 20, fire = 0;
        box(g, px, py, 96, 160, 0xFF333333);
        ItemStack stack = chosen < 0 ? ItemStack.EMPTY : inventory.getItem(chosen);
        if (stack.isEmpty() || !stack.is(ItemTags.SWORDS)) {
            g.drawString(font, "Перетащи меч", x + 86, y + 56, 0xFF888888);
            sparks.clear();
            return;
        }
        var m = g.pose();
        m.pushMatrix();
        m.translate(x + 14, y + 28);
        m.scale(4, 4);
        g.renderItem(stack, 0, 0);
        m.popMatrix();
        int line = y + 30;
        for (var entry : stack.getEnchantments().entrySet()) {
            if (entry.getKey().is(Enchantments.FIRE_ASPECT)) fire = entry.getIntValue();
            if (line < y + 95) {
                g.drawString(font, Enchantment.getFullname(entry.getKey(), entry.getIntValue()), x + 86, line, 0xFFFFFFFF);
                line += 11;
            }
        }
        if (random.nextFloat() < dt * 30 * fire) {
            sparks.add(new float[] {px + 20 + random.nextInt(56), py + 130, random.nextFloat() * 20 - 10,
                    -30 - random.nextFloat() * 40, 1f});
        }
        sword(g, px + 48, py + 80, 4, 0xFFDDDDDD);
        sparks.removeIf(p -> {
            p[0] += p[2] * dt;
            p[1] += p[3] * dt;
            p[4] -= dt * 0.8f;
            if (p[4] <= 0) return true;
            int color = (int) (255 * p[4]) << 24 | (p[4] > 0.6f ? 0xFFD040 : 0xFF5A00);
            g.fill((int) p[0], (int) p[1], (int) p[0] + 3, (int) p[1] + 3, color);
            return false;
        });
        g.drawString(font, "Покрасить:", x + 86, y + 96, 0xFFAAAAAA);
        for (int i = 0; i < COLORS.length; i++) {
            int grow = in(mx, my, px + 8 + i * 17, py + 142, 12, 12) ? 2 : 0;
            g.fill(px + 8 + i * 17 - grow, py + 142 - grow, px + 20 + i * 17 + grow, py + 154 + grow, COLORS[i]);
        }
        g.drawCenteredString(font, "Обычный вид", px + 48, py + 165, 0xFFCCCCCC);
    }

    private void apply(String modifier) {
        String slot = chosen < 9 ? "hotbar." + chosen : "inventory." + (chosen - 9);
        minecraft.player.connection.sendCommand("item modify entity @s " + slot + " minion:" + modifier);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        if (!editor) {
            if (in(mx, my, width / 2 - 30, height / 2 - 30, 60, 60)) {
                editor = true;
                changed = System.currentTimeMillis();
            }
            return true;
        }
        for (int i = 0; i < 36; i++) {
            if (in(mx, my, slotX(i), slotY(i), 18, 18) && !minecraft.player.getInventory().getItem(i).isEmpty()) dragged = i;
        }
        if (chosen >= 0) {
            ItemStack stack = minecraft.player.getInventory().getItem(chosen);
            if (stack.is(ItemTags.SWORDS)) {
                int px = left() + 210, py = top() + 20;
                for (int i = 0; i < IDS.length; i++) {
                    if (in(mx, my, px + 8 + i * 17, py + 142, 12, 12)) apply("paint_" + IDS[i]);
                }
                if (in(mx, my, px, py + 162, 96, 14)) {
                    apply("reset_" + BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath());
                }
            }
        }
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (dragged >= 0 && in(event.x(), event.y(), left() + 14, top() + 28, 64, 64)) chosen = dragged;
        dragged = -1;
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (BloxClient.key.matches(event)) { onClose(); return true; }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}

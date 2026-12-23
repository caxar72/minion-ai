package minionai.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class PanelScreen extends Screen {
    private static final String[][] PAGES = {
        {"Идти за мной", "Стоять", "Позвать ко мне", "Добывать", "Получить жезл", "Кастом ▶", "Чары ▶", "Убрать миньонов"},
        {"Шлем", "Нагрудник", "Поножи", "Ботинки", "Меч", "Всё алмазное", "Всё незерит", "◀ Назад"},
        {"Крутить", "Купить", "Баланс", "◀ Назад"}
    };
    private static final String[] MATS = {"железо", "алмаз", "незерит", "снято"};
    private static final int[] choice = {0, 0, 0, 0, 0};
    private final float[] hover = new float[8];
    private final long opened = System.currentTimeMillis();
    private long closing = 0, last = opened;
    private int page = 0;

    public PanelScreen() { super(Component.literal("Миньоны")); }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float delta) { }

    private float slide() {
        long now = System.currentTimeMillis();
        float t = Math.min(1f, (now - (closing == 0 ? opened : closing)) / 250f);
        float e = 1 - (1 - t) * (1 - t) * (1 - t);
        return closing == 0 ? e : 1 - e;
    }

    private int top(int i) { return 40 + i * 24; }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        float p = slide();
        if (closing != 0 && p <= 0.001f) { minecraft.setScreen(null); return; }
        long now = System.currentTimeMillis();
        float step = Math.min(1f, (now - last) / 80f);
        last = now;
        int x = width - (int) (170 * p);
        g.fill(x - 4, 0, x, height, 0x40FF7A00);
        g.fill(x - 1, 0, x, height, 0xFFFF9A2E);
        g.fill(x, 0, width, height, 0xEE140A05);
        g.drawCenteredString(font, "МИНЬОНЫ", x + 85, 18, 0xFFFFB060);
        for (int i = 0; i < PAGES[page].length; i++) {
            int bx = x + 15, by = top(i);
            boolean over = mx >= bx && mx < bx + 140 && my >= by && my < by + 20;
            hover[i] += ((over ? 1 : 0) - hover[i]) * step;
            float s = 1 + 0.12f * hover[i];
            var m = g.pose();
            m.pushMatrix();
            m.translate(bx + 70, by + 10);
            m.scale(s, s);
            int glow = (int) (40 + 90 * hover[i]) << 24 | 0xFF7A00;
            g.fill(-73, -13, 73, 13, glow & 0x7FFFFFFF);
            g.fill(-71, -11, 71, 11, over ? 0xFFFFC27A : 0xFFFF7A00);
            g.fill(-69, -9, 69, 9, 0xFF1C0E06);
            String label = PAGES[page][i];
            if (page == 1 && i < 5) label += ": " + MATS[choice[i]];
            g.drawCenteredString(font, label, 0, -4, 0xFFFFFFFF);
            m.popMatrix();
        }
    }

    private void send(int value) {
        minecraft.player.connection.sendCommand("trigger gm set " + value);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int x = width - 155;
        for (int i = 0; i < PAGES[page].length; i++) {
            if (event.x() >= x && event.x() < x + 140 && event.y() >= top(i) && event.y() < top(i) + 20) {
                press(i);
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    private void press(int i) {
        if (page == 0) {
            int[] values = {1, 2, 3, 6, 5, 0, 0, 4};
            if (i == 5) page = 1; else if (i == 6) page = 2; else send(values[i]);
        } else if (page == 1) {
            if (i == 7) page = 0;
            else if (i >= 5) {
                for (int k = 0; k < 5; k++) choice[k] = i - 4;
                send(i == 5 ? 402 : 403);
            } else {
                choice[i] = (choice[i] + 1) % 4;
                send(100 + i * 10 + choice[i] + 1);
            }
        } else {
            if (i == 3) page = 0; else send(201 + i);
        }
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (PanelClient.key.matches(event)) { onClose(); return true; }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() { if (closing == 0) closing = System.currentTimeMillis(); }

    @Override
    public boolean isPauseScreen() { return false; }
}

package reach;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

public class ReachScreen extends Screen {
    public ReachScreen() { super(Text.literal("Reach")); }

    @Override
    protected void init() {
        int x = width / 2 - 100, y = height / 2 - 24;
        addDrawableChild(ButtonWidget.builder(label(), b -> {
            ReachMod.enabled = !ReachMod.enabled;
            b.setMessage(label());
        }).dimensions(x, y, 200, 20).build());

        SliderWidget slider = new SliderWidget(x, y + 24, 200, 20, Text.empty(), (ReachMod.reach - 3) / 2) {
            { updateMessage(); }
            @Override protected void updateMessage() {
                setMessage(Text.literal(String.format("Distancia: %.1f", 3 + value * 2)));
            }
            @Override protected void applyValue() {
                ReachMod.reach = Math.round((3 + value * 2) * 10) / 10.0;
            }
        };
        addDrawableChild(slider);
    }

    private Text label() { return Text.literal("Reach: " + (ReachMod.enabled ? "ON" : "OFF")); }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        renderBackground(ctx);
        super.render(ctx, mx, my, delta);
    }

    @Override public boolean shouldPause() { return false; }
}

package net.mcreator.infiniteabyss.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import net.mcreator.infiniteabyss.network.EnhancingButtonMessage;
import net.mcreator.infiniteabyss.world.inventory.EnhancingMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class EnhancingScreen extends AbstractContainerScreen<EnhancingMenu> {
    private static final HashMap<String, Object> guistate = EnhancingMenu.guistate;
    private final Level world;
    private final int x;
    private final int y;
    private final int z;
    private final Player entity;
    Button button_enhance;
    Button button_guide;
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/screens/enhancing.png");

    public EnhancingScreen(EnhancingMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTicks);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blit(texture, this.leftPos, this.topPos, 0.0f, 0.0f, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
        RenderSystem.disableBlend();
    }

    @Override
    public boolean keyPressed(int key, int b, int c) {
        if (key == 256) {
            this.minecraft.player.closeContainer();
            return true;
        }
        return super.keyPressed(key, b, c);
    }

    @Override
    public void containerTick() {
        super.containerTick();
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_enchancing_table"), 6, 7, -12829636, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_item_to"), 6, 25, -12829636, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_item_to_use"), 6, 52, -12829636, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_to_enhance"), 6, 61, -12829636, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_enhance"), 6, 34, -12829636, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.infinite_abyss.enhancing.label_output"), 114, 34, -12829636, false);
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    protected void init() {
        super.init();
        this.button_enhance = Button.builder(Component.translatable("gui.infinite_abyss.enhancing.button_enhance"), e -> {
            PacketDistributor.sendToServer(new EnhancingButtonMessage(0, this.x, this.y, this.z));
            EnhancingButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z);
        }).bounds(this.leftPos + 105, this.topPos + 52, 61, 20).build();
        guistate.put("button:button_enhance", this.button_enhance);
        this.addRenderableWidget(this.button_enhance);

        this.button_guide = Button.builder(Component.translatable("gui.infinite_abyss.enhancing.button_guide"), e -> {
            PacketDistributor.sendToServer(new EnhancingButtonMessage(1, this.x, this.y, this.z));
            EnhancingButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z);
        }).bounds(this.leftPos + 114, this.topPos + 7, 51, 20).build();
        guistate.put("button:button_guide", this.button_guide);
        this.addRenderableWidget(this.button_guide);
    }
}

package net.mcreator.infiniteabyss.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import net.mcreator.infiniteabyss.world.inventory.GuideMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
public class GuideScreen
extends AbstractContainerScreen<GuideMenu> {
    private static final HashMap<String, Object> guistate = GuideMenu.guistate;
    private final Level world;
    private final int x;
    private final int y;
    private final int z;
    private final Player entity;
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/screens/guide.png");
    public GuideScreen(GuideMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.imageWidth = 317;
        this.imageHeight = 166;
    }
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTicks);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blit(texture, this.leftPos, this.topPos, 0.0f, 0.0f, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
        RenderSystem.disableBlend();
    }
    public boolean keyPressed(int key, int b, int c) {
        if (key == 256) {
            this.minecraft.player.closeContainer();
            return true;
        }
        return super.keyPressed(key, b, c);
    }
    public void containerTick() {
        super.containerTick();
    }
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_2_flawless_red_crystals_sharp"), 5, 7, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_smite_5_item_sharpbanesmite"), 5, 16, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_1_flawless_red_crystal_pick"), 5, 34, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_add_another_for_fort_3_eff_9_cry"), 5, 43, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_add_3rd_for_fort_4_eff_11_cryst"), 5, 52, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_flawless_blue_crystal_armor"), 5, 70, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_flawless_charium_bow_power_6"), 5, 88, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_flawless_charium_toolswordar"), 5, 106, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_unbreaking_5_if_perfect_only"), 5, 115, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_abyss_items"), 5, 124, -12829636, false);
        guiGraphics.drawString(this.font, (Component)Component.translatable((String)"gui.infinite_abyss.guide.label_perfect_red_crystal_book_cry"), 5, 142, -12829636, false);
    }
    public void onClose() {
        super.onClose();
    }
    protected void init() {
        super.init();
    }
}

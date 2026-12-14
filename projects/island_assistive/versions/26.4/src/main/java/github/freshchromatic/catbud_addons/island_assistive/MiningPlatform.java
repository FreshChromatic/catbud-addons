package github.freshchromatic.catbud_addons.island_assistive;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

public final class MiningPlatform {

    private MiningPlatform() {
    }

    public static void swing(Minecraft client) {
        client.player.swing(net.minecraft.world.InteractionHand.MAIN_HAND,
            net.minecraft.world.item.component.SwingAnimation.DEFAULT, true);
    }

    public static void click(KeyMapping mapping) {
        KeyMapping.click(KeyMappingHelper.getBoundKeyOf(mapping));
    }

    public static boolean physical(KeyMapping mapping) {
        var key = KeyMappingHelper.getBoundKeyOf(mapping);
        if (key.getValue() < 0) {
            return false;
        }
        if (key.getType() == InputConstants.Type.MOUSE) {
            int state = org.lwjgl.sdl.SDLMouse.SDL_GetMouseState(null, null);
            return switch (key.getValue()) {
                case 0 -> (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_LMASK) != 0;
                case 1 -> (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_RMASK) != 0;
                case 2 -> (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_MMASK) != 0;
                default -> false;
            };
        }
        return InputConstants.isKeyDown(key.getValue());
    }

    public static boolean isLeftMousePressed(Minecraft client) {
        return (org.lwjgl.sdl.SDLMouse.SDL_GetMouseState(null, null)
            & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_LMASK) != 0;
    }

    public static net.minecraft.client.resources.sounds.SoundInstance uiSound(net.minecraft.resources.Identifier id, float pitch, float volume) {
        return net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(net.minecraft.core.Holder.direct(
            net.minecraft.sounds.SoundEvent.createVariableRangeEvent(id)), pitch, volume);
    }
}

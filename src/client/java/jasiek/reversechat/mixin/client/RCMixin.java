package jasiek.reversechat.mixin.client;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public class RCMixin {

    private boolean isReversed = false; 

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
            at = @At("HEAD"), cancellable = true)
    private void Reverse(Text message, MessageSignatureData sig, MessageIndicator indicator, CallbackInfo ci) {
        if (isReversed) return;
        
        isReversed = true;
        
        String reversed = new StringBuilder(message.getString()).reverse().toString();
        ((ChatHud) (Object) this).addMessage(Text.literal(reversed), sig, indicator);

        isReversed = false;
        ci.cancel();
    }
}

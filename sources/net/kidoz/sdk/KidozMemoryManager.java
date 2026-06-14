package net.kidoz.sdk;

import android.app.Activity;
import com.kpadplayer.general.MemoryManager;
import kotlin.jvm.internal.Intrinsics;
import net.kidoz.ads.fullscreen.interstial.KidozInterstitialAdLoader;
import net.kidoz.ads.fullscreen.rewarded.KidozRewardedAdLoader;
import net.kidoz.rtb.KidozBidLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozMemoryManager implements MemoryManager {
    @Override // com.kpadplayer.general.MemoryManager
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        KidozInterstitialAdLoader.Companion.getInstance().clearActivitySession(activity.hashCode());
        KidozRewardedAdLoader.Companion.getInstance().clearActivitySession(activity.hashCode());
        KidozBidLoader.Companion.getInstance().clearActivitySession(activity.hashCode());
    }

    @Override // com.kpadplayer.general.MemoryManager
    public void resetSession() {
        KidozInterstitialAdLoader.Companion.getInstance().resetSession();
        KidozRewardedAdLoader.Companion.getInstance().resetSession();
        KidozBidLoader.Companion.getInstance().resetSession();
    }
}

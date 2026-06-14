package com.unity3d.ads.adplayer;

import androidx.annotation.CallSuper;
import com.unity3d.scar.adapter.common.GMAEvent;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.banners.bridge.BannerBridge;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface AdPlayer {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
    public static final int SCAR_EVENT_QUEUE_SIZE = 10;

    public static final class Companion {
        public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
        public static final int SCAR_EVENT_QUEUE_SIZE = 10;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final l broadcastEventChannel = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

        private Companion() {
        }

        @NotNull
        public final l getBroadcastEventChannel() {
            return broadcastEventChannel;
        }
    }

    public static final class DefaultImpls {
        @CallSuper
        @Nullable
        public static Object destroy(@NotNull AdPlayer adPlayer, @NotNull jc.c<? super m> cVar) {
            CoroutineScopeKt.cancel$default(adPlayer.getScope(), null, 1, null);
            return m.f77947a;
        }

        public static void show(@NotNull AdPlayer adPlayer, @NotNull ShowOptions showOptions) {
            Intrinsics.checkNotNullParameter(showOptions, "showOptions");
            throw new NotImplementedError(null, 1, null);
        }
    }

    @CallSuper
    @Nullable
    Object destroy(@NotNull jc.c<? super m> cVar);

    void dispatchShowCompleted();

    @NotNull
    e getOnLoadEvent();

    @NotNull
    e getOnOfferwallEvent();

    @NotNull
    e getOnScarEvent();

    @NotNull
    e getOnShowEvent();

    @NotNull
    s getScope();

    @NotNull
    WebViewContainer getWebViewContainer();

    @Nullable
    Object onAllowedPiiChange(@NotNull byte[] bArr, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object onBroadcastEvent(@NotNull String str, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object requestShow(@Nullable Map<String, ? extends Object> map, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendActivityDestroyed(@NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendFocusChange(boolean z10, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendGmaEvent(@NotNull GMAEvent gMAEvent, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendMuteChange(boolean z10, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendOfferwallEvent(@NotNull OfferwallEvent offerwallEvent, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendPrivacyFsmChange(@NotNull byte[] bArr, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendScarBannerEvent(@NotNull BannerBridge.BannerEvent bannerEvent, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendUserConsentChange(@NotNull byte[] bArr, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendVisibilityChange(boolean z10, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object sendVolumeChange(double d10, @NotNull jc.c<? super m> cVar);

    void show(@NotNull ShowOptions showOptions);
}

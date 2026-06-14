package io.odeeo.internal.l1;

import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c2.e f73100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f73101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final j f73102c;

    public r(@NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.h1.a configManager, @NotNull j deviceTimeProvider) {
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(deviceTimeProvider, "deviceTimeProvider");
        this.f73100a = eventTrackingManager;
        this.f73101b = configManager;
        this.f73102c = deviceTimeProvider;
    }

    public final void sendAdExpiredEvent(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f73100a, new io.odeeo.internal.c2.b(this.f73101b.getGlobalConfig().getTrackingEventApi(), new io.odeeo.internal.c2.c("internalCloseAd", payload, Integer.valueOf(Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE), null, null, null, null, null, null, this.f73102c.currentTimeMillis(), null, null, null, 7672, null)), null, 2, null);
    }

    public final void sendClickEvent(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f73100a, new io.odeeo.internal.c2.b(this.f73101b.getGlobalConfig().getTrackingEventApi(), new io.odeeo.internal.c2.c("click", payload, null, null, null, null, null, null, null, this.f73102c.currentTimeMillis(), null, null, null, 7676, null)), null, 2, null);
    }

    public final void sendImpressionEvent(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f73100a, new io.odeeo.internal.c2.b(this.f73101b.getGlobalConfig().getTrackingEventApi(), new io.odeeo.internal.c2.c("impression", payload, null, null, null, null, null, null, null, this.f73102c.currentTimeMillis(), null, null, null, 7676, null)), null, 2, null);
    }

    public final void sendInternalAdRenderedEvent(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f73100a, new io.odeeo.internal.c2.b(this.f73101b.getGlobalConfig().getTrackingEventApi(), new io.odeeo.internal.c2.c("internalAdRendered", payload, 231, null, null, null, null, null, null, this.f73102c.currentTimeMillis(), null, null, null, 7672, null)), null, 2, null);
    }

    public final void sendInternalCloseAdEvent(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f73100a, new io.odeeo.internal.c2.b(this.f73101b.getGlobalConfig().getTrackingEventApi(), new io.odeeo.internal.c2.c("internalCloseAd", payload, Integer.valueOf(LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE), null, null, null, null, null, null, this.f73102c.currentTimeMillis(), null, null, null, 7672, null)), null, 2, null);
    }
}

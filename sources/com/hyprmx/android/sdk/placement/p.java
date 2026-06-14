package com.hyprmx.android.sdk.placement;

import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements Placement, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f32138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PlacementType f32139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f32141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HyprMXPlacementExpiryListener f32142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HyprMXShowListener f32143f;

    public p(i placementDelegate, PlacementType type, String name, s scope) {
        Intrinsics.checkNotNullParameter(placementDelegate, "placementDelegate");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f32138a = placementDelegate;
        this.f32139b = type;
        this.f32140c = name;
        this.f32141d = scope;
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32141d.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final String getName() {
        return this.f32140c;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final PlacementType getType() {
        return this.f32139b;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final boolean isAdAvailable() {
        return this.f32138a.b(this.f32140c);
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final Object loadAd(String str, jc.c cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        loadAd(str, new o(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final void setPlacementExpiryListener(HyprMXPlacementExpiryListener hyprMXPlacementExpiryListener) {
        this.f32142e = hyprMXPlacementExpiryListener;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final void setType(PlacementType placementType) {
        Intrinsics.checkNotNullParameter(placementType, "<set-?>");
        this.f32139b = placementType;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final void showAd(HyprMXShowListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f32139b != PlacementType.INVALID) {
            this.f32143f = listener;
            this.f32138a.a(this.f32140c);
        } else {
            HyprMXLog.e("showAd called on an invalid placement!");
            listener.onAdStarted(this);
            listener.onAdDisplayError(this, HyprMXErrors.PLACEMENT_DOES_NOT_EXIST);
            listener.onAdClosed(this, false);
        }
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final Object loadAd(jc.c cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        loadAd(new n(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final void loadAd(HyprMXLoadAdListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        l lVar = new l(listener);
        if (this.f32139b != PlacementType.INVALID) {
            BuildersKt__Builders_commonKt.launch$default(this.f32141d, null, null, new j(this, lVar, null), 3, null);
        } else {
            HyprMXLog.e("loadAd was called on an invalid placement!");
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // com.hyprmx.android.sdk.placement.Placement
    public final void loadAd(String bidResponse, HyprMXLoadAdListener listener) {
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(this.f32141d, null, null, new k(this, bidResponse, new m(listener), null), 3, null);
    }
}

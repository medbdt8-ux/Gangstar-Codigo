package com.hyprmx.android.sdk.core;

import android.content.Context;
import com.hyprmx.android.sdk.consent.ConsentStatus;
import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.placement.Placement;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements HyprMXIf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Job f31655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.hyprmx.android.sdk.webview.a f31656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f31657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.s f31658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConsentStatus f31661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f31662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HyprMXIf.HyprMXAudioAdListener f31663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f31664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f31665l;

    public c0(g factory, Job job, com.hyprmx.android.sdk.webview.a sytemWebViewAvailability, o0 hyprMXMediation) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(sytemWebViewAvailability, "sytemWebViewAvailability");
        Intrinsics.checkNotNullParameter(hyprMXMediation, "hyprMXMediation");
        this.f31654a = factory;
        this.f31655b = job;
        this.f31656c = sytemWebViewAvailability;
        this.f31657d = hyprMXMediation;
        this.f31658e = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(job));
        this.f31661h = ConsentStatus.CONSENT_STATUS_UNKNOWN;
        this.f31664k = new HashMap();
    }

    public final x a() {
        return this.f31662i;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void enableTestMode() {
        if (this.f31660g) {
            HyprMXLog.i("Test mode is already enabled");
            return;
        }
        this.f31660g = true;
        x xVar = this.f31662i;
        HyprMXState hyprMXState = xVar != null ? xVar.f31759g : null;
        if (hyprMXState == HyprMXState.INITIALIZING || hyprMXState == HyprMXState.INITIALIZATION_COMPLETE) {
            HyprMXLog.e("Test mode must be set before HyprMX is initialized");
        }
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final HyprMXState getInitializationState() {
        HyprMXState hyprMXState;
        x xVar = this.f31662i;
        return (xVar == null || (hyprMXState = xVar.f31759g) == null) ? HyprMXState.NOT_INITIALIZED : hyprMXState;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final Placement getPlacement(String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        x xVar = this.f31662i;
        if (xVar != null) {
            return xVar.c(placementName);
        }
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        return new com.hyprmx.android.sdk.placement.p(new com.hyprmx.android.sdk.placement.q(), PlacementType.INVALID, placementName, CoroutineScopeKt.MainScope());
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final Set getPlacements() {
        LinkedHashSet linkedHashSet;
        x xVar = this.f31662i;
        return (xVar == null || (linkedHashSet = ((com.hyprmx.android.sdk.placement.h) xVar.f31753a.x()).f32130c) == null) ? kotlin.collections.s0.emptySet() : linkedHashSet;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final Object initialize(Context context, String str, jc.c cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        initialize(context, str, new a0(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final String sessionToken() {
        x xVar = this.f31662i;
        if (xVar != null && xVar.f31759g != HyprMXState.INITIALIZATION_COMPLETE) {
            HyprMXLog.w("HyprMX is not initialized.  Please call HyprMX.initialize and wait for HyprMXInitializationListener.setInitializationComplete to proceed");
            HyprMXLog.e("HyprMX needs to be initialized before retrieving session token");
            return null;
        }
        if (xVar == null) {
            return null;
        }
        try {
            return xVar.f31754b.p();
        } catch (Exception unused) {
            HyprMXLog.e("There was an error generating the session token");
            return null;
        }
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setAgeRestrictedUser(boolean z10) {
        this.f31659f = z10;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setAudioAdListener(HyprMXIf.HyprMXAudioAdListener hyprMXAudioAdListener) {
        this.f31663j = hyprMXAudioAdListener;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setConsentStatus(ConsentStatus givenConsent) {
        Intrinsics.checkNotNullParameter(givenConsent, "consentStatus");
        if (this.f31661h == givenConsent) {
            HyprMXLog.d("Consent status is already set to " + givenConsent);
            return;
        }
        HyprMXLog.d("Setting consent status to " + givenConsent);
        this.f31661h = givenConsent;
        x xVar = this.f31662i;
        if (xVar != null) {
            Intrinsics.checkNotNullParameter(givenConsent, "consentStatus");
            com.hyprmx.android.sdk.consent.a aVar = (com.hyprmx.android.sdk.consent.a) xVar.f31753a.h();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(givenConsent, "givenConsent");
            ((com.hyprmx.android.sdk.core.js.c) aVar.f31638a).a("HYPRConsentController.consentStatusChanged(" + givenConsent.getConsent() + ')');
        }
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setMediationProvider(String str, String str2, String str3) {
        o0 o0Var = this.f31657d;
        o0Var.f31720b = str;
        o0Var.f31721c = str2;
        o0Var.f31722d = str3;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setUnityVersion(String str) {
        this.f31657d.f31719a = str;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void setUserExtras(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.f31664k.put(key, str);
        } else {
            this.f31664k.remove(key);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r11, java.lang.String r12, jc.c r13) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.core.c0.a(android.content.Context, java.lang.String, jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public final void initialize(Context context, String distributorId, HyprMXIf.HyprMXInitializationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        JobKt__JobKt.cancelChildren$default(this.f31655b, (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(this.f31658e, null, null, new z(this, context, distributorId, listener, null), 3, null);
    }
}

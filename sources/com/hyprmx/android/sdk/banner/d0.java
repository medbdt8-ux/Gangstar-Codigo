package com.hyprmx.android.sdk.banner;

import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements u, kotlinx.coroutines.s, com.hyprmx.android.sdk.mvp.c, p, r, com.hyprmx.android.sdk.core.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g0 f31565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f31566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f31567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.mvp.c f31568d;

    public d0(g0 g0Var, String placementName, com.hyprmx.android.sdk.core.js.a jsEngine, kotlinx.coroutines.s coroutineScope, com.hyprmx.android.sdk.presentation.p eventPublisher, com.hyprmx.android.sdk.mvp.c lifecycleEventAdapter, r sharedInterface) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(lifecycleEventAdapter, "lifecycleEventAdapter");
        Intrinsics.checkNotNullParameter(sharedInterface, "sharedInterface");
        this.f31565a = g0Var;
        this.f31566b = sharedInterface;
        this.f31567c = coroutineScope;
        this.f31568d = lifecycleEventAdapter;
        b(new o(this, coroutineScope));
        com.hyprmx.android.sdk.core.x xVarA = com.hyprmx.android.sdk.core.n0.a().a();
        if (xVarA != null) {
            xVarA.a(this);
        }
    }

    @Override // com.hyprmx.android.sdk.presentation.s, com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f31566b.a();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31566b.b(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f31566b.destroy();
    }

    @Override // com.hyprmx.android.sdk.mvp.c
    public final void e(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f31568d.e(event);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31567c.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.core.p0
    public final void l() {
        HyprMXLog.d("Banner - onSDKReInit");
        g0 g0Var = this.f31565a;
        if (g0Var != null) {
            g0Var.f31582b.setPresenter$HyprMX_Mobile_Android_SDK_release(null);
        }
        g0 g0Var2 = this.f31565a;
        if (g0Var2 != null) {
            g0Var2.f31582b.removeAllViews();
        }
        this.f31566b.destroy();
        this.f31565a = null;
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void a(HyprMXBannerSize definedSize, float f10, float f11, String str) {
        Intrinsics.checkNotNullParameter(definedSize, "definedSize");
        if (!kotlin.text.j.isBlank(this.f31566b.a())) {
            this.f31566b.a(definedSize, f10, f11, str);
            return;
        }
        HyprMXLog.d("ViewModel does not exist.");
        g0 g0Var = this.f31565a;
        if (g0Var != null) {
            HyprMXErrors error = HyprMXErrors.NO_FILL;
            Intrinsics.checkNotNullParameter(error, "error");
            HyprMXLog.e("Placement failed to load with error " + error);
            oc.l lVar = g0Var.f31582b.result;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            g0Var.f31582b.result = null;
        }
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void b(float f10, float f11) {
        this.f31566b.b(f10, f11);
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void b(boolean z10) {
        this.f31566b.b(z10);
    }

    @Override // com.hyprmx.android.sdk.banner.v0
    public final void a(boolean z10, int i10, int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, int i14, int i15, float f10, boolean z14) {
        this.f31566b.a(z10, i10, i11, i12, i13, z11, z12, z13, i14, i15, f10, z14);
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void a(int i10) {
        this.f31566b.a(i10);
    }
}

package com.hyprmx.android.sdk.overlay;

import android.content.Context;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements kotlinx.coroutines.s, com.hyprmx.android.sdk.mvp.c, p, r, com.hyprmx.android.sdk.core.p0, com.hyprmx.android.sdk.presentation.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f32073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f32075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.mvp.c f32076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f32078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0 f32079g;

    public j0(u uVar, String viewModelIdentifier, com.hyprmx.android.sdk.core.js.a jsEngine, kotlinx.coroutines.s coroutineScope, com.hyprmx.android.sdk.presentation.p eventPublisher, com.hyprmx.android.sdk.mvp.c lifeCycleHandler, r sharedInterface) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(lifeCycleHandler, "lifeCycleHandler");
        Intrinsics.checkNotNullParameter(sharedInterface, "sharedInterface");
        this.f32073a = uVar;
        this.f32074b = sharedInterface;
        this.f32075c = coroutineScope;
        this.f32076d = lifeCycleHandler;
        b(new o(this, this));
        com.hyprmx.android.sdk.core.x xVarA = com.hyprmx.android.sdk.core.n0.a().a();
        if (xVarA != null) {
            xVarA.a(this);
        }
        k();
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void A() {
        if (this.f32077e) {
            return;
        }
        this.f32077e = true;
        this.f32074b.A();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32074b.a();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32074b.b(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void c() {
        this.f32074b.c();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f32074b.destroy();
    }

    @Override // com.hyprmx.android.sdk.mvp.c
    public final void e(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f32076d.e(event);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32075c.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.core.q0
    public final void imageCaptured(String str) {
        this.f32074b.imageCaptured(str);
    }

    public final void k() {
        u uVar = this.f32073a;
        if (uVar != null) {
            com.hyprmx.android.databinding.a aVar = ((HyprMXBrowserActivity) uVar).f32024c;
            Intrinsics.checkNotNull(aVar);
            aVar.f31295b.f31298b.setEnabled(false);
        }
        u uVar2 = this.f32073a;
        if (uVar2 != null) {
            com.hyprmx.android.databinding.a aVar2 = ((HyprMXBrowserActivity) uVar2).f32024c;
            Intrinsics.checkNotNull(aVar2);
            aVar2.f31295b.f31299c.setEnabled(false);
        }
        u uVar3 = this.f32073a;
        if (uVar3 != null) {
            Intrinsics.checkNotNullParameter("", "title");
            com.hyprmx.android.databinding.a aVar3 = ((HyprMXBrowserActivity) uVar3).f32024c;
            Intrinsics.checkNotNull(aVar3);
            aVar3.f31296c.f31301b.setText("");
        }
        u uVar4 = this.f32073a;
        if (uVar4 != null) {
            com.hyprmx.android.databinding.a aVar4 = ((HyprMXBrowserActivity) uVar4).f32024c;
            Intrinsics.checkNotNull(aVar4);
            aVar4.f31296c.f31302c.setEnabled(true);
        }
    }

    @Override // com.hyprmx.android.sdk.core.p0
    public final void l() {
        u uVar = this.f32073a;
        if (uVar != null) {
            HyprMXBrowserActivity hyprMXBrowserActivity = (HyprMXBrowserActivity) uVar;
            hyprMXBrowserActivity.f32025d = null;
            hyprMXBrowserActivity.f32027f = null;
        }
        if (uVar != null) {
            ((HyprMXBrowserActivity) uVar).finish();
        }
        this.f32074b.destroy();
        this.f32073a = null;
        this.f32079g = null;
        this.f32078f = null;
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void q() {
        this.f32074b.q();
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void r() {
        if (this.f32077e) {
            return;
        }
        this.f32077e = true;
        this.f32074b.r();
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void s() {
        if (this.f32077e) {
            return;
        }
        this.f32077e = true;
        this.f32074b.s();
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void a(ArrayList permissionResults, int i10) {
        Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
        this.f32074b.a(permissionResults, i10);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void b() {
        this.f32074b.b();
    }
}

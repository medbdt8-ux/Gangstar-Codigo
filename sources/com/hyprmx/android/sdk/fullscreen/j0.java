package com.hyprmx.android.sdk.fullscreen;

import com.hyprmx.android.sdk.utility.s0;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.p f31849a;

    public j0(com.hyprmx.android.sdk.presentation.l eventPublisher) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        this.f31849a = eventPublisher;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean B() {
        Object objC = this.f31849a.c("adCompleted");
        Intrinsics.checkNotNull(objC, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objC).booleanValue();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(int i10, int i11) {
        this.f31849a.a("containerSizeChange", o0.mapOf(TuplesKt.to("width", Integer.valueOf(i10)), TuplesKt.to("height", Integer.valueOf(i11))));
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31849a.a((kotlinx.coroutines.s) nativeObject);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void c() {
        this.f31849a.a("onClose", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void d() {
        this.f31849a.a("clearBrowserRequest", null);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f31849a.destroy();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final String g() {
        return (String) this.f31849a.c("thankYouUrl");
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void i() {
        this.f31849a.a("cancelDialogExitPressed", null);
    }

    @Override // com.hyprmx.android.sdk.core.q0
    public final void imageCaptured(String str) {
        com.hyprmx.android.sdk.presentation.p pVar = this.f31849a;
        if (str == null) {
            str = "";
        }
        pVar.a("imageCaptured", o0.mapOf(TuplesKt.to("url", str)));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void j() {
        this.f31849a.a("onErrorDialogOKPressed", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void m() {
        this.f31849a.a("didTapClose", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void n() {
        this.f31849a.a("didTapNext", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void o() {
        this.f31849a.a("internetLossDetected", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void p() {
        this.f31849a.a("nativeClosePressed", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void t() {
        this.f31849a.a("webTrafficPageMinTimeComplete", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean v() {
        Object objC = this.f31849a.c("closable");
        Intrinsics.checkNotNull(objC, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objC).booleanValue();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void w() {
        this.f31849a.a("didTapFinish", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean y() {
        Object objC = this.f31849a.c("payoutComplete");
        return Intrinsics.areEqual(objC instanceof Boolean ? (Boolean) objC : null, Boolean.TRUE);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void z() {
        this.f31849a.a("restoreState", null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(boolean z10) {
        this.f31849a.a("containerVisibleChange", o0.mapOf(TuplesKt.to(TJAdUnitConstants.String.VISIBLE, Boolean.TRUE)));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b() {
        this.f31849a.a("onBackButtonPressed", null);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f31849a.a();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b(int i10) {
        this.f31849a.a("onNavBarButtonTapped", o0.mapOf(TuplesKt.to("index", Integer.valueOf(i10))));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31849a.a("windowOpenAttempt", o0.mapOf(TuplesKt.to("url", url)));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b(ArrayList permissionResults, int i10) throws JSONException {
        Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
        com.hyprmx.android.sdk.presentation.p pVar = this.f31849a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(permissionResults, 10));
        Iterator it = permissionResults.iterator();
        while (it.hasNext()) {
            s0 s0Var = (s0) it.next();
            s0Var.getClass();
            JSONObject jSONObjectPut = new JSONObject().put(TJAdUnitConstants.String.PERMISSION, s0Var.f32276a).put("granted", s0Var.f32277b);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\n      …NSE_ARG_GRANTED, granted)");
            arrayList.add(jSONObjectPut);
        }
        pVar.a("permissionResponse", o0.mapOf(TuplesKt.to("permissions", arrayList), TuplesKt.to("permissionId", Integer.valueOf(i10))));
    }
}

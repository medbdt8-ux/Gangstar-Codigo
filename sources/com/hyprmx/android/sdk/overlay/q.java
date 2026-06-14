package com.hyprmx.android.sdk.overlay;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.s0;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.p f32103a;

    public q(com.hyprmx.android.sdk.presentation.p eventPublisher) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        this.f32103a = eventPublisher;
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void A() {
        this.f32103a.a("onNavigateForwardPressed", null);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32103a.a();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32103a.a((kotlinx.coroutines.s) nativeObject);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void c() {
        this.f32103a.a("onClose", null);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f32103a.destroy();
    }

    @Override // com.hyprmx.android.sdk.core.q0
    public final void imageCaptured(String str) {
        com.hyprmx.android.sdk.presentation.p pVar = this.f32103a;
        if (str == null) {
            str = "";
        }
        pVar.a("imageCaptured", kotlin.collections.o0.mapOf(TuplesKt.to("url", str)));
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void q() {
        this.f32103a.a("onBrowserReady", null);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void r() {
        this.f32103a.a("onSharePressed", null);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void s() {
        this.f32103a.a("onNavigateBackPressed", null);
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void a(ArrayList permissionResults, int i10) throws JSONException {
        Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
        HyprMXLog.d("permissionResponse - " + i10);
        com.hyprmx.android.sdk.presentation.p pVar = this.f32103a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(permissionResults, 10));
        Iterator it = permissionResults.iterator();
        while (it.hasNext()) {
            s0 s0Var = (s0) it.next();
            s0Var.getClass();
            JSONObject jSONObjectPut = new JSONObject().put(TJAdUnitConstants.String.PERMISSION, s0Var.f32276a).put("granted", s0Var.f32277b);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\n      …NSE_ARG_GRANTED, granted)");
            arrayList.add(jSONObjectPut);
        }
        pVar.a("permissionResponse", kotlin.collections.o0.mapOf(TuplesKt.to("permissions", arrayList), TuplesKt.to("permissionId", Integer.valueOf(i10))));
    }

    @Override // com.hyprmx.android.sdk.overlay.r
    public final void b() {
        this.f32103a.a("onBackButtonPressed", null);
    }
}

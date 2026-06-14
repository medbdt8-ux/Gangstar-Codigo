package com.hyprmx.android.sdk.utility;

import com.ironsource.C3411b4;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.hyprmx.android.sdk.presentation.p, d1, kotlinx.coroutines.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.presentation.p f32251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f32252b;

    public i(com.hyprmx.android.sdk.presentation.p eventPublisher, kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f32251a = eventPublisher;
        this.f32252b = scope;
    }

    @Override // com.hyprmx.android.sdk.presentation.s, com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32251a.a();
    }

    @Override // com.hyprmx.android.sdk.presentation.s
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f32251a.b(str);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object c(String property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f32251a.c(property);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void destroy() {
        this.f32251a.destroy();
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32252b.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object a(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.f32251a.a(eventName, map);
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final r0 b(String url, String mimeType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Map mapMapOf = kotlin.collections.o0.mapOf(TuplesKt.to("url", url), TuplesKt.to("mimeType", mimeType));
        Intrinsics.checkNotNullParameter("shouldRedirectURL", C3411b4.i.f36661j0);
        Object objA = this.f32251a.a("shouldRedirectURL", mapMapOf);
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlin.String");
        r0 r0VarA = e1.a((String) objA);
        HyprMXLog.d("shouldRedirectURL returned with " + r0VarA.f32275a);
        return r0VarA;
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(kotlinx.coroutines.s nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32251a.a(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32251a.a(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final r0 a(boolean z10, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Map mapMapOf = kotlin.collections.o0.mapOf(TuplesKt.to("url", url), TuplesKt.to("isMainFrame", Boolean.valueOf(z10)));
        Intrinsics.checkNotNullParameter("urlNavigationAttempt", C3411b4.i.f36661j0);
        Object objA = this.f32251a.a("urlNavigationAttempt", mapMapOf);
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlin.String");
        r0 r0VarA = e1.a((String) objA);
        HyprMXLog.d("urlNavigationAttempt returned with " + r0VarA.f32275a);
        return r0VarA;
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final String a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Map mapMapOf = kotlin.collections.o0.mapOf(TuplesKt.to("url", url));
        Intrinsics.checkNotNullParameter("windowOpenAttempt", C3411b4.i.f36661j0);
        return (String) this.f32251a.a("windowOpenAttempt", mapMapOf);
    }
}

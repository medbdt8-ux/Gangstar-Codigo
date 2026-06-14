package com.hyprmx.android.sdk.mvp;

import androidx.core.app.NotificationCompat;
import com.hyprmx.android.sdk.presentation.p;
import com.ironsource.C3411b4;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c, p, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f31972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f31973b;

    public b(p publisher, s scope) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31972a = publisher;
        this.f31973b = scope;
    }

    @Override // com.hyprmx.android.sdk.presentation.s, com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f31972a.a();
    }

    @Override // com.hyprmx.android.sdk.presentation.s
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f31972a.b(str);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object c(String property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f31972a.c(property);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void destroy() {
        this.f31972a.destroy();
    }

    @Override // com.hyprmx.android.sdk.mvp.c
    public final void e(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map mapMapOf = o0.mapOf(TuplesKt.to(NotificationCompat.CATEGORY_EVENT, event));
        Intrinsics.checkNotNullParameter("onLifecycleEvent", C3411b4.i.f36661j0);
        this.f31972a.a("onLifecycleEvent", mapMapOf);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31973b.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object a(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.f31972a.a(eventName, map);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(s nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31972a.a(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31972a.a(nativeObject);
    }
}

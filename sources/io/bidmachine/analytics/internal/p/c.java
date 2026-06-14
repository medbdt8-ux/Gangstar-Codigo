package io.bidmachine.analytics.internal.p;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.n.a;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends io.bidmachine.analytics.internal.n.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f56092j = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f56093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f56094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f56095i;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(e eVar, d dVar, int i10, l lVar) {
        this(eVar, (i10 & 2) != 0 ? new d(eVar, null, 2, null) : dVar);
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56095i;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        super.e(context);
        this.f56094h.a();
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        this.f56094h.b();
        super.f(context);
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a */
    public void b(a.C0805a c0805a) {
        super.b(c0805a);
        this.f56094h.a(c0805a);
    }

    public c(e eVar, d dVar) {
        this.f56093g = eVar;
        this.f56094h = dVar;
        this.f56095i = "alog";
    }

    @Override // io.bidmachine.analytics.internal.n.a
    public Object a(ReaderConfig.Rule rule, jc.c cVar) {
        return this.f56094h.a(rule);
    }
}

package io.bidmachine.analytics.internal.h;

import kotlin.g;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.f f55971a = g.lazy(b.f55975a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.f f55972b = g.lazy(c.f55976a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f55973c = g.lazy(a.f55974a);

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f55974a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.o.b invoke() {
            return new io.bidmachine.analytics.internal.o.b();
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f55975a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.p.e invoke() {
            return new io.bidmachine.analytics.internal.p.e(0, 1, null);
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f55976a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.g invoke() {
            return new io.bidmachine.analytics.internal.q.g();
        }
    }

    public final io.bidmachine.analytics.internal.o.b a() {
        return (io.bidmachine.analytics.internal.o.b) this.f55973c.getValue();
    }

    public final io.bidmachine.analytics.internal.p.e b() {
        return (io.bidmachine.analytics.internal.p.e) this.f55971a.getValue();
    }

    public final io.bidmachine.analytics.internal.q.g c() {
        return (io.bidmachine.analytics.internal.q.g) this.f55972b.getValue();
    }
}

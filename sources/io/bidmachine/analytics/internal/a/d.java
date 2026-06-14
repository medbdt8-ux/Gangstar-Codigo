package io.bidmachine.analytics.internal.a;

import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0796d f55887g = new C0796d(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f55888h = new d(a.f55895a, b.f55896a, c.f55897a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f55889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f55890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.a f55891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f55892d = kotlin.g.lazy(new g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f55893e = kotlin.g.lazy(new f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f55894f = kotlin.g.lazy(new e());

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f55895a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getMain();
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f55896a = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getIO();
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f55897a = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getDefault();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.d$d, reason: collision with other inner class name */
    public static final class C0796d {
        public /* synthetic */ C0796d(l lVar) {
            this();
        }

        public final d a() {
            return d.f55888h;
        }

        private C0796d() {
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) d.this.f55891c.invoke();
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) d.this.f55890b.invoke();
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) d.this.f55889a.invoke();
        }
    }

    public d(oc.a aVar, oc.a aVar2, oc.a aVar3) {
        this.f55889a = aVar;
        this.f55890b = aVar2;
        this.f55891c = aVar3;
    }

    public final CoroutineDispatcher b() {
        return (CoroutineDispatcher) this.f55894f.getValue();
    }

    public final CoroutineDispatcher c() {
        return (CoroutineDispatcher) this.f55893e.getValue();
    }
}

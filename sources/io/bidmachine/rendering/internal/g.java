package io.bidmachine.rendering.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f63965i = new e(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final g f63966j = new g(a.f63975l, b.f63976l, c.f63977l, d.f63978l);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f63967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.a f63968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.a f63969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final oc.a f63970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.f f63971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.f f63972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kotlin.f f63973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kotlin.f f63974h;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f63975l = new a();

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

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f63976l = new b();

        b() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getMain().getImmediate();
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f63977l = new c();

        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getIO();
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f63978l = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return Dispatchers.getDefault();
        }
    }

    public static final class e {
        public /* synthetic */ e(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final g a() {
            return g.f63966j;
        }

        private e() {
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) g.this.f63970d.invoke();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.g$g, reason: collision with other inner class name */
    static final class C0874g extends Lambda implements oc.a {
        C0874g() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) g.this.f63969c.invoke();
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) g.this.f63967a.invoke();
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineDispatcher invoke() {
            return (CoroutineDispatcher) g.this.f63968b.invoke();
        }
    }

    public g(oc.a mainProvider, oc.a mainImmediateProvider, oc.a ioProvider, oc.a defaultProvider) {
        Intrinsics.checkNotNullParameter(mainProvider, "mainProvider");
        Intrinsics.checkNotNullParameter(mainImmediateProvider, "mainImmediateProvider");
        Intrinsics.checkNotNullParameter(ioProvider, "ioProvider");
        Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
        this.f63967a = mainProvider;
        this.f63968b = mainImmediateProvider;
        this.f63969c = ioProvider;
        this.f63970d = defaultProvider;
        this.f63971e = kotlin.g.lazy(new h());
        this.f63972f = kotlin.g.lazy(new i());
        this.f63973g = kotlin.g.lazy(new C0874g());
        this.f63974h = kotlin.g.lazy(new f());
    }

    public static final g f() {
        return f63965i.a();
    }

    public final CoroutineDispatcher e() {
        return (CoroutineDispatcher) this.f63972f.getValue();
    }

    public final CoroutineDispatcher b() {
        return (CoroutineDispatcher) this.f63974h.getValue();
    }

    public final CoroutineDispatcher c() {
        return (CoroutineDispatcher) this.f63973g.getValue();
    }

    public final CoroutineDispatcher d() {
        return (CoroutineDispatcher) this.f63971e.getValue();
    }
}

package io.didomi.sdk;

import android.graphics.Typeface;
import io.didomi.sdk.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ga {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final a f65860p = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ok f65861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65875o;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65876a;

        static {
            int[] iArr = new int[n.h.a.values().length];
            try {
                iArr[n.h.a.f66821c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.h.a.f66822d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.h.a.f66823e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f65876a = iArr;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Typeface invoke() {
            String strI = he.i(ga.this.f65861a.s().f().f());
            if (strI != null) {
                return ga.this.f65861a.n().a(strI);
            }
            return null;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.h.c.a invoke() {
            String strB = ga.this.f65861a.s().f().b();
            if (strB == null) {
                strB = ga.this.f65861a.s().f().a();
            }
            return n.h.c.a.f66848c.a(strB);
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Typeface invoke() {
            String strC = ga.this.f65861a.s().f().c();
            if (strC == null) {
                strC = ga.this.f65861a.s().f().f();
            }
            String strI = he.i(strC);
            if (strI != null) {
                return ga.this.f65861a.n().a(strI);
            }
            return null;
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            String strD = ga.this.f65861a.s().f().d();
            if (strD == null) {
                strD = ga.this.f65861a.s().f().h();
            }
            return Integer.valueOf(strD != null ? d0.f65518a.b(strD) : ga.this.f65861a.j());
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            Integer numE = ga.this.f65861a.s().f().e();
            if (numE == null) {
                numE = ga.this.f65861a.s().f().i();
            }
            return Float.valueOf(numE != null ? numE.intValue() : 16.0f);
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(ga.this.f65861a.s().f().g());
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lk invoke() {
            return new lk(null, ga.this.f65861a.f(), ga.this.a(), 1, null);
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lk invoke() {
            return new lk(null, ga.this.f65861a.j(), ga.this.a(), 1, null);
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lk invoke() {
            return new lk(ga.this.f65861a.c(), ga.this.f65861a.e(), ga.this.a());
        }
    }

    static final class l extends Lambda implements oc.a {
        l() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lk invoke() {
            return new lk(ga.this.f65861a.k(), ga.this.f65861a.m(), ga.this.a());
        }
    }

    static final class m extends Lambda implements oc.a {
        m() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.h.c.a invoke() {
            String strJ = ga.this.f65861a.s().f().j();
            if (strJ == null) {
                strJ = ga.this.f65861a.s().f().a();
            }
            return n.h.c.a.f66848c.a(strJ);
        }
    }

    static final class n extends Lambda implements oc.a {
        n() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Typeface invoke() {
            String strK = ga.this.f65861a.s().f().k();
            if (strK == null) {
                strK = ga.this.f65861a.s().f().f();
            }
            String strI = he.i(strK);
            if (strI != null) {
                return ga.this.f65861a.n().a(strI);
            }
            return null;
        }
    }

    static final class o extends Lambda implements oc.a {
        o() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            String strL = ga.this.f65861a.s().f().l();
            if (strL == null) {
                strL = ga.this.f65861a.s().f().h();
            }
            return Integer.valueOf(strL != null ? d0.f65518a.b(strL) : ga.this.f65861a.j());
        }
    }

    static final class p extends Lambda implements oc.a {
        p() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            Integer numM = ga.this.f65861a.s().f().m();
            if (numM == null) {
                numM = ga.this.f65861a.s().f().i();
            }
            return Float.valueOf(numM != null ? numM.intValue() : 24.0f);
        }
    }

    public ga(@NotNull ok themeProvider) {
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65861a = themeProvider;
        this.f65862b = kotlin.g.lazy(new c());
        this.f65863c = kotlin.g.lazy(new h());
        this.f65864d = kotlin.g.lazy(new k());
        this.f65865e = kotlin.g.lazy(new l());
        this.f65866f = kotlin.g.lazy(new j());
        this.f65867g = kotlin.g.lazy(new i());
        this.f65868h = kotlin.g.lazy(new d());
        this.f65869i = kotlin.g.lazy(new e());
        this.f65870j = kotlin.g.lazy(new f());
        this.f65871k = kotlin.g.lazy(new g());
        this.f65872l = kotlin.g.lazy(new m());
        this.f65873m = kotlin.g.lazy(new n());
        this.f65874n = kotlin.g.lazy(new o());
        this.f65875o = kotlin.g.lazy(new p());
    }

    @Nullable
    public final Typeface c() {
        return (Typeface) this.f65869i.getValue();
    }

    public final int d() {
        return ((Number) this.f65870j.getValue()).intValue();
    }

    public final float e() {
        return ((Number) this.f65871k.getValue()).floatValue();
    }

    @NotNull
    public final lk f() {
        return (lk) this.f65867g.getValue();
    }

    @NotNull
    public final lk g() {
        return (lk) this.f65866f.getValue();
    }

    @NotNull
    public final lk h() {
        return (lk) this.f65864d.getValue();
    }

    @NotNull
    public final lk i() {
        return (lk) this.f65865e.getValue();
    }

    @NotNull
    public final n.h.c.a j() {
        return (n.h.c.a) this.f65872l.getValue();
    }

    @Nullable
    public final Typeface k() {
        return (Typeface) this.f65873m.getValue();
    }

    public final int l() {
        return ((Number) this.f65874n.getValue()).intValue();
    }

    public final float m() {
        return ((Number) this.f65875o.getValue()).floatValue();
    }

    public final boolean n() {
        return ((Boolean) this.f65863c.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Typeface a() {
        return (Typeface) this.f65862b.getValue();
    }

    @NotNull
    public final n.h.c.a b() {
        return (n.h.c.a) this.f65868h.getValue();
    }

    @NotNull
    public final lk a(@NotNull n.h.a format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int i10 = b.f65876a[format.ordinal()];
        if (i10 == 1) {
            return h();
        }
        if (i10 == 2) {
            return i();
        }
        if (i10 == 3) {
            return g();
        }
        throw new NoWhenBranchMatchedException();
    }
}

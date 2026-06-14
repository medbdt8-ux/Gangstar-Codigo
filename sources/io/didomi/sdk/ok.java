package io.didomi.sdk;

import android.graphics.drawable.GradientDrawable;
import androidx.core.graphics.ColorUtils;
import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ok {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final a f67105w = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final od f67106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67118m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67125t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67126u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67127v;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            d0 d0Var = d0.f65518a;
            String strA = ok.this.s().a();
            if (kotlin.text.j.isBlank(strA)) {
                strA = "#FFFFFF";
            }
            return Integer.valueOf(d0Var.b(strA));
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.h.b invoke() {
            return ok.this.s().b();
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GradientDrawable invoke() {
            ok okVar = ok.this;
            return okVar.a(okVar.b().a(), ok.this.d());
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            d0 d0Var = d0.f65518a;
            String strC = ok.this.b().a().c();
            if (strC == null) {
                strC = ok.this.s().c();
            }
            return Integer.valueOf(d0Var.b(strC));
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
            n.h.b.a aVarA = ok.this.b().a();
            String strA = aVarA.a();
            String strB = aVarA.b();
            if (strB == null) {
                strB = strA != null ? d0.f65518a.a(strA) : io.didomi.sdk.o.a(ok.this.s());
            }
            return Integer.valueOf(d0.f65518a.b(strB));
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(ok.this.j() == -1);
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
            return Boolean.valueOf(ok.this.s().d() || ok.this.h().n());
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(!kotlin.text.j.isBlank(ok.this.s().e()));
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(d0.f65518a.b(ok.this.s().e()));
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(ok.this.t() ? ok.this.n().a(R.color.didomi_dark_logo) : ok.this.n().a(R.color.didomi_light_logo));
        }
    }

    static final class l extends Lambda implements oc.a {
        l() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ga invoke() {
            return new ga(ok.this);
        }
    }

    static final class m extends Lambda implements oc.a {
        m() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final sa invoke() {
            return new sa(ok.this);
        }
    }

    static final class n extends Lambda implements oc.a {
        n() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            d0 d0Var = d0.f65518a;
            String strA = ok.this.s().a();
            if (kotlin.text.j.isBlank(strA)) {
                strA = "#FFFFFF";
            }
            return Integer.valueOf(d0Var.b(d0Var.a(strA)));
        }
    }

    static final class o extends Lambda implements oc.a {
        o() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GradientDrawable invoke() {
            ok okVar = ok.this;
            return okVar.a(okVar.b().b(), ok.this.l());
        }
    }

    static final class p extends Lambda implements oc.a {
        p() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            d0 d0Var = d0.f65518a;
            String strC = ok.this.b().b().c();
            if (strC == null) {
                strC = "#F0F0F0";
            }
            return Integer.valueOf(d0Var.b(strC));
        }
    }

    static final class q extends Lambda implements oc.a {
        q() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            n.h.b.a aVarB = ok.this.b().b();
            String strA = aVarB.a();
            String strB = aVarB.b();
            if (strB == null) {
                strB = strA != null ? d0.f65518a.a(strA) : "#000000";
            }
            return Integer.valueOf(d0.f65518a.b(strB));
        }
    }

    static final class r extends Lambda implements oc.a {
        r() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(ColorUtils.setAlphaComponent(ok.this.j(), 10));
        }
    }

    static final class s extends Lambda implements oc.a {
        s() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(ColorUtils.setAlphaComponent(ok.this.j(), 32));
        }
    }

    static final class t extends Lambda implements oc.a {
        t() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(ColorUtils.setAlphaComponent(ok.this.j(), 179));
        }
    }

    static final class u extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f67147a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(n0 n0Var) {
            super(0);
            this.f67147a = n0Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.h invoke() {
            return this.f67147a.b().j();
        }
    }

    static final class v extends Lambda implements oc.a {
        v() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            d0 d0Var = d0.f65518a;
            String strC = ok.this.s().c();
            if (kotlin.text.j.isBlank(strC)) {
                strC = "#999999";
            }
            return Integer.valueOf(d0Var.b(strC));
        }
    }

    public ok(@NotNull n0 configurationRepository, @NotNull od resourcesHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        this.f67106a = resourcesHelper;
        this.f67107b = kotlin.g.lazy(new u(configurationRepository));
        this.f67108c = kotlin.g.lazy(new c());
        this.f67109d = kotlin.g.lazy(new e());
        this.f67110e = kotlin.g.lazy(new p());
        this.f67111f = kotlin.g.lazy(new r());
        this.f67112g = kotlin.g.lazy(new b());
        this.f67113h = kotlin.g.lazy(new s());
        this.f67114i = kotlin.g.lazy(new v());
        this.f67115j = kotlin.g.lazy(new n());
        this.f67116k = kotlin.g.lazy(new t());
        this.f67117l = kotlin.g.lazy(new k());
        this.f67118m = kotlin.g.lazy(new j());
        this.f67119n = kotlin.g.lazy(new d());
        this.f67120o = kotlin.g.lazy(new f());
        this.f67121p = kotlin.g.lazy(new o());
        this.f67122q = kotlin.g.lazy(new q());
        this.f67123r = kotlin.g.lazy(new g());
        this.f67124s = kotlin.g.lazy(new h());
        this.f67125t = kotlin.g.lazy(new i());
        this.f67126u = kotlin.g.lazy(new l());
        this.f67127v = kotlin.g.lazy(new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d() {
        return ((Number) this.f67109d.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int l() {
        return ((Number) this.f67110e.getValue()).intValue();
    }

    private final int p() {
        return ((Number) this.f67111f.getValue()).intValue();
    }

    public final int e() {
        return ((Number) this.f67120o.getValue()).intValue();
    }

    public final int f() {
        return ((Number) this.f67118m.getValue()).intValue();
    }

    public final int g() {
        return ((Number) this.f67117l.getValue()).intValue();
    }

    @NotNull
    public final ga h() {
        return (ga) this.f67126u.getValue();
    }

    @NotNull
    public final sa i() {
        return (sa) this.f67127v.getValue();
    }

    public final int j() {
        return ((Number) this.f67115j.getValue()).intValue();
    }

    @NotNull
    public final GradientDrawable k() {
        return (GradientDrawable) this.f67121p.getValue();
    }

    public final int m() {
        return ((Number) this.f67122q.getValue()).intValue();
    }

    @NotNull
    public final od n() {
        return this.f67106a;
    }

    @NotNull
    public final GradientDrawable o() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(4 * this.f67106a.a());
        gradientDrawable.setColor(p());
        return gradientDrawable;
    }

    public final int q() {
        return ((Number) this.f67113h.getValue()).intValue();
    }

    public final int r() {
        return ((Number) this.f67116k.getValue()).intValue();
    }

    @NotNull
    public final n.h s() {
        return (n.h) this.f67107b.getValue();
    }

    public final boolean t() {
        return ((Boolean) this.f67123r.getValue()).booleanValue();
    }

    public final boolean u() {
        return ((Boolean) this.f67124s.getValue()).booleanValue();
    }

    public final boolean v() {
        return ((Boolean) this.f67125t.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n.h.b b() {
        return (n.h.b) this.f67108c.getValue();
    }

    @NotNull
    public final GradientDrawable c() {
        return (GradientDrawable) this.f67119n.getValue();
    }

    public final int a() {
        return ((Number) this.f67112g.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GradientDrawable a(n.h.b.a aVar, int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        boolean zG = aVar.g();
        String strE = aVar.e();
        if (strE != null) {
            float fA = Float.parseFloat(strE);
            if (zG) {
                fA *= this.f67106a.a();
            }
            gradientDrawable.setCornerRadius(fA);
        } else {
            gradientDrawable.setCornerRadius(0.0f);
        }
        String strD = aVar.d();
        String strF = aVar.f();
        if (strF != null && strD != null) {
            int iA = Integer.parseInt(strF);
            if (zG) {
                iA = (int) (iA * this.f67106a.a());
            }
            gradientDrawable.setStroke(iA, d0.f65518a.b(strD));
        } else {
            gradientDrawable.setStroke(0, 0);
        }
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }
}

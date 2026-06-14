package io.didomi.sdk;

import android.content.SharedPreferences;
import dagger.internal.DelegateFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity;
import io.didomi.sdk.purpose.mobile.PurposesFooterView;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class t1 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l0 f67734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i1 f67735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t7 f67736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ka f67737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s0 f67738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private id f67739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b7 f67740g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ya f67741h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ca f67742i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private r8 f67743j;

        public a a(l0 l0Var) {
            this.f67734a = (l0) Preconditions.checkNotNull(l0Var);
            return this;
        }

        private a() {
        }

        public a a(i1 i1Var) {
            this.f67735b = (i1) Preconditions.checkNotNull(i1Var);
            return this;
        }

        public a a(t7 t7Var) {
            this.f67736c = (t7) Preconditions.checkNotNull(t7Var);
            return this;
        }

        public a a(ka kaVar) {
            this.f67737d = (ka) Preconditions.checkNotNull(kaVar);
            return this;
        }

        public a a(s0 s0Var) {
            this.f67738e = (s0) Preconditions.checkNotNull(s0Var);
            return this;
        }

        public a a(id idVar) {
            this.f67739f = (id) Preconditions.checkNotNull(idVar);
            return this;
        }

        public a a(b7 b7Var) {
            this.f67740g = (b7) Preconditions.checkNotNull(b7Var);
            return this;
        }

        public a a(r8 r8Var) {
            this.f67743j = (r8) Preconditions.checkNotNull(r8Var);
            return this;
        }

        public s2 a() {
            if (this.f67734a == null) {
                this.f67734a = new l0();
            }
            Preconditions.checkBuilderRequirement(this.f67735b, i1.class);
            if (this.f67736c == null) {
                this.f67736c = new t7();
            }
            Preconditions.checkBuilderRequirement(this.f67737d, ka.class);
            if (this.f67738e == null) {
                this.f67738e = new s0();
            }
            if (this.f67739f == null) {
                this.f67739f = new id();
            }
            Preconditions.checkBuilderRequirement(this.f67740g, b7.class);
            if (this.f67741h == null) {
                this.f67741h = new ya();
            }
            if (this.f67742i == null) {
                this.f67742i = new ca();
            }
            if (this.f67743j == null) {
                this.f67743j = new r8();
            }
            return new b(this.f67734a, this.f67735b, this.f67736c, this.f67737d, this.f67738e, this.f67739f, this.f67740g, this.f67741h, this.f67742i, this.f67743j);
        }
    }

    private static final class b implements s2 {
        dagger.internal.c A;
        dagger.internal.c B;
        dagger.internal.c C;
        dagger.internal.c D;
        dagger.internal.c E;
        dagger.internal.c F;
        dagger.internal.c G;
        dagger.internal.c H;
        dagger.internal.c I;
        dagger.internal.c J;
        dagger.internal.c K;
        dagger.internal.c L;
        dagger.internal.c M;
        dagger.internal.c N;
        dagger.internal.c O;
        dagger.internal.c P;
        dagger.internal.c Q;
        dagger.internal.c R;
        dagger.internal.c S;
        dagger.internal.c T;
        dagger.internal.c U;
        dagger.internal.c V;
        dagger.internal.c W;
        dagger.internal.c X;
        dagger.internal.c Y;
        dagger.internal.c Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f67744a = this;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        dagger.internal.c f67745a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        dagger.internal.c f67746b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        dagger.internal.c f67747b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        dagger.internal.c f67748c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        dagger.internal.c f67749c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        dagger.internal.c f67750d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        dagger.internal.c f67751d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        dagger.internal.c f67752e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        dagger.internal.c f67753e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        dagger.internal.c f67754f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        dagger.internal.c f67755f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        dagger.internal.c f67756g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        dagger.internal.c f67757g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        dagger.internal.c f67758h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        dagger.internal.c f67759h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        dagger.internal.c f67760i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        dagger.internal.c f67761i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        dagger.internal.c f67762j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        dagger.internal.c f67763j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        dagger.internal.c f67764k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        dagger.internal.c f67765k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        dagger.internal.c f67766l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        dagger.internal.c f67767l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        dagger.internal.c f67768m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        dagger.internal.c f67769m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        dagger.internal.c f67770n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        dagger.internal.c f67771n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        dagger.internal.c f67772o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        dagger.internal.c f67773p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        dagger.internal.c f67774q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        dagger.internal.c f67775r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        dagger.internal.c f67776s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        dagger.internal.c f67777t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        dagger.internal.c f67778u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        dagger.internal.c f67779v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        dagger.internal.c f67780w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        dagger.internal.c f67781x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        dagger.internal.c f67782y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        dagger.internal.c f67783z;

        b(l0 l0Var, i1 i1Var, t7 t7Var, ka kaVar, s0 s0Var, id idVar, b7 b7Var, ya yaVar, ca caVar, r8 r8Var) {
            a(l0Var, i1Var, t7Var, kaVar, s0Var, idVar, b7Var, yaVar, caVar, r8Var);
            b(l0Var, i1Var, t7Var, kaVar, s0Var, idVar, b7Var, yaVar, caVar, r8Var);
            c(l0Var, i1Var, t7Var, kaVar, s0Var, idVar, b7Var, yaVar, caVar, r8Var);
        }

        a1 a() {
            return new a1((n0) this.f67762j.get(), (b1) this.O.get(), (d7) this.f67764k.get(), (wl) this.f67774q.get(), (od) this.f67770n.get(), (h9) this.f67772o.get(), (p9) this.Y.get(), (ba) this.W.get(), (ja) this.f67766l.get());
        }

        bf b() {
            return new bf((n0) this.f67762j.get(), (b1) this.O.get(), (d7) this.f67764k.get(), (wl) this.f67774q.get(), (od) this.f67770n.get(), (h9) this.f67772o.get(), (p9) this.Y.get(), (ba) this.W.get(), (vk) this.T.get(), (ja) this.f67766l.get());
        }

        ok c() {
            return new ok((n0) this.f67762j.get(), (od) this.f67770n.get());
        }

        tm d() {
            return new tm((n0) this.f67762j.get(), (g1) this.f67752e.get(), (il) this.B.get(), (b1) this.O.get(), (d7) this.f67764k.get(), (h9) this.f67772o.get(), (p9) this.Y.get(), (ba) this.W.get(), (uk) this.U.get(), (SharedPreferences) this.f67778u.get(), (ja) this.f67766l.get());
        }

        private void a(l0 l0Var, i1 i1Var, t7 t7Var, ka kaVar, s0 s0Var, id idVar, b7 b7Var, ya yaVar, ca caVar, r8 r8Var) {
            this.f67746b = DoubleCheck.provider((dagger.internal.c) j1.a(i1Var));
            this.f67748c = DoubleCheck.provider((dagger.internal.c) la.a(kaVar));
            dagger.internal.c cVarProvider = DoubleCheck.provider((dagger.internal.c) ma.a(kaVar));
            this.f67750d = cVarProvider;
            this.f67752e = DoubleCheck.provider((dagger.internal.c) v7.a(t7Var, this.f67746b, this.f67748c, cVarProvider));
            this.f67754f = DoubleCheck.provider((dagger.internal.c) u7.a(t7Var, this.f67746b));
            dagger.internal.c cVarProvider2 = DoubleCheck.provider((dagger.internal.c) oa.a(kaVar));
            this.f67756g = cVarProvider2;
            dagger.internal.c cVarProvider3 = DoubleCheck.provider((dagger.internal.c) w7.a(t7Var, cVarProvider2));
            this.f67758h = cVarProvider3;
            dagger.internal.c cVarProvider4 = DoubleCheck.provider((dagger.internal.c) x7.a(t7Var, this.f67746b, this.f67754f, cVarProvider3, m1.a()));
            this.f67760i = cVarProvider4;
            this.f67762j = DoubleCheck.provider((dagger.internal.c) m0.a(l0Var, this.f67746b, this.f67752e, this.f67750d, this.f67748c, cVarProvider4));
            this.f67764k = DoubleCheck.provider((dagger.internal.c) c7.a(b7Var));
            this.f67766l = DoubleCheck.provider((dagger.internal.c) na.a(kaVar));
            this.f67768m = DoubleCheck.provider((dagger.internal.c) jd.a(idVar, this.f67762j));
            dagger.internal.c cVarProvider5 = DoubleCheck.provider((dagger.internal.c) y7.a(t7Var, this.f67746b));
            this.f67770n = cVarProvider5;
            dagger.internal.c cVarProvider6 = DoubleCheck.provider((dagger.internal.c) i9.a(this.f67762j, cVarProvider5, this.f67748c));
            this.f67772o = cVarProvider6;
            dagger.internal.c cVarProvider7 = DoubleCheck.provider((dagger.internal.c) kd.a(idVar, this.f67760i, this.f67752e, cVarProvider6, this.f67762j));
            this.f67773p = cVarProvider7;
            this.f67774q = DoubleCheck.provider((dagger.internal.c) md.a(idVar, this.f67762j, this.f67772o, cVarProvider7));
            DelegateFactory delegateFactory = new DelegateFactory();
            this.f67775r = delegateFactory;
            this.f67776s = DoubleCheck.provider((dagger.internal.c) ec.a(this.f67762j, this.f67774q, delegateFactory));
            dagger.internal.c cVarProvider8 = DoubleCheck.provider((dagger.internal.c) ql.a(this.f67762j, this.f67766l));
            this.f67777t = cVarProvider8;
            dagger.internal.c cVarProvider9 = DoubleCheck.provider((dagger.internal.c) k1.a(i1Var, cVarProvider8));
            this.f67778u = cVarProvider9;
            this.f67779v = DoubleCheck.provider((dagger.internal.c) e.a(this.f67762j, this.f67774q, this.f67776s, cVarProvider9));
            this.f67780w = new DelegateFactory();
            ed edVarA = ed.a(this.f67764k);
            this.f67781x = edVarA;
            dagger.internal.c cVarProvider10 = DoubleCheck.provider((dagger.internal.c) u0.a(s0Var, this.f67762j, this.f67746b, this.f67752e, edVarA, m1.a()));
            this.f67782y = cVarProvider10;
            this.f67783z = DoubleCheck.provider((dagger.internal.c) o7.a(this.f67746b, cVarProvider10));
        }

        private void b(l0 l0Var, i1 i1Var, t7 t7Var, ka kaVar, s0 s0Var, id idVar, b7 b7Var, ya yaVar, ca caVar, r8 r8Var) {
            this.A = DoubleCheck.provider((dagger.internal.c) q7.a(this.f67762j, this.f67778u, this.f67783z));
            dagger.internal.c cVarProvider = DoubleCheck.provider((dagger.internal.c) jl.a(this.f67778u));
            this.B = cVarProvider;
            this.C = DoubleCheck.provider((dagger.internal.c) nl.a(this.f67762j, this.f67779v, this.f67780w, this.A, this.f67768m, this.f67776s, this.f67775r, cVarProvider, this.f67774q, this.f67778u));
            dagger.internal.c cVarProvider2 = DoubleCheck.provider((dagger.internal.c) va.a(this.f67746b, this.f67782y));
            this.D = cVarProvider2;
            this.E = DoubleCheck.provider((dagger.internal.c) xa.a(this.f67762j, cVarProvider2));
            this.F = s8.a(r8Var, this.f67762j, this.f67764k, this.f67781x);
            this.G = t8.a(r8Var, this.f67746b, this.f67762j, this.f67764k, this.f67781x);
            this.H = u8.a(r8Var, this.f67746b, this.f67762j, this.f67764k, this.f67781x);
            this.I = v8.a(r8Var, this.f67746b, this.f67762j, this.f67764k, this.f67781x);
            dagger.internal.c cVarProvider3 = DoubleCheck.provider((dagger.internal.c) j7.a(this.f67762j, this.C, this.E, m1.a(), this.F, this.G, this.H, this.I));
            this.J = cVarProvider3;
            DelegateFactory.setDelegate(this.f67775r, DoubleCheck.provider((dagger.internal.c) sk.a(this.f67762j, this.f67768m, this.f67766l, this.f67774q, cVarProvider3, this.f67778u)));
            dagger.internal.c cVarProvider4 = DoubleCheck.provider((dagger.internal.c) q1.a(this.f67746b, this.f67782y));
            this.K = cVarProvider4;
            DelegateFactory.setDelegate(this.f67780w, DoubleCheck.provider((dagger.internal.c) s1.a(this.f67762j, this.f67764k, this.f67766l, this.f67775r, this.B, cVarProvider4, this.f67778u, this.f67752e, this.f67758h)));
            dagger.internal.c cVarProvider5 = DoubleCheck.provider((dagger.internal.c) l.a(this.f67762j, this.f67780w, this.f67779v, this.f67768m, this.f67766l, this.f67775r, this.f67756g, this.B, this.f67752e, this.f67778u));
            this.L = cVarProvider5;
            this.M = DoubleCheck.provider((dagger.internal.c) m.a(cVarProvider5, this.f67762j, this.f67754f, this.f67752e, this.f67780w, this.f67774q, this.f67758h, m1.a()));
            dagger.internal.c cVarProvider6 = DoubleCheck.provider((dagger.internal.c) n7.a(this.f67779v, this.J));
            this.N = cVarProvider6;
            this.O = DoubleCheck.provider((dagger.internal.c) t0.a(s0Var, this.M, this.f67762j, this.f67780w, this.f67764k, cVarProvider6, this.A, this.f67768m, this.f67776s, this.f67775r, this.C, this.f67774q, this.f67772o, this.f67778u, m1.a()));
            dagger.internal.c cVarProvider7 = DoubleCheck.provider((dagger.internal.c) re.a(this.f67762j, this.f67752e, this.f67758h));
            this.P = cVarProvider7;
            this.Q = DoubleCheck.provider((dagger.internal.c) ne.a(this.f67762j, this.O, this.f67780w, this.f67766l, cVarProvider7, this.f67775r, this.f67756g, this.B, this.f67752e, this.f67764k, this.M, m1.a()));
            dagger.internal.c cVarProvider8 = DoubleCheck.provider((dagger.internal.c) z9.a(this.f67762j, this.f67752e, this.f67758h));
            this.R = cVarProvider8;
            this.S = DoubleCheck.provider((dagger.internal.c) v9.a(this.f67762j, this.f67766l, this.O, this.f67775r, this.f67752e, this.C, this.f67756g, this.B, cVarProvider8, this.f67780w, this.f67777t, this.f67778u, n1.a(), m1.a()));
            this.T = DoubleCheck.provider((dagger.internal.c) ld.a(idVar));
            this.U = DoubleCheck.provider((dagger.internal.c) ab.a(yaVar, this.f67752e, this.f67762j));
            dagger.internal.c cVarProvider9 = DoubleCheck.provider((dagger.internal.c) bb.a(yaVar));
            this.V = cVarProvider9;
            this.W = DoubleCheck.provider((dagger.internal.c) da.a(caVar, this.f67762j, this.f67764k, this.M, this.O, this.U, cVarProvider9, this.f67778u));
        }

        private void c(l0 l0Var, i1 i1Var, t7 t7Var, ka kaVar, s0 s0Var, id idVar, b7 b7Var, ya yaVar, ca caVar, r8 r8Var) {
            j8 j8VarA = j8.a(m1.a());
            this.X = j8VarA;
            dagger.internal.c cVarProvider = DoubleCheck.provider((dagger.internal.c) za.a(yaVar, this.f67762j, this.f67752e, j8VarA, m1.a()));
            this.Y = cVarProvider;
            this.Z = DoubleCheck.provider((dagger.internal.c) nh.a(this.M, this.f67762j, this.O, this.f67752e, this.f67764k, this.f67772o, this.V, this.C, this.U, this.f67774q, cVarProvider, this.W));
            pk pkVarA = pk.a(this.f67762j, this.f67770n);
            this.f67745a0 = pkVarA;
            this.f67747b0 = DoubleCheck.provider((dagger.internal.c) jk.a(this.M, this.f67762j, this.f67764k, this.f67772o, pkVarA, this.V, this.f67774q, this.Y, this.f67770n, m1.a()));
            this.f67749c0 = DoubleCheck.provider((dagger.internal.c) y1.a(this.f67762j, this.f67764k, this.Y, this.f67772o));
            this.f67751d0 = DoubleCheck.provider((dagger.internal.c) yd.a(this.f67762j, this.f67772o, this.Y));
            this.f67753e0 = DoubleCheck.provider((dagger.internal.c) uc.a(this.M, this.f67762j, this.O, this.f67752e, this.f67764k, this.f67772o, this.V, this.C, this.U, this.f67774q, this.Y, this.W));
            this.f67755f0 = DoubleCheck.provider((dagger.internal.c) lc.a(this.f67762j, this.f67774q, this.f67772o, this.Y));
            this.f67757g0 = DoubleCheck.provider((dagger.internal.c) df.a(this.f67762j, this.f67764k, this.Y, this.f67772o));
            this.f67759h0 = DoubleCheck.provider((dagger.internal.c) bh.a(this.f67762j, this.f67774q, this.f67772o, this.Y));
            this.f67761i0 = DoubleCheck.provider((dagger.internal.c) sh.a(this.f67762j, this.f67772o, this.Y, this.f67770n));
            this.f67763j0 = DoubleCheck.provider((dagger.internal.c) m2.a(this.f67762j, this.f67772o, this.f67774q, this.Y));
            this.f67765k0 = DoubleCheck.provider((dagger.internal.c) gl.a(this.f67762j, this.O, this.f67752e, this.f67772o, this.B, this.Y));
            this.f67767l0 = DoubleCheck.provider((dagger.internal.c) jm.a(this.M, this.f67762j, this.f67764k, this.f67772o, this.f67745a0, this.V, this.f67774q, this.Y, m1.a()));
            this.f67769m0 = DoubleCheck.provider((dagger.internal.c) ei.a(this.f67762j, this.O, this.f67752e, this.f67772o, this.B, this.Y));
            this.f67771n0 = DoubleCheck.provider((dagger.internal.c) ff.a(this.f67762j, this.f67772o, this.f67774q, this.Y));
        }

        private Didomi b(Didomi didomi) {
            x6.a(didomi, (io.didomi.sdk.apiEvents.b) this.M.get());
            x6.a(didomi, (n0) this.f67762j.get());
            x6.a(didomi, (sc) this.f67773p.get());
            x6.a(didomi, (p0) this.f67754f.get());
            x6.a(didomi, (b1) this.O.get());
            x6.a(didomi, (g1) this.f67752e.get());
            x6.a(didomi, (i7) this.J.get());
            x6.a(didomi, (z7) this.f67758h.get());
            x6.a(didomi, (h9) this.f67772o.get());
            x6.a(didomi, (hd) this.f67760i.get());
            x6.a(didomi, (od) this.f67770n.get());
            x6.a(didomi, (SharedPreferences) this.f67778u.get());
            x6.a(didomi, (me) this.Q.get());
            x6.a(didomi, (u9) this.S.get());
            x6.a(didomi, (h8) this.f67768m.get());
            x6.a(didomi, (vk) this.T.get());
            x6.a(didomi, (uk) this.U.get());
            x6.a(didomi, (al) this.V.get());
            x6.a(didomi, (ll) this.C.get());
            x6.a(didomi, (il) this.B.get());
            x6.a(didomi, (pl) this.f67777t.get());
            x6.a(didomi, (wl) this.f67774q.get());
            x6.a(didomi, (ba) this.W.get());
            x6.a(didomi, (r1) this.f67780w.get());
            x6.a(didomi, (rk) this.f67775r.get());
            x6.a(didomi, (c9) this.f67782y.get());
            x6.a(didomi, m1.c());
            x6.b(didomi, n1.c());
            return didomi;
        }

        @Override // io.didomi.sdk.s2
        public void a(Didomi didomi) {
            b(didomi);
        }

        @Override // io.didomi.sdk.s2
        public void a(TVPreferencesDialogActivity tVPreferencesDialogActivity) {
            b(tVPreferencesDialogActivity);
        }

        @Override // io.didomi.sdk.s2
        public void a(v0 v0Var) {
            b(v0Var);
        }

        @Override // io.didomi.sdk.s2
        public void a(y0 y0Var) {
            b(y0Var);
        }

        @Override // io.didomi.sdk.s2
        public void a(om omVar) {
            b(omVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(io.didomi.sdk.notice.ctv.a aVar) {
            b(aVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(gf gfVar) {
            b(gfVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(f fVar) {
            b(fVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ud udVar) {
            b(udVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ib ibVar) {
            b(ibVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(mb mbVar) {
            b(mbVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(hc hcVar) {
            b(hcVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(oc ocVar) {
            b(ocVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(xe xeVar) {
            b(xeVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(pf pfVar) {
            b(pfVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ug ugVar) {
            b(ugVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(zf zfVar) {
            b(zfVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(sf sfVar) {
            b(sfVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(kh khVar) {
            b(khVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ph phVar) {
            b(phVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(f2 f2Var) {
            b(f2Var);
        }

        @Override // io.didomi.sdk.s2
        public void a(ae aeVar) {
            b(aeVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(cl clVar) {
            b(clVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(rl rlVar) {
            b(rlVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(bm bmVar) {
            b(bmVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(wh whVar) {
            b(whVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(fi fiVar) {
            b(fiVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ji jiVar) {
            b(jiVar);
        }

        private TVPreferencesDialogActivity b(TVPreferencesDialogActivity tVPreferencesDialogActivity) {
            lf.a(tVPreferencesDialogActivity, (mh) this.Z.get());
            lf.a(tVPreferencesDialogActivity, (ik) this.f67747b0.get());
            lf.a(tVPreferencesDialogActivity, (uk) this.U.get());
            lf.a(tVPreferencesDialogActivity, (ba) this.W.get());
            return tVPreferencesDialogActivity;
        }

        @Override // io.didomi.sdk.s2
        public void a(qi qiVar) {
            b(qiVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(fj fjVar) {
            b(fjVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(ri riVar) {
            b(riVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(nj njVar) {
            b(njVar);
        }

        private v0 b(v0 v0Var) {
            w0.a(v0Var, (uk) this.U.get());
            w0.a(v0Var, a());
            w0.a(v0Var, (ba) this.W.get());
            w0.a(v0Var, c());
            return v0Var;
        }

        @Override // io.didomi.sdk.s2
        public void a(pj pjVar) {
            b(pjVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(sj sjVar) {
            b(sjVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(wj wjVar) {
            b(wjVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(yj yjVar) {
            b(yjVar);
        }

        private y0 b(y0 y0Var) {
            z0.a(y0Var, (uk) this.U.get());
            z0.a(y0Var, a());
            z0.a(y0Var, c());
            z0.a(y0Var, (ba) this.W.get());
            return y0Var;
        }

        @Override // io.didomi.sdk.s2
        public void a(bk bkVar) {
            b(bkVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(gk gkVar) {
            b(gkVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(b2 b2Var) {
            b(b2Var);
        }

        @Override // io.didomi.sdk.s2
        public void a(DidomiToggle didomiToggle) {
            b(didomiToggle);
        }

        private om b(om omVar) {
            pm.a(omVar, d());
            pm.a(omVar, (uk) this.U.get());
            pm.a(omVar, c());
            return omVar;
        }

        @Override // io.didomi.sdk.s2
        public void a(HeaderView headerView) {
            b(headerView);
        }

        @Override // io.didomi.sdk.s2
        public void a(PurposesFooterView purposesFooterView) {
            b(purposesFooterView);
        }

        @Override // io.didomi.sdk.s2
        public void a(wd wdVar) {
            b(wdVar);
        }

        private io.didomi.sdk.notice.ctv.a b(io.didomi.sdk.notice.ctv.a aVar) {
            af.a(aVar, b());
            af.a(aVar, (uk) this.U.get());
            af.a(aVar, (ba) this.W.get());
            return aVar;
        }

        @Override // io.didomi.sdk.s2
        public void a(fe feVar) {
            b(feVar);
        }

        @Override // io.didomi.sdk.s2
        public void a(qm qmVar) {
            b(qmVar);
        }

        private gf b(gf gfVar) {
            hf.a(gfVar, b());
            return gfVar;
        }

        private f b(f fVar) {
            g.a(fVar, (x1) this.f67749c0.get());
            g.a(fVar, c());
            g.a(fVar, (uk) this.U.get());
            return fVar;
        }

        private ud b(ud udVar) {
            vd.a(udVar, (xd) this.f67751d0.get());
            vd.a(udVar, c());
            vd.a(udVar, (uk) this.U.get());
            return udVar;
        }

        private ib b(ib ibVar) {
            jb.a(ibVar, (tc) this.f67753e0.get());
            jb.a(ibVar, c());
            return ibVar;
        }

        private mb b(mb mbVar) {
            nb.a(mbVar, (tc) this.f67753e0.get());
            nb.a(mbVar, c());
            return mbVar;
        }

        private hc b(hc hcVar) {
            ic.a(hcVar, (kc) this.f67755f0.get());
            ic.a(hcVar, c());
            ic.a(hcVar, (uk) this.U.get());
            return hcVar;
        }

        private oc b(oc ocVar) {
            pc.a(ocVar, (tc) this.f67753e0.get());
            pc.a(ocVar, c());
            pc.a(ocVar, (ba) this.W.get());
            return ocVar;
        }

        private xe b(xe xeVar) {
            ye.a(xeVar, (mh) this.Z.get());
            ye.a(xeVar, (cf) this.f67757g0.get());
            return xeVar;
        }

        private pf b(pf pfVar) {
            qf.a(pfVar, (mh) this.Z.get());
            return pfVar;
        }

        private ug b(ug ugVar) {
            vg.a(ugVar, (ah) this.f67759h0.get());
            return ugVar;
        }

        private zf b(zf zfVar) {
            ag.a(zfVar, (mh) this.Z.get());
            return zfVar;
        }

        private sf b(sf sfVar) {
            tf.a(sfVar, (mh) this.Z.get());
            tf.a(sfVar, (uk) this.U.get());
            return sfVar;
        }

        private kh b(kh khVar) {
            lh.a(khVar, (mh) this.Z.get());
            lh.a(khVar, (uk) this.U.get());
            return khVar;
        }

        private ph b(ph phVar) {
            qh.a(phVar, (rh) this.f67761i0.get());
            return phVar;
        }

        private f2 b(f2 f2Var) {
            g2.a(f2Var, (l2) this.f67763j0.get());
            g2.a(f2Var, c());
            g2.a(f2Var, (uk) this.U.get());
            return f2Var;
        }

        private ae b(ae aeVar) {
            be.a(aeVar, (l2) this.f67763j0.get());
            be.a(aeVar, c());
            return aeVar;
        }

        private cl b(cl clVar) {
            dl.a(clVar, (fl) this.f67765k0.get());
            dl.a(clVar, c());
            return clVar;
        }

        private rl b(rl rlVar) {
            sl.a(rlVar, (l2) this.f67763j0.get());
            sl.a(rlVar, (im) this.f67767l0.get());
            sl.a(rlVar, c());
            sl.a(rlVar, (uk) this.U.get());
            return rlVar;
        }

        private bm b(bm bmVar) {
            cm.a(bmVar, (im) this.f67767l0.get());
            cm.a(bmVar, c());
            cm.a(bmVar, (uk) this.U.get());
            return bmVar;
        }

        private wh b(wh whVar) {
            xh.a(whVar, (di) this.f67769m0.get());
            return whVar;
        }

        private fi b(fi fiVar) {
            ui.a(fiVar, (ik) this.f67747b0.get());
            return fiVar;
        }

        private ji b(ji jiVar) {
            ki.a(jiVar, (ik) this.f67747b0.get());
            return jiVar;
        }

        private qi b(qi qiVar) {
            ui.a(qiVar, (ik) this.f67747b0.get());
            return qiVar;
        }

        private fj b(fj fjVar) {
            gj.a(fjVar, (ik) this.f67747b0.get());
            gj.a(fjVar, (ef) this.f67771n0.get());
            return fjVar;
        }

        private ri b(ri riVar) {
            si.a(riVar, (ik) this.f67747b0.get());
            return riVar;
        }

        private nj b(nj njVar) {
            oj.a(njVar, (ik) this.f67747b0.get());
            oj.a(njVar, (ef) this.f67771n0.get());
            return njVar;
        }

        private pj b(pj pjVar) {
            ui.a(pjVar, (ik) this.f67747b0.get());
            return pjVar;
        }

        private sj b(sj sjVar) {
            tj.a(sjVar, (ik) this.f67747b0.get());
            return sjVar;
        }

        private wj b(wj wjVar) {
            xj.a(wjVar, (ik) this.f67747b0.get());
            return wjVar;
        }

        private yj b(yj yjVar) {
            ui.a(yjVar, (ik) this.f67747b0.get());
            return yjVar;
        }

        private bk b(bk bkVar) {
            ck.a(bkVar, (ik) this.f67747b0.get());
            return bkVar;
        }

        private gk b(gk gkVar) {
            hk.a(gkVar, (ik) this.f67747b0.get());
            hk.a(gkVar, (uk) this.U.get());
            return gkVar;
        }

        private b2 b(b2 b2Var) {
            c2.a(b2Var, c());
            return b2Var;
        }

        private DidomiToggle b(DidomiToggle didomiToggle) {
            g6.a(didomiToggle, c());
            return didomiToggle;
        }

        private HeaderView b(HeaderView headerView) {
            s7.a(headerView, c());
            s7.a(headerView, (od) this.f67770n.get());
            return headerView;
        }

        private PurposesFooterView b(PurposesFooterView purposesFooterView) {
            nc.a(purposesFooterView, c());
            return purposesFooterView;
        }

        private wd b(wd wdVar) {
            zd.a(wdVar, (h9) this.f67772o.get());
            zd.a(wdVar, c());
            return wdVar;
        }

        private fe b(fe feVar) {
            ge.a(feVar, c());
            return feVar;
        }

        private qm b(qm qmVar) {
            rm.a(qmVar, d());
            return qmVar;
        }
    }

    public static a a() {
        return new a();
    }
}

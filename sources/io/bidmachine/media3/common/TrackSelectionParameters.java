package io.bidmachine.media3.common;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class TrackSelectionParameters {
    public static final TrackSelectionParameters F;
    public static final TrackSelectionParameters G;
    private static final String H;
    private static final String I;
    private static final String J;
    private static final String K;
    private static final String L;
    private static final String M;
    private static final String N;
    private static final String O;
    private static final String P;
    private static final String Q;
    private static final String R;
    private static final String S;
    private static final String T;
    private static final String U;
    private static final String V;
    private static final String W;
    private static final String X;
    private static final String Y;
    private static final String Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f57696a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f57697b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f57698c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f57699d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f57700e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f57701f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f57702g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f57703h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f57704i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f57705j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f57706k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f57707l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f57708m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f57709n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f57710o0;
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final ImmutableMap D;
    public final ImmutableSet E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f57717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f57718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f57719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f57720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f57721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f57722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImmutableList f57723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImmutableList f57724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f57725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ImmutableList f57726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f57727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f57728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f57729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImmutableList f57730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AudioOffloadPreferences f57731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImmutableList f57732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f57733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f57734x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f57735y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f57736z;

    public static final class AudioOffloadPreferences {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AudioOffloadPreferences f57737d = new a().build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f57738e = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f57739f = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f57740g = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f57742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f57743c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f57744a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f57745b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f57746c = false;

            public AudioOffloadPreferences build() {
                return new AudioOffloadPreferences(this);
            }

            public a setAudioOffloadMode(int i10) {
                this.f57744a = i10;
                return this;
            }

            public a setIsGaplessSupportRequired(boolean z10) {
                this.f57745b = z10;
                return this;
            }

            public a setIsSpeedChangeSupportRequired(boolean z10) {
                this.f57746c = z10;
                return this;
            }
        }

        public static AudioOffloadPreferences fromBundle(Bundle bundle) {
            a aVar = new a();
            String str = f57738e;
            AudioOffloadPreferences audioOffloadPreferences = f57737d;
            return aVar.setAudioOffloadMode(bundle.getInt(str, audioOffloadPreferences.f57741a)).setIsGaplessSupportRequired(bundle.getBoolean(f57739f, audioOffloadPreferences.f57742b)).setIsSpeedChangeSupportRequired(bundle.getBoolean(f57740g, audioOffloadPreferences.f57743c)).build();
        }

        public a buildUpon() {
            return new a().setAudioOffloadMode(this.f57741a).setIsGaplessSupportRequired(this.f57742b).setIsSpeedChangeSupportRequired(this.f57743c);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AudioOffloadPreferences.class != obj.getClass()) {
                return false;
            }
            AudioOffloadPreferences audioOffloadPreferences = (AudioOffloadPreferences) obj;
            return this.f57741a == audioOffloadPreferences.f57741a && this.f57742b == audioOffloadPreferences.f57742b && this.f57743c == audioOffloadPreferences.f57743c;
        }

        public int hashCode() {
            return ((((this.f57741a + 31) * 31) + (this.f57742b ? 1 : 0)) * 31) + (this.f57743c ? 1 : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f57738e, this.f57741a);
            bundle.putBoolean(f57739f, this.f57742b);
            bundle.putBoolean(f57740g, this.f57743c);
            return bundle;
        }

        private AudioOffloadPreferences(a aVar) {
            this.f57741a = aVar.f57744a;
            this.f57742b = aVar.f57745b;
            this.f57743c = aVar.f57746c;
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersBuild = new b().build();
        F = trackSelectionParametersBuild;
        G = trackSelectionParametersBuild;
        H = Util.intToStringMaxRadix(1);
        I = Util.intToStringMaxRadix(2);
        J = Util.intToStringMaxRadix(3);
        K = Util.intToStringMaxRadix(4);
        L = Util.intToStringMaxRadix(5);
        M = Util.intToStringMaxRadix(6);
        N = Util.intToStringMaxRadix(7);
        O = Util.intToStringMaxRadix(8);
        P = Util.intToStringMaxRadix(9);
        Q = Util.intToStringMaxRadix(10);
        R = Util.intToStringMaxRadix(11);
        S = Util.intToStringMaxRadix(12);
        T = Util.intToStringMaxRadix(13);
        U = Util.intToStringMaxRadix(14);
        V = Util.intToStringMaxRadix(15);
        W = Util.intToStringMaxRadix(16);
        X = Util.intToStringMaxRadix(17);
        Y = Util.intToStringMaxRadix(18);
        Z = Util.intToStringMaxRadix(19);
        f57696a0 = Util.intToStringMaxRadix(20);
        f57697b0 = Util.intToStringMaxRadix(21);
        f57698c0 = Util.intToStringMaxRadix(22);
        f57699d0 = Util.intToStringMaxRadix(23);
        f57700e0 = Util.intToStringMaxRadix(24);
        f57701f0 = Util.intToStringMaxRadix(25);
        f57702g0 = Util.intToStringMaxRadix(26);
        f57703h0 = Util.intToStringMaxRadix(27);
        f57704i0 = Util.intToStringMaxRadix(28);
        f57705j0 = Util.intToStringMaxRadix(29);
        f57706k0 = Util.intToStringMaxRadix(30);
        f57707l0 = Util.intToStringMaxRadix(31);
        f57708m0 = Util.intToStringMaxRadix(32);
        f57709n0 = Util.intToStringMaxRadix(33);
        f57710o0 = Util.intToStringMaxRadix(34);
    }

    protected TrackSelectionParameters(b bVar) {
        this.f57711a = bVar.f57747a;
        this.f57712b = bVar.f57748b;
        this.f57713c = bVar.f57749c;
        this.f57714d = bVar.f57750d;
        this.f57715e = bVar.f57751e;
        this.f57716f = bVar.f57752f;
        this.f57717g = bVar.f57753g;
        this.f57718h = bVar.f57754h;
        this.f57719i = bVar.f57755i;
        this.f57720j = bVar.f57756j;
        this.f57721k = bVar.f57757k;
        this.f57722l = bVar.f57758l;
        this.f57723m = bVar.f57759m;
        this.f57724n = bVar.f57760n;
        this.f57725o = bVar.f57761o;
        this.f57726p = bVar.f57762p;
        this.f57727q = bVar.f57763q;
        this.f57728r = bVar.f57764r;
        this.f57729s = bVar.f57765s;
        this.f57730t = bVar.f57766t;
        this.f57731u = bVar.f57767u;
        this.f57732v = bVar.f57768v;
        this.f57733w = bVar.f57769w;
        this.f57734x = bVar.f57770x;
        this.f57735y = bVar.f57771y;
        this.f57736z = bVar.f57772z;
        this.A = bVar.A;
        this.B = bVar.B;
        this.C = bVar.C;
        this.D = ImmutableMap.copyOf((Map) bVar.D);
        this.E = ImmutableSet.copyOf((Collection) bVar.E);
    }

    public static TrackSelectionParameters fromBundle(Bundle bundle) {
        return new b(bundle).build();
    }

    @Deprecated
    public static TrackSelectionParameters getDefaults(Context context) {
        return F;
    }

    public b buildUpon() {
        return new b(this);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f57711a == trackSelectionParameters.f57711a && this.f57712b == trackSelectionParameters.f57712b && this.f57713c == trackSelectionParameters.f57713c && this.f57714d == trackSelectionParameters.f57714d && this.f57715e == trackSelectionParameters.f57715e && this.f57716f == trackSelectionParameters.f57716f && this.f57717g == trackSelectionParameters.f57717g && this.f57718h == trackSelectionParameters.f57718h && this.f57722l == trackSelectionParameters.f57722l && this.f57719i == trackSelectionParameters.f57719i && this.f57720j == trackSelectionParameters.f57720j && this.f57721k == trackSelectionParameters.f57721k && this.f57723m.equals(trackSelectionParameters.f57723m) && this.f57724n.equals(trackSelectionParameters.f57724n) && this.f57725o == trackSelectionParameters.f57725o && this.f57726p.equals(trackSelectionParameters.f57726p) && this.f57727q == trackSelectionParameters.f57727q && this.f57728r == trackSelectionParameters.f57728r && this.f57729s == trackSelectionParameters.f57729s && this.f57730t.equals(trackSelectionParameters.f57730t) && this.f57731u.equals(trackSelectionParameters.f57731u) && this.f57732v.equals(trackSelectionParameters.f57732v) && this.f57733w == trackSelectionParameters.f57733w && this.f57734x == trackSelectionParameters.f57734x && this.f57735y == trackSelectionParameters.f57735y && this.f57736z == trackSelectionParameters.f57736z && this.A == trackSelectionParameters.A && this.B == trackSelectionParameters.B && this.C == trackSelectionParameters.C && this.D.equals(trackSelectionParameters.D) && this.E.equals(trackSelectionParameters.E);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.f57711a + 31) * 31) + this.f57712b) * 31) + this.f57713c) * 31) + this.f57714d) * 31) + this.f57715e) * 31) + this.f57716f) * 31) + this.f57717g) * 31) + this.f57718h) * 31) + (this.f57722l ? 1 : 0)) * 31) + this.f57719i) * 31) + this.f57720j) * 31) + (this.f57721k ? 1 : 0)) * 31) + this.f57723m.hashCode()) * 31) + this.f57724n.hashCode()) * 31) + this.f57725o) * 31) + this.f57726p.hashCode()) * 31) + this.f57727q) * 31) + this.f57728r) * 31) + this.f57729s) * 31) + this.f57730t.hashCode()) * 31) + this.f57731u.hashCode()) * 31) + this.f57732v.hashCode()) * 31) + this.f57733w) * 31) + (this.f57734x ? 1 : 0)) * 31) + this.f57735y) * 31) + (this.f57736z ? 1 : 0)) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode();
    }

    @CallSuper
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(M, this.f57711a);
        bundle.putInt(N, this.f57712b);
        bundle.putInt(O, this.f57713c);
        bundle.putInt(P, this.f57714d);
        bundle.putInt(Q, this.f57715e);
        bundle.putInt(R, this.f57716f);
        bundle.putInt(S, this.f57717g);
        bundle.putInt(T, this.f57718h);
        bundle.putInt(U, this.f57719i);
        bundle.putInt(V, this.f57720j);
        bundle.putBoolean(f57709n0, this.f57721k);
        bundle.putBoolean(W, this.f57722l);
        bundle.putStringArray(X, (String[]) this.f57723m.toArray(new String[0]));
        bundle.putStringArray(f57708m0, (String[]) this.f57724n.toArray(new String[0]));
        bundle.putInt(f57701f0, this.f57725o);
        bundle.putStringArray(H, (String[]) this.f57726p.toArray(new String[0]));
        bundle.putInt(I, this.f57727q);
        bundle.putInt(Y, this.f57728r);
        bundle.putInt(Z, this.f57729s);
        bundle.putStringArray(f57696a0, (String[]) this.f57730t.toArray(new String[0]));
        bundle.putStringArray(J, (String[]) this.f57732v.toArray(new String[0]));
        bundle.putInt(K, this.f57733w);
        bundle.putBoolean(f57710o0, this.f57734x);
        bundle.putInt(f57702g0, this.f57735y);
        bundle.putBoolean(L, this.f57736z);
        bundle.putInt(f57703h0, this.f57731u.f57741a);
        bundle.putBoolean(f57704i0, this.f57731u.f57742b);
        bundle.putBoolean(f57705j0, this.f57731u.f57743c);
        bundle.putBundle(f57706k0, this.f57731u.toBundle());
        bundle.putBoolean(f57707l0, this.A);
        bundle.putBoolean(f57697b0, this.B);
        bundle.putBoolean(f57698c0, this.C);
        bundle.putParcelableArrayList(f57699d0, BundleCollectionUtil.toBundleArrayList(this.D.values(), new com.google.common.base.d() { // from class: io.bidmachine.media3.common.z
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ((TrackSelectionOverride) obj).toBundle();
            }
        }));
        bundle.putIntArray(f57700e0, Ints.toArray(this.E));
        return bundle;
    }

    public static class b {
        private boolean A;
        private boolean B;
        private boolean C;
        private HashMap D;
        private HashSet E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57749c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57750d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57751e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57752f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57753g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f57754h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f57755i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f57756j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f57757k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f57758l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ImmutableList f57759m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ImmutableList f57760n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f57761o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ImmutableList f57762p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f57763q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f57764r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f57765s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private ImmutableList f57766t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private AudioOffloadPreferences f57767u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private ImmutableList f57768v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f57769w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f57770x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f57771y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f57772z;

        public b() {
            this.f57747a = Integer.MAX_VALUE;
            this.f57748b = Integer.MAX_VALUE;
            this.f57749c = Integer.MAX_VALUE;
            this.f57750d = Integer.MAX_VALUE;
            this.f57755i = Integer.MAX_VALUE;
            this.f57756j = Integer.MAX_VALUE;
            this.f57757k = true;
            this.f57758l = true;
            this.f57759m = ImmutableList.of();
            this.f57760n = ImmutableList.of();
            this.f57761o = 0;
            this.f57762p = ImmutableList.of();
            this.f57763q = 0;
            this.f57764r = Integer.MAX_VALUE;
            this.f57765s = Integer.MAX_VALUE;
            this.f57766t = ImmutableList.of();
            this.f57767u = AudioOffloadPreferences.f57737d;
            this.f57768v = ImmutableList.of();
            this.f57769w = 0;
            this.f57770x = true;
            this.f57771y = 0;
            this.f57772z = false;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = new HashMap();
            this.E = new HashSet();
        }

        private static AudioOffloadPreferences F(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(TrackSelectionParameters.f57706k0);
            if (bundle2 != null) {
                return AudioOffloadPreferences.fromBundle(bundle2);
            }
            AudioOffloadPreferences.a aVar = new AudioOffloadPreferences.a();
            String str = TrackSelectionParameters.f57703h0;
            AudioOffloadPreferences audioOffloadPreferences = AudioOffloadPreferences.f57737d;
            return aVar.setAudioOffloadMode(bundle.getInt(str, audioOffloadPreferences.f57741a)).setIsGaplessSupportRequired(bundle.getBoolean(TrackSelectionParameters.f57704i0, audioOffloadPreferences.f57742b)).setIsSpeedChangeSupportRequired(bundle.getBoolean(TrackSelectionParameters.f57705j0, audioOffloadPreferences.f57743c)).build();
        }

        private void G(TrackSelectionParameters trackSelectionParameters) {
            this.f57747a = trackSelectionParameters.f57711a;
            this.f57748b = trackSelectionParameters.f57712b;
            this.f57749c = trackSelectionParameters.f57713c;
            this.f57750d = trackSelectionParameters.f57714d;
            this.f57751e = trackSelectionParameters.f57715e;
            this.f57752f = trackSelectionParameters.f57716f;
            this.f57753g = trackSelectionParameters.f57717g;
            this.f57754h = trackSelectionParameters.f57718h;
            this.f57755i = trackSelectionParameters.f57719i;
            this.f57756j = trackSelectionParameters.f57720j;
            this.f57757k = trackSelectionParameters.f57721k;
            this.f57758l = trackSelectionParameters.f57722l;
            this.f57759m = trackSelectionParameters.f57723m;
            this.f57760n = trackSelectionParameters.f57724n;
            this.f57761o = trackSelectionParameters.f57725o;
            this.f57762p = trackSelectionParameters.f57726p;
            this.f57763q = trackSelectionParameters.f57727q;
            this.f57764r = trackSelectionParameters.f57728r;
            this.f57765s = trackSelectionParameters.f57729s;
            this.f57766t = trackSelectionParameters.f57730t;
            this.f57767u = trackSelectionParameters.f57731u;
            this.f57768v = trackSelectionParameters.f57732v;
            this.f57769w = trackSelectionParameters.f57733w;
            this.f57770x = trackSelectionParameters.f57734x;
            this.f57771y = trackSelectionParameters.f57735y;
            this.f57772z = trackSelectionParameters.f57736z;
            this.A = trackSelectionParameters.A;
            this.B = trackSelectionParameters.B;
            this.C = trackSelectionParameters.C;
            this.E = new HashSet(trackSelectionParameters.E);
            this.D = new HashMap(trackSelectionParameters.D);
        }

        private static ImmutableList H(String[] strArr) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (String str : (String[]) Assertions.checkNotNull(strArr)) {
                aVarBuilder.add((Object) Util.normalizeLanguageCode((String) Assertions.checkNotNull(str)));
            }
            return aVarBuilder.build();
        }

        protected b I(TrackSelectionParameters trackSelectionParameters) {
            G(trackSelectionParameters);
            return this;
        }

        public b addOverride(TrackSelectionOverride trackSelectionOverride) {
            this.D.put(trackSelectionOverride.f57694a, trackSelectionOverride);
            return this;
        }

        public TrackSelectionParameters build() {
            return new TrackSelectionParameters(this);
        }

        public b clearOverride(TrackGroup trackGroup) {
            this.D.remove(trackGroup);
            return this;
        }

        public b clearOverrides() {
            this.D.clear();
            return this;
        }

        public b clearOverridesOfType(int i10) {
            Iterator it = this.D.values().iterator();
            while (it.hasNext()) {
                if (((TrackSelectionOverride) it.next()).getType() == i10) {
                    it.remove();
                }
            }
            return this;
        }

        public b clearVideoSizeConstraints() {
            return setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public b clearViewportSizeConstraints() {
            return setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public b setAudioOffloadPreferences(AudioOffloadPreferences audioOffloadPreferences) {
            this.f57767u = audioOffloadPreferences;
            return this;
        }

        @Deprecated
        public b setDisabledTrackTypes(Set<Integer> set) {
            this.E.clear();
            this.E.addAll(set);
            return this;
        }

        public b setForceHighestSupportedBitrate(boolean z10) {
            this.C = z10;
            return this;
        }

        public b setForceLowestBitrate(boolean z10) {
            this.B = z10;
            return this;
        }

        public b setIgnoredTextSelectionFlags(int i10) {
            this.f57771y = i10;
            return this;
        }

        public b setMaxAudioBitrate(int i10) {
            this.f57765s = i10;
            return this;
        }

        public b setMaxAudioChannelCount(int i10) {
            this.f57764r = i10;
            return this;
        }

        public b setMaxVideoBitrate(int i10) {
            this.f57750d = i10;
            return this;
        }

        public b setMaxVideoFrameRate(int i10) {
            this.f57749c = i10;
            return this;
        }

        public b setMaxVideoSize(int i10, int i11) {
            this.f57747a = i10;
            this.f57748b = i11;
            return this;
        }

        public b setMaxVideoSizeSd() {
            return setMaxVideoSize(AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD);
        }

        public b setMinVideoBitrate(int i10) {
            this.f57754h = i10;
            return this;
        }

        public b setMinVideoFrameRate(int i10) {
            this.f57753g = i10;
            return this;
        }

        public b setMinVideoSize(int i10, int i11) {
            this.f57751e = i10;
            this.f57752f = i11;
            return this;
        }

        public b setOverrideForType(TrackSelectionOverride trackSelectionOverride) {
            clearOverridesOfType(trackSelectionOverride.getType());
            this.D.put(trackSelectionOverride.f57694a, trackSelectionOverride);
            return this;
        }

        public b setPreferredAudioLanguage(@Nullable String str) {
            return str == null ? setPreferredAudioLanguages(new String[0]) : setPreferredAudioLanguages(str);
        }

        public b setPreferredAudioLanguages(String... strArr) {
            this.f57762p = H(strArr);
            return this;
        }

        public b setPreferredAudioMimeType(@Nullable String str) {
            return str == null ? setPreferredAudioMimeTypes(new String[0]) : setPreferredAudioMimeTypes(str);
        }

        public b setPreferredAudioMimeTypes(String... strArr) {
            this.f57766t = ImmutableList.copyOf(strArr);
            return this;
        }

        public b setPreferredAudioRoleFlags(int i10) {
            this.f57763q = i10;
            return this;
        }

        public b setPreferredTextLanguage(@Nullable String str) {
            return str == null ? setPreferredTextLanguages(new String[0]) : setPreferredTextLanguages(str);
        }

        public b setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
            this.f57770x = true;
            this.f57768v = ImmutableList.of();
            this.f57769w = 0;
            return this;
        }

        public b setPreferredTextLanguages(String... strArr) {
            this.f57768v = H(strArr);
            this.f57770x = false;
            return this;
        }

        public b setPreferredTextRoleFlags(int i10) {
            this.f57769w = i10;
            this.f57770x = false;
            return this;
        }

        public b setPreferredVideoLanguage(@Nullable String str) {
            return str == null ? setPreferredVideoLanguages(new String[0]) : setPreferredVideoLanguages(str);
        }

        public b setPreferredVideoLanguages(String... strArr) {
            this.f57760n = H(strArr);
            return this;
        }

        public b setPreferredVideoMimeType(@Nullable String str) {
            return str == null ? setPreferredVideoMimeTypes(new String[0]) : setPreferredVideoMimeTypes(str);
        }

        public b setPreferredVideoMimeTypes(String... strArr) {
            this.f57759m = ImmutableList.copyOf(strArr);
            return this;
        }

        public b setPreferredVideoRoleFlags(int i10) {
            this.f57761o = i10;
            return this;
        }

        public b setPrioritizeImageOverVideoEnabled(boolean z10) {
            this.A = z10;
            return this;
        }

        public b setSelectUndeterminedTextLanguage(boolean z10) {
            this.f57772z = z10;
            return this;
        }

        public b setTrackTypeDisabled(int i10, boolean z10) {
            if (z10) {
                this.E.add(Integer.valueOf(i10));
            } else {
                this.E.remove(Integer.valueOf(i10));
            }
            return this;
        }

        public b setViewportSize(int i10, int i11, boolean z10) {
            this.f57755i = i10;
            this.f57756j = i11;
            this.f57758l = z10;
            this.f57757k = false;
            return this;
        }

        public b setViewportSizeToPhysicalDisplaySize(boolean z10) {
            this.f57757k = true;
            this.f57758l = z10;
            this.f57756j = Integer.MAX_VALUE;
            this.f57755i = Integer.MAX_VALUE;
            return this;
        }

        @Deprecated
        public b setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            return setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
        }

        @Deprecated
        public b setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            return setViewportSizeToPhysicalDisplaySize(z10);
        }

        @Deprecated
        public b(Context context) {
            this();
        }

        protected b(TrackSelectionParameters trackSelectionParameters) {
            G(trackSelectionParameters);
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected b(Bundle bundle) {
            ImmutableList immutableListFromBundleList;
            String str = TrackSelectionParameters.M;
            TrackSelectionParameters trackSelectionParameters = TrackSelectionParameters.F;
            this.f57747a = bundle.getInt(str, trackSelectionParameters.f57711a);
            this.f57748b = bundle.getInt(TrackSelectionParameters.N, trackSelectionParameters.f57712b);
            this.f57749c = bundle.getInt(TrackSelectionParameters.O, trackSelectionParameters.f57713c);
            this.f57750d = bundle.getInt(TrackSelectionParameters.P, trackSelectionParameters.f57714d);
            this.f57751e = bundle.getInt(TrackSelectionParameters.Q, trackSelectionParameters.f57715e);
            this.f57752f = bundle.getInt(TrackSelectionParameters.R, trackSelectionParameters.f57716f);
            this.f57753g = bundle.getInt(TrackSelectionParameters.S, trackSelectionParameters.f57717g);
            this.f57754h = bundle.getInt(TrackSelectionParameters.T, trackSelectionParameters.f57718h);
            this.f57755i = bundle.getInt(TrackSelectionParameters.U, trackSelectionParameters.f57719i);
            int i10 = bundle.getInt(TrackSelectionParameters.V, trackSelectionParameters.f57720j);
            this.f57756j = i10;
            this.f57757k = this.f57755i == Integer.MAX_VALUE && i10 == Integer.MAX_VALUE && bundle.getBoolean(TrackSelectionParameters.f57709n0, trackSelectionParameters.f57721k);
            this.f57758l = bundle.getBoolean(TrackSelectionParameters.W, trackSelectionParameters.f57722l);
            this.f57759m = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.X), new String[0]));
            this.f57760n = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.f57708m0), new String[0]));
            this.f57761o = bundle.getInt(TrackSelectionParameters.f57701f0, trackSelectionParameters.f57725o);
            this.f57762p = H((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.H), new String[0]));
            this.f57763q = bundle.getInt(TrackSelectionParameters.I, trackSelectionParameters.f57727q);
            this.f57764r = bundle.getInt(TrackSelectionParameters.Y, trackSelectionParameters.f57728r);
            this.f57765s = bundle.getInt(TrackSelectionParameters.Z, trackSelectionParameters.f57729s);
            this.f57766t = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.f57696a0), new String[0]));
            this.f57767u = F(bundle);
            this.f57768v = H((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.J), new String[0]));
            this.f57769w = bundle.getInt(TrackSelectionParameters.K, trackSelectionParameters.f57733w);
            this.f57770x = this.f57768v.isEmpty() && this.f57769w == 0 && bundle.getBoolean(TrackSelectionParameters.f57710o0, trackSelectionParameters.f57734x);
            this.f57771y = bundle.getInt(TrackSelectionParameters.f57702g0, trackSelectionParameters.f57735y);
            this.f57772z = bundle.getBoolean(TrackSelectionParameters.L, trackSelectionParameters.f57736z);
            this.A = bundle.getBoolean(TrackSelectionParameters.f57707l0, trackSelectionParameters.A);
            this.B = bundle.getBoolean(TrackSelectionParameters.f57697b0, trackSelectionParameters.B);
            this.C = bundle.getBoolean(TrackSelectionParameters.f57698c0, trackSelectionParameters.C);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(TrackSelectionParameters.f57699d0);
            if (parcelableArrayList == null) {
                immutableListFromBundleList = ImmutableList.of();
            } else {
                immutableListFromBundleList = BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.a0
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return TrackSelectionOverride.fromBundle((Bundle) obj);
                    }
                }, parcelableArrayList);
            }
            this.D = new HashMap();
            for (int i11 = 0; i11 < immutableListFromBundleList.size(); i11++) {
                TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) immutableListFromBundleList.get(i11);
                this.D.put(trackSelectionOverride.f57694a, trackSelectionOverride);
            }
            int[] iArr = (int[]) MoreObjects.firstNonNull(bundle.getIntArray(TrackSelectionParameters.f57700e0), new int[0]);
            this.E = new HashSet();
            for (int i12 : iArr) {
                this.E.add(Integer.valueOf(i12));
            }
        }
    }
}

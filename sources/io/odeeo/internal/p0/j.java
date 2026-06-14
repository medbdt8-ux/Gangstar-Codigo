package io.odeeo.internal.p0;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import io.odeeo.internal.d.g;
import io.odeeo.internal.p0.j;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.v0.o;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.q1;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class j implements io.odeeo.internal.d.g {
    public static final g.a<j> A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final j f73893y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Deprecated
    public static final j f73894z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f73900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f73904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f73905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1<String> f73906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1<String> f73907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f73908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f73909o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f73910p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h1<String> f73911q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h1<String> f73912r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f73913s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f73914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f73915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f73916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i f73917w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q1<Integer> f73918x;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f73920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73921c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73922d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f73923e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73924f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f73925g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f73926h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f73927i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f73928j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f73929k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public h1<String> f73930l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public h1<String> f73931m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f73932n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f73933o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f73934p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public h1<String> f73935q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public h1<String> f73936r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f73937s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f73938t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f73939u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f73940v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public i f73941w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public q1<Integer> f73942x;

        @Deprecated
        public a() {
            this.f73919a = Integer.MAX_VALUE;
            this.f73920b = Integer.MAX_VALUE;
            this.f73921c = Integer.MAX_VALUE;
            this.f73922d = Integer.MAX_VALUE;
            this.f73927i = Integer.MAX_VALUE;
            this.f73928j = Integer.MAX_VALUE;
            this.f73929k = true;
            this.f73930l = h1.of();
            this.f73931m = h1.of();
            this.f73932n = 0;
            this.f73933o = Integer.MAX_VALUE;
            this.f73934p = Integer.MAX_VALUE;
            this.f73935q = h1.of();
            this.f73936r = h1.of();
            this.f73937s = 0;
            this.f73938t = false;
            this.f73939u = false;
            this.f73940v = false;
            this.f73941w = i.f73886b;
            this.f73942x = q1.of();
        }

        public j build() {
            return new j(this);
        }

        public a clearVideoSizeConstraints() {
            return setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public a clearViewportSizeConstraints() {
            return setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public a setDisabledTrackTypes(Set<Integer> set) {
            this.f73942x = q1.copyOf((Collection) set);
            return this;
        }

        public a setForceHighestSupportedBitrate(boolean z10) {
            this.f73940v = z10;
            return this;
        }

        public a setForceLowestBitrate(boolean z10) {
            this.f73939u = z10;
            return this;
        }

        public a setMaxAudioBitrate(int i10) {
            this.f73934p = i10;
            return this;
        }

        public a setMaxAudioChannelCount(int i10) {
            this.f73933o = i10;
            return this;
        }

        public a setMaxVideoBitrate(int i10) {
            this.f73922d = i10;
            return this;
        }

        public a setMaxVideoFrameRate(int i10) {
            this.f73921c = i10;
            return this;
        }

        public a setMaxVideoSize(int i10, int i11) {
            this.f73919a = i10;
            this.f73920b = i11;
            return this;
        }

        public a setMaxVideoSizeSd() {
            return setMaxVideoSize(AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD);
        }

        public a setMinVideoBitrate(int i10) {
            this.f73926h = i10;
            return this;
        }

        public a setMinVideoFrameRate(int i10) {
            this.f73925g = i10;
            return this;
        }

        public a setMinVideoSize(int i10, int i11) {
            this.f73923e = i10;
            this.f73924f = i11;
            return this;
        }

        public a setPreferredAudioLanguage(@Nullable String str) {
            return str == null ? setPreferredAudioLanguages(new String[0]) : setPreferredAudioLanguages(str);
        }

        public a setPreferredAudioLanguages(String... strArr) {
            this.f73931m = a(strArr);
            return this;
        }

        public a setPreferredAudioMimeType(@Nullable String str) {
            return str == null ? setPreferredAudioMimeTypes(new String[0]) : setPreferredAudioMimeTypes(str);
        }

        public a setPreferredAudioMimeTypes(String... strArr) {
            this.f73935q = h1.copyOf(strArr);
            return this;
        }

        public a setPreferredAudioRoleFlags(int i10) {
            this.f73932n = i10;
            return this;
        }

        public a setPreferredTextLanguage(@Nullable String str) {
            return str == null ? setPreferredTextLanguages(new String[0]) : setPreferredTextLanguages(str);
        }

        public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            if (g0.f74881a >= 19) {
                a(context);
            }
            return this;
        }

        public a setPreferredTextLanguages(String... strArr) {
            this.f73936r = a(strArr);
            return this;
        }

        public a setPreferredTextRoleFlags(int i10) {
            this.f73937s = i10;
            return this;
        }

        public a setPreferredVideoMimeType(@Nullable String str) {
            return str == null ? setPreferredVideoMimeTypes(new String[0]) : setPreferredVideoMimeTypes(str);
        }

        public a setPreferredVideoMimeTypes(String... strArr) {
            this.f73930l = h1.copyOf(strArr);
            return this;
        }

        public a setSelectUndeterminedTextLanguage(boolean z10) {
            this.f73938t = z10;
            return this;
        }

        public a setTrackSelectionOverrides(i iVar) {
            this.f73941w = iVar;
            return this;
        }

        public a setViewportSize(int i10, int i11, boolean z10) {
            this.f73927i = i10;
            this.f73928j = i11;
            this.f73929k = z10;
            return this;
        }

        public a setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            Point currentDisplayModeSize = g0.getCurrentDisplayModeSize(context);
            return setViewportSize(currentDisplayModeSize.x, currentDisplayModeSize.y, z10);
        }

        public final void a(j jVar) {
            this.f73919a = jVar.f73895a;
            this.f73920b = jVar.f73896b;
            this.f73921c = jVar.f73897c;
            this.f73922d = jVar.f73898d;
            this.f73923e = jVar.f73899e;
            this.f73924f = jVar.f73900f;
            this.f73925g = jVar.f73901g;
            this.f73926h = jVar.f73902h;
            this.f73927i = jVar.f73903i;
            this.f73928j = jVar.f73904j;
            this.f73929k = jVar.f73905k;
            this.f73930l = jVar.f73906l;
            this.f73931m = jVar.f73907m;
            this.f73932n = jVar.f73908n;
            this.f73933o = jVar.f73909o;
            this.f73934p = jVar.f73910p;
            this.f73935q = jVar.f73911q;
            this.f73936r = jVar.f73912r;
            this.f73937s = jVar.f73913s;
            this.f73938t = jVar.f73914t;
            this.f73939u = jVar.f73915u;
            this.f73940v = jVar.f73916v;
            this.f73941w = jVar.f73917w;
            this.f73942x = jVar.f73918x;
        }

        public a b(j jVar) {
            a(jVar);
            return this;
        }

        public a(Context context) {
            this();
            setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            setViewportSizeToPhysicalDisplaySize(context, true);
        }

        public a(j jVar) {
            a(jVar);
        }

        @RequiresApi(19)
        public final void a(Context context) {
            CaptioningManager captioningManager;
            if ((g0.f74881a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f73937s = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f73936r = h1.of(g0.getLocaleLanguageTag(locale));
                }
            }
        }

        public a(Bundle bundle) {
            String strB = j.b(6);
            j jVar = j.f73893y;
            this.f73919a = bundle.getInt(strB, jVar.f73895a);
            this.f73920b = bundle.getInt(j.b(7), jVar.f73896b);
            this.f73921c = bundle.getInt(j.b(8), jVar.f73897c);
            this.f73922d = bundle.getInt(j.b(9), jVar.f73898d);
            this.f73923e = bundle.getInt(j.b(10), jVar.f73899e);
            this.f73924f = bundle.getInt(j.b(11), jVar.f73900f);
            this.f73925g = bundle.getInt(j.b(12), jVar.f73901g);
            this.f73926h = bundle.getInt(j.b(13), jVar.f73902h);
            this.f73927i = bundle.getInt(j.b(14), jVar.f73903i);
            this.f73928j = bundle.getInt(j.b(15), jVar.f73904j);
            this.f73929k = bundle.getBoolean(j.b(16), jVar.f73905k);
            this.f73930l = h1.copyOf((String[]) o.firstNonNull(bundle.getStringArray(j.b(17)), new String[0]));
            this.f73931m = a((String[]) o.firstNonNull(bundle.getStringArray(j.b(1)), new String[0]));
            this.f73932n = bundle.getInt(j.b(2), jVar.f73908n);
            this.f73933o = bundle.getInt(j.b(18), jVar.f73909o);
            this.f73934p = bundle.getInt(j.b(19), jVar.f73910p);
            this.f73935q = h1.copyOf((String[]) o.firstNonNull(bundle.getStringArray(j.b(20)), new String[0]));
            this.f73936r = a((String[]) o.firstNonNull(bundle.getStringArray(j.b(3)), new String[0]));
            this.f73937s = bundle.getInt(j.b(4), jVar.f73913s);
            this.f73938t = bundle.getBoolean(j.b(5), jVar.f73914t);
            this.f73939u = bundle.getBoolean(j.b(21), jVar.f73915u);
            this.f73940v = bundle.getBoolean(j.b(22), jVar.f73916v);
            this.f73941w = (i) io.odeeo.internal.s0.c.fromNullableBundle(i.f73887c, bundle.getBundle(j.b(23)), i.f73886b);
            this.f73942x = q1.copyOf((Collection) io.odeeo.internal.y0.d.asList((int[]) o.firstNonNull(bundle.getIntArray(j.b(25)), new int[0])));
        }

        public static h1<String> a(String[] strArr) {
            h1.a aVarBuilder = h1.builder();
            for (String str : (String[]) io.odeeo.internal.s0.a.checkNotNull(strArr)) {
                aVarBuilder.add(g0.normalizeLanguageCode((String) io.odeeo.internal.s0.a.checkNotNull(str)));
            }
            return aVarBuilder.build();
        }
    }

    static {
        j jVarBuild = new a().build();
        f73893y = jVarBuild;
        f73894z = jVarBuild;
        A = new g.a() { // from class: tb.h
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return new j.a(bundle).build();
            }
        };
    }

    public j(a aVar) {
        this.f73895a = aVar.f73919a;
        this.f73896b = aVar.f73920b;
        this.f73897c = aVar.f73921c;
        this.f73898d = aVar.f73922d;
        this.f73899e = aVar.f73923e;
        this.f73900f = aVar.f73924f;
        this.f73901g = aVar.f73925g;
        this.f73902h = aVar.f73926h;
        this.f73903i = aVar.f73927i;
        this.f73904j = aVar.f73928j;
        this.f73905k = aVar.f73929k;
        this.f73906l = aVar.f73930l;
        this.f73907m = aVar.f73931m;
        this.f73908n = aVar.f73932n;
        this.f73909o = aVar.f73933o;
        this.f73910p = aVar.f73934p;
        this.f73911q = aVar.f73935q;
        this.f73912r = aVar.f73936r;
        this.f73913s = aVar.f73937s;
        this.f73914t = aVar.f73938t;
        this.f73915u = aVar.f73939u;
        this.f73916v = aVar.f73940v;
        this.f73917w = aVar.f73941w;
        this.f73918x = aVar.f73942x;
    }

    public static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    public static j getDefaults(Context context) {
        return new a(context).build();
    }

    public a buildUpon() {
        return new a(this);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f73895a == jVar.f73895a && this.f73896b == jVar.f73896b && this.f73897c == jVar.f73897c && this.f73898d == jVar.f73898d && this.f73899e == jVar.f73899e && this.f73900f == jVar.f73900f && this.f73901g == jVar.f73901g && this.f73902h == jVar.f73902h && this.f73905k == jVar.f73905k && this.f73903i == jVar.f73903i && this.f73904j == jVar.f73904j && this.f73906l.equals(jVar.f73906l) && this.f73907m.equals(jVar.f73907m) && this.f73908n == jVar.f73908n && this.f73909o == jVar.f73909o && this.f73910p == jVar.f73910p && this.f73911q.equals(jVar.f73911q) && this.f73912r.equals(jVar.f73912r) && this.f73913s == jVar.f73913s && this.f73914t == jVar.f73914t && this.f73915u == jVar.f73915u && this.f73916v == jVar.f73916v && this.f73917w.equals(jVar.f73917w) && this.f73918x.equals(jVar.f73918x);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((this.f73895a + 31) * 31) + this.f73896b) * 31) + this.f73897c) * 31) + this.f73898d) * 31) + this.f73899e) * 31) + this.f73900f) * 31) + this.f73901g) * 31) + this.f73902h) * 31) + (this.f73905k ? 1 : 0)) * 31) + this.f73903i) * 31) + this.f73904j) * 31) + this.f73906l.hashCode()) * 31) + this.f73907m.hashCode()) * 31) + this.f73908n) * 31) + this.f73909o) * 31) + this.f73910p) * 31) + this.f73911q.hashCode()) * 31) + this.f73912r.hashCode()) * 31) + this.f73913s) * 31) + (this.f73914t ? 1 : 0)) * 31) + (this.f73915u ? 1 : 0)) * 31) + (this.f73916v ? 1 : 0)) * 31) + this.f73917w.hashCode()) * 31) + this.f73918x.hashCode();
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(6), this.f73895a);
        bundle.putInt(b(7), this.f73896b);
        bundle.putInt(b(8), this.f73897c);
        bundle.putInt(b(9), this.f73898d);
        bundle.putInt(b(10), this.f73899e);
        bundle.putInt(b(11), this.f73900f);
        bundle.putInt(b(12), this.f73901g);
        bundle.putInt(b(13), this.f73902h);
        bundle.putInt(b(14), this.f73903i);
        bundle.putInt(b(15), this.f73904j);
        bundle.putBoolean(b(16), this.f73905k);
        bundle.putStringArray(b(17), (String[]) this.f73906l.toArray(new String[0]));
        bundle.putStringArray(b(1), (String[]) this.f73907m.toArray(new String[0]));
        bundle.putInt(b(2), this.f73908n);
        bundle.putInt(b(18), this.f73909o);
        bundle.putInt(b(19), this.f73910p);
        bundle.putStringArray(b(20), (String[]) this.f73911q.toArray(new String[0]));
        bundle.putStringArray(b(3), (String[]) this.f73912r.toArray(new String[0]));
        bundle.putInt(b(4), this.f73913s);
        bundle.putBoolean(b(5), this.f73914t);
        bundle.putBoolean(b(21), this.f73915u);
        bundle.putBoolean(b(22), this.f73916v);
        bundle.putBundle(b(23), this.f73917w.toBundle());
        bundle.putIntArray(b(25), io.odeeo.internal.y0.d.toArray(this.f73918x));
        return bundle;
    }
}

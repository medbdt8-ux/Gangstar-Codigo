package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class TrackSelectionParameters implements com.google.android.exoplayer2.g {
    public static final TrackSelectionParameters B;
    public static final TrackSelectionParameters C;
    public static final g.a D;
    public final ImmutableSet A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24291c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f24295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f24296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f24297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f24298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImmutableList f24300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f24301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImmutableList f24302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f24303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f24304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f24305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImmutableList f24306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImmutableList f24307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f24308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f24309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f24310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f24311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f24312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImmutableMap f24313z;

    static {
        TrackSelectionParameters trackSelectionParametersBuild = new a().build();
        B = trackSelectionParametersBuild;
        C = trackSelectionParametersBuild;
        D = new g.a() { // from class: com.google.android.exoplayer2.trackselection.x
            @Override // com.google.android.exoplayer2.g.a
            public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
                return TrackSelectionParameters.fromBundle(bundle);
            }
        };
    }

    protected TrackSelectionParameters(a aVar) {
        this.f24289a = aVar.f24314a;
        this.f24290b = aVar.f24315b;
        this.f24291c = aVar.f24316c;
        this.f24292e = aVar.f24317d;
        this.f24293f = aVar.f24318e;
        this.f24294g = aVar.f24319f;
        this.f24295h = aVar.f24320g;
        this.f24296i = aVar.f24321h;
        this.f24297j = aVar.f24322i;
        this.f24298k = aVar.f24323j;
        this.f24299l = aVar.f24324k;
        this.f24300m = aVar.f24325l;
        this.f24301n = aVar.f24326m;
        this.f24302o = aVar.f24327n;
        this.f24303p = aVar.f24328o;
        this.f24304q = aVar.f24329p;
        this.f24305r = aVar.f24330q;
        this.f24306s = aVar.f24331r;
        this.f24307t = aVar.f24332s;
        this.f24308u = aVar.f24333t;
        this.f24309v = aVar.f24334u;
        this.f24310w = aVar.f24335v;
        this.f24311x = aVar.f24336w;
        this.f24312y = aVar.f24337x;
        this.f24313z = ImmutableMap.copyOf((Map) aVar.f24338y);
        this.A = ImmutableSet.copyOf((Collection) aVar.f24339z);
    }

    protected static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static TrackSelectionParameters fromBundle(Bundle bundle) {
        return new a(bundle).build();
    }

    public static TrackSelectionParameters getDefaults(Context context) {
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
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f24289a == trackSelectionParameters.f24289a && this.f24290b == trackSelectionParameters.f24290b && this.f24291c == trackSelectionParameters.f24291c && this.f24292e == trackSelectionParameters.f24292e && this.f24293f == trackSelectionParameters.f24293f && this.f24294g == trackSelectionParameters.f24294g && this.f24295h == trackSelectionParameters.f24295h && this.f24296i == trackSelectionParameters.f24296i && this.f24299l == trackSelectionParameters.f24299l && this.f24297j == trackSelectionParameters.f24297j && this.f24298k == trackSelectionParameters.f24298k && this.f24300m.equals(trackSelectionParameters.f24300m) && this.f24301n == trackSelectionParameters.f24301n && this.f24302o.equals(trackSelectionParameters.f24302o) && this.f24303p == trackSelectionParameters.f24303p && this.f24304q == trackSelectionParameters.f24304q && this.f24305r == trackSelectionParameters.f24305r && this.f24306s.equals(trackSelectionParameters.f24306s) && this.f24307t.equals(trackSelectionParameters.f24307t) && this.f24308u == trackSelectionParameters.f24308u && this.f24309v == trackSelectionParameters.f24309v && this.f24310w == trackSelectionParameters.f24310w && this.f24311x == trackSelectionParameters.f24311x && this.f24312y == trackSelectionParameters.f24312y && this.f24313z.equals(trackSelectionParameters.f24313z) && this.A.equals(trackSelectionParameters.A);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((this.f24289a + 31) * 31) + this.f24290b) * 31) + this.f24291c) * 31) + this.f24292e) * 31) + this.f24293f) * 31) + this.f24294g) * 31) + this.f24295h) * 31) + this.f24296i) * 31) + (this.f24299l ? 1 : 0)) * 31) + this.f24297j) * 31) + this.f24298k) * 31) + this.f24300m.hashCode()) * 31) + this.f24301n) * 31) + this.f24302o.hashCode()) * 31) + this.f24303p) * 31) + this.f24304q) * 31) + this.f24305r) * 31) + this.f24306s.hashCode()) * 31) + this.f24307t.hashCode()) * 31) + this.f24308u) * 31) + this.f24309v) * 31) + (this.f24310w ? 1 : 0)) * 31) + (this.f24311x ? 1 : 0)) * 31) + (this.f24312y ? 1 : 0)) * 31) + this.f24313z.hashCode()) * 31) + this.A.hashCode();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(6), this.f24289a);
        bundle.putInt(a(7), this.f24290b);
        bundle.putInt(a(8), this.f24291c);
        bundle.putInt(a(9), this.f24292e);
        bundle.putInt(a(10), this.f24293f);
        bundle.putInt(a(11), this.f24294g);
        bundle.putInt(a(12), this.f24295h);
        bundle.putInt(a(13), this.f24296i);
        bundle.putInt(a(14), this.f24297j);
        bundle.putInt(a(15), this.f24298k);
        bundle.putBoolean(a(16), this.f24299l);
        bundle.putStringArray(a(17), (String[]) this.f24300m.toArray(new String[0]));
        bundle.putInt(a(25), this.f24301n);
        bundle.putStringArray(a(1), (String[]) this.f24302o.toArray(new String[0]));
        bundle.putInt(a(2), this.f24303p);
        bundle.putInt(a(18), this.f24304q);
        bundle.putInt(a(19), this.f24305r);
        bundle.putStringArray(a(20), (String[]) this.f24306s.toArray(new String[0]));
        bundle.putStringArray(a(3), (String[]) this.f24307t.toArray(new String[0]));
        bundle.putInt(a(4), this.f24308u);
        bundle.putInt(a(26), this.f24309v);
        bundle.putBoolean(a(5), this.f24310w);
        bundle.putBoolean(a(21), this.f24311x);
        bundle.putBoolean(a(22), this.f24312y);
        bundle.putParcelableArrayList(a(23), BundleableUtil.toBundleArrayList(this.f24313z.values()));
        bundle.putIntArray(a(24), Ints.toArray(this.A));
        return bundle;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f24314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f24318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24319f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f24320g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f24321h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24322i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f24323j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f24324k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private ImmutableList f24325l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f24326m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ImmutableList f24327n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f24328o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f24329p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f24330q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ImmutableList f24331r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private ImmutableList f24332s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f24333t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f24334u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f24335v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f24336w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f24337x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private HashMap f24338y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private HashSet f24339z;

        @Deprecated
        public a() {
            this.f24314a = Integer.MAX_VALUE;
            this.f24315b = Integer.MAX_VALUE;
            this.f24316c = Integer.MAX_VALUE;
            this.f24317d = Integer.MAX_VALUE;
            this.f24322i = Integer.MAX_VALUE;
            this.f24323j = Integer.MAX_VALUE;
            this.f24324k = true;
            this.f24325l = ImmutableList.of();
            this.f24326m = 0;
            this.f24327n = ImmutableList.of();
            this.f24328o = 0;
            this.f24329p = Integer.MAX_VALUE;
            this.f24330q = Integer.MAX_VALUE;
            this.f24331r = ImmutableList.of();
            this.f24332s = ImmutableList.of();
            this.f24333t = 0;
            this.f24334u = 0;
            this.f24335v = false;
            this.f24336w = false;
            this.f24337x = false;
            this.f24338y = new HashMap();
            this.f24339z = new HashSet();
        }

        private void A(TrackSelectionParameters trackSelectionParameters) {
            this.f24314a = trackSelectionParameters.f24289a;
            this.f24315b = trackSelectionParameters.f24290b;
            this.f24316c = trackSelectionParameters.f24291c;
            this.f24317d = trackSelectionParameters.f24292e;
            this.f24318e = trackSelectionParameters.f24293f;
            this.f24319f = trackSelectionParameters.f24294g;
            this.f24320g = trackSelectionParameters.f24295h;
            this.f24321h = trackSelectionParameters.f24296i;
            this.f24322i = trackSelectionParameters.f24297j;
            this.f24323j = trackSelectionParameters.f24298k;
            this.f24324k = trackSelectionParameters.f24299l;
            this.f24325l = trackSelectionParameters.f24300m;
            this.f24326m = trackSelectionParameters.f24301n;
            this.f24327n = trackSelectionParameters.f24302o;
            this.f24328o = trackSelectionParameters.f24303p;
            this.f24329p = trackSelectionParameters.f24304q;
            this.f24330q = trackSelectionParameters.f24305r;
            this.f24331r = trackSelectionParameters.f24306s;
            this.f24332s = trackSelectionParameters.f24307t;
            this.f24333t = trackSelectionParameters.f24308u;
            this.f24334u = trackSelectionParameters.f24309v;
            this.f24335v = trackSelectionParameters.f24310w;
            this.f24336w = trackSelectionParameters.f24311x;
            this.f24337x = trackSelectionParameters.f24312y;
            this.f24339z = new HashSet(trackSelectionParameters.A);
            this.f24338y = new HashMap(trackSelectionParameters.f24313z);
        }

        private static ImmutableList B(String[] strArr) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (String str : (String[]) Assertions.checkNotNull(strArr)) {
                aVarBuilder.add((Object) Util.normalizeLanguageCode((String) Assertions.checkNotNull(str)));
            }
            return aVarBuilder.build();
        }

        private void D(Context context) {
            CaptioningManager captioningManager;
            if ((Util.f25287a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f24333t = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f24332s = ImmutableList.of(Util.getLocaleLanguageTag(locale));
                }
            }
        }

        protected a C(TrackSelectionParameters trackSelectionParameters) {
            A(trackSelectionParameters);
            return this;
        }

        public a addOverride(w wVar) {
            this.f24338y.put(wVar.f24397a, wVar);
            return this;
        }

        public TrackSelectionParameters build() {
            return new TrackSelectionParameters(this);
        }

        public a clearOverride(z0 z0Var) {
            this.f24338y.remove(z0Var);
            return this;
        }

        public a clearOverrides() {
            this.f24338y.clear();
            return this;
        }

        public a clearOverridesOfType(int i10) {
            Iterator it = this.f24338y.values().iterator();
            while (it.hasNext()) {
                if (((w) it.next()).getType() == i10) {
                    it.remove();
                }
            }
            return this;
        }

        public a clearVideoSizeConstraints() {
            return setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public a clearViewportSizeConstraints() {
            return setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        @Deprecated
        public a setDisabledTrackTypes(Set<Integer> set) {
            this.f24339z.clear();
            this.f24339z.addAll(set);
            return this;
        }

        public a setForceHighestSupportedBitrate(boolean z10) {
            this.f24337x = z10;
            return this;
        }

        public a setForceLowestBitrate(boolean z10) {
            this.f24336w = z10;
            return this;
        }

        public a setIgnoredTextSelectionFlags(int i10) {
            this.f24334u = i10;
            return this;
        }

        public a setMaxAudioBitrate(int i10) {
            this.f24330q = i10;
            return this;
        }

        public a setMaxAudioChannelCount(int i10) {
            this.f24329p = i10;
            return this;
        }

        public a setMaxVideoBitrate(int i10) {
            this.f24317d = i10;
            return this;
        }

        public a setMaxVideoFrameRate(int i10) {
            this.f24316c = i10;
            return this;
        }

        public a setMaxVideoSize(int i10, int i11) {
            this.f24314a = i10;
            this.f24315b = i11;
            return this;
        }

        public a setMaxVideoSizeSd() {
            return setMaxVideoSize(AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD);
        }

        public a setMinVideoBitrate(int i10) {
            this.f24321h = i10;
            return this;
        }

        public a setMinVideoFrameRate(int i10) {
            this.f24320g = i10;
            return this;
        }

        public a setMinVideoSize(int i10, int i11) {
            this.f24318e = i10;
            this.f24319f = i11;
            return this;
        }

        public a setOverrideForType(w wVar) {
            clearOverridesOfType(wVar.getType());
            this.f24338y.put(wVar.f24397a, wVar);
            return this;
        }

        public a setPreferredAudioLanguage(@Nullable String str) {
            return str == null ? setPreferredAudioLanguages(new String[0]) : setPreferredAudioLanguages(str);
        }

        public a setPreferredAudioLanguages(String... strArr) {
            this.f24327n = B(strArr);
            return this;
        }

        public a setPreferredAudioMimeType(@Nullable String str) {
            return str == null ? setPreferredAudioMimeTypes(new String[0]) : setPreferredAudioMimeTypes(str);
        }

        public a setPreferredAudioMimeTypes(String... strArr) {
            this.f24331r = ImmutableList.copyOf(strArr);
            return this;
        }

        public a setPreferredAudioRoleFlags(int i10) {
            this.f24328o = i10;
            return this;
        }

        public a setPreferredTextLanguage(@Nullable String str) {
            return str == null ? setPreferredTextLanguages(new String[0]) : setPreferredTextLanguages(str);
        }

        public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            if (Util.f25287a >= 19) {
                D(context);
            }
            return this;
        }

        public a setPreferredTextLanguages(String... strArr) {
            this.f24332s = B(strArr);
            return this;
        }

        public a setPreferredTextRoleFlags(int i10) {
            this.f24333t = i10;
            return this;
        }

        public a setPreferredVideoMimeType(@Nullable String str) {
            return str == null ? setPreferredVideoMimeTypes(new String[0]) : setPreferredVideoMimeTypes(str);
        }

        public a setPreferredVideoMimeTypes(String... strArr) {
            this.f24325l = ImmutableList.copyOf(strArr);
            return this;
        }

        public a setPreferredVideoRoleFlags(int i10) {
            this.f24326m = i10;
            return this;
        }

        public a setSelectUndeterminedTextLanguage(boolean z10) {
            this.f24335v = z10;
            return this;
        }

        public a setTrackTypeDisabled(int i10, boolean z10) {
            if (z10) {
                this.f24339z.add(Integer.valueOf(i10));
            } else {
                this.f24339z.remove(Integer.valueOf(i10));
            }
            return this;
        }

        public a setViewportSize(int i10, int i11, boolean z10) {
            this.f24322i = i10;
            this.f24323j = i11;
            this.f24324k = z10;
            return this;
        }

        public a setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            Point currentDisplayModeSize = Util.getCurrentDisplayModeSize(context);
            return setViewportSize(currentDisplayModeSize.x, currentDisplayModeSize.y, z10);
        }

        public a(Context context) {
            this();
            setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            setViewportSizeToPhysicalDisplaySize(context, true);
        }

        protected a(TrackSelectionParameters trackSelectionParameters) {
            A(trackSelectionParameters);
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected a(Bundle bundle) {
            ImmutableList immutableListFromBundleList;
            String strA = TrackSelectionParameters.a(6);
            TrackSelectionParameters trackSelectionParameters = TrackSelectionParameters.B;
            this.f24314a = bundle.getInt(strA, trackSelectionParameters.f24289a);
            this.f24315b = bundle.getInt(TrackSelectionParameters.a(7), trackSelectionParameters.f24290b);
            this.f24316c = bundle.getInt(TrackSelectionParameters.a(8), trackSelectionParameters.f24291c);
            this.f24317d = bundle.getInt(TrackSelectionParameters.a(9), trackSelectionParameters.f24292e);
            this.f24318e = bundle.getInt(TrackSelectionParameters.a(10), trackSelectionParameters.f24293f);
            this.f24319f = bundle.getInt(TrackSelectionParameters.a(11), trackSelectionParameters.f24294g);
            this.f24320g = bundle.getInt(TrackSelectionParameters.a(12), trackSelectionParameters.f24295h);
            this.f24321h = bundle.getInt(TrackSelectionParameters.a(13), trackSelectionParameters.f24296i);
            this.f24322i = bundle.getInt(TrackSelectionParameters.a(14), trackSelectionParameters.f24297j);
            this.f24323j = bundle.getInt(TrackSelectionParameters.a(15), trackSelectionParameters.f24298k);
            this.f24324k = bundle.getBoolean(TrackSelectionParameters.a(16), trackSelectionParameters.f24299l);
            this.f24325l = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.a(17)), new String[0]));
            this.f24326m = bundle.getInt(TrackSelectionParameters.a(25), trackSelectionParameters.f24301n);
            this.f24327n = B((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.a(1)), new String[0]));
            this.f24328o = bundle.getInt(TrackSelectionParameters.a(2), trackSelectionParameters.f24303p);
            this.f24329p = bundle.getInt(TrackSelectionParameters.a(18), trackSelectionParameters.f24304q);
            this.f24330q = bundle.getInt(TrackSelectionParameters.a(19), trackSelectionParameters.f24305r);
            this.f24331r = ImmutableList.copyOf((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.a(20)), new String[0]));
            this.f24332s = B((String[]) MoreObjects.firstNonNull(bundle.getStringArray(TrackSelectionParameters.a(3)), new String[0]));
            this.f24333t = bundle.getInt(TrackSelectionParameters.a(4), trackSelectionParameters.f24308u);
            this.f24334u = bundle.getInt(TrackSelectionParameters.a(26), trackSelectionParameters.f24309v);
            this.f24335v = bundle.getBoolean(TrackSelectionParameters.a(5), trackSelectionParameters.f24310w);
            this.f24336w = bundle.getBoolean(TrackSelectionParameters.a(21), trackSelectionParameters.f24311x);
            this.f24337x = bundle.getBoolean(TrackSelectionParameters.a(22), trackSelectionParameters.f24312y);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(TrackSelectionParameters.a(23));
            if (parcelableArrayList == null) {
                immutableListFromBundleList = ImmutableList.of();
            } else {
                immutableListFromBundleList = BundleableUtil.fromBundleList(w.f24396c, parcelableArrayList);
            }
            this.f24338y = new HashMap();
            for (int i10 = 0; i10 < immutableListFromBundleList.size(); i10++) {
                w wVar = (w) immutableListFromBundleList.get(i10);
                this.f24338y.put(wVar.f24397a, wVar);
            }
            int[] iArr = (int[]) MoreObjects.firstNonNull(bundle.getIntArray(TrackSelectionParameters.a(24)), new int[0]);
            this.f24339z = new HashSet();
            for (int i11 : iArr) {
                this.f24339z.add(Integer.valueOf(i11));
            }
        }
    }
}

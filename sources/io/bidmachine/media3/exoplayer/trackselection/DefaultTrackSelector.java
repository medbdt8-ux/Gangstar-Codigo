package io.bidmachine.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.gms.internal.ads.i0;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.TrackSelectionOverride;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.audio.AudioManagerCompat;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.l4;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector;
import io.bidmachine.media3.exoplayer.trackselection.a;
import io.bidmachine.media3.exoplayer.trackselection.t;
import io.bidmachine.media3.exoplayer.trackselection.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultTrackSelector extends v implements RendererCapabilities.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Ordering f60829j = Ordering.from(new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.l
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.K((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f60830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f60831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.b f60832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Parameters f60833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f60834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioAttributes f60835i;

    /* JADX INFO: Access modifiers changed from: private */
    static final class AudioTrackInfo extends e implements Comparable<AudioTrackInfo> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f60836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f60837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f60838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Parameters f60839i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f60840j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f60841k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f60842l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f60843m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f60844n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f60845o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f60846p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f60847q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f60848r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f60849s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f60850t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f60851u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f60852v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f60853w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f60854x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f60855y;

        /* JADX WARN: Multi-variable type inference failed */
        public AudioTrackInfo(int i10, TrackGroup trackGroup, int i11, Parameters parameters, int i12, boolean z10, com.google.common.base.i iVar, int i13) {
            int i14;
            int iX;
            int iX2;
            super(i10, trackGroup, i11);
            this.f60839i = parameters;
            int i15 = parameters.f60868y0 ? 24 : 16;
            this.f60844n = parameters.f60864u0 && (i13 & i15) != 0;
            this.f60838h = DefaultTrackSelector.P(this.f60915e.f57298d);
            this.f60840j = RendererCapabilities.isFormatSupported(i12, false);
            int i16 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i16 >= parameters.f57726p.size()) {
                    iX = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iX = DefaultTrackSelector.x(this.f60915e, (String) parameters.f57726p.get(i16), false);
                    if (iX > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f60842l = i16;
            this.f60841k = iX;
            this.f60843m = DefaultTrackSelector.A(this.f60915e.f57300f, parameters.f57727q);
            Format format = this.f60915e;
            int i17 = format.f57300f;
            this.f60845o = i17 == 0 || (i17 & 1) != 0;
            this.f60848r = (format.f57299e & 1) != 0;
            this.f60855y = DefaultTrackSelector.E(format);
            Format format2 = this.f60915e;
            int i18 = format2.E;
            this.f60849s = i18;
            this.f60850t = format2.F;
            int i19 = format2.f57304j;
            this.f60851u = i19;
            this.f60837g = (i19 == -1 || i19 <= parameters.f57729s) && (i18 == -1 || i18 <= parameters.f57728r) && iVar.apply(format2);
            String[] systemLanguageCodes = Util.getSystemLanguageCodes();
            int i20 = 0;
            while (true) {
                if (i20 >= systemLanguageCodes.length) {
                    iX2 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    iX2 = DefaultTrackSelector.x(this.f60915e, systemLanguageCodes[i20], false);
                    if (iX2 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f60846p = i20;
            this.f60847q = iX2;
            int i21 = 0;
            while (true) {
                if (i21 < parameters.f57730t.size()) {
                    String str = this.f60915e.f57309o;
                    if (str != null && str.equals(parameters.f57730t.get(i21))) {
                        i14 = i21;
                        break;
                    }
                    i21++;
                } else {
                    break;
                }
            }
            this.f60852v = i14;
            this.f60853w = RendererCapabilities.getDecoderSupport(i12) == 128;
            this.f60854x = RendererCapabilities.getHardwareAccelerationSupport(i12) == 64;
            this.f60836f = a(i12, z10, i15);
        }

        private int a(int i10, boolean z10, int i11) {
            if (!RendererCapabilities.isFormatSupported(i10, this.f60839i.A0)) {
                return 0;
            }
            if (!this.f60837g && !this.f60839i.f60863t0) {
                return 0;
            }
            Parameters parameters = this.f60839i;
            if (parameters.f57731u.f57741a == 2 && !DefaultTrackSelector.Q(parameters, i10, this.f60915e)) {
                return 0;
            }
            if (RendererCapabilities.isFormatSupported(i10, false) && this.f60837g && this.f60915e.f57304j != -1) {
                Parameters parameters2 = this.f60839i;
                if (!parameters2.C && !parameters2.B && ((parameters2.C0 || !z10) && parameters2.f57731u.f57741a != 2 && (i10 & i11) != 0)) {
                    return 2;
                }
            }
            return 1;
        }

        public static int compareSelections(List<AudioTrackInfo> list, List<AudioTrackInfo> list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        public static ImmutableList<AudioTrackInfo> createForTrackGroup(int i10, TrackGroup trackGroup, Parameters parameters, int[] iArr, boolean z10, com.google.common.base.i iVar, int i11) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i12 = 0; i12 < trackGroup.f57687a; i12++) {
                aVarBuilder.add((Object) new AudioTrackInfo(i10, trackGroup, i12, parameters, iArr[i12], z10, iVar, i11));
            }
            return aVarBuilder.build();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f60836f;
        }

        @Override // java.lang.Comparable
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            Ordering orderingReverse = (this.f60837g && this.f60840j) ? DefaultTrackSelector.f60829j : DefaultTrackSelector.f60829j.reverse();
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.f60840j, audioTrackInfo.f60840j).compare(Integer.valueOf(this.f60842l), Integer.valueOf(audioTrackInfo.f60842l), Ordering.natural().reverse()).compare(this.f60841k, audioTrackInfo.f60841k).compare(this.f60843m, audioTrackInfo.f60843m).compareFalseFirst(this.f60848r, audioTrackInfo.f60848r).compareFalseFirst(this.f60845o, audioTrackInfo.f60845o).compare(Integer.valueOf(this.f60846p), Integer.valueOf(audioTrackInfo.f60846p), Ordering.natural().reverse()).compare(this.f60847q, audioTrackInfo.f60847q).compareFalseFirst(this.f60837g, audioTrackInfo.f60837g).compare(Integer.valueOf(this.f60852v), Integer.valueOf(audioTrackInfo.f60852v), Ordering.natural().reverse());
            if (this.f60839i.B) {
                comparisonChainCompare = comparisonChainCompare.compare(Integer.valueOf(this.f60851u), Integer.valueOf(audioTrackInfo.f60851u), DefaultTrackSelector.f60829j.reverse());
            }
            ComparisonChain comparisonChainCompare2 = comparisonChainCompare.compareFalseFirst(this.f60853w, audioTrackInfo.f60853w).compareFalseFirst(this.f60854x, audioTrackInfo.f60854x).compareFalseFirst(this.f60855y, audioTrackInfo.f60855y).compare(Integer.valueOf(this.f60849s), Integer.valueOf(audioTrackInfo.f60849s), orderingReverse).compare(Integer.valueOf(this.f60850t), Integer.valueOf(audioTrackInfo.f60850t), orderingReverse);
            if (Objects.equals(this.f60838h, audioTrackInfo.f60838h)) {
                comparisonChainCompare2 = comparisonChainCompare2.compare(Integer.valueOf(this.f60851u), Integer.valueOf(audioTrackInfo.f60851u), orderingReverse);
            }
            return comparisonChainCompare2.result();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(AudioTrackInfo audioTrackInfo) {
            int i10;
            String str;
            int i11;
            if ((this.f60839i.f60866w0 || ((i11 = this.f60915e.E) != -1 && i11 == audioTrackInfo.f60915e.E)) && (this.f60844n || ((str = this.f60915e.f57309o) != null && TextUtils.equals(str, audioTrackInfo.f60915e.f57309o)))) {
                Parameters parameters = this.f60839i;
                if ((parameters.f60865v0 || ((i10 = this.f60915e.F) != -1 && i10 == audioTrackInfo.f60915e.F)) && (parameters.f60867x0 || (this.f60853w == audioTrackInfo.f60853w && this.f60854x == audioTrackInfo.f60854x))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class ImageTrackInfo extends e implements Comparable<ImageTrackInfo> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f60856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f60857g;

        public ImageTrackInfo(int i10, TrackGroup trackGroup, int i11, Parameters parameters, int i12) {
            super(i10, trackGroup, i11);
            this.f60856f = RendererCapabilities.isFormatSupported(i12, parameters.A0) ? 1 : 0;
            this.f60857g = this.f60915e.getPixelCount();
        }

        public static int compareSelections(List<ImageTrackInfo> list, List<ImageTrackInfo> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static ImmutableList<ImageTrackInfo> createForTrackGroup(int i10, TrackGroup trackGroup, Parameters parameters, int[] iArr) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i11 = 0; i11 < trackGroup.f57687a; i11++) {
                aVarBuilder.add((Object) new ImageTrackInfo(i10, trackGroup, i11, parameters, iArr[i11]));
            }
            return aVarBuilder.build();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f60856f;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(ImageTrackInfo imageTrackInfo) {
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(ImageTrackInfo imageTrackInfo) {
            return Integer.compare(this.f60857g, imageTrackInfo.f60857g);
        }
    }

    public static final class Parameters extends TrackSelectionParameters {
        public static final Parameters G0;
        public static final Parameters H0;
        private static final String I0;
        private static final String J0;
        private static final String K0;
        private static final String L0;
        private static final String M0;
        private static final String N0;
        private static final String O0;
        private static final String P0;
        private static final String Q0;
        private static final String R0;
        private static final String S0;
        private static final String T0;
        private static final String U0;
        private static final String V0;
        private static final String W0;
        private static final String X0;
        private static final String Y0;
        private static final String Z0;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        private static final String f60858a1;
        public final boolean A0;
        public final boolean B0;
        public final boolean C0;
        public final boolean D0;
        private final SparseArray E0;
        private final SparseBooleanArray F0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f60859p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final boolean f60860q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final boolean f60861r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final boolean f60862s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final boolean f60863t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final boolean f60864u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final boolean f60865v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f60866w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f60867x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final boolean f60868y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public final boolean f60869z0;

        public static final class a extends TrackSelectionParameters.b {
            private boolean F;
            private boolean G;
            private boolean H;
            private boolean I;
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private boolean N;
            private boolean O;
            private boolean P;
            private boolean Q;
            private boolean R;
            private boolean S;
            private boolean T;
            private final SparseArray U;
            private final SparseBooleanArray V;

            private static SparseArray a0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void b0() {
                this.F = true;
                this.G = false;
                this.H = true;
                this.I = false;
                this.J = true;
                this.K = false;
                this.L = false;
                this.M = false;
                this.N = false;
                this.O = true;
                this.P = true;
                this.Q = true;
                this.R = false;
                this.S = true;
                this.T = false;
            }

            private SparseBooleanArray c0(int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i10 : iArr) {
                    sparseBooleanArray.append(i10, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void e0(Bundle bundle) {
                int[] intArray = bundle.getIntArray(Parameters.S0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Parameters.T0);
                ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.trackselection.p
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return TrackGroupArray.fromBundle((Bundle) obj);
                    }
                }, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(Parameters.U0);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : BundleCollectionUtil.fromBundleSparseArray(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.trackselection.q
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return DefaultTrackSelector.SelectionOverride.fromBundle((Bundle) obj);
                    }
                }, sparseParcelableArray);
                if (intArray == null || intArray.length != immutableListOf.size()) {
                    return;
                }
                for (int i10 = 0; i10 < intArray.length; i10++) {
                    setSelectionOverride(intArray[i10], (TrackGroupArray) immutableListOf.get(i10), (SelectionOverride) sparseArray.get(i10));
                }
            }

            @Deprecated
            public a clearSelectionOverride(int i10, TrackGroupArray trackGroupArray) {
                Map map = (Map) this.U.get(i10);
                if (map != null && map.containsKey(trackGroupArray)) {
                    map.remove(trackGroupArray);
                    if (map.isEmpty()) {
                        this.U.remove(i10);
                    }
                }
                return this;
            }

            @Deprecated
            public a clearSelectionOverrides(int i10) {
                Map map = (Map) this.U.get(i10);
                if (map != null && !map.isEmpty()) {
                    this.U.remove(i10);
                }
                return this;
            }

            protected a d0(TrackSelectionParameters trackSelectionParameters) {
                super.I(trackSelectionParameters);
                return this;
            }

            public a setAllowAudioMixedChannelCountAdaptiveness(boolean z10) {
                this.M = z10;
                return this;
            }

            public a setAllowAudioMixedDecoderSupportAdaptiveness(boolean z10) {
                this.N = z10;
                return this;
            }

            public a setAllowAudioMixedMimeTypeAdaptiveness(boolean z10) {
                this.K = z10;
                return this;
            }

            public a setAllowAudioMixedSampleRateAdaptiveness(boolean z10) {
                this.L = z10;
                return this;
            }

            public a setAllowAudioNonSeamlessAdaptiveness(boolean z10) {
                this.O = z10;
                return this;
            }

            public a setAllowInvalidateSelectionsOnRendererCapabilitiesChange(boolean z10) {
                this.T = z10;
                return this;
            }

            public a setAllowMultipleAdaptiveSelections(boolean z10) {
                this.S = z10;
                return this;
            }

            public a setAllowVideoMixedDecoderSupportAdaptiveness(boolean z10) {
                this.I = z10;
                return this;
            }

            public a setAllowVideoMixedMimeTypeAdaptiveness(boolean z10) {
                this.G = z10;
                return this;
            }

            public a setAllowVideoNonSeamlessAdaptiveness(boolean z10) {
                this.H = z10;
                return this;
            }

            public a setConstrainAudioChannelCountToDeviceCapabilities(boolean z10) {
                this.P = z10;
                return this;
            }

            @Deprecated
            public a setDisabledTextTrackSelectionFlags(int i10) {
                return setIgnoredTextSelectionFlags(i10);
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            @Deprecated
            public /* bridge */ /* synthetic */ TrackSelectionParameters.b setDisabledTrackTypes(Set set) {
                return setDisabledTrackTypes((Set<Integer>) set);
            }

            public a setExceedAudioConstraintsIfNecessary(boolean z10) {
                this.J = z10;
                return this;
            }

            public a setExceedRendererCapabilitiesIfNecessary(boolean z10) {
                this.Q = z10;
                return this;
            }

            public a setExceedVideoConstraintsIfNecessary(boolean z10) {
                this.F = z10;
                return this;
            }

            public a setRendererDisabled(int i10, boolean z10) {
                if (this.V.get(i10) == z10) {
                    return this;
                }
                if (z10) {
                    this.V.put(i10, true);
                } else {
                    this.V.delete(i10);
                }
                return this;
            }

            @Deprecated
            public a setSelectionOverride(int i10, TrackGroupArray trackGroupArray, @Nullable SelectionOverride selectionOverride) {
                Map map = (Map) this.U.get(i10);
                if (map == null) {
                    map = new HashMap();
                    this.U.put(i10, map);
                }
                if (map.containsKey(trackGroupArray) && Objects.equals(map.get(trackGroupArray), selectionOverride)) {
                    return this;
                }
                map.put(trackGroupArray, selectionOverride);
                return this;
            }

            public a setTunnelingEnabled(boolean z10) {
                this.R = z10;
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a addOverride(TrackSelectionOverride trackSelectionOverride) {
                super.addOverride(trackSelectionOverride);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public Parameters build() {
                return new Parameters(this);
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a clearOverride(TrackGroup trackGroup) {
                super.clearOverride(trackGroup);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a clearOverrides() {
                super.clearOverrides();
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a clearOverridesOfType(int i10) {
                super.clearOverridesOfType(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a clearVideoSizeConstraints() {
                super.clearVideoSizeConstraints();
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a clearViewportSizeConstraints() {
                super.clearViewportSizeConstraints();
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setAudioOffloadPreferences(TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences) {
                super.setAudioOffloadPreferences(audioOffloadPreferences);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            @Deprecated
            public a setDisabledTrackTypes(Set<Integer> set) {
                super.setDisabledTrackTypes(set);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setForceHighestSupportedBitrate(boolean z10) {
                super.setForceHighestSupportedBitrate(z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setForceLowestBitrate(boolean z10) {
                super.setForceLowestBitrate(z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setIgnoredTextSelectionFlags(int i10) {
                super.setIgnoredTextSelectionFlags(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxAudioBitrate(int i10) {
                super.setMaxAudioBitrate(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxAudioChannelCount(int i10) {
                super.setMaxAudioChannelCount(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxVideoBitrate(int i10) {
                super.setMaxVideoBitrate(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxVideoFrameRate(int i10) {
                super.setMaxVideoFrameRate(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxVideoSize(int i10, int i11) {
                super.setMaxVideoSize(i10, i11);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMaxVideoSizeSd() {
                super.setMaxVideoSizeSd();
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMinVideoBitrate(int i10) {
                super.setMinVideoBitrate(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMinVideoFrameRate(int i10) {
                super.setMinVideoFrameRate(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setMinVideoSize(int i10, int i11) {
                super.setMinVideoSize(i10, i11);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setOverrideForType(TrackSelectionOverride trackSelectionOverride) {
                super.setOverrideForType(trackSelectionOverride);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredAudioLanguage(@Nullable String str) {
                super.setPreferredAudioLanguage(str);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredAudioLanguages(String... strArr) {
                super.setPreferredAudioLanguages(strArr);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredAudioMimeType(@Nullable String str) {
                super.setPreferredAudioMimeType(str);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredAudioMimeTypes(String... strArr) {
                super.setPreferredAudioMimeTypes(strArr);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredAudioRoleFlags(int i10) {
                super.setPreferredAudioRoleFlags(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredTextLanguage(@Nullable String str) {
                super.setPreferredTextLanguage(str);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredTextLanguages(String... strArr) {
                super.setPreferredTextLanguages(strArr);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredTextRoleFlags(int i10) {
                super.setPreferredTextRoleFlags(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredVideoLanguage(@Nullable String str) {
                super.setPreferredVideoLanguage(str);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredVideoLanguages(String... strArr) {
                super.setPreferredVideoLanguages(strArr);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredVideoMimeType(@Nullable String str) {
                super.setPreferredVideoMimeType(str);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredVideoMimeTypes(String... strArr) {
                super.setPreferredVideoMimeTypes(strArr);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredVideoRoleFlags(int i10) {
                super.setPreferredVideoRoleFlags(i10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPrioritizeImageOverVideoEnabled(boolean z10) {
                super.setPrioritizeImageOverVideoEnabled(z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setSelectUndeterminedTextLanguage(boolean z10) {
                super.setSelectUndeterminedTextLanguage(z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setTrackTypeDisabled(int i10, boolean z10) {
                super.setTrackTypeDisabled(i10, z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setViewportSize(int i10, int i11, boolean z10) {
                super.setViewportSize(i10, i11, z10);
                return this;
            }

            public a() {
                this.U = new SparseArray();
                this.V = new SparseBooleanArray();
                b0();
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            public a setViewportSizeToPhysicalDisplaySize(boolean z10) {
                super.setViewportSizeToPhysicalDisplaySize(z10);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            @Deprecated
            public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
                return this;
            }

            @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
            @Deprecated
            public a setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
                super.setViewportSizeToPhysicalDisplaySize(context, z10);
                return this;
            }

            @Deprecated
            public a clearSelectionOverrides() {
                if (this.U.size() == 0) {
                    return this;
                }
                this.U.clear();
                return this;
            }

            @Deprecated
            public a(Context context) {
                this();
            }

            private a(Parameters parameters) {
                super(parameters);
                this.F = parameters.f60859p0;
                this.G = parameters.f60860q0;
                this.H = parameters.f60861r0;
                this.I = parameters.f60862s0;
                this.J = parameters.f60863t0;
                this.K = parameters.f60864u0;
                this.L = parameters.f60865v0;
                this.M = parameters.f60866w0;
                this.N = parameters.f60867x0;
                this.O = parameters.f60868y0;
                this.P = parameters.f60869z0;
                this.Q = parameters.A0;
                this.R = parameters.B0;
                this.S = parameters.C0;
                this.T = parameters.D0;
                this.U = a0(parameters.E0);
                this.V = parameters.F0.clone();
            }

            private a(Bundle bundle) {
                super(bundle);
                b0();
                Parameters parameters = Parameters.G0;
                setExceedVideoConstraintsIfNecessary(bundle.getBoolean(Parameters.I0, parameters.f60859p0));
                setAllowVideoMixedMimeTypeAdaptiveness(bundle.getBoolean(Parameters.J0, parameters.f60860q0));
                setAllowVideoNonSeamlessAdaptiveness(bundle.getBoolean(Parameters.K0, parameters.f60861r0));
                setAllowVideoMixedDecoderSupportAdaptiveness(bundle.getBoolean(Parameters.W0, parameters.f60862s0));
                setExceedAudioConstraintsIfNecessary(bundle.getBoolean(Parameters.L0, parameters.f60863t0));
                setAllowAudioMixedMimeTypeAdaptiveness(bundle.getBoolean(Parameters.M0, parameters.f60864u0));
                setAllowAudioMixedSampleRateAdaptiveness(bundle.getBoolean(Parameters.N0, parameters.f60865v0));
                setAllowAudioMixedChannelCountAdaptiveness(bundle.getBoolean(Parameters.O0, parameters.f60866w0));
                setAllowAudioMixedDecoderSupportAdaptiveness(bundle.getBoolean(Parameters.X0, parameters.f60867x0));
                setAllowAudioNonSeamlessAdaptiveness(bundle.getBoolean(Parameters.f60858a1, parameters.f60868y0));
                setConstrainAudioChannelCountToDeviceCapabilities(bundle.getBoolean(Parameters.Y0, parameters.f60869z0));
                setExceedRendererCapabilitiesIfNecessary(bundle.getBoolean(Parameters.P0, parameters.A0));
                setTunnelingEnabled(bundle.getBoolean(Parameters.Q0, parameters.B0));
                setAllowMultipleAdaptiveSelections(bundle.getBoolean(Parameters.R0, parameters.C0));
                setAllowInvalidateSelectionsOnRendererCapabilitiesChange(bundle.getBoolean(Parameters.Z0, parameters.D0));
                this.U = new SparseArray();
                e0(bundle);
                this.V = c0(bundle.getIntArray(Parameters.V0));
            }
        }

        static {
            Parameters parametersBuild = new a().build();
            G0 = parametersBuild;
            H0 = parametersBuild;
            I0 = Util.intToStringMaxRadix(1000);
            J0 = Util.intToStringMaxRadix(1001);
            K0 = Util.intToStringMaxRadix(1002);
            L0 = Util.intToStringMaxRadix(1003);
            M0 = Util.intToStringMaxRadix(1004);
            N0 = Util.intToStringMaxRadix(1005);
            O0 = Util.intToStringMaxRadix(1006);
            P0 = Util.intToStringMaxRadix(1007);
            Q0 = Util.intToStringMaxRadix(1008);
            R0 = Util.intToStringMaxRadix(1009);
            S0 = Util.intToStringMaxRadix(1010);
            T0 = Util.intToStringMaxRadix(1011);
            U0 = Util.intToStringMaxRadix(1012);
            V0 = Util.intToStringMaxRadix(1013);
            W0 = Util.intToStringMaxRadix(1014);
            X0 = Util.intToStringMaxRadix(1015);
            Y0 = Util.intToStringMaxRadix(1016);
            Z0 = Util.intToStringMaxRadix(1017);
            f60858a1 = Util.intToStringMaxRadix(1018);
        }

        private static boolean K(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean L(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !M((Map) sparseArray.valueAt(i10), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean M(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                TrackGroupArray trackGroupArray = (TrackGroupArray) entry.getKey();
                if (!map2.containsKey(trackGroupArray) || !Objects.equals(entry.getValue(), map2.get(trackGroupArray))) {
                    return false;
                }
            }
            return true;
        }

        private static int[] N(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        private static void O(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i10)).entrySet()) {
                    SelectionOverride selectionOverride = (SelectionOverride) entry.getValue();
                    if (selectionOverride != null) {
                        sparseArray2.put(arrayList2.size(), selectionOverride);
                    }
                    arrayList2.add((TrackGroupArray) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(S0, Ints.toArray(arrayList));
                bundle.putParcelableArrayList(T0, BundleCollectionUtil.toBundleArrayList(arrayList2, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.trackselection.n
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return ((TrackGroupArray) obj).toBundle();
                    }
                }));
                bundle.putSparseParcelableArray(U0, BundleCollectionUtil.toBundleSparseArray(sparseArray2, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.trackselection.o
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return ((DefaultTrackSelector.SelectionOverride) obj).toBundle();
                    }
                }));
            }
        }

        public static Parameters fromBundle(Bundle bundle) {
            return new a(bundle).build();
        }

        @Deprecated
        public static Parameters getDefaults(Context context) {
            return G0;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(parameters) && this.f60859p0 == parameters.f60859p0 && this.f60860q0 == parameters.f60860q0 && this.f60861r0 == parameters.f60861r0 && this.f60862s0 == parameters.f60862s0 && this.f60863t0 == parameters.f60863t0 && this.f60864u0 == parameters.f60864u0 && this.f60865v0 == parameters.f60865v0 && this.f60866w0 == parameters.f60866w0 && this.f60867x0 == parameters.f60867x0 && this.f60868y0 == parameters.f60868y0 && this.f60869z0 == parameters.f60869z0 && this.A0 == parameters.A0 && this.B0 == parameters.B0 && this.C0 == parameters.C0 && this.D0 == parameters.D0 && K(this.F0, parameters.F0) && L(this.E0, parameters.E0);
        }

        public boolean getRendererDisabled(int i10) {
            return this.F0.get(i10);
        }

        @Nullable
        @Deprecated
        public SelectionOverride getSelectionOverride(int i10, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.E0.get(i10);
            if (map != null) {
                return (SelectionOverride) map.get(trackGroupArray);
            }
            return null;
        }

        @Deprecated
        public boolean hasSelectionOverride(int i10, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.E0.get(i10);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f60859p0 ? 1 : 0)) * 31) + (this.f60860q0 ? 1 : 0)) * 31) + (this.f60861r0 ? 1 : 0)) * 31) + (this.f60862s0 ? 1 : 0)) * 31) + (this.f60863t0 ? 1 : 0)) * 31) + (this.f60864u0 ? 1 : 0)) * 31) + (this.f60865v0 ? 1 : 0)) * 31) + (this.f60866w0 ? 1 : 0)) * 31) + (this.f60867x0 ? 1 : 0)) * 31) + (this.f60868y0 ? 1 : 0)) * 31) + (this.f60869z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0);
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(I0, this.f60859p0);
            bundle.putBoolean(J0, this.f60860q0);
            bundle.putBoolean(K0, this.f60861r0);
            bundle.putBoolean(W0, this.f60862s0);
            bundle.putBoolean(L0, this.f60863t0);
            bundle.putBoolean(M0, this.f60864u0);
            bundle.putBoolean(N0, this.f60865v0);
            bundle.putBoolean(O0, this.f60866w0);
            bundle.putBoolean(X0, this.f60867x0);
            bundle.putBoolean(f60858a1, this.f60868y0);
            bundle.putBoolean(Y0, this.f60869z0);
            bundle.putBoolean(P0, this.A0);
            bundle.putBoolean(Q0, this.B0);
            bundle.putBoolean(R0, this.C0);
            bundle.putBoolean(Z0, this.D0);
            O(bundle, this.E0);
            bundle.putIntArray(V0, N(this.F0));
            return bundle;
        }

        private Parameters(a aVar) {
            super(aVar);
            this.f60859p0 = aVar.F;
            this.f60860q0 = aVar.G;
            this.f60861r0 = aVar.H;
            this.f60862s0 = aVar.I;
            this.f60863t0 = aVar.J;
            this.f60864u0 = aVar.K;
            this.f60865v0 = aVar.L;
            this.f60866w0 = aVar.M;
            this.f60867x0 = aVar.N;
            this.f60868y0 = aVar.O;
            this.f60869z0 = aVar.P;
            this.A0 = aVar.Q;
            this.B0 = aVar.R;
            this.C0 = aVar.S;
            this.D0 = aVar.T;
            this.E0 = aVar.U;
            this.F0 = aVar.V;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters
        public a buildUpon() {
            return new a();
        }
    }

    public static final class SelectionOverride {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f60870e = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f60871f = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f60872g = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f60874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f60876d;

        public SelectionOverride(int i10, int... iArr) {
            this(i10, iArr, 0);
        }

        public static SelectionOverride fromBundle(Bundle bundle) {
            int i10 = bundle.getInt(f60870e, -1);
            int[] intArray = bundle.getIntArray(f60871f);
            int i11 = bundle.getInt(f60872g, -1);
            Assertions.checkArgument(i10 >= 0 && i11 >= 0);
            Assertions.checkNotNull(intArray);
            return new SelectionOverride(i10, intArray, i11);
        }

        public boolean containsTrack(int i10) {
            for (int i11 : this.f60874b) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f60873a == selectionOverride.f60873a && Arrays.equals(this.f60874b, selectionOverride.f60874b) && this.f60876d == selectionOverride.f60876d;
        }

        public int hashCode() {
            return (((this.f60873a * 31) + Arrays.hashCode(this.f60874b)) * 31) + this.f60876d;
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f60870e, this.f60873a);
            bundle.putIntArray(f60871f, this.f60874b);
            bundle.putInt(f60872g, this.f60876d);
            return bundle;
        }

        public SelectionOverride(int i10, int[] iArr, int i11) {
            this.f60873a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f60874b = iArrCopyOf;
            this.f60875c = iArr.length;
            this.f60876d = i11;
            Arrays.sort(iArrCopyOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class TextTrackInfo extends e implements Comparable<TextTrackInfo> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f60877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f60878g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f60879h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f60880i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f60881j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f60882k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f60883l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f60884m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f60885n;

        /* JADX WARN: Multi-variable type inference failed */
        public TextTrackInfo(int i10, TrackGroup trackGroup, int i11, Parameters parameters, int i12, @Nullable String str, @Nullable String str2) {
            int iX;
            super(i10, trackGroup, i11);
            int i13 = 0;
            this.f60878g = RendererCapabilities.isFormatSupported(i12, false);
            int i14 = this.f60915e.f57299e & (~parameters.f57735y);
            this.f60879h = (i14 & 1) != 0;
            this.f60880i = (i14 & 2) != 0;
            ImmutableList immutableListOf = str2 != null ? ImmutableList.of(str2) : parameters.f57732v.isEmpty() ? ImmutableList.of("") : parameters.f57732v;
            int i15 = 0;
            while (true) {
                if (i15 >= immutableListOf.size()) {
                    i15 = Integer.MAX_VALUE;
                    iX = 0;
                    break;
                } else {
                    iX = DefaultTrackSelector.x(this.f60915e, (String) immutableListOf.get(i15), parameters.f57736z);
                    if (iX > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f60881j = i15;
            this.f60882k = iX;
            int iA = DefaultTrackSelector.A(this.f60915e.f57300f, str2 != null ? 1088 : parameters.f57733w);
            this.f60883l = iA;
            this.f60885n = (1088 & this.f60915e.f57300f) != 0;
            int iX2 = DefaultTrackSelector.x(this.f60915e, str, DefaultTrackSelector.P(str) == null);
            this.f60884m = iX2;
            boolean z10 = iX > 0 || (parameters.f57732v.isEmpty() && iA > 0) || this.f60879h || (this.f60880i && iX2 > 0);
            if (RendererCapabilities.isFormatSupported(i12, parameters.A0) && z10) {
                i13 = 1;
            }
            this.f60877f = i13;
        }

        public static int compareSelections(List<TextTrackInfo> list, List<TextTrackInfo> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static ImmutableList<TextTrackInfo> createForTrackGroup(int i10, TrackGroup trackGroup, Parameters parameters, int[] iArr, @Nullable String str, @Nullable String str2) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i11 = 0; i11 < trackGroup.f57687a; i11++) {
                aVarBuilder.add((Object) new TextTrackInfo(i10, trackGroup, i11, parameters, iArr[i11], str, str2));
            }
            return aVarBuilder.build();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f60877f;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(TextTrackInfo textTrackInfo) {
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.f60878g, textTrackInfo.f60878g).compare(Integer.valueOf(this.f60881j), Integer.valueOf(textTrackInfo.f60881j), Ordering.natural().reverse()).compare(this.f60882k, textTrackInfo.f60882k).compare(this.f60883l, textTrackInfo.f60883l).compareFalseFirst(this.f60879h, textTrackInfo.f60879h).compare(Boolean.valueOf(this.f60880i), Boolean.valueOf(textTrackInfo.f60880i), this.f60882k == 0 ? Ordering.natural() : Ordering.natural().reverse()).compare(this.f60884m, textTrackInfo.f60884m);
            if (this.f60883l == 0) {
                comparisonChainCompare = comparisonChainCompare.compareTrueFirst(this.f60885n, textTrackInfo.f60885n);
            }
            return comparisonChainCompare.result();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class VideoTrackInfo extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f60886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Parameters f60887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f60888h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f60889i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f60890j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f60891k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f60892l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f60893m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final int f60894n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f60895o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f60896p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f60897q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f60898r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final boolean f60899s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f60900t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f60901u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f60902v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final int f60903w;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public VideoTrackInfo(int r5, io.bidmachine.media3.common.TrackGroup r6, int r7, io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.Parameters r8, int r9, @androidx.annotation.Nullable java.lang.String r10, int r11, boolean r12) {
            /*
                Method dump skipped, instruction units count: 317
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.VideoTrackInfo.<init>(int, io.bidmachine.media3.common.TrackGroup, int, io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters, int, java.lang.String, int, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int c(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain comparisonChainCompareFalseFirst = ComparisonChain.start().compareFalseFirst(videoTrackInfo.f60889i, videoTrackInfo2.f60889i).compare(Integer.valueOf(videoTrackInfo.f60894n), Integer.valueOf(videoTrackInfo2.f60894n), Ordering.natural().reverse()).compare(videoTrackInfo.f60895o, videoTrackInfo2.f60895o).compare(videoTrackInfo.f60896p, videoTrackInfo2.f60896p).compareFalseFirst(videoTrackInfo.f60897q, videoTrackInfo2.f60897q).compare(videoTrackInfo.f60898r, videoTrackInfo2.f60898r).compareFalseFirst(videoTrackInfo.f60890j, videoTrackInfo2.f60890j).compareFalseFirst(videoTrackInfo.f60886f, videoTrackInfo2.f60886f).compareFalseFirst(videoTrackInfo.f60888h, videoTrackInfo2.f60888h).compare(Integer.valueOf(videoTrackInfo.f60893m), Integer.valueOf(videoTrackInfo2.f60893m), Ordering.natural().reverse()).compareFalseFirst(videoTrackInfo.f60901u, videoTrackInfo2.f60901u).compareFalseFirst(videoTrackInfo.f60902v, videoTrackInfo2.f60902v);
            if (videoTrackInfo.f60901u && videoTrackInfo.f60902v) {
                comparisonChainCompareFalseFirst = comparisonChainCompareFalseFirst.compare(videoTrackInfo.f60903w, videoTrackInfo2.f60903w);
            }
            return comparisonChainCompareFalseFirst.result();
        }

        public static int compareSelections(List<VideoTrackInfo> list, List<VideoTrackInfo> list2) {
            return ComparisonChain.start().compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.r
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).compare(list.size(), list2.size()).compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.s
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.s
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.s
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).result();
        }

        public static ImmutableList<VideoTrackInfo> createForTrackGroup(int i10, TrackGroup trackGroup, Parameters parameters, int[] iArr, @Nullable String str, int i11, @Nullable Point point) {
            int iY = DefaultTrackSelector.y(trackGroup, point != null ? point.x : parameters.f57719i, point != null ? point.y : parameters.f57720j, parameters.f57722l);
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i12 = 0; i12 < trackGroup.f57687a; i12++) {
                int pixelCount = trackGroup.getFormat(i12).getPixelCount();
                aVarBuilder.add((Object) new VideoTrackInfo(i10, trackGroup, i12, parameters, iArr[i12], str, i11, iY == Integer.MAX_VALUE || (pixelCount != -1 && pixelCount <= iY)));
            }
            return aVarBuilder.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            Ordering orderingReverse = (videoTrackInfo.f60886f && videoTrackInfo.f60889i) ? DefaultTrackSelector.f60829j : DefaultTrackSelector.f60829j.reverse();
            ComparisonChain comparisonChainStart = ComparisonChain.start();
            if (videoTrackInfo.f60887g.B) {
                comparisonChainStart = comparisonChainStart.compare(Integer.valueOf(videoTrackInfo.f60891k), Integer.valueOf(videoTrackInfo2.f60891k), DefaultTrackSelector.f60829j.reverse());
            }
            return comparisonChainStart.compare(Integer.valueOf(videoTrackInfo.f60892l), Integer.valueOf(videoTrackInfo2.f60892l), orderingReverse).compare(Integer.valueOf(videoTrackInfo.f60891k), Integer.valueOf(videoTrackInfo2.f60891k), orderingReverse).result();
        }

        private int e(int i10, int i11) {
            if ((this.f60915e.f57300f & 16384) != 0 || !RendererCapabilities.isFormatSupported(i10, this.f60887g.A0)) {
                return 0;
            }
            if (!this.f60886f && !this.f60887g.f60859p0) {
                return 0;
            }
            if (RendererCapabilities.isFormatSupported(i10, false) && this.f60888h && this.f60886f && this.f60915e.f57304j != -1) {
                Parameters parameters = this.f60887g;
                if (!parameters.C && !parameters.B && (i10 & i11) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f60900t;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(VideoTrackInfo videoTrackInfo) {
            return (this.f60899s || Objects.equals(this.f60915e.f57309o, videoTrackInfo.f60915e.f57309o)) && (this.f60887g.f60862s0 || (this.f60901u == videoTrackInfo.f60901u && this.f60902v == videoTrackInfo.f60902v));
        }
    }

    private static final class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f60904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f60905b;

        public b(Format format, int i10) {
            this.f60904a = (format.f57299e & 1) != 0;
            this.f60905b = RendererCapabilities.isFormatSupported(i10, false);
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            return ComparisonChain.start().compareFalseFirst(this.f60905b, bVar.f60905b).compareFalseFirst(this.f60904a, bVar.f60904a).result();
        }
    }

    public static final class c extends TrackSelectionParameters.b {
        private final Parameters.a F;

        public c() {
            this.F = new Parameters.a();
        }

        @Deprecated
        public c clearSelectionOverride(int i10, TrackGroupArray trackGroupArray) {
            this.F.clearSelectionOverride(i10, trackGroupArray);
            return this;
        }

        @Deprecated
        public c clearSelectionOverrides(int i10) {
            this.F.clearSelectionOverrides(i10);
            return this;
        }

        public c setAllowAudioMixedChannelCountAdaptiveness(boolean z10) {
            this.F.setAllowAudioMixedChannelCountAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedDecoderSupportAdaptiveness(boolean z10) {
            this.F.setAllowAudioMixedDecoderSupportAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedMimeTypeAdaptiveness(boolean z10) {
            this.F.setAllowAudioMixedMimeTypeAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedSampleRateAdaptiveness(boolean z10) {
            this.F.setAllowAudioMixedSampleRateAdaptiveness(z10);
            return this;
        }

        public c setAllowMultipleAdaptiveSelections(boolean z10) {
            this.F.setAllowMultipleAdaptiveSelections(z10);
            return this;
        }

        public c setAllowVideoMixedDecoderSupportAdaptiveness(boolean z10) {
            this.F.setAllowVideoMixedDecoderSupportAdaptiveness(z10);
            return this;
        }

        public c setAllowVideoMixedMimeTypeAdaptiveness(boolean z10) {
            this.F.setAllowVideoMixedMimeTypeAdaptiveness(z10);
            return this;
        }

        public c setAllowVideoNonSeamlessAdaptiveness(boolean z10) {
            this.F.setAllowVideoNonSeamlessAdaptiveness(z10);
            return this;
        }

        @Deprecated
        public c setDisabledTextTrackSelectionFlags(int i10) {
            this.F.setDisabledTextTrackSelectionFlags(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        @Deprecated
        public /* bridge */ /* synthetic */ TrackSelectionParameters.b setDisabledTrackTypes(Set set) {
            return setDisabledTrackTypes((Set<Integer>) set);
        }

        public c setExceedAudioConstraintsIfNecessary(boolean z10) {
            this.F.setExceedAudioConstraintsIfNecessary(z10);
            return this;
        }

        public c setExceedRendererCapabilitiesIfNecessary(boolean z10) {
            this.F.setExceedRendererCapabilitiesIfNecessary(z10);
            return this;
        }

        public c setExceedVideoConstraintsIfNecessary(boolean z10) {
            this.F.setExceedVideoConstraintsIfNecessary(z10);
            return this;
        }

        public c setRendererDisabled(int i10, boolean z10) {
            this.F.setRendererDisabled(i10, z10);
            return this;
        }

        @Deprecated
        public c setSelectionOverride(int i10, TrackGroupArray trackGroupArray, @Nullable SelectionOverride selectionOverride) {
            this.F.setSelectionOverride(i10, trackGroupArray, selectionOverride);
            return this;
        }

        public c setTunnelingEnabled(boolean z10) {
            this.F.setTunnelingEnabled(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c addOverride(TrackSelectionOverride trackSelectionOverride) {
            this.F.addOverride(trackSelectionOverride);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public Parameters build() {
            return this.F.build();
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c clearOverride(TrackGroup trackGroup) {
            this.F.clearOverride(trackGroup);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c clearOverrides() {
            this.F.clearOverrides();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c clearOverridesOfType(int i10) {
            this.F.clearOverridesOfType(i10);
            return this;
        }

        @Deprecated
        public c clearSelectionOverrides() {
            this.F.clearSelectionOverrides();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c clearVideoSizeConstraints() {
            this.F.clearVideoSizeConstraints();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c clearViewportSizeConstraints() {
            this.F.clearViewportSizeConstraints();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setAudioOffloadPreferences(TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences) {
            this.F.setAudioOffloadPreferences(audioOffloadPreferences);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        @Deprecated
        public c setDisabledTrackTypes(Set<Integer> set) {
            this.F.setDisabledTrackTypes(set);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setForceHighestSupportedBitrate(boolean z10) {
            this.F.setForceHighestSupportedBitrate(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setForceLowestBitrate(boolean z10) {
            this.F.setForceLowestBitrate(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setIgnoredTextSelectionFlags(int i10) {
            this.F.setIgnoredTextSelectionFlags(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxAudioBitrate(int i10) {
            this.F.setMaxAudioBitrate(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxAudioChannelCount(int i10) {
            this.F.setMaxAudioChannelCount(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxVideoBitrate(int i10) {
            this.F.setMaxVideoBitrate(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxVideoFrameRate(int i10) {
            this.F.setMaxVideoFrameRate(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxVideoSize(int i10, int i11) {
            this.F.setMaxVideoSize(i10, i11);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMaxVideoSizeSd() {
            this.F.setMaxVideoSizeSd();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMinVideoBitrate(int i10) {
            this.F.setMinVideoBitrate(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMinVideoFrameRate(int i10) {
            this.F.setMinVideoFrameRate(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setMinVideoSize(int i10, int i11) {
            this.F.setMinVideoSize(i10, i11);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setOverrideForType(TrackSelectionOverride trackSelectionOverride) {
            this.F.setOverrideForType(trackSelectionOverride);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredAudioLanguage(@Nullable String str) {
            this.F.setPreferredAudioLanguage(str);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredAudioLanguages(String... strArr) {
            this.F.setPreferredAudioLanguages(strArr);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredAudioMimeType(@Nullable String str) {
            this.F.setPreferredAudioMimeType(str);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredAudioMimeTypes(String... strArr) {
            this.F.setPreferredAudioMimeTypes(strArr);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredAudioRoleFlags(int i10) {
            this.F.setPreferredAudioRoleFlags(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredTextLanguage(@Nullable String str) {
            this.F.setPreferredTextLanguage(str);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredTextLanguages(String... strArr) {
            this.F.setPreferredTextLanguages(strArr);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredTextRoleFlags(int i10) {
            this.F.setPreferredTextRoleFlags(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredVideoLanguage(@Nullable String str) {
            super.setPreferredVideoLanguage(str);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredVideoLanguages(String... strArr) {
            super.setPreferredVideoLanguages(strArr);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredVideoMimeType(@Nullable String str) {
            this.F.setPreferredVideoMimeType(str);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredVideoMimeTypes(String... strArr) {
            this.F.setPreferredVideoMimeTypes(strArr);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredVideoRoleFlags(int i10) {
            this.F.setPreferredVideoRoleFlags(i10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPrioritizeImageOverVideoEnabled(boolean z10) {
            this.F.setPrioritizeImageOverVideoEnabled(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setSelectUndeterminedTextLanguage(boolean z10) {
            this.F.setSelectUndeterminedTextLanguage(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setTrackTypeDisabled(int i10, boolean z10) {
            this.F.setTrackTypeDisabled(i10, z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setViewportSize(int i10, int i11, boolean z10) {
            this.F.setViewportSize(i10, i11, z10);
            return this;
        }

        public c(Context context) {
            this.F = new Parameters.a(context);
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings() {
            this.F.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setViewportSizeToPhysicalDisplaySize(boolean z10) {
            this.F.setViewportSizeToPhysicalDisplaySize(z10);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            this.F.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            return this;
        }

        @Override // io.bidmachine.media3.common.TrackSelectionParameters.b
        public c setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            this.F.setViewportSizeToPhysicalDisplaySize(context, z10);
            return this;
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f60906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f60907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f60908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Spatializer$OnSpatializerStateChangedListener f60909d;

        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultTrackSelector f60910a;

            a(DefaultTrackSelector defaultTrackSelector) {
                this.f60910a = defaultTrackSelector;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f60910a.N();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f60910a.N();
            }
        }

        public d(@Nullable Context context, DefaultTrackSelector defaultTrackSelector) {
            AudioManager audioManager = context == null ? null : AudioManagerCompat.getAudioManager(context);
            if (audioManager == null || Util.isTv((Context) Assertions.checkNotNull(context))) {
                this.f60906a = null;
                this.f60907b = false;
                this.f60908c = null;
                this.f60909d = null;
                return;
            }
            Spatializer spatializer = audioManager.getSpatializer();
            this.f60906a = spatializer;
            this.f60907b = spatializer.getImmersiveAudioLevel() != 0;
            a aVar = new a(defaultTrackSelector);
            this.f60909d = aVar;
            Handler handler = new Handler((Looper) Assertions.checkStateNotNull(Looper.myLooper()));
            this.f60908c = handler;
            Objects.requireNonNull(handler);
            spatializer.addOnSpatializerStateChangedListener(new androidx.emoji2.text.a(handler), aVar);
        }

        public boolean canBeSpatialized(AudioAttributes audioAttributes, Format format) {
            int i10;
            if (Objects.equals(format.f57309o, "audio/eac3-joc")) {
                i10 = format.E;
                if (i10 == 16) {
                    i10 = 12;
                }
            } else if (Objects.equals(format.f57309o, "audio/iamf")) {
                i10 = format.E;
                if (i10 == -1) {
                    i10 = 6;
                }
            } else if (Objects.equals(format.f57309o, MimeTypes.AUDIO_AC4)) {
                i10 = format.E;
                if (i10 == 18 || i10 == 21) {
                    i10 = 24;
                }
            } else {
                i10 = format.E;
            }
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i10);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(audioTrackChannelConfig);
            int i11 = format.F;
            if (i11 != -1) {
                channelMask.setSampleRate(i11);
            }
            return i0.a(Assertions.checkNotNull(this.f60906a)).canBeSpatialized(audioAttributes.getAudioAttributesV21().f57214a, channelMask.build());
        }

        public boolean isAvailable() {
            return i0.a(Assertions.checkNotNull(this.f60906a)).isAvailable();
        }

        public boolean isEnabled() {
            return i0.a(Assertions.checkNotNull(this.f60906a)).isEnabled();
        }

        public boolean isSpatializationSupported() {
            return this.f60907b;
        }

        public void release() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
            Spatializer spatializer = this.f60906a;
            if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f60909d) == null || this.f60908c == null) {
                return;
            }
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            this.f60908c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TrackGroup f60913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60914c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Format f60915e;

        public interface a {
            List<e> create(int i10, TrackGroup trackGroup, int[] iArr);
        }

        public e(int i10, TrackGroup trackGroup, int i11) {
            this.f60912a = i10;
            this.f60913b = trackGroup;
            this.f60914c = i11;
            this.f60915e = trackGroup.getFormat(i11);
        }

        public abstract int getSelectionEligibility();

        public abstract boolean isCompatibleForAdaptationWith(e eVar);
    }

    public DefaultTrackSelector(Context context) {
        this(context, new a.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int A(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int B(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean F(Format format, Parameters parameters) {
        int i10;
        d dVar;
        d dVar2;
        return !parameters.f60869z0 || (i10 = format.E) == -1 || i10 <= 2 || (D(format) && (Util.f58026a < 32 || (dVar2 = this.f60834h) == null || !dVar2.isSpatializationSupported())) || (Util.f58026a >= 32 && (dVar = this.f60834h) != null && dVar.isSpatializationSupported() && this.f60834h.isAvailable() && this.f60834h.isEnabled() && this.f60834h.canBeSpatialized(this.f60835i, format));
    }

    private static boolean D(Format format) {
        String str = format.f57309o;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean E(Format format) {
        String str = format.f57309o;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List G(final Parameters parameters, boolean z10, int[] iArr, int i10, TrackGroup trackGroup, int[] iArr2) {
        return AudioTrackInfo.createForTrackGroup(i10, trackGroup, parameters, iArr2, z10, new com.google.common.base.i() { // from class: io.bidmachine.media3.exoplayer.trackselection.m
            @Override // com.google.common.base.i
            public final boolean apply(Object obj) {
                return this.f60962a.F(parameters, (Format) obj);
            }
        }, iArr[i10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List H(Parameters parameters, int i10, TrackGroup trackGroup, int[] iArr) {
        return ImageTrackInfo.createForTrackGroup(i10, trackGroup, parameters, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List I(Parameters parameters, String str, String str2, int i10, TrackGroup trackGroup, int[] iArr) {
        return TextTrackInfo.createForTrackGroup(i10, trackGroup, parameters, iArr, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List J(Parameters parameters, String str, int[] iArr, Point point, int i10, TrackGroup trackGroup, int[] iArr2) {
        return VideoTrackInfo.createForTrackGroup(i10, trackGroup, parameters, iArr2, str, iArr[i10], point);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int K(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    private static void L(Parameters parameters, v.a aVar, int[][][] iArr, l4[] l4VarArr, t[] tVarArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.getRendererCount(); i12++) {
            int rendererType = aVar.getRendererType(i12);
            t tVar = tVarArr[i12];
            if (rendererType != 1 && tVar != null) {
                return;
            }
            if (rendererType == 1 && tVar != null && tVar.length() == 1) {
                if (Q(parameters, iArr[i12][aVar.getTrackGroups(i12).indexOf(tVar.getTrackGroup())][tVar.getIndexInTrackGroup(0)], tVar.getSelectedFormat())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = parameters.f57731u.f57742b ? 1 : 2;
            l4 l4Var = l4VarArr[i10];
            if (l4Var != null && l4Var.f59964b) {
                z10 = true;
            }
            l4VarArr[i10] = new l4(i13, z10);
        }
    }

    private static void M(v.a aVar, int[][][] iArr, l4[] l4VarArr, t[] tVarArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < aVar.getRendererCount(); i12++) {
            int rendererType = aVar.getRendererType(i12);
            t tVar = tVarArr[i12];
            if ((rendererType == 1 || rendererType == 2) && tVar != null && R(iArr[i12], aVar.getTrackGroups(i12), tVar)) {
                if (rendererType == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
        }
        z10 = true;
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            l4 l4Var = new l4(0, true);
            l4VarArr[i11] = l4Var;
            l4VarArr[i10] = l4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        boolean z10;
        d dVar;
        synchronized (this.f60830d) {
            try {
                z10 = this.f60833g.f60869z0 && Util.f58026a >= 32 && (dVar = this.f60834h) != null && dVar.isSpatializationSupported();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            b();
        }
    }

    private void O(j4 j4Var) {
        boolean z10;
        synchronized (this.f60830d) {
            z10 = this.f60833g.D0;
        }
        if (z10) {
            c(j4Var);
        }
    }

    protected static String P(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Q(Parameters parameters, int i10, Format format) {
        if (RendererCapabilities.getAudioOffloadSupport(i10) == 0) {
            return false;
        }
        if (parameters.f57731u.f57743c && (RendererCapabilities.getAudioOffloadSupport(i10) & 2048) == 0) {
            return false;
        }
        if (parameters.f57731u.f57742b) {
            return !(format.H != 0 || format.I != 0) || ((RendererCapabilities.getAudioOffloadSupport(i10) & 1024) != 0);
        }
        return true;
    }

    private static boolean R(int[][] iArr, TrackGroupArray trackGroupArray, t tVar) {
        if (tVar == null) {
            return false;
        }
        int iIndexOf = trackGroupArray.indexOf(tVar.getTrackGroup());
        for (int i10 = 0; i10 < tVar.length(); i10++) {
            if (RendererCapabilities.getTunnelingSupport(iArr[iIndexOf][tVar.getIndexInTrackGroup(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private Pair X(int i10, v.a aVar, int[][][] iArr, e.a aVar2, Comparator comparator) {
        int i11;
        RandomAccess randomAccessOf;
        v.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int rendererCount = aVar.getRendererCount();
        int i12 = 0;
        while (i12 < rendererCount) {
            if (i10 == aVar3.getRendererType(i12)) {
                TrackGroupArray trackGroups = aVar3.getTrackGroups(i12);
                for (int i13 = 0; i13 < trackGroups.f60510a; i13++) {
                    TrackGroup trackGroup = trackGroups.get(i13);
                    List<e> listCreate = aVar2.create(i12, trackGroup, iArr[i12][i13]);
                    boolean[] zArr = new boolean[trackGroup.f57687a];
                    int i14 = 0;
                    while (i14 < trackGroup.f57687a) {
                        e eVar = listCreate.get(i14);
                        int selectionEligibility = eVar.getSelectionEligibility();
                        if (zArr[i14] || selectionEligibility == 0) {
                            i11 = rendererCount;
                        } else {
                            if (selectionEligibility == 1) {
                                randomAccessOf = ImmutableList.of(eVar);
                                i11 = rendererCount;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(eVar);
                                int i15 = i14 + 1;
                                while (i15 < trackGroup.f57687a) {
                                    e eVar2 = listCreate.get(i15);
                                    int i16 = rendererCount;
                                    if (eVar2.getSelectionEligibility() == 2 && eVar.isCompatibleForAdaptationWith(eVar2)) {
                                        arrayList2.add(eVar2);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    rendererCount = i16;
                                }
                                i11 = rendererCount;
                                randomAccessOf = arrayList2;
                            }
                            arrayList.add(randomAccessOf);
                        }
                        i14++;
                        rendererCount = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            rendererCount = rendererCount;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((e) list.get(i17)).f60914c;
        }
        e eVar3 = (e) list.get(0);
        return Pair.create(new t.a(eVar3.f60913b, iArr2), Integer.valueOf(eVar3.f60912a));
    }

    private void Z(Parameters parameters) {
        boolean zEquals;
        Assertions.checkNotNull(parameters);
        synchronized (this.f60830d) {
            zEquals = this.f60833g.equals(parameters);
            this.f60833g = parameters;
        }
        if (zEquals) {
            return;
        }
        if (parameters.f60869z0 && this.f60831e == null) {
            Log.w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        b();
    }

    private static void u(v.a aVar, Parameters parameters, t.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            TrackGroupArray trackGroups = aVar.getTrackGroups(i10);
            if (parameters.hasSelectionOverride(i10, trackGroups)) {
                SelectionOverride selectionOverride = parameters.getSelectionOverride(i10, trackGroups);
                aVarArr[i10] = (selectionOverride == null || selectionOverride.f60874b.length == 0) ? null : new t.a(trackGroups.get(selectionOverride.f60873a), selectionOverride.f60874b, selectionOverride.f60876d);
            }
        }
    }

    private static void v(v.a aVar, TrackSelectionParameters trackSelectionParameters, t.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            w(aVar.getTrackGroups(i10), trackSelectionParameters, map);
        }
        w(aVar.getUnmappedTrackGroups(), trackSelectionParameters, map);
        for (int i11 = 0; i11 < rendererCount; i11++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(aVar.getRendererType(i11)));
            if (trackSelectionOverride != null) {
                aVarArr[i11] = (trackSelectionOverride.f57695b.isEmpty() || aVar.getTrackGroups(i11).indexOf(trackSelectionOverride.f57694a) == -1) ? null : new t.a(trackSelectionOverride.f57694a, Ints.toArray(trackSelectionOverride.f57695b));
            }
        }
    }

    private static void w(TrackGroupArray trackGroupArray, TrackSelectionParameters trackSelectionParameters, Map map) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i10 = 0; i10 < trackGroupArray.f60510a; i10++) {
            TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) trackSelectionParameters.D.get(trackGroupArray.get(i10));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(trackSelectionOverride2.getType()))) == null || (trackSelectionOverride.f57695b.isEmpty() && !trackSelectionOverride2.f57695b.isEmpty()))) {
                map.put(Integer.valueOf(trackSelectionOverride2.getType()), trackSelectionOverride2);
            }
        }
    }

    protected static int x(Format format, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f57298d)) {
            return 4;
        }
        String strP = P(str);
        String strP2 = P(format.f57298d);
        if (strP2 == null || strP == null) {
            return (z10 && strP2 == null) ? 1 : 0;
        }
        if (strP2.startsWith(strP) || strP.startsWith(strP2)) {
            return 3;
        }
        return Util.splitAtFirst(strP2, "-")[0].equals(Util.splitAtFirst(strP, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int y(TrackGroup trackGroup, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < trackGroup.f57687a; i14++) {
                Format format = trackGroup.getFormat(i14);
                int i15 = format.f57316v;
                if (i15 > 0 && (i12 = format.f57317w) > 0) {
                    Point maxVideoSizeInViewport = TrackSelectionUtil.getMaxVideoSizeInViewport(z10, i10, i11, i15, i12);
                    int i16 = format.f57316v;
                    int i17 = format.f57317w;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (maxVideoSizeInViewport.x * 0.98f)) && i17 >= ((int) (maxVideoSizeInViewport.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    private static String z(Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return Util.getLocaleLanguageTag(locale);
    }

    protected t.a[] S(v.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) {
        String str;
        int rendererCount = aVar.getRendererCount();
        t.a[] aVarArr = new t.a[rendererCount];
        Pair pairT = T(aVar, iArr, iArr2, parameters);
        if (pairT != null) {
            aVarArr[((Integer) pairT.second).intValue()] = (t.a) pairT.first;
        }
        if (pairT == null) {
            str = null;
        } else {
            Object obj = pairT.first;
            str = ((t.a) obj).f60964a.getFormat(((t.a) obj).f60965b[0]).f57298d;
        }
        Pair pairY = Y(aVar, iArr, iArr2, parameters, str);
        Pair pairU = (parameters.A || pairY == null) ? U(aVar, iArr, parameters) : null;
        if (pairU != null) {
            aVarArr[((Integer) pairU.second).intValue()] = (t.a) pairU.first;
        } else if (pairY != null) {
            aVarArr[((Integer) pairY.second).intValue()] = (t.a) pairY.first;
        }
        Pair pairW = W(aVar, iArr, parameters, str);
        if (pairW != null) {
            aVarArr[((Integer) pairW.second).intValue()] = (t.a) pairW.first;
        }
        for (int i10 = 0; i10 < rendererCount; i10++) {
            int rendererType = aVar.getRendererType(i10);
            if (rendererType != 2 && rendererType != 1 && rendererType != 3 && rendererType != 4) {
                aVarArr[i10] = V(rendererType, aVar.getTrackGroups(i10), iArr[i10], parameters);
            }
        }
        return aVarArr;
    }

    protected Pair T(v.a aVar, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        final boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < aVar.getRendererCount()) {
                if (2 == aVar.getRendererType(i10) && aVar.getTrackGroups(i10).f60510a > 0) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        return X(1, aVar, iArr, new e.a() { // from class: io.bidmachine.media3.exoplayer.trackselection.h
            @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e.a
            public final List create(int i11, TrackGroup trackGroup, int[] iArr3) {
                return this.f60957a.G(parameters, z10, iArr2, i11, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.AudioTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    protected Pair U(v.a aVar, int[][][] iArr, final Parameters parameters) {
        if (parameters.f57731u.f57741a == 2) {
            return null;
        }
        return X(4, aVar, iArr, new e.a() { // from class: io.bidmachine.media3.exoplayer.trackselection.j
            @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e.a
            public final List create(int i10, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.H(parameters, i10, trackGroup, iArr2);
            }
        }, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.k
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.ImageTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    protected t.a V(int i10, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        if (parameters.f57731u.f57741a == 2) {
            return null;
        }
        int i11 = 0;
        TrackGroup trackGroup = null;
        b bVar = null;
        for (int i12 = 0; i12 < trackGroupArray.f60510a; i12++) {
            TrackGroup trackGroup2 = trackGroupArray.get(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < trackGroup2.f57687a; i13++) {
                if (RendererCapabilities.isFormatSupported(iArr2[i13], parameters.A0)) {
                    b bVar2 = new b(trackGroup2.getFormat(i13), iArr2[i13]);
                    if (bVar == null || bVar2.compareTo(bVar) > 0) {
                        trackGroup = trackGroup2;
                        i11 = i13;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new t.a(trackGroup, i11);
    }

    protected Pair W(v.a aVar, int[][][] iArr, final Parameters parameters, final String str) {
        if (parameters.f57731u.f57741a == 2) {
            return null;
        }
        final String strZ = parameters.f57734x ? z(this.f60831e) : null;
        return X(3, aVar, iArr, new e.a() { // from class: io.bidmachine.media3.exoplayer.trackselection.d
            @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e.a
            public final List create(int i10, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.I(parameters, str, strZ, i10, trackGroup, iArr2);
            }
        }, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.TextTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    protected Pair Y(v.a aVar, int[][][] iArr, final int[] iArr2, final Parameters parameters, final String str) {
        Context context;
        final Point currentDisplayModeSize = null;
        if (parameters.f57731u.f57741a == 2) {
            return null;
        }
        if (parameters.f57721k && (context = this.f60831e) != null) {
            currentDisplayModeSize = Util.getCurrentDisplayModeSize(context);
        }
        return X(2, aVar, iArr, new e.a() { // from class: io.bidmachine.media3.exoplayer.trackselection.f
            @Override // io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector.e.a
            public final List create(int i10, TrackGroup trackGroup, int[] iArr3) {
                return DefaultTrackSelector.J(parameters, str, iArr2, currentDisplayModeSize, i10, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.VideoTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    public Parameters.a buildUponParameters() {
        return getParameters().buildUpon();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.v
    protected final Pair g(v.a aVar, int[][][] iArr, int[] iArr2, z.b bVar, Timeline timeline) {
        Parameters parameters;
        synchronized (this.f60830d) {
            parameters = this.f60833g;
        }
        if (parameters.f60869z0 && Util.f58026a >= 32 && this.f60834h == null) {
            this.f60834h = new d(this.f60831e, this);
        }
        int rendererCount = aVar.getRendererCount();
        t.a[] aVarArrS = S(aVar, iArr, iArr2, parameters);
        v(aVar, parameters, aVarArrS);
        u(aVar, parameters, aVarArrS);
        for (int i10 = 0; i10 < rendererCount; i10++) {
            int rendererType = aVar.getRendererType(i10);
            if (parameters.getRendererDisabled(i10) || parameters.E.contains(Integer.valueOf(rendererType))) {
                aVarArrS[i10] = null;
            }
        }
        t[] tVarArrCreateTrackSelections = this.f60832f.createTrackSelections(aVarArrS, a(), bVar, timeline);
        l4[] l4VarArr = new l4[rendererCount];
        for (int i11 = 0; i11 < rendererCount; i11++) {
            l4VarArr[i11] = (parameters.getRendererDisabled(i11) || parameters.E.contains(Integer.valueOf(aVar.getRendererType(i11))) || (aVar.getRendererType(i11) != -2 && tVarArrCreateTrackSelections[i11] == null)) ? null : l4.f59962c;
        }
        if (parameters.B0) {
            M(aVar, iArr, l4VarArr, tVarArrCreateTrackSelections);
        }
        if (parameters.f57731u.f57741a != 0) {
            L(parameters, aVar, iArr, l4VarArr, tVarArrCreateTrackSelections);
        }
        return Pair.create(l4VarArr, tVarArrCreateTrackSelections);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    @Nullable
    public RendererCapabilities.a getRendererCapabilitiesListener() {
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public boolean isSetParametersSupported() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.RendererCapabilities.a
    public void onRendererCapabilitiesChanged(j4 j4Var) {
        O(j4Var);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public void release() {
        d dVar;
        if (Util.f58026a >= 32 && (dVar = this.f60834h) != null) {
            dVar.release();
        }
        super.release();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        if (this.f60835i.equals(audioAttributes)) {
            return;
        }
        this.f60835i = audioAttributes;
        N();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public void setParameters(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters instanceof Parameters) {
            Z((Parameters) trackSelectionParameters);
        }
        Z(new Parameters.a().d0(trackSelectionParameters).build());
    }

    public DefaultTrackSelector(Context context, t.b bVar) {
        this(context, Parameters.G0, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public Parameters getParameters() {
        Parameters parameters;
        synchronized (this.f60830d) {
            parameters = this.f60833g;
        }
        return parameters;
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters) {
        this(context, trackSelectionParameters, new a.b());
    }

    @Deprecated
    public DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, t.b bVar) {
        this(trackSelectionParameters, bVar, (Context) null);
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters, t.b bVar) {
        this(trackSelectionParameters, bVar, context);
    }

    @Deprecated
    public void setParameters(c cVar) {
        Z(cVar.build());
    }

    private DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, t.b bVar, Context context) {
        this.f60830d = new Object();
        this.f60831e = context != null ? context.getApplicationContext() : null;
        this.f60832f = bVar;
        if (trackSelectionParameters instanceof Parameters) {
            this.f60833g = (Parameters) trackSelectionParameters;
        } else {
            this.f60833g = Parameters.G0.buildUpon().d0(trackSelectionParameters).build();
        }
        this.f60835i = AudioAttributes.f57202g;
        if (this.f60833g.f60869z0 && context == null) {
            Log.w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public void setParameters(Parameters.a aVar) {
        Z(aVar.build());
    }
}

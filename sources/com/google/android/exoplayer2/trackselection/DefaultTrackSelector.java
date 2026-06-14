package com.google.android.exoplayer2.trackselection;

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
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.i3;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.trackselection.q;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultTrackSelector extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Ordering f24223k = Ordering.from(new Comparator() { // from class: com.google.android.exoplayer2.trackselection.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.G((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Ordering f24224l = Ordering.from(new Comparator() { // from class: com.google.android.exoplayer2.trackselection.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.H((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f24225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f24226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.b f24227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f24228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Parameters f24229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SpatializerWrapperV32 f24230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AudioAttributes f24231j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class AudioTrackInfo extends e implements Comparable<AudioTrackInfo> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f24232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f24233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f24234h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Parameters f24235i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f24236j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f24237k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f24238l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f24239m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f24240n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f24241o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f24242p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f24243q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f24244r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f24245s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f24246t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f24247u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f24248v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f24249w;

        /* JADX WARN: Multi-variable type inference failed */
        public AudioTrackInfo(int i10, z0 z0Var, int i11, Parameters parameters, int i12, boolean z10, com.google.common.base.i iVar) {
            int i13;
            int iV;
            int iV2;
            super(i10, z0Var, i11);
            this.f24235i = parameters;
            this.f24234h = DefaultTrackSelector.K(this.f24288e.f21089c);
            this.f24236j = DefaultTrackSelector.C(i12, false);
            int i14 = 0;
            while (true) {
                i13 = Integer.MAX_VALUE;
                if (i14 >= parameters.f24302o.size()) {
                    iV = 0;
                    i14 = Integer.MAX_VALUE;
                    break;
                } else {
                    iV = DefaultTrackSelector.v(this.f24288e, (String) parameters.f24302o.get(i14), false);
                    if (iV > 0) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f24238l = i14;
            this.f24237k = iV;
            this.f24239m = DefaultTrackSelector.y(this.f24288e.f21091f, parameters.f24303p);
            Format format = this.f24288e;
            int i15 = format.f21091f;
            this.f24240n = i15 == 0 || (i15 & 1) != 0;
            this.f24243q = (format.f21090e & 1) != 0;
            int i16 = format.f21111z;
            this.f24244r = i16;
            this.f24245s = format.A;
            int i17 = format.f21094i;
            this.f24246t = i17;
            this.f24233g = (i17 == -1 || i17 <= parameters.f24305r) && (i16 == -1 || i16 <= parameters.f24304q) && iVar.apply(format);
            String[] systemLanguageCodes = Util.getSystemLanguageCodes();
            int i18 = 0;
            while (true) {
                if (i18 >= systemLanguageCodes.length) {
                    iV2 = 0;
                    i18 = Integer.MAX_VALUE;
                    break;
                } else {
                    iV2 = DefaultTrackSelector.v(this.f24288e, systemLanguageCodes[i18], false);
                    if (iV2 > 0) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            this.f24241o = i18;
            this.f24242p = iV2;
            int i19 = 0;
            while (true) {
                if (i19 < parameters.f24306s.size()) {
                    String str = this.f24288e.f21098m;
                    if (str != null && str.equals(parameters.f24306s.get(i19))) {
                        i13 = i19;
                        break;
                    }
                    i19++;
                } else {
                    break;
                }
            }
            this.f24247u = i13;
            this.f24248v = RendererCapabilities.getDecoderSupport(i12) == 128;
            this.f24249w = RendererCapabilities.getHardwareAccelerationSupport(i12) == 64;
            this.f24232f = a(i12, z10);
        }

        private int a(int i10, boolean z10) {
            if (!DefaultTrackSelector.C(i10, this.f24235i.O)) {
                return 0;
            }
            if (!this.f24233g && !this.f24235i.I) {
                return 0;
            }
            if (DefaultTrackSelector.C(i10, false) && this.f24233g && this.f24288e.f21094i != -1) {
                Parameters parameters = this.f24235i;
                if (!parameters.f24312y && !parameters.f24311x && (parameters.Q || !z10)) {
                    return 2;
                }
            }
            return 1;
        }

        public static int compareSelections(List<AudioTrackInfo> list, List<AudioTrackInfo> list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        public static ImmutableList<AudioTrackInfo> createForTrackGroup(int i10, z0 z0Var, Parameters parameters, int[] iArr, boolean z10, com.google.common.base.i iVar) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i11 = 0; i11 < z0Var.f23961a; i11++) {
                aVarBuilder.add((Object) new AudioTrackInfo(i10, z0Var, i11, parameters, iArr[i11], z10, iVar));
            }
            return aVarBuilder.build();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f24232f;
        }

        @Override // java.lang.Comparable
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            Ordering orderingReverse = (this.f24233g && this.f24236j) ? DefaultTrackSelector.f24223k : DefaultTrackSelector.f24223k.reverse();
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.f24236j, audioTrackInfo.f24236j).compare(Integer.valueOf(this.f24238l), Integer.valueOf(audioTrackInfo.f24238l), Ordering.natural().reverse()).compare(this.f24237k, audioTrackInfo.f24237k).compare(this.f24239m, audioTrackInfo.f24239m).compareFalseFirst(this.f24243q, audioTrackInfo.f24243q).compareFalseFirst(this.f24240n, audioTrackInfo.f24240n).compare(Integer.valueOf(this.f24241o), Integer.valueOf(audioTrackInfo.f24241o), Ordering.natural().reverse()).compare(this.f24242p, audioTrackInfo.f24242p).compareFalseFirst(this.f24233g, audioTrackInfo.f24233g).compare(Integer.valueOf(this.f24247u), Integer.valueOf(audioTrackInfo.f24247u), Ordering.natural().reverse()).compare(Integer.valueOf(this.f24246t), Integer.valueOf(audioTrackInfo.f24246t), this.f24235i.f24311x ? DefaultTrackSelector.f24223k.reverse() : DefaultTrackSelector.f24224l).compareFalseFirst(this.f24248v, audioTrackInfo.f24248v).compareFalseFirst(this.f24249w, audioTrackInfo.f24249w).compare(Integer.valueOf(this.f24244r), Integer.valueOf(audioTrackInfo.f24244r), orderingReverse).compare(Integer.valueOf(this.f24245s), Integer.valueOf(audioTrackInfo.f24245s), orderingReverse);
            Integer numValueOf = Integer.valueOf(this.f24246t);
            Integer numValueOf2 = Integer.valueOf(audioTrackInfo.f24246t);
            if (!Util.areEqual(this.f24234h, audioTrackInfo.f24234h)) {
                orderingReverse = DefaultTrackSelector.f24224l;
            }
            return comparisonChainCompare.compare(numValueOf, numValueOf2, orderingReverse).result();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(AudioTrackInfo audioTrackInfo) {
            int i10;
            String str;
            int i11;
            Parameters parameters = this.f24235i;
            if ((parameters.L || ((i11 = this.f24288e.f21111z) != -1 && i11 == audioTrackInfo.f24288e.f21111z)) && (parameters.J || ((str = this.f24288e.f21098m) != null && TextUtils.equals(str, audioTrackInfo.f24288e.f21098m)))) {
                Parameters parameters2 = this.f24235i;
                if ((parameters2.K || ((i10 = this.f24288e.A) != -1 && i10 == audioTrackInfo.f24288e.A)) && (parameters2.M || (this.f24248v == audioTrackInfo.f24248v && this.f24249w == audioTrackInfo.f24249w))) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class Parameters extends TrackSelectionParameters implements com.google.android.exoplayer2.g {
        public static final Parameters T;
        public static final Parameters U;
        public static final g.a V;
        public final boolean E;
        public final boolean F;
        public final boolean G;
        public final boolean H;
        public final boolean I;
        public final boolean J;
        public final boolean K;
        public final boolean L;
        public final boolean M;
        public final boolean N;
        public final boolean O;
        public final boolean P;
        public final boolean Q;
        private final SparseArray R;
        private final SparseBooleanArray S;

        public static final class a extends TrackSelectionParameters.a {
            private boolean A;
            private boolean B;
            private boolean C;
            private boolean D;
            private boolean E;
            private boolean F;
            private boolean G;
            private boolean H;
            private boolean I;
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private final SparseArray N;
            private final SparseBooleanArray O;

            private static SparseArray T(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void U() {
                this.A = true;
                this.B = false;
                this.C = true;
                this.D = false;
                this.E = true;
                this.F = false;
                this.G = false;
                this.H = false;
                this.I = false;
                this.J = true;
                this.K = true;
                this.L = false;
                this.M = true;
            }

            private SparseBooleanArray V(int[] iArr) {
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
            private void X(Bundle bundle) {
                int[] intArray = bundle.getIntArray(TrackSelectionParameters.a(1010));
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(TrackSelectionParameters.a(1011));
                ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : BundleableUtil.fromBundleList(b1.f23697f, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(TrackSelectionParameters.a(1012));
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : BundleableUtil.fromBundleSparseArray(d.f24280f, sparseParcelableArray);
                if (intArray == null || intArray.length != immutableListOf.size()) {
                    return;
                }
                for (int i10 = 0; i10 < intArray.length; i10++) {
                    setSelectionOverride(intArray[i10], (b1) immutableListOf.get(i10), (d) sparseArray.get(i10));
                }
            }

            protected a W(TrackSelectionParameters trackSelectionParameters) {
                super.C(trackSelectionParameters);
                return this;
            }

            @Deprecated
            public a clearSelectionOverride(int i10, b1 b1Var) {
                Map map = (Map) this.N.get(i10);
                if (map != null && map.containsKey(b1Var)) {
                    map.remove(b1Var);
                    if (map.isEmpty()) {
                        this.N.remove(i10);
                    }
                }
                return this;
            }

            @Deprecated
            public a clearSelectionOverrides(int i10) {
                Map map = (Map) this.N.get(i10);
                if (map != null && !map.isEmpty()) {
                    this.N.remove(i10);
                }
                return this;
            }

            public a setAllowAudioMixedChannelCountAdaptiveness(boolean z10) {
                this.H = z10;
                return this;
            }

            public a setAllowAudioMixedDecoderSupportAdaptiveness(boolean z10) {
                this.I = z10;
                return this;
            }

            public a setAllowAudioMixedMimeTypeAdaptiveness(boolean z10) {
                this.F = z10;
                return this;
            }

            public a setAllowAudioMixedSampleRateAdaptiveness(boolean z10) {
                this.G = z10;
                return this;
            }

            public a setAllowMultipleAdaptiveSelections(boolean z10) {
                this.M = z10;
                return this;
            }

            public a setAllowVideoMixedDecoderSupportAdaptiveness(boolean z10) {
                this.D = z10;
                return this;
            }

            public a setAllowVideoMixedMimeTypeAdaptiveness(boolean z10) {
                this.B = z10;
                return this;
            }

            public a setAllowVideoNonSeamlessAdaptiveness(boolean z10) {
                this.C = z10;
                return this;
            }

            public a setConstrainAudioChannelCountToDeviceCapabilities(boolean z10) {
                this.J = z10;
                return this;
            }

            @Deprecated
            public a setDisabledTextTrackSelectionFlags(int i10) {
                return setIgnoredTextSelectionFlags(i10);
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            @Deprecated
            public /* bridge */ /* synthetic */ TrackSelectionParameters.a setDisabledTrackTypes(Set set) {
                return setDisabledTrackTypes((Set<Integer>) set);
            }

            public a setExceedAudioConstraintsIfNecessary(boolean z10) {
                this.E = z10;
                return this;
            }

            public a setExceedRendererCapabilitiesIfNecessary(boolean z10) {
                this.K = z10;
                return this;
            }

            public a setExceedVideoConstraintsIfNecessary(boolean z10) {
                this.A = z10;
                return this;
            }

            public a setRendererDisabled(int i10, boolean z10) {
                if (this.O.get(i10) == z10) {
                    return this;
                }
                if (z10) {
                    this.O.put(i10, true);
                } else {
                    this.O.delete(i10);
                }
                return this;
            }

            @Deprecated
            public a setSelectionOverride(int i10, b1 b1Var, @Nullable d dVar) {
                Map map = (Map) this.N.get(i10);
                if (map == null) {
                    map = new HashMap();
                    this.N.put(i10, map);
                }
                if (map.containsKey(b1Var) && Util.areEqual(map.get(b1Var), dVar)) {
                    return this;
                }
                map.put(b1Var, dVar);
                return this;
            }

            public a setTunnelingEnabled(boolean z10) {
                this.L = z10;
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a addOverride(w wVar) {
                super.addOverride(wVar);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public Parameters build() {
                return new Parameters(this);
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a clearOverride(z0 z0Var) {
                super.clearOverride(z0Var);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a clearOverrides() {
                super.clearOverrides();
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a clearOverridesOfType(int i10) {
                super.clearOverridesOfType(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a clearVideoSizeConstraints() {
                super.clearVideoSizeConstraints();
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a clearViewportSizeConstraints() {
                super.clearViewportSizeConstraints();
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            @Deprecated
            public a setDisabledTrackTypes(Set<Integer> set) {
                super.setDisabledTrackTypes(set);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setForceHighestSupportedBitrate(boolean z10) {
                super.setForceHighestSupportedBitrate(z10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setForceLowestBitrate(boolean z10) {
                super.setForceLowestBitrate(z10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setIgnoredTextSelectionFlags(int i10) {
                super.setIgnoredTextSelectionFlags(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxAudioBitrate(int i10) {
                super.setMaxAudioBitrate(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxAudioChannelCount(int i10) {
                super.setMaxAudioChannelCount(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxVideoBitrate(int i10) {
                super.setMaxVideoBitrate(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxVideoFrameRate(int i10) {
                super.setMaxVideoFrameRate(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxVideoSize(int i10, int i11) {
                super.setMaxVideoSize(i10, i11);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMaxVideoSizeSd() {
                super.setMaxVideoSizeSd();
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMinVideoBitrate(int i10) {
                super.setMinVideoBitrate(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMinVideoFrameRate(int i10) {
                super.setMinVideoFrameRate(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setMinVideoSize(int i10, int i11) {
                super.setMinVideoSize(i10, i11);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setOverrideForType(w wVar) {
                super.setOverrideForType(wVar);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredAudioLanguage(@Nullable String str) {
                super.setPreferredAudioLanguage(str);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredAudioLanguages(String... strArr) {
                super.setPreferredAudioLanguages(strArr);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredAudioMimeType(@Nullable String str) {
                super.setPreferredAudioMimeType(str);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredAudioMimeTypes(String... strArr) {
                super.setPreferredAudioMimeTypes(strArr);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredAudioRoleFlags(int i10) {
                super.setPreferredAudioRoleFlags(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredTextLanguage(@Nullable String str) {
                super.setPreferredTextLanguage(str);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
                super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredTextLanguages(String... strArr) {
                super.setPreferredTextLanguages(strArr);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredTextRoleFlags(int i10) {
                super.setPreferredTextRoleFlags(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredVideoMimeType(@Nullable String str) {
                super.setPreferredVideoMimeType(str);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredVideoMimeTypes(String... strArr) {
                super.setPreferredVideoMimeTypes(strArr);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setPreferredVideoRoleFlags(int i10) {
                super.setPreferredVideoRoleFlags(i10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setSelectUndeterminedTextLanguage(boolean z10) {
                super.setSelectUndeterminedTextLanguage(z10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setTrackTypeDisabled(int i10, boolean z10) {
                super.setTrackTypeDisabled(i10, z10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setViewportSize(int i10, int i11, boolean z10) {
                super.setViewportSize(i10, i11, z10);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
            public a setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
                super.setViewportSizeToPhysicalDisplaySize(context, z10);
                return this;
            }

            @Deprecated
            public a() {
                this.N = new SparseArray();
                this.O = new SparseBooleanArray();
                U();
            }

            @Deprecated
            public a clearSelectionOverrides() {
                if (this.N.size() == 0) {
                    return this;
                }
                this.N.clear();
                return this;
            }

            public a(Context context) {
                super(context);
                this.N = new SparseArray();
                this.O = new SparseBooleanArray();
                U();
            }

            private a(Parameters parameters) {
                super(parameters);
                this.A = parameters.E;
                this.B = parameters.F;
                this.C = parameters.G;
                this.D = parameters.H;
                this.E = parameters.I;
                this.F = parameters.J;
                this.G = parameters.K;
                this.H = parameters.L;
                this.I = parameters.M;
                this.J = parameters.N;
                this.K = parameters.O;
                this.L = parameters.P;
                this.M = parameters.Q;
                this.N = T(parameters.R);
                this.O = parameters.S.clone();
            }

            private a(Bundle bundle) {
                super(bundle);
                U();
                Parameters parameters = Parameters.T;
                setExceedVideoConstraintsIfNecessary(bundle.getBoolean(TrackSelectionParameters.a(1000), parameters.E));
                setAllowVideoMixedMimeTypeAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1001), parameters.F));
                setAllowVideoNonSeamlessAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1002), parameters.G));
                setAllowVideoMixedDecoderSupportAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1014), parameters.H));
                setExceedAudioConstraintsIfNecessary(bundle.getBoolean(TrackSelectionParameters.a(1003), parameters.I));
                setAllowAudioMixedMimeTypeAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1004), parameters.J));
                setAllowAudioMixedSampleRateAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1005), parameters.K));
                setAllowAudioMixedChannelCountAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1006), parameters.L));
                setAllowAudioMixedDecoderSupportAdaptiveness(bundle.getBoolean(TrackSelectionParameters.a(1015), parameters.M));
                setConstrainAudioChannelCountToDeviceCapabilities(bundle.getBoolean(TrackSelectionParameters.a(1016), parameters.N));
                setExceedRendererCapabilitiesIfNecessary(bundle.getBoolean(TrackSelectionParameters.a(1007), parameters.O));
                setTunnelingEnabled(bundle.getBoolean(TrackSelectionParameters.a(1008), parameters.P));
                setAllowMultipleAdaptiveSelections(bundle.getBoolean(TrackSelectionParameters.a(1009), parameters.Q));
                this.N = new SparseArray();
                X(bundle);
                this.O = V(bundle.getIntArray(TrackSelectionParameters.a(1013)));
            }
        }

        static {
            Parameters parametersBuild = new a().build();
            T = parametersBuild;
            U = parametersBuild;
            V = new g.a() { // from class: com.google.android.exoplayer2.trackselection.m
                @Override // com.google.android.exoplayer2.g.a
                public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
                    return DefaultTrackSelector.Parameters.i(bundle);
                }
            };
        }

        private static boolean e(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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

        private static boolean f(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !g((Map) sparseArray.valueAt(i10), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean g(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                b1 b1Var = (b1) entry.getKey();
                if (!map2.containsKey(b1Var) || !Util.areEqual(entry.getValue(), map2.get(b1Var))) {
                    return false;
                }
            }
            return true;
        }

        public static Parameters getDefaults(Context context) {
            return new a(context).build();
        }

        private static int[] h(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Parameters i(Bundle bundle) {
            return new a(bundle).build();
        }

        private static void j(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i10)).entrySet()) {
                    d dVar = (d) entry.getValue();
                    if (dVar != null) {
                        sparseArray2.put(arrayList2.size(), dVar);
                    }
                    arrayList2.add((b1) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(TrackSelectionParameters.a(1010), Ints.toArray(arrayList));
                bundle.putParcelableArrayList(TrackSelectionParameters.a(1011), BundleableUtil.toBundleArrayList(arrayList2));
                bundle.putSparseParcelableArray(TrackSelectionParameters.a(1012), BundleableUtil.toBundleSparseArray(sparseArray2));
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(parameters) && this.E == parameters.E && this.F == parameters.F && this.G == parameters.G && this.H == parameters.H && this.I == parameters.I && this.J == parameters.J && this.K == parameters.K && this.L == parameters.L && this.M == parameters.M && this.N == parameters.N && this.O == parameters.O && this.P == parameters.P && this.Q == parameters.Q && e(this.S, parameters.S) && f(this.R, parameters.R);
        }

        public boolean getRendererDisabled(int i10) {
            return this.S.get(i10);
        }

        @Nullable
        @Deprecated
        public d getSelectionOverride(int i10, b1 b1Var) {
            Map map = (Map) this.R.get(i10);
            if (map != null) {
                return (d) map.get(b1Var);
            }
            return null;
        }

        @Deprecated
        public boolean hasSelectionOverride(int i10, b1 b1Var) {
            Map map = (Map) this.R.get(i10);
            return map != null && map.containsKey(b1Var);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + (this.J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0)) * 31) + (this.M ? 1 : 0)) * 31) + (this.N ? 1 : 0)) * 31) + (this.O ? 1 : 0)) * 31) + (this.P ? 1 : 0)) * 31) + (this.Q ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(TrackSelectionParameters.a(1000), this.E);
            bundle.putBoolean(TrackSelectionParameters.a(1001), this.F);
            bundle.putBoolean(TrackSelectionParameters.a(1002), this.G);
            bundle.putBoolean(TrackSelectionParameters.a(1014), this.H);
            bundle.putBoolean(TrackSelectionParameters.a(1003), this.I);
            bundle.putBoolean(TrackSelectionParameters.a(1004), this.J);
            bundle.putBoolean(TrackSelectionParameters.a(1005), this.K);
            bundle.putBoolean(TrackSelectionParameters.a(1006), this.L);
            bundle.putBoolean(TrackSelectionParameters.a(1015), this.M);
            bundle.putBoolean(TrackSelectionParameters.a(1016), this.N);
            bundle.putBoolean(TrackSelectionParameters.a(1007), this.O);
            bundle.putBoolean(TrackSelectionParameters.a(1008), this.P);
            bundle.putBoolean(TrackSelectionParameters.a(1009), this.Q);
            j(bundle, this.R);
            bundle.putIntArray(TrackSelectionParameters.a(1013), h(this.S));
            return bundle;
        }

        private Parameters(a aVar) {
            super(aVar);
            this.E = aVar.A;
            this.F = aVar.B;
            this.G = aVar.C;
            this.H = aVar.D;
            this.I = aVar.E;
            this.J = aVar.F;
            this.K = aVar.G;
            this.L = aVar.H;
            this.M = aVar.I;
            this.N = aVar.J;
            this.O = aVar.K;
            this.P = aVar.L;
            this.Q = aVar.M;
            this.R = aVar.N;
            this.S = aVar.O;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public a buildUpon() {
            return new a();
        }
    }

    @RequiresApi(32)
    private static class SpatializerWrapperV32 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f24250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f24251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f24252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Spatializer$OnSpatializerStateChangedListener f24253d;

        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultTrackSelector f24254a;

            a(SpatializerWrapperV32 spatializerWrapperV32, DefaultTrackSelector defaultTrackSelector) {
                this.f24254a = defaultTrackSelector;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f24254a.J();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f24254a.J();
            }
        }

        private SpatializerWrapperV32(Spatializer spatializer) {
            this.f24250a = spatializer;
            this.f24251b = spatializer.getImmersiveAudioLevel() != 0;
        }

        @Nullable
        public static SpatializerWrapperV32 tryCreateInstance(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new SpatializerWrapperV32(audioManager.getSpatializer());
        }

        public boolean canBeSpatialized(AudioAttributes audioAttributes, Format format) {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(Util.getAudioTrackChannelConfig(("audio/eac3-joc".equals(format.f21098m) && format.f21111z == 16) ? 12 : format.f21111z));
            int i10 = format.A;
            if (i10 != -1) {
                channelMask.setSampleRate(i10);
            }
            return this.f24250a.canBeSpatialized(audioAttributes.getAudioAttributesV21().f21433a, channelMask.build());
        }

        public void ensureInitialized(DefaultTrackSelector defaultTrackSelector, Looper looper) {
            if (this.f24253d == null && this.f24252c == null) {
                this.f24253d = new a(this, defaultTrackSelector);
                Handler handler = new Handler(looper);
                this.f24252c = handler;
                Spatializer spatializer = this.f24250a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new androidx.emoji2.text.a(handler), this.f24253d);
            }
        }

        public boolean isAvailable() {
            return this.f24250a.isAvailable();
        }

        public boolean isEnabled() {
            return this.f24250a.isEnabled();
        }

        public boolean isSpatializationSupported() {
            return this.f24251b;
        }

        public void release() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f24253d;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f24252c == null) {
                return;
            }
            this.f24250a.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) Util.castNonNull(this.f24252c)).removeCallbacksAndMessages(null);
            this.f24252c = null;
            this.f24253d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class TextTrackInfo extends e implements Comparable<TextTrackInfo> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f24255f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f24256g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f24257h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f24258i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f24259j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f24260k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f24261l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f24262m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f24263n;

        /* JADX WARN: Multi-variable type inference failed */
        public TextTrackInfo(int i10, z0 z0Var, int i11, Parameters parameters, int i12, @Nullable String str) {
            int iV;
            super(i10, z0Var, i11);
            int i13 = 0;
            this.f24256g = DefaultTrackSelector.C(i12, false);
            int i14 = this.f24288e.f21090e & (~parameters.f24309v);
            this.f24257h = (i14 & 1) != 0;
            this.f24258i = (i14 & 2) != 0;
            ImmutableList immutableListOf = parameters.f24307t.isEmpty() ? ImmutableList.of("") : parameters.f24307t;
            int i15 = 0;
            while (true) {
                if (i15 >= immutableListOf.size()) {
                    i15 = Integer.MAX_VALUE;
                    iV = 0;
                    break;
                } else {
                    iV = DefaultTrackSelector.v(this.f24288e, (String) immutableListOf.get(i15), parameters.f24310w);
                    if (iV > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f24259j = i15;
            this.f24260k = iV;
            int iY = DefaultTrackSelector.y(this.f24288e.f21091f, parameters.f24308u);
            this.f24261l = iY;
            this.f24263n = (this.f24288e.f21091f & 1088) != 0;
            int iV2 = DefaultTrackSelector.v(this.f24288e, str, DefaultTrackSelector.K(str) == null);
            this.f24262m = iV2;
            boolean z10 = iV > 0 || (parameters.f24307t.isEmpty() && iY > 0) || this.f24257h || (this.f24258i && iV2 > 0);
            if (DefaultTrackSelector.C(i12, parameters.O) && z10) {
                i13 = 1;
            }
            this.f24255f = i13;
        }

        public static int compareSelections(List<TextTrackInfo> list, List<TextTrackInfo> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static ImmutableList<TextTrackInfo> createForTrackGroup(int i10, z0 z0Var, Parameters parameters, int[] iArr, @Nullable String str) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i11 = 0; i11 < z0Var.f23961a; i11++) {
                aVarBuilder.add((Object) new TextTrackInfo(i10, z0Var, i11, parameters, iArr[i11], str));
            }
            return aVarBuilder.build();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f24255f;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(TextTrackInfo textTrackInfo) {
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.f24256g, textTrackInfo.f24256g).compare(Integer.valueOf(this.f24259j), Integer.valueOf(textTrackInfo.f24259j), Ordering.natural().reverse()).compare(this.f24260k, textTrackInfo.f24260k).compare(this.f24261l, textTrackInfo.f24261l).compareFalseFirst(this.f24257h, textTrackInfo.f24257h).compare(Boolean.valueOf(this.f24258i), Boolean.valueOf(textTrackInfo.f24258i), this.f24260k == 0 ? Ordering.natural() : Ordering.natural().reverse()).compare(this.f24262m, textTrackInfo.f24262m);
            if (this.f24261l == 0) {
                comparisonChainCompare = comparisonChainCompare.compareTrueFirst(this.f24263n, textTrackInfo.f24263n);
            }
            return comparisonChainCompare.result();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class VideoTrackInfo extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f24264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Parameters f24265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f24266h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f24267i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f24268j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f24269k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f24270l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f24271m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f24272n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f24273o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f24274p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f24275q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f24276r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f24277s;

        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public VideoTrackInfo(int r5, com.google.android.exoplayer2.source.z0 r6, int r7, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r8, int r9, int r10, boolean r11) {
            /*
                Method dump skipped, instruction units count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.VideoTrackInfo.<init>(int, com.google.android.exoplayer2.source.z0, int, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters, int, int, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int c(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain comparisonChainCompareFalseFirst = ComparisonChain.start().compareFalseFirst(videoTrackInfo.f24267i, videoTrackInfo2.f24267i).compare(videoTrackInfo.f24271m, videoTrackInfo2.f24271m).compareFalseFirst(videoTrackInfo.f24272n, videoTrackInfo2.f24272n).compareFalseFirst(videoTrackInfo.f24264f, videoTrackInfo2.f24264f).compareFalseFirst(videoTrackInfo.f24266h, videoTrackInfo2.f24266h).compare(Integer.valueOf(videoTrackInfo.f24270l), Integer.valueOf(videoTrackInfo2.f24270l), Ordering.natural().reverse()).compareFalseFirst(videoTrackInfo.f24275q, videoTrackInfo2.f24275q).compareFalseFirst(videoTrackInfo.f24276r, videoTrackInfo2.f24276r);
            if (videoTrackInfo.f24275q && videoTrackInfo.f24276r) {
                comparisonChainCompareFalseFirst = comparisonChainCompareFalseFirst.compare(videoTrackInfo.f24277s, videoTrackInfo2.f24277s);
            }
            return comparisonChainCompareFalseFirst.result();
        }

        public static int compareSelections(List<VideoTrackInfo> list, List<VideoTrackInfo> list2) {
            return ComparisonChain.start().compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: com.google.android.exoplayer2.trackselection.o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.c((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).compare(list.size(), list2.size()).compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: com.google.android.exoplayer2.trackselection.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.d((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).result();
        }

        public static ImmutableList<VideoTrackInfo> createForTrackGroup(int i10, z0 z0Var, Parameters parameters, int[] iArr, int i11) {
            int iW = DefaultTrackSelector.w(z0Var, parameters.f24297j, parameters.f24298k, parameters.f24299l);
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i12 = 0; i12 < z0Var.f23961a; i12++) {
                int pixelCount = z0Var.getFormat(i12).getPixelCount();
                aVarBuilder.add((Object) new VideoTrackInfo(i10, z0Var, i12, parameters, iArr[i12], i11, iW == Integer.MAX_VALUE || (pixelCount != -1 && pixelCount <= iW)));
            }
            return aVarBuilder.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            Ordering orderingReverse = (videoTrackInfo.f24264f && videoTrackInfo.f24267i) ? DefaultTrackSelector.f24223k : DefaultTrackSelector.f24223k.reverse();
            return ComparisonChain.start().compare(Integer.valueOf(videoTrackInfo.f24268j), Integer.valueOf(videoTrackInfo2.f24268j), videoTrackInfo.f24265g.f24311x ? DefaultTrackSelector.f24223k.reverse() : DefaultTrackSelector.f24224l).compare(Integer.valueOf(videoTrackInfo.f24269k), Integer.valueOf(videoTrackInfo2.f24269k), orderingReverse).compare(Integer.valueOf(videoTrackInfo.f24268j), Integer.valueOf(videoTrackInfo2.f24268j), orderingReverse).result();
        }

        private int e(int i10, int i11) {
            if ((this.f24288e.f21091f & 16384) != 0 || !DefaultTrackSelector.C(i10, this.f24265g.O)) {
                return 0;
            }
            if (!this.f24264f && !this.f24265g.E) {
                return 0;
            }
            if (DefaultTrackSelector.C(i10, false) && this.f24266h && this.f24264f && this.f24288e.f21094i != -1) {
                Parameters parameters = this.f24265g;
                if (!parameters.f24312y && !parameters.f24311x && (i10 & i11) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public int getSelectionEligibility() {
            return this.f24274p;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e
        public boolean isCompatibleForAdaptationWith(VideoTrackInfo videoTrackInfo) {
            return (this.f24273o || Util.areEqual(this.f24288e.f21098m, videoTrackInfo.f24288e.f21098m)) && (this.f24265g.H || (this.f24275q == videoTrackInfo.f24275q && this.f24276r == videoTrackInfo.f24276r));
        }
    }

    private static final class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f24278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f24279b;

        public b(Format format, int i10) {
            this.f24278a = (format.f21090e & 1) != 0;
            this.f24279b = DefaultTrackSelector.C(i10, false);
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            return ComparisonChain.start().compareFalseFirst(this.f24279b, bVar.f24279b).compareFalseFirst(this.f24278a, bVar.f24278a).result();
        }
    }

    public static final class c extends TrackSelectionParameters.a {
        private final Parameters.a A;

        @Deprecated
        public c() {
            this.A = new Parameters.a();
        }

        @Deprecated
        public c clearSelectionOverride(int i10, b1 b1Var) {
            this.A.clearSelectionOverride(i10, b1Var);
            return this;
        }

        @Deprecated
        public c clearSelectionOverrides(int i10) {
            this.A.clearSelectionOverrides(i10);
            return this;
        }

        public c setAllowAudioMixedChannelCountAdaptiveness(boolean z10) {
            this.A.setAllowAudioMixedChannelCountAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedDecoderSupportAdaptiveness(boolean z10) {
            this.A.setAllowAudioMixedDecoderSupportAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedMimeTypeAdaptiveness(boolean z10) {
            this.A.setAllowAudioMixedMimeTypeAdaptiveness(z10);
            return this;
        }

        public c setAllowAudioMixedSampleRateAdaptiveness(boolean z10) {
            this.A.setAllowAudioMixedSampleRateAdaptiveness(z10);
            return this;
        }

        public c setAllowMultipleAdaptiveSelections(boolean z10) {
            this.A.setAllowMultipleAdaptiveSelections(z10);
            return this;
        }

        public c setAllowVideoMixedDecoderSupportAdaptiveness(boolean z10) {
            this.A.setAllowVideoMixedDecoderSupportAdaptiveness(z10);
            return this;
        }

        public c setAllowVideoMixedMimeTypeAdaptiveness(boolean z10) {
            this.A.setAllowVideoMixedMimeTypeAdaptiveness(z10);
            return this;
        }

        public c setAllowVideoNonSeamlessAdaptiveness(boolean z10) {
            this.A.setAllowVideoNonSeamlessAdaptiveness(z10);
            return this;
        }

        @Deprecated
        public c setDisabledTextTrackSelectionFlags(int i10) {
            this.A.setDisabledTextTrackSelectionFlags(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        @Deprecated
        public /* bridge */ /* synthetic */ TrackSelectionParameters.a setDisabledTrackTypes(Set set) {
            return setDisabledTrackTypes((Set<Integer>) set);
        }

        public c setExceedAudioConstraintsIfNecessary(boolean z10) {
            this.A.setExceedAudioConstraintsIfNecessary(z10);
            return this;
        }

        public c setExceedRendererCapabilitiesIfNecessary(boolean z10) {
            this.A.setExceedRendererCapabilitiesIfNecessary(z10);
            return this;
        }

        public c setExceedVideoConstraintsIfNecessary(boolean z10) {
            this.A.setExceedVideoConstraintsIfNecessary(z10);
            return this;
        }

        public c setRendererDisabled(int i10, boolean z10) {
            this.A.setRendererDisabled(i10, z10);
            return this;
        }

        @Deprecated
        public c setSelectionOverride(int i10, b1 b1Var, @Nullable d dVar) {
            this.A.setSelectionOverride(i10, b1Var, dVar);
            return this;
        }

        public c setTunnelingEnabled(boolean z10) {
            this.A.setTunnelingEnabled(z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c addOverride(w wVar) {
            this.A.addOverride(wVar);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public Parameters build() {
            return this.A.build();
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c clearOverride(z0 z0Var) {
            this.A.clearOverride(z0Var);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c clearOverrides() {
            this.A.clearOverrides();
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c clearOverridesOfType(int i10) {
            this.A.clearOverridesOfType(i10);
            return this;
        }

        @Deprecated
        public c clearSelectionOverrides() {
            this.A.clearSelectionOverrides();
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c clearVideoSizeConstraints() {
            this.A.clearVideoSizeConstraints();
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c clearViewportSizeConstraints() {
            this.A.clearViewportSizeConstraints();
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        @Deprecated
        public c setDisabledTrackTypes(Set<Integer> set) {
            this.A.setDisabledTrackTypes(set);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setForceHighestSupportedBitrate(boolean z10) {
            this.A.setForceHighestSupportedBitrate(z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setForceLowestBitrate(boolean z10) {
            this.A.setForceLowestBitrate(z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setIgnoredTextSelectionFlags(int i10) {
            this.A.setIgnoredTextSelectionFlags(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxAudioBitrate(int i10) {
            this.A.setMaxAudioBitrate(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxAudioChannelCount(int i10) {
            this.A.setMaxAudioChannelCount(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxVideoBitrate(int i10) {
            this.A.setMaxVideoBitrate(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxVideoFrameRate(int i10) {
            this.A.setMaxVideoFrameRate(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxVideoSize(int i10, int i11) {
            this.A.setMaxVideoSize(i10, i11);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMaxVideoSizeSd() {
            this.A.setMaxVideoSizeSd();
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMinVideoBitrate(int i10) {
            this.A.setMinVideoBitrate(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMinVideoFrameRate(int i10) {
            this.A.setMinVideoFrameRate(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setMinVideoSize(int i10, int i11) {
            this.A.setMinVideoSize(i10, i11);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setOverrideForType(w wVar) {
            this.A.setOverrideForType(wVar);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredAudioLanguage(@Nullable String str) {
            this.A.setPreferredAudioLanguage(str);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredAudioLanguages(String... strArr) {
            this.A.setPreferredAudioLanguages(strArr);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredAudioMimeType(@Nullable String str) {
            this.A.setPreferredAudioMimeType(str);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredAudioMimeTypes(String... strArr) {
            this.A.setPreferredAudioMimeTypes(strArr);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredAudioRoleFlags(int i10) {
            this.A.setPreferredAudioRoleFlags(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredTextLanguage(@Nullable String str) {
            this.A.setPreferredTextLanguage(str);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            this.A.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredTextLanguages(String... strArr) {
            this.A.setPreferredTextLanguages(strArr);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredTextRoleFlags(int i10) {
            this.A.setPreferredTextRoleFlags(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredVideoMimeType(@Nullable String str) {
            this.A.setPreferredVideoMimeType(str);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredVideoMimeTypes(String... strArr) {
            this.A.setPreferredVideoMimeTypes(strArr);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setPreferredVideoRoleFlags(int i10) {
            this.A.setPreferredVideoRoleFlags(i10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setSelectUndeterminedTextLanguage(boolean z10) {
            this.A.setSelectUndeterminedTextLanguage(z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setTrackTypeDisabled(int i10, boolean z10) {
            this.A.setTrackTypeDisabled(i10, z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setViewportSize(int i10, int i11, boolean z10) {
            this.A.setViewportSize(i10, i11, z10);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.a
        public c setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            this.A.setViewportSizeToPhysicalDisplaySize(context, z10);
            return this;
        }

        public c(Context context) {
            this.A = new Parameters.a(context);
        }
    }

    public static final class d implements com.google.android.exoplayer2.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g.a f24280f = new g.a() { // from class: com.google.android.exoplayer2.trackselection.n
            @Override // com.google.android.exoplayer2.g.a
            public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
                return DefaultTrackSelector.d.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f24282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24283c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24284e;

        public d(int i10, int... iArr) {
            this(i10, iArr, 0);
        }

        private static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ d c(Bundle bundle) {
            boolean z10 = false;
            int i10 = bundle.getInt(b(0), -1);
            int[] intArray = bundle.getIntArray(b(1));
            int i11 = bundle.getInt(b(2), -1);
            if (i10 >= 0 && i11 >= 0) {
                z10 = true;
            }
            Assertions.checkArgument(z10);
            Assertions.checkNotNull(intArray);
            return new d(i10, intArray, i11);
        }

        public boolean containsTrack(int i10) {
            for (int i11 : this.f24282b) {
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
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f24281a == dVar.f24281a && Arrays.equals(this.f24282b, dVar.f24282b) && this.f24284e == dVar.f24284e;
        }

        public int hashCode() {
            return (((this.f24281a * 31) + Arrays.hashCode(this.f24282b)) * 31) + this.f24284e;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(b(0), this.f24281a);
            bundle.putIntArray(b(1), this.f24282b);
            bundle.putInt(b(2), this.f24284e);
            return bundle;
        }

        public d(int i10, int[] iArr, int i11) {
            this.f24281a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f24282b = iArrCopyOf;
            this.f24283c = iArr.length;
            this.f24284e = i11;
            Arrays.sort(iArrCopyOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z0 f24286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24287c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Format f24288e;

        public interface a {
            List<e> create(int i10, z0 z0Var, int[] iArr);
        }

        public e(int i10, z0 z0Var, int i11) {
            this.f24285a = i10;
            this.f24286b = z0Var;
            this.f24287c = i11;
            this.f24288e = z0Var.getFormat(i11);
        }

        public abstract int getSelectionEligibility();

        public abstract boolean isCompatibleForAdaptationWith(e eVar);
    }

    @Deprecated
    public DefaultTrackSelector() {
        this(Parameters.T, new a.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(Format format) {
        boolean z10;
        SpatializerWrapperV32 spatializerWrapperV32;
        SpatializerWrapperV32 spatializerWrapperV322;
        synchronized (this.f24225d) {
            try {
                if (this.f24229h.N && !this.f24228g && format.f21111z > 2 && (!B(format) || (Util.f25287a >= 32 && (spatializerWrapperV322 = this.f24230i) != null && spatializerWrapperV322.isSpatializationSupported()))) {
                    z10 = Util.f25287a >= 32 && (spatializerWrapperV32 = this.f24230i) != null && spatializerWrapperV32.isSpatializationSupported() && this.f24230i.isAvailable() && this.f24230i.isEnabled() && this.f24230i.canBeSpatialized(this.f24231j, format);
                }
            } finally {
            }
        }
        return z10;
    }

    private static boolean B(Format format) {
        String str = format.f21098m;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    protected static boolean C(int i10, boolean z10) {
        int formatSupport = RendererCapabilities.getFormatSupport(i10);
        return formatSupport == 4 || (z10 && formatSupport == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List D(Parameters parameters, boolean z10, int i10, z0 z0Var, int[] iArr) {
        return AudioTrackInfo.createForTrackGroup(i10, z0Var, parameters, iArr, z10, new com.google.common.base.i() { // from class: com.google.android.exoplayer2.trackselection.l
            @Override // com.google.common.base.i
            public final boolean apply(Object obj) {
                return this.f24379a.A((Format) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List E(Parameters parameters, String str, int i10, z0 z0Var, int[] iArr) {
        return TextTrackInfo.createForTrackGroup(i10, z0Var, parameters, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List F(Parameters parameters, int[] iArr, int i10, z0 z0Var, int[] iArr2) {
        return VideoTrackInfo.createForTrackGroup(i10, z0Var, parameters, iArr2, iArr[i10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int G(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int H(Integer num, Integer num2) {
        return 0;
    }

    private static void I(s.a aVar, int[][][] iArr, i3[] i3VarArr, q[] qVarArr) {
        boolean z10;
        boolean z11 = false;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < aVar.getRendererCount(); i12++) {
            int rendererType = aVar.getRendererType(i12);
            q qVar = qVarArr[i12];
            if ((rendererType == 1 || rendererType == 2) && qVar != null && L(iArr[i12], aVar.getTrackGroups(i12), qVar)) {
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
        if (i11 != -1 && i10 != -1) {
            z11 = true;
        }
        if (z10 && z11) {
            i3 i3Var = new i3(true);
            i3VarArr[i11] = i3Var;
            i3VarArr[i10] = i3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        boolean z10;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f24225d) {
            try {
                z10 = this.f24229h.N && !this.f24228g && Util.f25287a >= 32 && (spatializerWrapperV32 = this.f24230i) != null && spatializerWrapperV32.isSpatializationSupported();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            b();
        }
    }

    protected static String K(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    private static boolean L(int[][] iArr, b1 b1Var, q qVar) {
        if (qVar == null) {
            return false;
        }
        int iIndexOf = b1Var.indexOf(qVar.getTrackGroup());
        for (int i10 = 0; i10 < qVar.length(); i10++) {
            if (RendererCapabilities.getTunnelingSupport(iArr[iIndexOf][qVar.getIndexInTrackGroup(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private Pair Q(int i10, s.a aVar, int[][][] iArr, e.a aVar2, Comparator comparator) {
        int i11;
        RandomAccess randomAccessOf;
        s.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int rendererCount = aVar.getRendererCount();
        int i12 = 0;
        while (i12 < rendererCount) {
            if (i10 == aVar3.getRendererType(i12)) {
                b1 trackGroups = aVar3.getTrackGroups(i12);
                for (int i13 = 0; i13 < trackGroups.f23698a; i13++) {
                    z0 z0Var = trackGroups.get(i13);
                    List<e> listCreate = aVar2.create(i12, z0Var, iArr[i12][i13]);
                    boolean[] zArr = new boolean[z0Var.f23961a];
                    int i14 = 0;
                    while (i14 < z0Var.f23961a) {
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
                                while (i15 < z0Var.f23961a) {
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
            iArr2[i17] = ((e) list.get(i17)).f24287c;
        }
        e eVar3 = (e) list.get(0);
        return Pair.create(new q.a(eVar3.f24286b, iArr2), Integer.valueOf(eVar3.f24285a));
    }

    private void S(Parameters parameters) {
        boolean zEquals;
        Assertions.checkNotNull(parameters);
        synchronized (this.f24225d) {
            zEquals = this.f24229h.equals(parameters);
            this.f24229h = parameters;
        }
        if (zEquals) {
            return;
        }
        if (parameters.N && this.f24226e == null) {
            Log.w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        b();
    }

    private static void s(s.a aVar, Parameters parameters, q.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            b1 trackGroups = aVar.getTrackGroups(i10);
            if (parameters.hasSelectionOverride(i10, trackGroups)) {
                d selectionOverride = parameters.getSelectionOverride(i10, trackGroups);
                aVarArr[i10] = (selectionOverride == null || selectionOverride.f24282b.length == 0) ? null : new q.a(trackGroups.get(selectionOverride.f24281a), selectionOverride.f24282b, selectionOverride.f24284e);
            }
        }
    }

    private static void t(s.a aVar, TrackSelectionParameters trackSelectionParameters, q.a[] aVarArr) {
        int rendererCount = aVar.getRendererCount();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            u(aVar.getTrackGroups(i10), trackSelectionParameters, map);
        }
        u(aVar.getUnmappedTrackGroups(), trackSelectionParameters, map);
        for (int i11 = 0; i11 < rendererCount; i11++) {
            w wVar = (w) map.get(Integer.valueOf(aVar.getRendererType(i11)));
            if (wVar != null) {
                aVarArr[i11] = (wVar.f24398b.isEmpty() || aVar.getTrackGroups(i11).indexOf(wVar.f24397a) == -1) ? null : new q.a(wVar.f24397a, Ints.toArray(wVar.f24398b));
            }
        }
    }

    private static void u(b1 b1Var, TrackSelectionParameters trackSelectionParameters, Map map) {
        w wVar;
        for (int i10 = 0; i10 < b1Var.f23698a; i10++) {
            w wVar2 = (w) trackSelectionParameters.f24313z.get(b1Var.get(i10));
            if (wVar2 != null && ((wVar = (w) map.get(Integer.valueOf(wVar2.getType()))) == null || (wVar.f24398b.isEmpty() && !wVar2.f24398b.isEmpty()))) {
                map.put(Integer.valueOf(wVar2.getType()), wVar2);
            }
        }
    }

    protected static int v(Format format, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f21089c)) {
            return 4;
        }
        String strK = K(str);
        String strK2 = K(format.f21089c);
        if (strK2 == null || strK == null) {
            return (z10 && strK2 == null) ? 1 : 0;
        }
        if (strK2.startsWith(strK) || strK.startsWith(strK2)) {
            return 3;
        }
        return Util.splitAtFirst(strK2, "-")[0].equals(Util.splitAtFirst(strK, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int w(z0 z0Var, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < z0Var.f23961a; i14++) {
                Format format = z0Var.getFormat(i14);
                int i15 = format.f21103r;
                if (i15 > 0 && (i12 = format.f21104s) > 0) {
                    Point pointX = x(z10, i10, i11, i15, i12);
                    int i16 = format.f21103r;
                    int i17 = format.f21104s;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointX.x * 0.98f)) && i17 >= ((int) (pointX.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Point x(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.Util.ceilDivide(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.x(boolean, int, int, int, int):android.graphics.Point");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int y(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int z(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    protected q.a[] M(s.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) {
        String str;
        int rendererCount = aVar.getRendererCount();
        q.a[] aVarArr = new q.a[rendererCount];
        Pair pairR = R(aVar, iArr, iArr2, parameters);
        if (pairR != null) {
            aVarArr[((Integer) pairR.second).intValue()] = (q.a) pairR.first;
        }
        Pair pairN = N(aVar, iArr, iArr2, parameters);
        if (pairN != null) {
            aVarArr[((Integer) pairN.second).intValue()] = (q.a) pairN.first;
        }
        if (pairN == null) {
            str = null;
        } else {
            Object obj = pairN.first;
            str = ((q.a) obj).f24380a.getFormat(((q.a) obj).f24381b[0]).f21089c;
        }
        Pair pairP = P(aVar, iArr, parameters, str);
        if (pairP != null) {
            aVarArr[((Integer) pairP.second).intValue()] = (q.a) pairP.first;
        }
        for (int i10 = 0; i10 < rendererCount; i10++) {
            int rendererType = aVar.getRendererType(i10);
            if (rendererType != 2 && rendererType != 1 && rendererType != 3) {
                aVarArr[i10] = O(rendererType, aVar.getTrackGroups(i10), iArr[i10], parameters);
            }
        }
        return aVarArr;
    }

    protected Pair N(s.a aVar, int[][][] iArr, int[] iArr2, final Parameters parameters) {
        final boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < aVar.getRendererCount()) {
                if (2 == aVar.getRendererType(i10) && aVar.getTrackGroups(i10).f23698a > 0) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        return Q(1, aVar, iArr, new e.a() { // from class: com.google.android.exoplayer2.trackselection.h
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e.a
            public final List create(int i11, z0 z0Var, int[] iArr3) {
                return this.f24374a.D(parameters, z10, i11, z0Var, iArr3);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.AudioTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    protected q.a O(int i10, b1 b1Var, int[][] iArr, Parameters parameters) {
        z0 z0Var = null;
        b bVar = null;
        int i11 = 0;
        for (int i12 = 0; i12 < b1Var.f23698a; i12++) {
            z0 z0Var2 = b1Var.get(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < z0Var2.f23961a; i13++) {
                if (C(iArr2[i13], parameters.O)) {
                    b bVar2 = new b(z0Var2.getFormat(i13), iArr2[i13]);
                    if (bVar == null || bVar2.compareTo(bVar) > 0) {
                        z0Var = z0Var2;
                        i11 = i13;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (z0Var == null) {
            return null;
        }
        return new q.a(z0Var, i11);
    }

    protected Pair P(s.a aVar, int[][][] iArr, final Parameters parameters, final String str) {
        return Q(3, aVar, iArr, new e.a() { // from class: com.google.android.exoplayer2.trackselection.j
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e.a
            public final List create(int i10, z0 z0Var, int[] iArr2) {
                return DefaultTrackSelector.E(parameters, str, i10, z0Var, iArr2);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.k
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.TextTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    protected Pair R(s.a aVar, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        return Q(2, aVar, iArr, new e.a() { // from class: com.google.android.exoplayer2.trackselection.f
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.e.a
            public final List create(int i10, z0 z0Var, int[] iArr3) {
                return DefaultTrackSelector.F(parameters, iArr2, i10, z0Var, iArr3);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.VideoTrackInfo.compareSelections((List) obj, (List) obj2);
            }
        });
    }

    public Parameters.a buildUponParameters() {
        return getParameters().buildUpon();
    }

    @Override // com.google.android.exoplayer2.trackselection.s
    protected final Pair f(s.a aVar, int[][][] iArr, int[] iArr2, w.b bVar, s3 s3Var) {
        Parameters parameters;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f24225d) {
            try {
                parameters = this.f24229h;
                if (parameters.N && Util.f25287a >= 32 && (spatializerWrapperV32 = this.f24230i) != null) {
                    spatializerWrapperV32.ensureInitialized(this, (Looper) Assertions.checkStateNotNull(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int rendererCount = aVar.getRendererCount();
        q.a[] aVarArrM = M(aVar, iArr, iArr2, parameters);
        t(aVar, parameters, aVarArrM);
        s(aVar, parameters, aVarArrM);
        for (int i10 = 0; i10 < rendererCount; i10++) {
            int rendererType = aVar.getRendererType(i10);
            if (parameters.getRendererDisabled(i10) || parameters.A.contains(Integer.valueOf(rendererType))) {
                aVarArrM[i10] = null;
            }
        }
        q[] qVarArrCreateTrackSelections = this.f24227f.createTrackSelections(aVarArrM, a(), bVar, s3Var);
        i3[] i3VarArr = new i3[rendererCount];
        for (int i11 = 0; i11 < rendererCount; i11++) {
            i3VarArr[i11] = (parameters.getRendererDisabled(i11) || parameters.A.contains(Integer.valueOf(aVar.getRendererType(i11))) || (aVar.getRendererType(i11) != -2 && qVarArrCreateTrackSelections[i11] == null)) ? null : i3.f22958b;
        }
        if (parameters.P) {
            I(aVar, iArr, i3VarArr, qVarArrCreateTrackSelections);
        }
        return Pair.create(i3VarArr, qVarArrCreateTrackSelections);
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public boolean isSetParametersSupported() {
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public void release() {
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f24225d) {
            try {
                if (Util.f25287a >= 32 && (spatializerWrapperV32 = this.f24230i) != null) {
                    spatializerWrapperV32.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.release();
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        boolean zEquals;
        synchronized (this.f24225d) {
            zEquals = this.f24231j.equals(audioAttributes);
            this.f24231j = audioAttributes;
        }
        if (zEquals) {
            return;
        }
        J();
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public void setParameters(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters instanceof Parameters) {
            S((Parameters) trackSelectionParameters);
        }
        S(new Parameters.a().W(trackSelectionParameters).build());
    }

    public DefaultTrackSelector(Context context) {
        this(context, new a.b());
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public Parameters getParameters() {
        Parameters parameters;
        synchronized (this.f24225d) {
            parameters = this.f24229h;
        }
        return parameters;
    }

    public DefaultTrackSelector(Context context, q.b bVar) {
        this(context, Parameters.getDefaults(context), bVar);
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters) {
        this(context, trackSelectionParameters, new a.b());
    }

    @Deprecated
    public DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, q.b bVar) {
        this(trackSelectionParameters, bVar, (Context) null);
    }

    @Deprecated
    public void setParameters(c cVar) {
        S(cVar.build());
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters, q.b bVar) {
        this(trackSelectionParameters, bVar, context);
    }

    public void setParameters(Parameters.a aVar) {
        S(aVar.build());
    }

    private DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, q.b bVar, Context context) {
        this.f24225d = new Object();
        this.f24226e = context != null ? context.getApplicationContext() : null;
        this.f24227f = bVar;
        if (trackSelectionParameters instanceof Parameters) {
            this.f24229h = (Parameters) trackSelectionParameters;
        } else {
            this.f24229h = (context == null ? Parameters.T : Parameters.getDefaults(context)).buildUpon().W(trackSelectionParameters).build();
        }
        this.f24231j = AudioAttributes.f21425h;
        boolean z10 = context != null && Util.isTv(context);
        this.f24228g = z10;
        if (!z10 && context != null && Util.f25287a >= 32) {
            this.f24230i = SpatializerWrapperV32.tryCreateInstance(context);
        }
        if (this.f24229h.N && context == null) {
            Log.w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }
}

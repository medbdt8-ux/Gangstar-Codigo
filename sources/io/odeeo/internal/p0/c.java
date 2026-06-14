package io.odeeo.internal.p0;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.c0.l0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.g;
import io.odeeo.internal.d.n;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.r0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.p0.a;
import io.odeeo.internal.p0.c;
import io.odeeo.internal.p0.d;
import io.odeeo.internal.p0.f;
import io.odeeo.internal.p0.i;
import io.odeeo.internal.p0.j;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.p2;
import io.odeeo.internal.w0.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class c extends io.odeeo.internal.p0.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f73826f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p2<Integer> f73827g = p2.from(new Comparator() { // from class: tb.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return io.odeeo.internal.p0.c.a((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p2<Integer> f73828h = p2.from(new Comparator() { // from class: tb.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return io.odeeo.internal.p0.c.b((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.b f73829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<d> f73830e;

    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f73831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f73832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f73833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f73834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f73835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f73836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f73837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f73838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f73839i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f73840j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f73841k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f73842l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f73843m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f73844n;

        public b(t tVar, d dVar, int i10) {
            int i11;
            int iA;
            int iA2;
            this.f73833c = dVar;
            this.f73832b = c.a(tVar.f71239c);
            int i12 = 0;
            this.f73834d = c.a(i10, false);
            int i13 = 0;
            while (true) {
                i11 = Integer.MAX_VALUE;
                if (i13 >= dVar.f73907m.size()) {
                    iA = 0;
                    i13 = Integer.MAX_VALUE;
                    break;
                } else {
                    iA = c.a(tVar, dVar.f73907m.get(i13), false);
                    if (iA > 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f73836f = i13;
            this.f73835e = iA;
            this.f73837g = Integer.bitCount(tVar.f71241e & dVar.f73908n);
            boolean z10 = true;
            this.f73840j = (tVar.f71240d & 1) != 0;
            int i14 = tVar.f71261y;
            this.f73841k = i14;
            this.f73842l = tVar.f71262z;
            int i15 = tVar.f71244h;
            this.f73843m = i15;
            if ((i15 != -1 && i15 > dVar.f73910p) || (i14 != -1 && i14 > dVar.f73909o)) {
                z10 = false;
            }
            this.f73831a = z10;
            String[] systemLanguageCodes = g0.getSystemLanguageCodes();
            int i16 = 0;
            while (true) {
                if (i16 >= systemLanguageCodes.length) {
                    iA2 = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iA2 = c.a(tVar, systemLanguageCodes[i16], false);
                    if (iA2 > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f73838h = i16;
            this.f73839i = iA2;
            while (true) {
                if (i12 < dVar.f73911q.size()) {
                    String str = tVar.f71248l;
                    if (str != null && str.equals(dVar.f73911q.get(i12))) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
            this.f73844n = i11;
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            p2 p2VarReverse = (this.f73831a && this.f73834d) ? c.f73827g : c.f73827g.reverse();
            y yVarCompare = y.start().compareFalseFirst(this.f73834d, bVar.f73834d).compare(Integer.valueOf(this.f73836f), Integer.valueOf(bVar.f73836f), p2.natural().reverse()).compare(this.f73835e, bVar.f73835e).compare(this.f73837g, bVar.f73837g).compareFalseFirst(this.f73831a, bVar.f73831a).compare(Integer.valueOf(this.f73844n), Integer.valueOf(bVar.f73844n), p2.natural().reverse()).compare(Integer.valueOf(this.f73843m), Integer.valueOf(bVar.f73843m), this.f73833c.f73915u ? c.f73827g.reverse() : c.f73828h).compareFalseFirst(this.f73840j, bVar.f73840j).compare(Integer.valueOf(this.f73838h), Integer.valueOf(bVar.f73838h), p2.natural().reverse()).compare(this.f73839i, bVar.f73839i).compare(Integer.valueOf(this.f73841k), Integer.valueOf(bVar.f73841k), p2VarReverse).compare(Integer.valueOf(this.f73842l), Integer.valueOf(bVar.f73842l), p2VarReverse);
            Integer numValueOf = Integer.valueOf(this.f73843m);
            Integer numValueOf2 = Integer.valueOf(bVar.f73843m);
            if (!g0.areEqual(this.f73832b, bVar.f73832b)) {
                p2VarReverse = c.f73828h;
            }
            return yVarCompare.compare(numValueOf, numValueOf2, p2VarReverse).result();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.p0.c$c, reason: collision with other inner class name */
    public static final class C0998c implements Comparable<C0998c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f73845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f73846b;

        public C0998c(t tVar, int i10) {
            this.f73845a = (tVar.f71240d & 1) != 0;
            this.f73846b = c.a(i10, false);
        }

        @Override // java.lang.Comparable
        public int compareTo(C0998c c0998c) {
            return y.start().compareFalseFirst(this.f73846b, c0998c.f73846b).compareFalseFirst(this.f73845a, c0998c.f73845a).result();
        }
    }

    public static final class d extends j {
        public static final d O;

        @Deprecated
        public static final d P;
        public static final g.a<d> Q;
        public final int B;
        public final boolean C;
        public final boolean D;
        public final boolean E;
        public final boolean F;
        public final boolean G;
        public final boolean H;
        public final boolean I;
        public final boolean J;
        public final boolean K;
        public final boolean L;
        public final SparseArray<Map<l0, f>> M;
        public final SparseBooleanArray N;

        static {
            d dVarBuild = new e().build();
            O = dVarBuild;
            P = dVarBuild;
            Q = new g.a() { // from class: tb.d
                @Override // io.odeeo.internal.d.g.a
                public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                    return new c.e(bundle).build();
                }
            };
        }

        public static d getDefaults(Context context) {
            return new e(context).build();
        }

        @Override // io.odeeo.internal.p0.j
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return super.equals(dVar) && this.C == dVar.C && this.D == dVar.D && this.E == dVar.E && this.F == dVar.F && this.G == dVar.G && this.H == dVar.H && this.I == dVar.I && this.B == dVar.B && this.J == dVar.J && this.K == dVar.K && this.L == dVar.L && a(this.N, dVar.N) && a(this.M, dVar.M);
        }

        public final boolean getRendererDisabled(int i10) {
            return this.N.get(i10);
        }

        @Nullable
        @Deprecated
        public final f getSelectionOverride(int i10, l0 l0Var) {
            Map<l0, f> map = this.M.get(i10);
            if (map != null) {
                return map.get(l0Var);
            }
            return null;
        }

        @Deprecated
        public final boolean hasSelectionOverride(int i10, l0 l0Var) {
            Map<l0, f> map = this.M.get(i10);
            return map != null && map.containsKey(l0Var);
        }

        @Override // io.odeeo.internal.p0.j
        public int hashCode() {
            return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + this.B) * 31) + (this.J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0);
        }

        @Override // io.odeeo.internal.p0.j, io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(b(1000), this.C);
            bundle.putBoolean(b(1001), this.D);
            bundle.putBoolean(b(1002), this.E);
            bundle.putBoolean(b(1003), this.F);
            bundle.putBoolean(b(1004), this.G);
            bundle.putBoolean(b(1005), this.H);
            bundle.putBoolean(b(1006), this.I);
            bundle.putInt(b(1007), this.B);
            bundle.putBoolean(b(1008), this.J);
            bundle.putBoolean(b(1009), this.K);
            bundle.putBoolean(b(1010), this.L);
            a(bundle, this.M);
            bundle.putIntArray(b(1014), a(this.N));
            return bundle;
        }

        public d(e eVar) {
            super(eVar);
            this.C = eVar.f73847y;
            this.D = eVar.f73848z;
            this.E = eVar.A;
            this.F = eVar.B;
            this.G = eVar.C;
            this.H = eVar.D;
            this.I = eVar.E;
            this.B = eVar.F;
            this.J = eVar.G;
            this.K = eVar.H;
            this.L = eVar.I;
            this.M = eVar.J;
            this.N = eVar.K;
        }

        public static void a(Bundle bundle, SparseArray<Map<l0, f>> sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry<l0, f> entry : sparseArray.valueAt(i10).entrySet()) {
                    f value = entry.getValue();
                    if (value != null) {
                        sparseArray2.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(b(1011), io.odeeo.internal.y0.d.toArray(arrayList));
                bundle.putParcelableArrayList(b(1012), io.odeeo.internal.s0.c.toBundleArrayList(arrayList2));
                bundle.putSparseParcelableArray(b(1013), io.odeeo.internal.s0.c.toBundleSparseArray(sparseArray2));
            }
        }

        @Override // io.odeeo.internal.p0.j
        public e buildUpon() {
            return new e(this);
        }

        public static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        public static int[] a(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        public static boolean a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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

        public static boolean a(SparseArray<Map<l0, f>> sparseArray, SparseArray<Map<l0, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !a(sparseArray.valueAt(i10), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        public static boolean a(Map<l0, f> map, Map<l0, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<l0, f> entry : map.entrySet()) {
                l0 key = entry.getKey();
                if (!map2.containsKey(key) || !g0.areEqual(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static final class e extends j.a {
        public boolean A;
        public boolean B;
        public boolean C;
        public boolean D;
        public boolean E;
        public int F;
        public boolean G;
        public boolean H;
        public boolean I;
        public final SparseArray<Map<l0, f>> J;
        public final SparseBooleanArray K;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f73847y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f73848z;

        @Deprecated
        public final e clearSelectionOverride(int i10, l0 l0Var) {
            Map<l0, f> map = this.J.get(i10);
            if (map != null && map.containsKey(l0Var)) {
                map.remove(l0Var);
                if (map.isEmpty()) {
                    this.J.remove(i10);
                }
            }
            return this;
        }

        @Deprecated
        public final e clearSelectionOverrides(int i10) {
            Map<l0, f> map = this.J.get(i10);
            if (map != null && !map.isEmpty()) {
                this.J.remove(i10);
            }
            return this;
        }

        public e setAllowAudioMixedChannelCountAdaptiveness(boolean z10) {
            this.E = z10;
            return this;
        }

        public e setAllowAudioMixedMimeTypeAdaptiveness(boolean z10) {
            this.C = z10;
            return this;
        }

        public e setAllowAudioMixedSampleRateAdaptiveness(boolean z10) {
            this.D = z10;
            return this;
        }

        public e setAllowMultipleAdaptiveSelections(boolean z10) {
            this.I = z10;
            return this;
        }

        public e setAllowVideoMixedMimeTypeAdaptiveness(boolean z10) {
            this.f73848z = z10;
            return this;
        }

        public e setAllowVideoNonSeamlessAdaptiveness(boolean z10) {
            this.A = z10;
            return this;
        }

        public e setDisabledTextTrackSelectionFlags(int i10) {
            this.F = i10;
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public /* bridge */ /* synthetic */ j.a setDisabledTrackTypes(Set set) {
            return setDisabledTrackTypes((Set<Integer>) set);
        }

        public e setExceedAudioConstraintsIfNecessary(boolean z10) {
            this.B = z10;
            return this;
        }

        public e setExceedRendererCapabilitiesIfNecessary(boolean z10) {
            this.G = z10;
            return this;
        }

        public e setExceedVideoConstraintsIfNecessary(boolean z10) {
            this.f73847y = z10;
            return this;
        }

        public final e setRendererDisabled(int i10, boolean z10) {
            if (this.K.get(i10) == z10) {
                return this;
            }
            if (z10) {
                this.K.put(i10, true);
            } else {
                this.K.delete(i10);
            }
            return this;
        }

        @Deprecated
        public final e setSelectionOverride(int i10, l0 l0Var, @Nullable f fVar) {
            Map<l0, f> map = this.J.get(i10);
            if (map == null) {
                map = new HashMap<>();
                this.J.put(i10, map);
            }
            if (map.containsKey(l0Var) && g0.areEqual(map.get(l0Var), fVar)) {
                return this;
            }
            map.put(l0Var, fVar);
            return this;
        }

        public e setTunnelingEnabled(boolean z10) {
            this.H = z10;
            return this;
        }

        public final void a() {
            this.f73847y = true;
            this.f73848z = false;
            this.A = true;
            this.B = true;
            this.C = false;
            this.D = false;
            this.E = false;
            this.F = 0;
            this.G = true;
            this.H = false;
            this.I = true;
        }

        @Override // io.odeeo.internal.p0.j.a
        public d build() {
            return new d(this);
        }

        public e c(j jVar) {
            super.b(jVar);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e clearVideoSizeConstraints() {
            super.clearVideoSizeConstraints();
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e clearViewportSizeConstraints() {
            super.clearViewportSizeConstraints();
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setDisabledTrackTypes(Set<Integer> set) {
            super.setDisabledTrackTypes(set);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setForceHighestSupportedBitrate(boolean z10) {
            super.setForceHighestSupportedBitrate(z10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setForceLowestBitrate(boolean z10) {
            super.setForceLowestBitrate(z10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxAudioBitrate(int i10) {
            super.setMaxAudioBitrate(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxAudioChannelCount(int i10) {
            super.setMaxAudioChannelCount(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxVideoBitrate(int i10) {
            super.setMaxVideoBitrate(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxVideoFrameRate(int i10) {
            super.setMaxVideoFrameRate(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxVideoSize(int i10, int i11) {
            super.setMaxVideoSize(i10, i11);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMaxVideoSizeSd() {
            super.setMaxVideoSizeSd();
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMinVideoBitrate(int i10) {
            super.setMinVideoBitrate(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMinVideoFrameRate(int i10) {
            super.setMinVideoFrameRate(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setMinVideoSize(int i10, int i11) {
            super.setMinVideoSize(i10, i11);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredAudioLanguage(@Nullable String str) {
            super.setPreferredAudioLanguage(str);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredAudioLanguages(String... strArr) {
            super.setPreferredAudioLanguages(strArr);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredAudioMimeType(@Nullable String str) {
            super.setPreferredAudioMimeType(str);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredAudioMimeTypes(String... strArr) {
            super.setPreferredAudioMimeTypes(strArr);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredAudioRoleFlags(int i10) {
            super.setPreferredAudioRoleFlags(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredTextLanguage(@Nullable String str) {
            super.setPreferredTextLanguage(str);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
            super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredTextLanguages(String... strArr) {
            super.setPreferredTextLanguages(strArr);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredTextRoleFlags(int i10) {
            super.setPreferredTextRoleFlags(i10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredVideoMimeType(@Nullable String str) {
            super.setPreferredVideoMimeType(str);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setPreferredVideoMimeTypes(String... strArr) {
            super.setPreferredVideoMimeTypes(strArr);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setSelectUndeterminedTextLanguage(boolean z10) {
            super.setSelectUndeterminedTextLanguage(z10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setTrackSelectionOverrides(i iVar) {
            super.setTrackSelectionOverrides(iVar);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setViewportSize(int i10, int i11, boolean z10) {
            super.setViewportSize(i10, i11, z10);
            return this;
        }

        @Override // io.odeeo.internal.p0.j.a
        public e setViewportSizeToPhysicalDisplaySize(Context context, boolean z10) {
            super.setViewportSizeToPhysicalDisplaySize(context, z10);
            return this;
        }

        @Deprecated
        public e() {
            this.J = new SparseArray<>();
            this.K = new SparseBooleanArray();
            a();
        }

        @Deprecated
        public final e clearSelectionOverrides() {
            if (this.J.size() == 0) {
                return this;
            }
            this.J.clear();
            return this;
        }

        public e(Context context) {
            super(context);
            this.J = new SparseArray<>();
            this.K = new SparseBooleanArray();
            a();
        }

        public e(d dVar) {
            super(dVar);
            this.F = dVar.B;
            this.f73847y = dVar.C;
            this.f73848z = dVar.D;
            this.A = dVar.E;
            this.B = dVar.F;
            this.C = dVar.G;
            this.D = dVar.H;
            this.E = dVar.I;
            this.G = dVar.J;
            this.H = dVar.K;
            this.I = dVar.L;
            this.J = a((SparseArray<Map<l0, f>>) dVar.M);
            this.K = dVar.N.clone();
        }

        public static SparseArray<Map<l0, f>> a(SparseArray<Map<l0, f>> sparseArray) {
            SparseArray<Map<l0, f>> sparseArray2 = new SparseArray<>();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                sparseArray2.put(sparseArray.keyAt(i10), new HashMap(sparseArray.valueAt(i10)));
            }
            return sparseArray2;
        }

        public final void a(Bundle bundle) {
            int[] intArray = bundle.getIntArray(d.b(1011));
            List listFromBundleNullableList = io.odeeo.internal.s0.c.fromBundleNullableList(l0.f70617e, bundle.getParcelableArrayList(d.b(1012)), h1.of());
            SparseArray sparseArrayFromBundleNullableSparseArray = io.odeeo.internal.s0.c.fromBundleNullableSparseArray(f.f73849e, bundle.getSparseParcelableArray(d.b(1013)), new SparseArray());
            if (intArray == null || intArray.length != listFromBundleNullableList.size()) {
                return;
            }
            for (int i10 = 0; i10 < intArray.length; i10++) {
                setSelectionOverride(intArray[i10], (l0) listFromBundleNullableList.get(i10), (f) sparseArrayFromBundleNullableSparseArray.get(i10));
            }
        }

        public e(Bundle bundle) {
            super(bundle);
            d dVar = d.O;
            setExceedVideoConstraintsIfNecessary(bundle.getBoolean(d.b(1000), dVar.C));
            setAllowVideoMixedMimeTypeAdaptiveness(bundle.getBoolean(d.b(1001), dVar.D));
            setAllowVideoNonSeamlessAdaptiveness(bundle.getBoolean(d.b(1002), dVar.E));
            setExceedAudioConstraintsIfNecessary(bundle.getBoolean(d.b(1003), dVar.F));
            setAllowAudioMixedMimeTypeAdaptiveness(bundle.getBoolean(d.b(1004), dVar.G));
            setAllowAudioMixedSampleRateAdaptiveness(bundle.getBoolean(d.b(1005), dVar.H));
            setAllowAudioMixedChannelCountAdaptiveness(bundle.getBoolean(d.b(1006), dVar.I));
            setDisabledTextTrackSelectionFlags(bundle.getInt(d.b(1007), dVar.B));
            setExceedRendererCapabilitiesIfNecessary(bundle.getBoolean(d.b(1008), dVar.J));
            setTunnelingEnabled(bundle.getBoolean(d.b(1009), dVar.K));
            setAllowMultipleAdaptiveSelections(bundle.getBoolean(d.b(1010), dVar.L));
            this.J = new SparseArray<>();
            a(bundle);
            this.K = a(bundle.getIntArray(d.b(1014)));
        }

        public final SparseBooleanArray a(@Nullable int[] iArr) {
            if (iArr == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
            for (int i10 : iArr) {
                sparseBooleanArray.append(i10, true);
            }
            return sparseBooleanArray;
        }
    }

    public static final class f implements io.odeeo.internal.d.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g.a<f> f73849e = new g.a() { // from class: tb.e
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return c.f.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f73851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f73853d;

        public f(int i10, int... iArr) {
            this(i10, iArr, 0);
        }

        public static /* synthetic */ f a(Bundle bundle) {
            boolean z10 = false;
            int i10 = bundle.getInt(a(0), -1);
            int[] intArray = bundle.getIntArray(a(1));
            int i11 = bundle.getInt(a(2), -1);
            if (i10 >= 0 && i11 >= 0) {
                z10 = true;
            }
            io.odeeo.internal.s0.a.checkArgument(z10);
            io.odeeo.internal.s0.a.checkNotNull(intArray);
            return new f(i10, intArray, i11);
        }

        public boolean containsTrack(int i10) {
            for (int i11 : this.f73851b) {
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
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f73850a == fVar.f73850a && Arrays.equals(this.f73851b, fVar.f73851b) && this.f73853d == fVar.f73853d;
        }

        public int hashCode() {
            return (((this.f73850a * 31) + Arrays.hashCode(this.f73851b)) * 31) + this.f73853d;
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(a(0), this.f73850a);
            bundle.putIntArray(a(1), this.f73851b);
            bundle.putInt(a(2), this.f73853d);
            return bundle;
        }

        public f(int i10, int[] iArr, int i11) {
            this.f73850a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f73851b = iArrCopyOf;
            this.f73852c = iArr.length;
            this.f73853d = i11;
            Arrays.sort(iArrCopyOf);
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public static final class g implements Comparable<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f73854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f73855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f73856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f73857d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f73858e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f73859f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f73860g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f73861h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f73862i;

        public g(t tVar, d dVar, int i10, @Nullable String str) {
            int iA;
            boolean z10 = false;
            this.f73855b = c.a(i10, false);
            int i11 = tVar.f71240d & (~dVar.B);
            this.f73856c = (i11 & 1) != 0;
            this.f73857d = (i11 & 2) != 0;
            h1<String> h1VarOf = dVar.f73912r.isEmpty() ? h1.of("") : dVar.f73912r;
            int i12 = 0;
            while (true) {
                if (i12 >= h1VarOf.size()) {
                    i12 = Integer.MAX_VALUE;
                    iA = 0;
                    break;
                } else {
                    iA = c.a(tVar, h1VarOf.get(i12), dVar.f73914t);
                    if (iA > 0) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f73858e = i12;
            this.f73859f = iA;
            int iBitCount = Integer.bitCount(tVar.f71241e & dVar.f73913s);
            this.f73860g = iBitCount;
            this.f73862i = (tVar.f71241e & 1088) != 0;
            int iA2 = c.a(tVar, str, c.a(str) == null);
            this.f73861h = iA2;
            if (iA > 0 || ((dVar.f73912r.isEmpty() && iBitCount > 0) || this.f73856c || (this.f73857d && iA2 > 0))) {
                z10 = true;
            }
            this.f73854a = z10;
        }

        @Override // java.lang.Comparable
        public int compareTo(g gVar) {
            y yVarCompare = y.start().compareFalseFirst(this.f73855b, gVar.f73855b).compare(Integer.valueOf(this.f73858e), Integer.valueOf(gVar.f73858e), p2.natural().reverse()).compare(this.f73859f, gVar.f73859f).compare(this.f73860g, gVar.f73860g).compareFalseFirst(this.f73856c, gVar.f73856c).compare(Boolean.valueOf(this.f73857d), Boolean.valueOf(gVar.f73857d), this.f73859f == 0 ? p2.natural() : p2.natural().reverse()).compare(this.f73861h, gVar.f73861h);
            if (this.f73860g == 0) {
                yVarCompare = yVarCompare.compareTrueFirst(this.f73862i, gVar.f73862i);
            }
            return yVarCompare.result();
        }
    }

    public static final class h implements Comparable<h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f73863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f73864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f73865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f73866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f73867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f73868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f73869g;

        /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public h(io.odeeo.internal.d.t r7, io.odeeo.internal.p0.c.d r8, int r9, boolean r10) {
            /*
                r6 = this;
                r6.<init>()
                r6.f73864b = r8
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r1 = 1
                r2 = 0
                r3 = -1
                if (r10 == 0) goto L33
                int r4 = r7.f71253q
                if (r4 == r3) goto L14
                int r5 = r8.f73895a
                if (r4 > r5) goto L33
            L14:
                int r4 = r7.f71254r
                if (r4 == r3) goto L1c
                int r5 = r8.f73896b
                if (r4 > r5) goto L33
            L1c:
                float r4 = r7.f71255s
                int r5 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r5 == 0) goto L29
                int r5 = r8.f73897c
                float r5 = (float) r5
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 > 0) goto L33
            L29:
                int r4 = r7.f71244h
                if (r4 == r3) goto L31
                int r5 = r8.f73898d
                if (r4 > r5) goto L33
            L31:
                r4 = r1
                goto L34
            L33:
                r4 = r2
            L34:
                r6.f73863a = r4
                if (r10 == 0) goto L5e
                int r10 = r7.f71253q
                if (r10 == r3) goto L40
                int r4 = r8.f73899e
                if (r10 < r4) goto L5e
            L40:
                int r10 = r7.f71254r
                if (r10 == r3) goto L48
                int r4 = r8.f73900f
                if (r10 < r4) goto L5e
            L48:
                float r10 = r7.f71255s
                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r0 == 0) goto L55
                int r0 = r8.f73901g
                float r0 = (float) r0
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 < 0) goto L5e
            L55:
                int r10 = r7.f71244h
                if (r10 == r3) goto L5f
                int r0 = r8.f73902h
                if (r10 < r0) goto L5e
                goto L5f
            L5e:
                r1 = r2
            L5f:
                r6.f73865c = r1
                boolean r9 = io.odeeo.internal.p0.c.a(r9, r2)
                r6.f73866d = r9
                int r9 = r7.f71244h
                r6.f73867e = r9
                int r9 = r7.getPixelCount()
                r6.f73868f = r9
            L71:
                io.odeeo.internal.w0.h1<java.lang.String> r9 = r8.f73906l
                int r9 = r9.size()
                if (r2 >= r9) goto L8d
                java.lang.String r9 = r7.f71248l
                if (r9 == 0) goto L8a
                io.odeeo.internal.w0.h1<java.lang.String> r10 = r8.f73906l
                java.lang.Object r10 = r10.get(r2)
                boolean r9 = r9.equals(r10)
                if (r9 == 0) goto L8a
                goto L90
            L8a:
                int r2 = r2 + 1
                goto L71
            L8d:
                r2 = 2147483647(0x7fffffff, float:NaN)
            L90:
                r6.f73869g = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p0.c.h.<init>(io.odeeo.internal.d.t, io.odeeo.internal.p0.c$d, int, boolean):void");
        }

        @Override // java.lang.Comparable
        public int compareTo(h hVar) {
            p2 p2VarReverse = (this.f73863a && this.f73866d) ? c.f73827g : c.f73827g.reverse();
            return y.start().compareFalseFirst(this.f73866d, hVar.f73866d).compareFalseFirst(this.f73863a, hVar.f73863a).compareFalseFirst(this.f73865c, hVar.f73865c).compare(Integer.valueOf(this.f73869g), Integer.valueOf(hVar.f73869g), p2.natural().reverse()).compare(Integer.valueOf(this.f73867e), Integer.valueOf(hVar.f73867e), this.f73864b.f73915u ? c.f73827g.reverse() : c.f73828h).compare(Integer.valueOf(this.f73868f), Integer.valueOf(hVar.f73868f), p2VarReverse).compare(Integer.valueOf(this.f73867e), Integer.valueOf(hVar.f73867e), p2VarReverse).result();
        }
    }

    @Deprecated
    public c() {
        this(d.O, new a.b());
    }

    public static /* synthetic */ int a(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public static /* synthetic */ int b(Integer num, Integer num2) {
        return 0;
    }

    public e buildUponParameters() {
        return getParameters().buildUpon();
    }

    @Override // io.odeeo.internal.p0.k
    public boolean isSetParametersSupported() {
        return true;
    }

    @Override // io.odeeo.internal.p0.k
    public void setParameters(j jVar) {
        if (jVar instanceof d) {
            a((d) jVar);
        }
        a(new e(this.f73830e.get()).c(jVar).build());
    }

    @Deprecated
    public c(d.b bVar) {
        this(d.O, bVar);
    }

    public final boolean b(f.a aVar, d dVar, int i10) {
        return dVar.hasSelectionOverride(i10, aVar.getTrackGroups(i10));
    }

    public final boolean c(f.a aVar, d dVar, int i10) {
        return dVar.getRendererDisabled(i10) || dVar.f73918x.contains(Integer.valueOf(aVar.getRendererType(i10)));
    }

    @Override // io.odeeo.internal.p0.k
    public d getParameters() {
        return this.f73830e.get();
    }

    public c(Context context) {
        this(context, new a.b());
    }

    public c(Context context, d.b bVar) {
        this(d.getDefaults(context), bVar);
    }

    public final void a(d dVar) {
        io.odeeo.internal.s0.a.checkNotNull(dVar);
        if (this.f73830e.getAndSet(dVar).equals(dVar)) {
            return;
        }
        b();
    }

    @Nullable
    public d.a b(l0 l0Var, int[][] iArr, int i10, d dVar, boolean z10) throws n {
        d.a aVarA = (dVar.f73916v || dVar.f73915u || !z10) ? null : a(l0Var, iArr, i10, dVar);
        return aVarA == null ? a(l0Var, iArr, dVar) : aVarA;
    }

    public c(d dVar, d.b bVar) {
        this.f73829d = bVar;
        this.f73830e = new AtomicReference<>(dVar);
    }

    public void setParameters(e eVar) {
        a(eVar.build());
    }

    public static int b(k0 k0Var, int[] iArr, int i10, @Nullable String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, List<Integer> list) {
        int i19 = 0;
        for (int i20 = 0; i20 < list.size(); i20++) {
            int iIntValue = list.get(i20).intValue();
            if (a(k0Var.getFormat(iIntValue), str, iArr[iIntValue], i10, i11, i12, i13, i14, i15, i16, i17, i18)) {
                i19++;
            }
        }
        return i19;
    }

    @Override // io.odeeo.internal.p0.f
    public final Pair<r0[], io.odeeo.internal.p0.d[]> a(f.a aVar, int[][][] iArr, int[] iArr2, t.a aVar2, y0 y0Var) throws n {
        d dVar = this.f73830e.get();
        int rendererCount = aVar.getRendererCount();
        d.a[] aVarArrA = a(aVar, iArr, iArr2, dVar);
        SparseArray<Pair<i.c, Integer>> sparseArrayA = a(aVar, dVar);
        for (int i10 = 0; i10 < sparseArrayA.size(); i10++) {
            Pair<i.c, Integer> pairValueAt = sparseArrayA.valueAt(i10);
            a(aVar, aVarArrA, sparseArrayA.keyAt(i10), (i.c) pairValueAt.first, ((Integer) pairValueAt.second).intValue());
        }
        for (int i11 = 0; i11 < rendererCount; i11++) {
            if (b(aVar, dVar, i11)) {
                aVarArrA[i11] = a(aVar, dVar, i11);
            }
        }
        for (int i12 = 0; i12 < rendererCount; i12++) {
            if (c(aVar, dVar, i12)) {
                aVarArrA[i12] = null;
            }
        }
        io.odeeo.internal.p0.d[] dVarArrCreateTrackSelections = this.f73829d.createTrackSelections(aVarArrA, a(), aVar2, y0Var);
        r0[] r0VarArr = new r0[rendererCount];
        for (int i13 = 0; i13 < rendererCount; i13++) {
            r0VarArr[i13] = (dVar.getRendererDisabled(i13) || dVar.f73918x.contains(Integer.valueOf(aVar.getRendererType(i13))) || (aVar.getRendererType(i13) != -2 && dVarArrCreateTrackSelections[i13] == null)) ? null : r0.f71234b;
        }
        if (dVar.K) {
            a(aVar, iArr, r0VarArr, dVarArrCreateTrackSelections);
        }
        return Pair.create(r0VarArr, dVarArrCreateTrackSelections);
    }

    public final d.a a(f.a aVar, d dVar, int i10) {
        l0 trackGroups = aVar.getTrackGroups(i10);
        f selectionOverride = dVar.getSelectionOverride(i10, trackGroups);
        if (selectionOverride == null) {
            return null;
        }
        return new d.a(trackGroups.get(selectionOverride.f73850a), selectionOverride.f73851b, selectionOverride.f73853d);
    }

    public final SparseArray<Pair<i.c, Integer>> a(f.a aVar, d dVar) {
        SparseArray<Pair<i.c, Integer>> sparseArray = new SparseArray<>();
        int rendererCount = aVar.getRendererCount();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            l0 trackGroups = aVar.getTrackGroups(i10);
            for (int i11 = 0; i11 < trackGroups.f70618a; i11++) {
                a(sparseArray, dVar.f73917w.getOverride(trackGroups.get(i11)), i10);
            }
        }
        l0 unmappedTrackGroups = aVar.getUnmappedTrackGroups();
        for (int i12 = 0; i12 < unmappedTrackGroups.f70618a; i12++) {
            a(sparseArray, dVar.f73917w.getOverride(unmappedTrackGroups.get(i12)), -1);
        }
        return sparseArray;
    }

    public final void a(SparseArray<Pair<i.c, Integer>> sparseArray, @Nullable i.c cVar, int i10) {
        if (cVar == null) {
            return;
        }
        int trackType = cVar.getTrackType();
        Pair<i.c, Integer> pair = sparseArray.get(trackType);
        if (pair == null || ((i.c) pair.first).f73892b.isEmpty()) {
            sparseArray.put(trackType, Pair.create(cVar, Integer.valueOf(i10)));
        }
    }

    public final void a(f.a aVar, d.a[] aVarArr, int i10, i.c cVar, int i11) {
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            if (i11 == i12) {
                aVarArr[i12] = new d.a(cVar.f73891a, io.odeeo.internal.y0.d.toArray(cVar.f73892b));
            } else if (aVar.getRendererType(i12) == i10) {
                aVarArr[i12] = null;
            }
        }
    }

    public d.a[] a(f.a aVar, int[][][] iArr, int[] iArr2, d dVar) throws n {
        boolean z10;
        String str;
        int i10;
        String str2;
        b bVar;
        int i11;
        int rendererCount = aVar.getRendererCount();
        d.a[] aVarArr = new d.a[rendererCount];
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        boolean z12 = false;
        while (true) {
            if (i13 >= rendererCount) {
                break;
            }
            if (2 == aVar.getRendererType(i13)) {
                if (!z11) {
                    d.a aVarB = b(aVar.getTrackGroups(i13), iArr[i13], iArr2[i13], dVar, true);
                    aVarArr[i13] = aVarB;
                    z11 = aVarB != null;
                }
                z12 |= aVar.getTrackGroups(i13).f70618a > 0;
            }
            i13++;
        }
        int i14 = 0;
        int i15 = -1;
        String str3 = null;
        b bVar2 = null;
        while (i14 < rendererCount) {
            if (z10 == aVar.getRendererType(i14)) {
                boolean z13 = (dVar.L || !z12) ? z10 : false;
                i10 = i15;
                str2 = str3;
                bVar = bVar2;
                i11 = i14;
                Pair<d.a, b> pairA = a(aVar.getTrackGroups(i14), iArr[i14], iArr2[i14], dVar, z13);
                if (pairA != null && (bVar == null || ((b) pairA.second).compareTo(bVar) > 0)) {
                    if (i10 != -1) {
                        aVarArr[i10] = null;
                    }
                    d.a aVar2 = (d.a) pairA.first;
                    aVarArr[i11] = aVar2;
                    str3 = aVar2.f73870a.getFormat(aVar2.f73871b[0]).f71239c;
                    bVar2 = (b) pairA.second;
                    i15 = i11;
                }
                i14 = i11 + 1;
                z10 = true;
            } else {
                i10 = i15;
                str2 = str3;
                bVar = bVar2;
                i11 = i14;
            }
            i15 = i10;
            bVar2 = bVar;
            str3 = str2;
            i14 = i11 + 1;
            z10 = true;
        }
        String str4 = str3;
        int i16 = -1;
        g gVar = null;
        while (i12 < rendererCount) {
            int rendererType = aVar.getRendererType(i12);
            if (rendererType == 1) {
                str = str4;
            } else if (rendererType == 2) {
                str = str4;
            } else if (rendererType != 3) {
                aVarArr[i12] = a(rendererType, aVar.getTrackGroups(i12), iArr[i12], dVar);
                str = str4;
            } else {
                str = str4;
                Pair<d.a, g> pairA2 = a(aVar.getTrackGroups(i12), iArr[i12], dVar, str);
                if (pairA2 != null && (gVar == null || ((g) pairA2.second).compareTo(gVar) > 0)) {
                    if (i16 != -1) {
                        aVarArr[i16] = null;
                    }
                    aVarArr[i12] = (d.a) pairA2.first;
                    gVar = (g) pairA2.second;
                    i16 = i12;
                }
            }
            i12++;
            str4 = str;
        }
        return aVarArr;
    }

    @Nullable
    public static d.a a(l0 l0Var, int[][] iArr, int i10, d dVar) {
        l0 l0Var2 = l0Var;
        d dVar2 = dVar;
        int i11 = dVar2.E ? 24 : 16;
        boolean z10 = dVar2.D && (i10 & i11) != 0;
        int i12 = 0;
        while (i12 < l0Var2.f70618a) {
            k0 k0Var = l0Var2.get(i12);
            int i13 = i12;
            int[] iArrA = a(k0Var, iArr[i12], z10, i11, dVar2.f73895a, dVar2.f73896b, dVar2.f73897c, dVar2.f73898d, dVar2.f73899e, dVar2.f73900f, dVar2.f73901g, dVar2.f73902h, dVar2.f73903i, dVar2.f73904j, dVar2.f73905k);
            if (iArrA.length > 0) {
                return new d.a(k0Var, iArrA);
            }
            i12 = i13 + 1;
            l0Var2 = l0Var;
            dVar2 = dVar;
        }
        return null;
    }

    public static int[] a(k0 k0Var, int[] iArr, boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, boolean z11) {
        String str;
        int i21;
        int i22;
        HashSet hashSet;
        if (k0Var.f70612a < 2) {
            return f73826f;
        }
        List<Integer> listA = a(k0Var, i19, i20, z11);
        if (listA.size() < 2) {
            return f73826f;
        }
        if (z10) {
            str = null;
        } else {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i23 = 0;
            int i24 = 0;
            while (i24 < listA.size()) {
                String str3 = k0Var.getFormat(listA.get(i24).intValue()).f71248l;
                if (hashSet2.add(str3)) {
                    i21 = i23;
                    i22 = i24;
                    hashSet = hashSet2;
                    int iB = b(k0Var, iArr, i10, str3, i11, i12, i13, i14, i15, i16, i17, i18, listA);
                    if (iB > i21) {
                        i23 = iB;
                        str2 = str3;
                    }
                    i24 = i22 + 1;
                    hashSet2 = hashSet;
                } else {
                    i21 = i23;
                    i22 = i24;
                    hashSet = hashSet2;
                }
                i23 = i21;
                i24 = i22 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        }
        a(k0Var, iArr, i10, str, i11, i12, i13, i14, i15, i16, i17, i18, listA);
        return listA.size() < 2 ? f73826f : io.odeeo.internal.y0.d.toArray(listA);
    }

    public static void a(k0 k0Var, int[] iArr, int i10, @Nullable String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!a(k0Var.getFormat(iIntValue), str, iArr[iIntValue], i10, i11, i12, i13, i14, i15, i16, i17, i18)) {
                list.remove(size);
            }
        }
    }

    public static boolean a(io.odeeo.internal.d.t tVar, @Nullable String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        int i20;
        if ((tVar.f71241e & 16384) != 0 || !a(i10, false) || (i10 & i11) == 0) {
            return false;
        }
        if (str != null && !g0.areEqual(tVar.f71248l, str)) {
            return false;
        }
        int i21 = tVar.f71253q;
        if (i21 != -1 && (i16 > i21 || i21 > i12)) {
            return false;
        }
        int i22 = tVar.f71254r;
        if (i22 != -1 && (i17 > i22 || i22 > i13)) {
            return false;
        }
        float f10 = tVar.f71255s;
        return (f10 == -1.0f || (((float) i18) <= f10 && f10 <= ((float) i14))) && (i20 = tVar.f71244h) != -1 && i19 <= i20 && i20 <= i15;
    }

    @Nullable
    public static d.a a(l0 l0Var, int[][] iArr, d dVar) {
        int i10 = -1;
        k0 k0Var = null;
        h hVar = null;
        for (int i11 = 0; i11 < l0Var.f70618a; i11++) {
            k0 k0Var2 = l0Var.get(i11);
            List<Integer> listA = a(k0Var2, dVar.f73903i, dVar.f73904j, dVar.f73905k);
            int[] iArr2 = iArr[i11];
            for (int i12 = 0; i12 < k0Var2.f70612a; i12++) {
                io.odeeo.internal.d.t format = k0Var2.getFormat(i12);
                if ((format.f71241e & 16384) == 0 && a(iArr2[i12], dVar.J)) {
                    h hVar2 = new h(format, dVar, iArr2[i12], listA.contains(Integer.valueOf(i12)));
                    if ((hVar2.f73863a || dVar.C) && (hVar == null || hVar2.compareTo(hVar) > 0)) {
                        k0Var = k0Var2;
                        i10 = i12;
                        hVar = hVar2;
                    }
                }
            }
        }
        if (k0Var == null) {
            return null;
        }
        return new d.a(k0Var, i10);
    }

    @Nullable
    public Pair<d.a, b> a(l0 l0Var, int[][] iArr, int i10, d dVar, boolean z10) throws n {
        d.a aVar = null;
        int i11 = -1;
        int i12 = -1;
        b bVar = null;
        for (int i13 = 0; i13 < l0Var.f70618a; i13++) {
            k0 k0Var = l0Var.get(i13);
            int[] iArr2 = iArr[i13];
            for (int i14 = 0; i14 < k0Var.f70612a; i14++) {
                if (a(iArr2[i14], dVar.J)) {
                    b bVar2 = new b(k0Var.getFormat(i14), dVar, iArr2[i14]);
                    if ((bVar2.f73831a || dVar.F) && (bVar == null || bVar2.compareTo(bVar) > 0)) {
                        i11 = i13;
                        i12 = i14;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        k0 k0Var2 = l0Var.get(i11);
        if (!dVar.f73916v && !dVar.f73915u && z10) {
            int[] iArrA = a(k0Var2, iArr[i11], i12, dVar.f73910p, dVar.G, dVar.H, dVar.I);
            if (iArrA.length > 1) {
                aVar = new d.a(k0Var2, iArrA);
            }
        }
        if (aVar == null) {
            aVar = new d.a(k0Var2, i12);
        }
        return Pair.create(aVar, (b) io.odeeo.internal.s0.a.checkNotNull(bVar));
    }

    public static int[] a(k0 k0Var, int[] iArr, int i10, int i11, boolean z10, boolean z11, boolean z12) {
        io.odeeo.internal.d.t format = k0Var.getFormat(i10);
        int[] iArr2 = new int[k0Var.f70612a];
        int i12 = 0;
        for (int i13 = 0; i13 < k0Var.f70612a; i13++) {
            if (i13 == i10 || a(k0Var.getFormat(i13), iArr[i13], format, i11, z10, z11, z12)) {
                iArr2[i12] = i13;
                i12++;
            }
        }
        return Arrays.copyOf(iArr2, i12);
    }

    public static boolean a(io.odeeo.internal.d.t tVar, int i10, io.odeeo.internal.d.t tVar2, int i11, boolean z10, boolean z11, boolean z12) {
        int i12;
        int i13;
        String str;
        int i14;
        if (!a(i10, false) || (i12 = tVar.f71244h) == -1 || i12 > i11) {
            return false;
        }
        if (!z12 && ((i14 = tVar.f71261y) == -1 || i14 != tVar2.f71261y)) {
            return false;
        }
        if (z10 || ((str = tVar.f71248l) != null && TextUtils.equals(str, tVar2.f71248l))) {
            return z11 || ((i13 = tVar.f71262z) != -1 && i13 == tVar2.f71262z);
        }
        return false;
    }

    @Nullable
    public Pair<d.a, g> a(l0 l0Var, int[][] iArr, d dVar, @Nullable String str) throws n {
        int i10 = -1;
        k0 k0Var = null;
        g gVar = null;
        for (int i11 = 0; i11 < l0Var.f70618a; i11++) {
            k0 k0Var2 = l0Var.get(i11);
            int[] iArr2 = iArr[i11];
            for (int i12 = 0; i12 < k0Var2.f70612a; i12++) {
                if (a(iArr2[i12], dVar.J)) {
                    g gVar2 = new g(k0Var2.getFormat(i12), dVar, iArr2[i12], str);
                    if (gVar2.f73854a && (gVar == null || gVar2.compareTo(gVar) > 0)) {
                        k0Var = k0Var2;
                        i10 = i12;
                        gVar = gVar2;
                    }
                }
            }
        }
        if (k0Var == null) {
            return null;
        }
        return Pair.create(new d.a(k0Var, i10), (g) io.odeeo.internal.s0.a.checkNotNull(gVar));
    }

    @Nullable
    public d.a a(int i10, l0 l0Var, int[][] iArr, d dVar) throws n {
        k0 k0Var = null;
        C0998c c0998c = null;
        int i11 = 0;
        for (int i12 = 0; i12 < l0Var.f70618a; i12++) {
            k0 k0Var2 = l0Var.get(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < k0Var2.f70612a; i13++) {
                if (a(iArr2[i13], dVar.J)) {
                    C0998c c0998c2 = new C0998c(k0Var2.getFormat(i13), iArr2[i13]);
                    if (c0998c == null || c0998c2.compareTo(c0998c) > 0) {
                        k0Var = k0Var2;
                        i11 = i13;
                        c0998c = c0998c2;
                    }
                }
            }
        }
        if (k0Var == null) {
            return null;
        }
        return new d.a(k0Var, i11);
    }

    public static void a(f.a aVar, int[][][] iArr, r0[] r0VarArr, io.odeeo.internal.p0.d[] dVarArr) {
        boolean z10;
        boolean z11 = false;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < aVar.getRendererCount(); i12++) {
            int rendererType = aVar.getRendererType(i12);
            io.odeeo.internal.p0.d dVar = dVarArr[i12];
            if ((rendererType == 1 || rendererType == 2) && dVar != null && a(iArr[i12], aVar.getTrackGroups(i12), dVar)) {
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
            r0 r0Var = new r0(true);
            r0VarArr[i11] = r0Var;
            r0VarArr[i10] = r0Var;
        }
    }

    public static boolean a(int[][] iArr, l0 l0Var, io.odeeo.internal.p0.d dVar) {
        if (dVar == null) {
            return false;
        }
        int iIndexOf = l0Var.indexOf(dVar.getTrackGroup());
        for (int i10 = 0; i10 < dVar.length(); i10++) {
            if (q0.getTunnelingSupport(iArr[iIndexOf][dVar.getIndexInTrackGroup(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(int i10, boolean z10) {
        int formatSupport = q0.getFormatSupport(i10);
        return formatSupport == 4 || (z10 && formatSupport == 3);
    }

    @Nullable
    public static String a(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static int a(io.odeeo.internal.d.t tVar, @Nullable String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(tVar.f71239c)) {
            return 4;
        }
        String strA = a(str);
        String strA2 = a(tVar.f71239c);
        if (strA2 == null || strA == null) {
            return (z10 && strA2 == null) ? 1 : 0;
        }
        if (strA2.startsWith(strA) || strA.startsWith(strA2)) {
            return 3;
        }
        return g0.splitAtFirst(strA2, "-")[0].equals(g0.splitAtFirst(strA, "-")[0]) ? 2 : 0;
    }

    public static List<Integer> a(k0 k0Var, int i10, int i11, boolean z10) {
        int i12;
        ArrayList arrayList = new ArrayList(k0Var.f70612a);
        for (int i13 = 0; i13 < k0Var.f70612a; i13++) {
            arrayList.add(Integer.valueOf(i13));
        }
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            int i14 = Integer.MAX_VALUE;
            for (int i15 = 0; i15 < k0Var.f70612a; i15++) {
                io.odeeo.internal.d.t format = k0Var.getFormat(i15);
                int i16 = format.f71253q;
                if (i16 > 0 && (i12 = format.f71254r) > 0) {
                    Point pointA = a(z10, i10, i11, i16, i12);
                    int i17 = format.f71253q;
                    int i18 = format.f71254r;
                    int i19 = i17 * i18;
                    if (i17 >= ((int) (pointA.x * 0.98f)) && i18 >= ((int) (pointA.y * 0.98f)) && i19 < i14) {
                        i14 = i19;
                    }
                }
            }
            if (i14 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int pixelCount = k0Var.getFormat(((Integer) arrayList.get(size)).intValue()).getPixelCount();
                    if (pixelCount == -1 || pixelCount > i14) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Point a(boolean r3, int r4, int r5, int r6, int r7) {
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
            int r4 = io.odeeo.internal.s0.g0.ceilDivide(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = io.odeeo.internal.s0.g0.ceilDivide(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p0.c.a(boolean, int, int, int, int):android.graphics.Point");
    }
}

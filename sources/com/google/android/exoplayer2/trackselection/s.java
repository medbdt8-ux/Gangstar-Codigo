package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.i3;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f24385c;

    private static int c(RendererCapabilities[] rendererCapabilitiesArr, z0 z0Var, int[] iArr, boolean z10) {
        int length = rendererCapabilitiesArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < rendererCapabilitiesArr.length; i11++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < z0Var.f23961a; i12++) {
                iMax = Math.max(iMax, RendererCapabilities.getFormatSupport(rendererCapabilities.supportsFormat(z0Var.getFormat(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] d(RendererCapabilities rendererCapabilities, z0 z0Var) {
        int[] iArr = new int[z0Var.f23961a];
        for (int i10 = 0; i10 < z0Var.f23961a; i10++) {
            iArr[i10] = rendererCapabilities.supportsFormat(z0Var.getFormat(i10));
        }
        return iArr;
    }

    private static int[] e(RendererCapabilities[] rendererCapabilitiesArr) {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = rendererCapabilitiesArr[i10].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    protected abstract Pair f(a aVar, int[][][] iArr, int[] iArr2, w.b bVar, s3 s3Var);

    @Nullable
    public final a getCurrentMappedTrackInfo() {
        return this.f24385c;
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public final void onSelectionActivated(@Nullable Object obj) {
        this.f24385c = (a) obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.y
    public final z selectTracks(RendererCapabilities[] rendererCapabilitiesArr, b1 b1Var, w.b bVar, s3 s3Var) throws ExoPlaybackException {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        z0[][] z0VarArr = new z0[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = b1Var.f23698a;
            z0VarArr[i10] = new z0[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrE = e(rendererCapabilitiesArr);
        for (int i12 = 0; i12 < b1Var.f23698a; i12++) {
            z0 z0Var = b1Var.get(i12);
            int iC = c(rendererCapabilitiesArr, z0Var, iArr, z0Var.f23963c == 5);
            int[] iArrD = iC == rendererCapabilitiesArr.length ? new int[z0Var.f23961a] : d(rendererCapabilitiesArr[iC], z0Var);
            int i13 = iArr[iC];
            z0VarArr[iC][i13] = z0Var;
            iArr2[iC][i13] = iArrD;
            iArr[iC] = i13 + 1;
        }
        b1[] b1VarArr = new b1[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i14 = 0; i14 < rendererCapabilitiesArr.length; i14++) {
            int i15 = iArr[i14];
            b1VarArr[i14] = new b1((z0[]) Util.nullSafeArrayCopy(z0VarArr[i14], i15));
            iArr2[i14] = (int[][]) Util.nullSafeArrayCopy(iArr2[i14], i15);
            strArr[i14] = rendererCapabilitiesArr[i14].getName();
            iArr3[i14] = rendererCapabilitiesArr[i14].getTrackType();
        }
        a aVar = new a(strArr, iArr3, b1VarArr, iArrE, iArr2, new b1((z0[]) Util.nullSafeArrayCopy(z0VarArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair pairF = f(aVar, iArr2, iArrE, bVar, s3Var);
        return new z((i3[]) pairF.first, (q[]) pairF.second, TrackSelectionUtil.buildTracks(aVar, (t[]) pairF.second), aVar);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f24387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f24388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b1[] f24389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f24390e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f24391f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final b1 f24392g;

        a(String[] strArr, int[] iArr, b1[] b1VarArr, int[] iArr2, int[][][] iArr3, b1 b1Var) {
            this.f24387b = strArr;
            this.f24388c = iArr;
            this.f24389d = b1VarArr;
            this.f24391f = iArr3;
            this.f24390e = iArr2;
            this.f24392g = b1Var;
            this.f24386a = iArr.length;
        }

        public int getAdaptiveSupport(int i10, int i11, boolean z10) {
            int i12 = this.f24389d[i10].get(i11).f23961a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int trackSupport = getTrackSupport(i10, i11, i14);
                if (trackSupport == 4 || (z10 && trackSupport == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return getAdaptiveSupport(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int getCapabilities(int i10, int i11, int i12) {
            return this.f24391f[i10][i11][i12];
        }

        public int getRendererCount() {
            return this.f24386a;
        }

        public String getRendererName(int i10) {
            return this.f24387b[i10];
        }

        public int getRendererSupport(int i10) {
            int iMax = 0;
            for (int[] iArr : this.f24391f[i10]) {
                for (int i11 : iArr) {
                    int formatSupport = RendererCapabilities.getFormatSupport(i11);
                    int i12 = 1;
                    if (formatSupport != 0 && formatSupport != 1 && formatSupport != 2) {
                        if (formatSupport != 3) {
                            if (formatSupport == 4) {
                                return 3;
                            }
                            throw new IllegalStateException();
                        }
                        i12 = 2;
                    }
                    iMax = Math.max(iMax, i12);
                }
            }
            return iMax;
        }

        public int getRendererType(int i10) {
            return this.f24388c[i10];
        }

        public b1 getTrackGroups(int i10) {
            return this.f24389d[i10];
        }

        public int getTrackSupport(int i10, int i11, int i12) {
            return RendererCapabilities.getFormatSupport(getCapabilities(i10, i11, i12));
        }

        public int getTypeSupport(int i10) {
            int iMax = 0;
            for (int i11 = 0; i11 < this.f24386a; i11++) {
                if (this.f24388c[i11] == i10) {
                    iMax = Math.max(iMax, getRendererSupport(i11));
                }
            }
            return iMax;
        }

        public b1 getUnmappedTrackGroups() {
            return this.f24392g;
        }

        public int getAdaptiveSupport(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f24389d[i10].get(i11).getFormat(iArr[i12]).f21098m;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !Util.areEqual(str, str2);
                }
                iMin = Math.min(iMin, RendererCapabilities.getAdaptiveSupport(this.f24391f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f24390e[i10]) : iMin;
        }
    }
}

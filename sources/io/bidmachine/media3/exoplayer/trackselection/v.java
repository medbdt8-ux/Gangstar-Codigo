package io.bidmachine.media3.exoplayer.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.l4;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public abstract class v extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f60969c;

    private static int d(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z10) {
        int length = rendererCapabilitiesArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < rendererCapabilitiesArr.length; i11++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < trackGroup.f57687a; i12++) {
                iMax = Math.max(iMax, RendererCapabilities.getFormatSupport(rendererCapabilities.supportsFormat(trackGroup.getFormat(i12))));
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

    private static int[] e(RendererCapabilities rendererCapabilities, TrackGroup trackGroup) {
        int[] iArr = new int[trackGroup.f57687a];
        for (int i10 = 0; i10 < trackGroup.f57687a; i10++) {
            iArr[i10] = rendererCapabilities.supportsFormat(trackGroup.getFormat(i10));
        }
        return iArr;
    }

    private static int[] f(RendererCapabilities[] rendererCapabilitiesArr) {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = rendererCapabilitiesArr[i10].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    protected abstract Pair g(a aVar, int[][][] iArr, int[] iArr2, z.b bVar, Timeline timeline);

    @Nullable
    public final a getCurrentMappedTrackInfo() {
        return this.f60969c;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public final void onSelectionActivated(@Nullable Object obj) {
        this.f60969c = (a) obj;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y
    public final z selectTracks(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, z.b bVar, Timeline timeline) throws ExoPlaybackException {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = trackGroupArray.f60510a;
            trackGroupArr[i10] = new TrackGroup[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrF = f(rendererCapabilitiesArr);
        for (int i12 = 0; i12 < trackGroupArray.f60510a; i12++) {
            TrackGroup trackGroup = trackGroupArray.get(i12);
            int iD = d(rendererCapabilitiesArr, trackGroup, iArr, trackGroup.f57689c == 5);
            int[] iArrE = iD == rendererCapabilitiesArr.length ? new int[trackGroup.f57687a] : e(rendererCapabilitiesArr[iD], trackGroup);
            int i13 = iArr[iD];
            trackGroupArr[iD][i13] = trackGroup;
            iArr2[iD][i13] = iArrE;
            iArr[iD] = i13 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i14 = 0; i14 < rendererCapabilitiesArr.length; i14++) {
            int i15 = iArr[i14];
            trackGroupArrayArr[i14] = new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[i14], i15));
            iArr2[i14] = (int[][]) Util.nullSafeArrayCopy(iArr2[i14], i15);
            strArr[i14] = rendererCapabilitiesArr[i14].getName();
            iArr3[i14] = rendererCapabilitiesArr[i14].getTrackType();
        }
        a aVar = new a(strArr, iArr3, trackGroupArrayArr, iArrF, iArr2, new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair pairG = g(aVar, iArr2, iArrF, bVar, timeline);
        return new z((l4[]) pairG.first, (t[]) pairG.second, TrackSelectionUtil.buildTracks(aVar, (w[]) pairG.second), aVar);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f60971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f60972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TrackGroupArray[] f60973d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f60974e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f60975f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final TrackGroupArray f60976g;

        a(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f60971b = strArr;
            this.f60972c = iArr;
            this.f60973d = trackGroupArrayArr;
            this.f60975f = iArr3;
            this.f60974e = iArr2;
            this.f60976g = trackGroupArray;
            this.f60970a = iArr.length;
        }

        public int getAdaptiveSupport(int i10, int i11, boolean z10) {
            int i12 = this.f60973d[i10].get(i11).f57687a;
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
            return this.f60975f[i10][i11][i12];
        }

        public int getRendererCount() {
            return this.f60970a;
        }

        public String getRendererName(int i10) {
            return this.f60971b[i10];
        }

        public int getRendererSupport(int i10) {
            int iMax = 0;
            for (int[] iArr : this.f60975f[i10]) {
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
            return this.f60972c[i10];
        }

        public TrackGroupArray getTrackGroups(int i10) {
            return this.f60973d[i10];
        }

        public int getTrackSupport(int i10, int i11, int i12) {
            return RendererCapabilities.getFormatSupport(getCapabilities(i10, i11, i12));
        }

        public int getTypeSupport(int i10) {
            int iMax = 0;
            for (int i11 = 0; i11 < this.f60970a; i11++) {
                if (this.f60972c[i11] == i10) {
                    iMax = Math.max(iMax, getRendererSupport(i11));
                }
            }
            return iMax;
        }

        public TrackGroupArray getUnmappedTrackGroups() {
            return this.f60976g;
        }

        public int getAdaptiveSupport(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f60973d[i10].get(i11).getFormat(iArr[i12]).f57309o;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, RendererCapabilities.getAdaptiveSupport(this.f60975f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f60974e[i10]) : iMin;
        }
    }
}

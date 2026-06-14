package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.collect.Lists;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class k0 implements y, y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y[] f60629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f60630b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f60632e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private y.a f60635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TrackGroupArray f60636i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x0 f60638k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f60633f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f60634g = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f60631c = new IdentityHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y[] f60637j = new y[0];

    private static final class a implements io.bidmachine.media3.exoplayer.trackselection.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.exoplayer.trackselection.t f60639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TrackGroup f60640b;

        public a(io.bidmachine.media3.exoplayer.trackselection.t tVar, TrackGroup trackGroup) {
            this.f60639a = tVar;
            this.f60640b = trackGroup;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void disable() {
            this.f60639a.disable();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void enable() {
            this.f60639a.enable();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f60639a.equals(aVar.f60639a) && this.f60640b.equals(aVar.f60640b);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public int evaluateQueueSize(long j10, List<? extends a8.m> list) {
            return this.f60639a.evaluateQueueSize(j10, list);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public boolean excludeTrack(int i10, long j10) {
            return this.f60639a.excludeTrack(i10, j10);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public Format getFormat(int i10) {
            return this.f60640b.getFormat(this.f60639a.getIndexInTrackGroup(i10));
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public int getIndexInTrackGroup(int i10) {
            return this.f60639a.getIndexInTrackGroup(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public long getLatestBitrateEstimate() {
            return this.f60639a.getLatestBitrateEstimate();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public Format getSelectedFormat() {
            return this.f60640b.getFormat(this.f60639a.getSelectedIndexInTrackGroup());
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectedIndex() {
            return this.f60639a.getSelectedIndex();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectedIndexInTrackGroup() {
            return this.f60639a.getSelectedIndexInTrackGroup();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        @Nullable
        public Object getSelectionData() {
            return this.f60639a.getSelectionData();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectionReason() {
            return this.f60639a.getSelectionReason();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public TrackGroup getTrackGroup() {
            return this.f60640b;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public int getType() {
            return this.f60639a.getType();
        }

        public int hashCode() {
            return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f60640b.hashCode()) * 31) + this.f60639a.hashCode();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public int indexOf(Format format) {
            return this.f60639a.indexOf(this.f60640b.indexOf(format));
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public boolean isTrackExcluded(int i10, long j10) {
            return this.f60639a.isTrackExcluded(i10, j10);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public int length() {
            return this.f60639a.length();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void onDiscontinuity() {
            this.f60639a.onDiscontinuity();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void onPlayWhenReadyChanged(boolean z10) {
            this.f60639a.onPlayWhenReadyChanged(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void onPlaybackSpeed(float f10) {
            this.f60639a.onPlaybackSpeed(f10);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void onRebuffer() {
            this.f60639a.onRebuffer();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public boolean shouldCancelChunkLoad(long j10, a8.e eVar, List<? extends a8.m> list) {
            return this.f60639a.shouldCancelChunkLoad(j10, eVar, list);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr) {
            this.f60639a.updateSelectedTrack(j10, j11, j12, list, nVarArr);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
        public int indexOf(int i10) {
            return this.f60639a.indexOf(i10);
        }
    }

    public k0(h hVar, long[] jArr, y... yVarArr) {
        this.f60632e = hVar;
        this.f60629a = yVarArr;
        this.f60638k = hVar.empty();
        this.f60630b = new boolean[yVarArr.length];
        for (int i10 = 0; i10 < yVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f60630b[i10] = true;
                this.f60629a[i10] = new f1(yVarArr[i10], j10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List b(y yVar) {
        return yVar.getTrackGroups().getTrackTypes();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        if (this.f60633f.isEmpty()) {
            return this.f60638k.continueLoading(l3Var);
        }
        int size = this.f60633f.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((y) this.f60633f.get(i10)).continueLoading(l3Var);
        }
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        for (y yVar : this.f60637j) {
            yVar.discardBuffer(j10, z10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        y[] yVarArr = this.f60637j;
        return (yVarArr.length > 0 ? yVarArr[0] : this.f60629a[0]).getAdjustedSeekPositionUs(j10, o4Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        return this.f60638k.getBufferedPositionUs();
    }

    public y getChildPeriod(int i10) {
        return this.f60630b[i10] ? ((f1) this.f60629a[i10]).getWrappedMediaPeriod() : this.f60629a[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return this.f60638k.getNextLoadPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.checkNotNull(this.f60636i);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f60638k.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        for (y yVar : this.f60629a) {
            yVar.maybeThrowPrepareError();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a
    public void onPrepared(y yVar) {
        this.f60633f.remove(yVar);
        if (!this.f60633f.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (y yVar2 : this.f60629a) {
            i10 += yVar2.getTrackGroups().f60510a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            y[] yVarArr = this.f60629a;
            if (i11 >= yVarArr.length) {
                this.f60636i = new TrackGroupArray(trackGroupArr);
                ((y.a) Assertions.checkNotNull(this.f60635h)).onPrepared(this);
                return;
            }
            TrackGroupArray trackGroups = yVarArr[i11].getTrackGroups();
            int i13 = trackGroups.f60510a;
            int i14 = 0;
            while (i14 < i13) {
                TrackGroup trackGroup = trackGroups.get(i14);
                Format[] formatArr = new Format[trackGroup.f57687a];
                for (int i15 = 0; i15 < trackGroup.f57687a; i15++) {
                    Format format = trackGroup.getFormat(i15);
                    Format.b bVarBuildUpon = format.buildUpon();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(CertificateUtil.DELIMITER);
                    String str = format.f57295a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    formatArr[i15] = bVarBuildUpon.setId(sb2.toString()).build();
                }
                TrackGroup trackGroup2 = new TrackGroup(i11 + CertificateUtil.DELIMITER + trackGroup.f57688b, formatArr);
                this.f60634g.put(trackGroup2, trackGroup);
                trackGroupArr[i12] = trackGroup2;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f60635h = aVar;
        Collections.addAll(this.f60633f, this.f60629a);
        for (y yVar : this.f60629a) {
            yVar.prepare(this, j10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        long j10 = -9223372036854775807L;
        for (y yVar : this.f60637j) {
            long discontinuity = yVar.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && yVar.seekToUs(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (y yVar2 : this.f60637j) {
                    if (yVar2 == yVar) {
                        break;
                    }
                    if (yVar2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = discontinuity;
            } else if (discontinuity != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        this.f60638k.reevaluateBuffer(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        long jSeekToUs = this.f60637j[0].seekToUs(j10);
        int i10 = 1;
        while (true) {
            y[] yVarArr = this.f60637j;
            if (i10 >= yVarArr.length) {
                return jSeekToUs;
            }
            if (yVarArr[i10].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        Integer num;
        int[] iArr = new int[tVarArr.length];
        int[] iArr2 = new int[tVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= tVarArr.length) {
                break;
            }
            w0 w0Var = w0VarArr[i11];
            num = w0Var != null ? (Integer) this.f60631c.get(w0Var) : null;
            iArr[i11] = num == null ? -1 : num.intValue();
            io.bidmachine.media3.exoplayer.trackselection.t tVar = tVarArr[i11];
            if (tVar != null) {
                String str = tVar.getTrackGroup().f57688b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(CertificateUtil.DELIMITER)));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        this.f60631c.clear();
        int length = tVarArr.length;
        w0[] w0VarArr2 = new w0[length];
        w0[] w0VarArr3 = new w0[tVarArr.length];
        Object[] objArr = new io.bidmachine.media3.exoplayer.trackselection.t[tVarArr.length];
        ArrayList arrayList = new ArrayList(this.f60629a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f60629a.length) {
            for (int i13 = i10; i13 < tVarArr.length; i13++) {
                w0VarArr3[i13] = iArr[i13] == i12 ? w0VarArr[i13] : num;
                if (iArr2[i13] == i12) {
                    io.bidmachine.media3.exoplayer.trackselection.t tVar2 = (io.bidmachine.media3.exoplayer.trackselection.t) Assertions.checkNotNull(tVarArr[i13]);
                    objArr[i13] = new a(tVar2, (TrackGroup) Assertions.checkNotNull((TrackGroup) this.f60634g.get(tVar2.getTrackGroup())));
                } else {
                    objArr[i13] = num;
                }
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jSelectTracks = this.f60629a[i12].selectTracks(objArr, zArr, w0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jSelectTracks;
            } else if (jSelectTracks != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < tVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    w0 w0Var2 = (w0) Assertions.checkNotNull(w0VarArr3[i15]);
                    w0VarArr2[i15] = w0VarArr3[i15];
                    this.f60631c.put(w0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    Assertions.checkState(w0VarArr3[i15] == 0);
                }
            }
            if (z10) {
                arrayList2.add(this.f60629a[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            i10 = 0;
            num = null;
        }
        int i16 = i10;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(w0VarArr2, i16, w0VarArr, i16, length);
        this.f60637j = (y[]) arrayList3.toArray(new y[i16]);
        this.f60638k = this.f60632e.create(arrayList3, Lists.transform(arrayList3, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.source.j0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return k0.b((y) obj);
            }
        }));
        return j11;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(y yVar) {
        ((y.a) Assertions.checkNotNull(this.f60635h)).onContinueLoadingRequested(this);
    }
}

package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.util.Assertions;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class f0 implements u, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u[] f23735a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f23737c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u.a f23740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b1 f23741h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r0 f23743j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f23738e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f23739f = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap f23736b = new IdentityHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u[] f23742i = new u[0];

    private static final class a implements com.google.android.exoplayer2.trackselection.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.trackselection.q f23744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z0 f23745b;

        public a(com.google.android.exoplayer2.trackselection.q qVar, z0 z0Var) {
            this.f23744a = qVar;
            this.f23745b = z0Var;
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public boolean blacklist(int i10, long j10) {
            return this.f23744a.blacklist(i10, j10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void disable() {
            this.f23744a.disable();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void enable() {
            this.f23744a.enable();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f23744a.equals(aVar.f23744a) && this.f23745b.equals(aVar.f23745b);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public int evaluateQueueSize(long j10, List<? extends y2.b> list) {
            return this.f23744a.evaluateQueueSize(j10, list);
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public Format getFormat(int i10) {
            return this.f23744a.getFormat(i10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public int getIndexInTrackGroup(int i10) {
            return this.f23744a.getIndexInTrackGroup(i10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public Format getSelectedFormat() {
            return this.f23744a.getSelectedFormat();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public int getSelectedIndex() {
            return this.f23744a.getSelectedIndex();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public int getSelectedIndexInTrackGroup() {
            return this.f23744a.getSelectedIndexInTrackGroup();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        @Nullable
        public Object getSelectionData() {
            return this.f23744a.getSelectionData();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public int getSelectionReason() {
            return this.f23744a.getSelectionReason();
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public z0 getTrackGroup() {
            return this.f23745b;
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public int getType() {
            return this.f23744a.getType();
        }

        public int hashCode() {
            return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23745b.hashCode()) * 31) + this.f23744a.hashCode();
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public int indexOf(Format format) {
            return this.f23744a.indexOf(format);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public boolean isBlacklisted(int i10, long j10) {
            return this.f23744a.isBlacklisted(i10, j10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public int length() {
            return this.f23744a.length();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void onDiscontinuity() {
            this.f23744a.onDiscontinuity();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void onPlayWhenReadyChanged(boolean z10) {
            this.f23744a.onPlayWhenReadyChanged(z10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void onPlaybackSpeed(float f10) {
            this.f23744a.onPlaybackSpeed(f10);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void onRebuffer() {
            this.f23744a.onRebuffer();
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public boolean shouldCancelChunkLoad(long j10, y2.a aVar, List<? extends y2.b> list) {
            return this.f23744a.shouldCancelChunkLoad(j10, aVar, list);
        }

        @Override // com.google.android.exoplayer2.trackselection.q
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends y2.b> list, y2.c[] cVarArr) {
            this.f23744a.updateSelectedTrack(j10, j11, j12, list, cVarArr);
        }

        @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
        public int indexOf(int i10) {
            return this.f23744a.indexOf(i10);
        }
    }

    private static final class b implements u, u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f23746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u.a f23748c;

        public b(u uVar, long j10) {
            this.f23746a = uVar;
            this.f23747b = j10;
        }

        @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
        public boolean continueLoading(long j10) {
            return this.f23746a.continueLoading(j10 - this.f23747b);
        }

        @Override // com.google.android.exoplayer2.source.u
        public void discardBuffer(long j10, boolean z10) {
            this.f23746a.discardBuffer(j10 - this.f23747b, z10);
        }

        @Override // com.google.android.exoplayer2.source.u
        public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
            return this.f23746a.getAdjustedSeekPositionUs(j10 - this.f23747b, k3Var) + this.f23747b;
        }

        @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
        public long getBufferedPositionUs() {
            long bufferedPositionUs = this.f23746a.getBufferedPositionUs();
            if (bufferedPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f23747b + bufferedPositionUs;
        }

        @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
        public long getNextLoadPositionUs() {
            long nextLoadPositionUs = this.f23746a.getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f23747b + nextLoadPositionUs;
        }

        @Override // com.google.android.exoplayer2.source.u
        public List<StreamKey> getStreamKeys(List<com.google.android.exoplayer2.trackselection.q> list) {
            return this.f23746a.getStreamKeys(list);
        }

        @Override // com.google.android.exoplayer2.source.u
        public b1 getTrackGroups() {
            return this.f23746a.getTrackGroups();
        }

        @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
        public boolean isLoading() {
            return this.f23746a.isLoading();
        }

        @Override // com.google.android.exoplayer2.source.u
        public void maybeThrowPrepareError() throws IOException {
            this.f23746a.maybeThrowPrepareError();
        }

        @Override // com.google.android.exoplayer2.source.u.a
        public void onPrepared(u uVar) {
            ((u.a) Assertions.checkNotNull(this.f23748c)).onPrepared(this);
        }

        @Override // com.google.android.exoplayer2.source.u
        public void prepare(u.a aVar, long j10) {
            this.f23748c = aVar;
            this.f23746a.prepare(this, j10 - this.f23747b);
        }

        @Override // com.google.android.exoplayer2.source.u
        public long readDiscontinuity() {
            long discontinuity = this.f23746a.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f23747b + discontinuity;
        }

        @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
        public void reevaluateBuffer(long j10) {
            this.f23746a.reevaluateBuffer(j10 - this.f23747b);
        }

        @Override // com.google.android.exoplayer2.source.u
        public long seekToUs(long j10) {
            return this.f23746a.seekToUs(j10 - this.f23747b) + this.f23747b;
        }

        @Override // com.google.android.exoplayer2.source.u
        public long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10) {
            q0[] q0VarArr2 = new q0[q0VarArr.length];
            int i10 = 0;
            while (true) {
                q0 childStream = null;
                if (i10 >= q0VarArr.length) {
                    break;
                }
                c cVar = (c) q0VarArr[i10];
                if (cVar != null) {
                    childStream = cVar.getChildStream();
                }
                q0VarArr2[i10] = childStream;
                i10++;
            }
            long jSelectTracks = this.f23746a.selectTracks(qVarArr, zArr, q0VarArr2, zArr2, j10 - this.f23747b);
            for (int i11 = 0; i11 < q0VarArr.length; i11++) {
                q0 q0Var = q0VarArr2[i11];
                if (q0Var == null) {
                    q0VarArr[i11] = null;
                } else {
                    q0 q0Var2 = q0VarArr[i11];
                    if (q0Var2 == null || ((c) q0Var2).getChildStream() != q0Var) {
                        q0VarArr[i11] = new c(q0Var, this.f23747b);
                    }
                }
            }
            return jSelectTracks + this.f23747b;
        }

        @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
        public void onContinueLoadingRequested(u uVar) {
            ((u.a) Assertions.checkNotNull(this.f23748c)).onContinueLoadingRequested(this);
        }
    }

    private static final class c implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q0 f23749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23750b;

        public c(q0 q0Var, long j10) {
            this.f23749a = q0Var;
            this.f23750b = j10;
        }

        public q0 getChildStream() {
            return this.f23749a;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public boolean isReady() {
            return this.f23749a.isReady();
        }

        @Override // com.google.android.exoplayer2.source.q0
        public void maybeThrowError() throws IOException {
            this.f23749a.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int readData(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int data = this.f23749a.readData(d2Var, decoderInputBuffer, i10);
            if (data == -4) {
                decoderInputBuffer.f21780f = Math.max(0L, decoderInputBuffer.f21780f + this.f23750b);
            }
            return data;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int skipData(long j10) {
            return this.f23749a.skipData(j10 - this.f23750b);
        }
    }

    public f0(g gVar, long[] jArr, u... uVarArr) {
        this.f23737c = gVar;
        this.f23735a = uVarArr;
        this.f23743j = gVar.createCompositeSequenceableLoader(new r0[0]);
        for (int i10 = 0; i10 < uVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f23735a[i10] = new b(uVarArr[i10], j10);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        if (this.f23738e.isEmpty()) {
            return this.f23743j.continueLoading(j10);
        }
        int size = this.f23738e.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f23738e.get(i10)).continueLoading(j10);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.u
    public void discardBuffer(long j10, boolean z10) {
        for (u uVar : this.f23742i) {
            uVar.discardBuffer(j10, z10);
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
        u[] uVarArr = this.f23742i;
        return (uVarArr.length > 0 ? uVarArr[0] : this.f23735a[0]).getAdjustedSeekPositionUs(j10, k3Var);
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getBufferedPositionUs() {
        return this.f23743j.getBufferedPositionUs();
    }

    public u getChildPeriod(int i10) {
        u uVar = this.f23735a[i10];
        return uVar instanceof b ? ((b) uVar).f23746a : uVar;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getNextLoadPositionUs() {
        return this.f23743j.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.u
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // com.google.android.exoplayer2.source.u
    public b1 getTrackGroups() {
        return (b1) Assertions.checkNotNull(this.f23741h);
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        return this.f23743j.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.u
    public void maybeThrowPrepareError() throws IOException {
        for (u uVar : this.f23735a) {
            uVar.maybeThrowPrepareError();
        }
    }

    @Override // com.google.android.exoplayer2.source.u.a
    public void onPrepared(u uVar) {
        this.f23738e.remove(uVar);
        if (!this.f23738e.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (u uVar2 : this.f23735a) {
            i10 += uVar2.getTrackGroups().f23698a;
        }
        z0[] z0VarArr = new z0[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            u[] uVarArr = this.f23735a;
            if (i11 >= uVarArr.length) {
                this.f23741h = new b1(z0VarArr);
                ((u.a) Assertions.checkNotNull(this.f23740g)).onPrepared(this);
                return;
            }
            b1 trackGroups = uVarArr[i11].getTrackGroups();
            int i13 = trackGroups.f23698a;
            int i14 = 0;
            while (i14 < i13) {
                z0 z0Var = trackGroups.get(i14);
                z0 z0VarCopyWithId = z0Var.copyWithId(i11 + CertificateUtil.DELIMITER + z0Var.f23962b);
                this.f23739f.put(z0VarCopyWithId, z0Var);
                z0VarArr[i12] = z0VarCopyWithId;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public void prepare(u.a aVar, long j10) {
        this.f23740g = aVar;
        Collections.addAll(this.f23738e, this.f23735a);
        for (u uVar : this.f23735a) {
            uVar.prepare(this, j10);
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public long readDiscontinuity() {
        long j10 = -9223372036854775807L;
        for (u uVar : this.f23742i) {
            long discontinuity = uVar.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && uVar.seekToUs(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (u uVar2 : this.f23742i) {
                    if (uVar2 == uVar) {
                        break;
                    }
                    if (uVar2.seekToUs(discontinuity) != discontinuity) {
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

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public void reevaluateBuffer(long j10) {
        this.f23743j.reevaluateBuffer(j10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long seekToUs(long j10) {
        long jSeekToUs = this.f23742i[0].seekToUs(j10);
        int i10 = 1;
        while (true) {
            u[] uVarArr = this.f23742i;
            if (i10 >= uVarArr.length) {
                return jSeekToUs;
            }
            if (uVarArr[i10].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.u
    public long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10) {
        Integer num;
        int[] iArr = new int[qVarArr.length];
        int[] iArr2 = new int[qVarArr.length];
        int i10 = 0;
        while (true) {
            if (i10 >= qVarArr.length) {
                break;
            }
            q0 q0Var = q0VarArr[i10];
            num = q0Var != null ? (Integer) this.f23736b.get(q0Var) : null;
            iArr[i10] = num == null ? -1 : num.intValue();
            iArr2[i10] = -1;
            com.google.android.exoplayer2.trackselection.q qVar = qVarArr[i10];
            if (qVar != null) {
                z0 z0Var = (z0) Assertions.checkNotNull((z0) this.f23739f.get(qVar.getTrackGroup()));
                int i11 = 0;
                while (true) {
                    u[] uVarArr = this.f23735a;
                    if (i11 >= uVarArr.length) {
                        break;
                    }
                    if (uVarArr[i11].getTrackGroups().indexOf(z0Var) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
            i10++;
        }
        this.f23736b.clear();
        int length = qVarArr.length;
        q0[] q0VarArr2 = new q0[length];
        q0[] q0VarArr3 = new q0[qVarArr.length];
        Object[] objArr = new com.google.android.exoplayer2.trackselection.q[qVarArr.length];
        ArrayList arrayList = new ArrayList(this.f23735a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f23735a.length) {
            for (int i13 = 0; i13 < qVarArr.length; i13++) {
                q0VarArr3[i13] = iArr[i13] == i12 ? q0VarArr[i13] : num;
                if (iArr2[i13] == i12) {
                    com.google.android.exoplayer2.trackselection.q qVar2 = (com.google.android.exoplayer2.trackselection.q) Assertions.checkNotNull(qVarArr[i13]);
                    objArr[i13] = new a(qVar2, (z0) Assertions.checkNotNull((z0) this.f23739f.get(qVar2.getTrackGroup())));
                } else {
                    objArr[i13] = num;
                }
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jSelectTracks = this.f23735a[i12].selectTracks(objArr, zArr, q0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jSelectTracks;
            } else if (jSelectTracks != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < qVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    q0 q0Var2 = (q0) Assertions.checkNotNull(q0VarArr3[i15]);
                    q0VarArr2[i15] = q0VarArr3[i15];
                    this.f23736b.put(q0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    Assertions.checkState(q0VarArr3[i15] == 0);
                }
            }
            if (z10) {
                arrayList2.add(this.f23735a[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            num = null;
        }
        System.arraycopy(q0VarArr2, 0, q0VarArr, 0, length);
        u[] uVarArr2 = (u[]) arrayList.toArray(new u[0]);
        this.f23742i = uVarArr2;
        this.f23743j = this.f23737c.createCompositeSequenceableLoader(uVarArr2);
        return j11;
    }

    @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
    public void onContinueLoadingRequested(u uVar) {
        ((u.a) Assertions.checkNotNull(this.f23740g)).onContinueLoadingRequested(this);
    }
}

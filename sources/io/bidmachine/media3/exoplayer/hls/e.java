package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import c8.d;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import io.bidmachine.media3.exoplayer.hls.playlist.c;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f59569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f59570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f59571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f59572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f59573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Format[] f59574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HlsPlaylistTracker f59575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TrackGroup f59576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f59577i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b2 f59579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c8.c f59580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f59581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f59582n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private IOException f59584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f59585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f59586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.trackselection.t f59587s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f59589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f59590v = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final FullSegmentEncryptionKeyCache f59578j = new FullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f59583o = Util.f58031f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f59588t = -9223372036854775807L;

    private static final class a extends a8.k {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f59591l;

        public a(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, byte[] bArr) {
            super(aVar, dataSpec, 3, format, i10, obj, bArr);
        }

        @Override // a8.k
        protected void a(byte[] bArr, int i10) {
            this.f59591l = Arrays.copyOf(bArr, i10);
        }

        @Nullable
        public byte[] getResult() {
            return this.f59591l;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a8.e f59592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f59593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f59594c;

        public b() {
            clear();
        }

        public void clear() {
            this.f59592a = null;
            this.f59593b = false;
            this.f59594c = null;
        }
    }

    static final class c extends a8.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f59595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f59596f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f59597g;

        public c(String str, long j10, List<c.g> list) {
            super(0L, list.size() - 1);
            this.f59597g = str;
            this.f59596f = j10;
            this.f59595e = list;
        }

        @Override // a8.b, a8.n
        public long getChunkEndTimeUs() {
            a();
            c.g gVar = (c.g) this.f59595e.get((int) b());
            return this.f59596f + gVar.f59790f + gVar.f59788c;
        }

        @Override // a8.b, a8.n
        public long getChunkStartTimeUs() {
            a();
            return this.f59596f + ((c.g) this.f59595e.get((int) b())).f59790f;
        }

        @Override // a8.b, a8.n
        public DataSpec getDataSpec() {
            a();
            c.g gVar = (c.g) this.f59595e.get((int) b());
            return new DataSpec(UriUtil.resolveToUri(this.f59597g, gVar.f59786a), gVar.f59794j, gVar.f59795k);
        }
    }

    private static final class d extends io.bidmachine.media3.exoplayer.trackselection.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f59598i;

        public d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f59598i = indexOf(trackGroup.getFormat(iArr[0]));
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ long getLatestBitrateEstimate() {
            return super.getLatestBitrateEstimate();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectedIndex() {
            return this.f59598i;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        @Nullable
        public Object getSelectionData() {
            return null;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public int getSelectionReason() {
            return 0;
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ void onDiscontinuity() {
            super.onDiscontinuity();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ void onRebuffer() {
            super.onRebuffer();
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, a8.e eVar, List list) {
            return super.shouldCancelChunkLoad(j10, eVar, list);
        }

        @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
        public void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (isTrackExcluded(this.f59598i, jElapsedRealtime)) {
                for (int i10 = this.f60943b - 1; i10 >= 0; i10--) {
                    if (!isTrackExcluded(i10, jElapsedRealtime)) {
                        this.f59598i = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.hls.e$e, reason: collision with other inner class name */
    static final class C0841e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.g f59599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f59602d;

        public C0841e(c.g gVar, long j10, int i10) {
            this.f59599a = gVar;
            this.f59600b = j10;
            this.f59601c = i10;
            this.f59602d = (gVar instanceof c.d) && ((c.d) gVar).f59780n;
        }
    }

    public e(g gVar, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, f fVar, @Nullable p7.i iVar, s sVar, long j10, @Nullable List<Format> list, b2 b2Var, @Nullable c8.c cVar) {
        this.f59569a = gVar;
        this.f59575g = hlsPlaylistTracker;
        this.f59573e = uriArr;
        this.f59574f = formatArr;
        this.f59572d = sVar;
        this.f59581m = j10;
        this.f59577i = list;
        this.f59579k = b2Var;
        this.f59580l = cVar;
        io.bidmachine.media3.datasource.a aVarCreateDataSource = fVar.createDataSource(1);
        this.f59570b = aVarCreateDataSource;
        if (iVar != null) {
            aVarCreateDataSource.addTransferListener(iVar);
        }
        this.f59571c = fVar.createDataSource(3);
        this.f59576h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((formatArr[i10].f57300f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f59587s = new d(this.f59576h, Ints.toArray(arrayList));
    }

    private void a() {
        this.f59575g.deactivatePlaylistForPlayback(this.f59573e[this.f59587s.getSelectedIndexInTrackGroup()]);
    }

    private static Uri b(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, c.g gVar) {
        String str;
        if (gVar == null || (str = gVar.f59792h) == null) {
            return null;
        }
        return UriUtil.resolveToUri(cVar.f82865a, str);
    }

    private Pair c(HlsMediaChunk hlsMediaChunk, boolean z10, io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10, long j11) {
        if (hlsMediaChunk != null && !z10) {
            if (!hlsMediaChunk.isLoadCompleted()) {
                return new Pair(Long.valueOf(hlsMediaChunk.f3409j), Integer.valueOf(hlsMediaChunk.f59503o));
            }
            Long lValueOf = Long.valueOf(hlsMediaChunk.f59503o == -1 ? hlsMediaChunk.getNextChunkIndex() : hlsMediaChunk.f3409j);
            int i10 = hlsMediaChunk.f59503o;
            return new Pair(lValueOf, Integer.valueOf(i10 != -1 ? i10 + 1 : -1));
        }
        long j12 = cVar.f59758u + j10;
        if (hlsMediaChunk != null && !this.f59586r) {
            j11 = hlsMediaChunk.f3361g;
        }
        if (!cVar.f59752o && j11 >= j12) {
            return new Pair(Long.valueOf(cVar.f59748k + ((long) cVar.f59755r.size())), -1);
        }
        long j13 = j11 - j10;
        int i11 = 0;
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) cVar.f59755r, Long.valueOf(j13), true, !this.f59575g.isLive() || hlsMediaChunk == null);
        long j14 = ((long) iBinarySearchFloor) + cVar.f59748k;
        if (iBinarySearchFloor >= 0) {
            c.f fVar = (c.f) cVar.f59755r.get(iBinarySearchFloor);
            List list = j13 < fVar.f59790f + fVar.f59788c ? fVar.f59785n : cVar.f59756s;
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                c.d dVar = (c.d) list.get(i11);
                if (j13 >= dVar.f59790f + dVar.f59788c) {
                    i11++;
                } else if (dVar.f59779m) {
                    j14 += list == cVar.f59756s ? 1L : 0L;
                    i = i11;
                }
            }
        }
        return new Pair(Long.valueOf(j14), Integer.valueOf(i));
    }

    private static C0841e d(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10, int i10) {
        int i11 = (int) (j10 - cVar.f59748k);
        if (i11 == cVar.f59755r.size()) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < cVar.f59756s.size()) {
                return new C0841e((c.g) cVar.f59756s.get(i10), j10, i10);
            }
            return null;
        }
        c.f fVar = (c.f) cVar.f59755r.get(i11);
        if (i10 == -1) {
            return new C0841e(fVar, j10, -1);
        }
        if (i10 < fVar.f59785n.size()) {
            return new C0841e((c.g) fVar.f59785n.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < cVar.f59755r.size()) {
            return new C0841e((c.g) cVar.f59755r.get(i12), j10 + 1, -1);
        }
        if (cVar.f59756s.isEmpty()) {
            return null;
        }
        return new C0841e((c.g) cVar.f59756s.get(0), j10 + 1, 0);
    }

    static List e(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10, int i10) {
        int i11 = (int) (j10 - cVar.f59748k);
        if (i11 < 0 || cVar.f59755r.size() < i11) {
            return ImmutableList.of();
        }
        ArrayList arrayList = new ArrayList();
        if (i11 < cVar.f59755r.size()) {
            if (i10 != -1) {
                c.f fVar = (c.f) cVar.f59755r.get(i11);
                if (i10 == 0) {
                    arrayList.add(fVar);
                } else if (i10 < fVar.f59785n.size()) {
                    List list = fVar.f59785n;
                    arrayList.addAll(list.subList(i10, list.size()));
                }
                i11++;
            }
            List list2 = cVar.f59755r;
            arrayList.addAll(list2.subList(i11, list2.size()));
            i10 = 0;
        }
        if (cVar.f59751n != -9223372036854775807L) {
            int i12 = i10 != -1 ? i10 : 0;
            if (i12 < cVar.f59756s.size()) {
                List list3 = cVar.f59756s;
                arrayList.addAll(list3.subList(i12, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private a8.e f(Uri uri, int i10, boolean z10, d.a aVar) {
        if (uri == null) {
            return null;
        }
        byte[] bArrRemove = this.f59578j.remove(uri);
        if (bArrRemove != null) {
            this.f59578j.put(uri, bArrRemove);
            return null;
        }
        DataSpec dataSpecBuild = new DataSpec.b().setUri(uri).setFlags(1).build();
        if (aVar != null) {
            if (z10) {
                aVar.setObjectType("i");
            }
            dataSpecBuild = aVar.createCmcdData().a(dataSpecBuild);
        }
        return new a(this.f59571c, dataSpecBuild, this.f59574f[i10], this.f59587s.getSelectionReason(), this.f59587s.getSelectionData(), this.f59583o);
    }

    private long g(long j10) {
        long j11 = this.f59588t;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private void h(io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        this.f59588t = cVar.f59752o ? -9223372036854775807L : cVar.getEndTimeUs() - this.f59575g.getInitialStartTimeUs();
    }

    public a8.n[] createMediaChunkIterators(@Nullable HlsMediaChunk hlsMediaChunk, long j10) {
        int i10;
        int iIndexOf = hlsMediaChunk == null ? -1 : this.f59576h.indexOf(hlsMediaChunk.f3358d);
        int length = this.f59587s.length();
        a8.n[] nVarArr = new a8.n[length];
        boolean z10 = false;
        int i11 = 0;
        while (i11 < length) {
            int indexInTrackGroup = this.f59587s.getIndexInTrackGroup(i11);
            Uri uri = this.f59573e[indexInTrackGroup];
            if (this.f59575g.isSnapshotValid(uri)) {
                io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot = this.f59575g.getPlaylistSnapshot(uri, z10);
                Assertions.checkNotNull(playlistSnapshot);
                long initialStartTimeUs = playlistSnapshot.f59745h - this.f59575g.getInitialStartTimeUs();
                i10 = i11;
                Pair pairC = c(hlsMediaChunk, indexInTrackGroup != iIndexOf ? true : z10, playlistSnapshot, initialStartTimeUs, j10);
                nVarArr[i10] = new c(playlistSnapshot.f82865a, initialStartTimeUs, e(playlistSnapshot, ((Long) pairC.first).longValue(), ((Integer) pairC.second).intValue()));
            } else {
                nVarArr[i11] = a8.n.f3410a;
                i10 = i11;
            }
            i11 = i10 + 1;
            z10 = false;
        }
        return nVarArr;
    }

    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        int selectedIndex = this.f59587s.getSelectedIndex();
        Uri[] uriArr = this.f59573e;
        io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot = (selectedIndex >= uriArr.length || selectedIndex == -1) ? null : this.f59575g.getPlaylistSnapshot(uriArr[this.f59587s.getSelectedIndexInTrackGroup()], true);
        if (playlistSnapshot == null || playlistSnapshot.f59755r.isEmpty()) {
            return j10;
        }
        long initialStartTimeUs = playlistSnapshot.f59745h - this.f59575g.getInitialStartTimeUs();
        long j11 = j10 - initialStartTimeUs;
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) playlistSnapshot.f59755r, Long.valueOf(j11), true, true);
        long j12 = ((c.f) playlistSnapshot.f59755r.get(iBinarySearchFloor)).f59790f;
        return o4Var.resolveSeekPositionUs(j11, j12, (!playlistSnapshot.f82867c || iBinarySearchFloor == playlistSnapshot.f59755r.size() - 1) ? j12 : ((c.f) playlistSnapshot.f59755r.get(iBinarySearchFloor + 1)).f59790f) + initialStartTimeUs;
    }

    public int getChunkPublicationState(HlsMediaChunk hlsMediaChunk) {
        if (hlsMediaChunk.f59503o == -1) {
            return 1;
        }
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar = (io.bidmachine.media3.exoplayer.hls.playlist.c) Assertions.checkNotNull(this.f59575g.getPlaylistSnapshot(this.f59573e[this.f59576h.indexOf(hlsMediaChunk.f3358d)], false));
        int i10 = (int) (hlsMediaChunk.f3409j - cVar.f59748k);
        if (i10 < 0) {
            return 1;
        }
        List list = i10 < cVar.f59755r.size() ? ((c.f) cVar.f59755r.get(i10)).f59785n : cVar.f59756s;
        if (hlsMediaChunk.f59503o >= list.size()) {
            return 2;
        }
        c.d dVar = (c.d) list.get(hlsMediaChunk.f59503o);
        if (dVar.f59780n) {
            return 0;
        }
        return Objects.equals(Uri.parse(UriUtil.resolve(cVar.f82865a, dVar.f59786a)), hlsMediaChunk.f3356b.f58256a) ? 1 : 2;
    }

    public void getNextChunk(l3 l3Var, long j10, List<HlsMediaChunk> list, boolean z10, b bVar) {
        io.bidmachine.media3.exoplayer.hls.playlist.c cVar;
        int i10;
        long initialStartTimeUs;
        Uri uri;
        d.a chunkDurationUs;
        HlsMediaChunk hlsMediaChunk = list.isEmpty() ? null : (HlsMediaChunk) Iterables.getLast(list);
        int iIndexOf = hlsMediaChunk == null ? -1 : this.f59576h.indexOf(hlsMediaChunk.f3358d);
        long j11 = l3Var.f59956a;
        long jMax = j10 - j11;
        long jG = g(j11);
        if (hlsMediaChunk != null && !this.f59586r) {
            long durationUs = hlsMediaChunk.getDurationUs();
            jMax = Math.max(0L, jMax - durationUs);
            if (jG != -9223372036854775807L) {
                jG = Math.max(0L, jG - durationUs);
            }
        }
        long j12 = jG;
        long j13 = jMax;
        this.f59587s.updateSelectedTrack(j11, j13, j12, list, createMediaChunkIterators(hlsMediaChunk, j10));
        int selectedIndexInTrackGroup = this.f59587s.getSelectedIndexInTrackGroup();
        boolean z11 = iIndexOf != selectedIndexInTrackGroup;
        Uri uri2 = this.f59573e[selectedIndexInTrackGroup];
        if (!this.f59575g.isSnapshotValid(uri2)) {
            bVar.f59594c = uri2;
            this.f59589u &= uri2.equals(this.f59585q);
            this.f59585q = uri2;
            return;
        }
        io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot = this.f59575g.getPlaylistSnapshot(uri2, true);
        Assertions.checkNotNull(playlistSnapshot);
        this.f59586r = playlistSnapshot.f82867c;
        h(playlistSnapshot);
        long initialStartTimeUs2 = playlistSnapshot.f59745h - this.f59575g.getInitialStartTimeUs();
        int i11 = iIndexOf;
        Pair pairC = c(hlsMediaChunk, z11, playlistSnapshot, initialStartTimeUs2, j10);
        long jLongValue = ((Long) pairC.first).longValue();
        int iIntValue = ((Integer) pairC.second).intValue();
        if (jLongValue >= playlistSnapshot.f59748k || hlsMediaChunk == null || !z11) {
            cVar = playlistSnapshot;
            i10 = selectedIndexInTrackGroup;
            initialStartTimeUs = initialStartTimeUs2;
            uri = uri2;
        } else {
            Uri uri3 = this.f59573e[i11];
            io.bidmachine.media3.exoplayer.hls.playlist.c playlistSnapshot2 = this.f59575g.getPlaylistSnapshot(uri3, true);
            Assertions.checkNotNull(playlistSnapshot2);
            initialStartTimeUs = playlistSnapshot2.f59745h - this.f59575g.getInitialStartTimeUs();
            Pair pairC2 = c(hlsMediaChunk, false, playlistSnapshot2, initialStartTimeUs, j10);
            jLongValue = ((Long) pairC2.first).longValue();
            iIntValue = ((Integer) pairC2.second).intValue();
            i10 = i11;
            uri = uri3;
            cVar = playlistSnapshot2;
        }
        if (i10 != i11 && i11 != -1) {
            this.f59575g.deactivatePlaylistForPlayback(this.f59573e[i11]);
        }
        if (jLongValue < cVar.f59748k) {
            this.f59584p = new BehindLiveWindowException();
            return;
        }
        C0841e c0841eD = d(cVar, jLongValue, iIntValue);
        if (c0841eD == null) {
            if (!cVar.f59752o) {
                bVar.f59594c = uri;
                this.f59589u &= uri.equals(this.f59585q);
                this.f59585q = uri;
                return;
            } else {
                if (z10 || cVar.f59755r.isEmpty()) {
                    bVar.f59593b = true;
                    return;
                }
                c0841eD = new C0841e((c.g) Iterables.getLast(cVar.f59755r), (cVar.f59748k + ((long) cVar.f59755r.size())) - 1, -1);
            }
        }
        this.f59589u = false;
        this.f59585q = null;
        if (this.f59580l != null) {
            chunkDurationUs = new d.a(this.f59580l, "h").setTrackSelection(this.f59587s).setBufferedDurationUs(Math.max(0L, j13)).setPlaybackRate(l3Var.f59957b).setIsLive(!cVar.f59752o).setDidRebuffer(l3Var.rebufferedSince(this.f59590v)).setIsBufferEmpty(list.isEmpty()).setChunkDurationUs(c0841eD.f59599a.f59788c);
            int i12 = c0841eD.f59601c;
            C0841e c0841eD2 = d(cVar, i12 == -1 ? c0841eD.f59600b + 1 : c0841eD.f59600b, i12 == -1 ? -1 : i12 + 1);
            if (c0841eD2 != null) {
                chunkDurationUs.setNextObjectRequest(UriUtil.getRelativePath(UriUtil.resolveToUri(cVar.f82865a, c0841eD.f59599a.f59786a), UriUtil.resolveToUri(cVar.f82865a, c0841eD2.f59599a.f59786a)));
                String string = c0841eD2.f59599a.f59794j + "-";
                if (c0841eD2.f59599a.f59795k != -1) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    c.g gVar = c0841eD2.f59599a;
                    sb2.append(gVar.f59794j + gVar.f59795k);
                    string = sb2.toString();
                }
                chunkDurationUs.setNextRangeRequest(string);
            }
        } else {
            chunkDurationUs = null;
        }
        this.f59590v = SystemClock.elapsedRealtime();
        Uri uriB = b(cVar, c0841eD.f59599a.f59787b);
        a8.e eVarF = f(uriB, i10, true, chunkDurationUs);
        bVar.f59592a = eVarF;
        if (eVarF != null) {
            return;
        }
        Uri uriB2 = b(cVar, c0841eD.f59599a);
        a8.e eVarF2 = f(uriB2, i10, false, chunkDurationUs);
        bVar.f59592a = eVarF2;
        if (eVarF2 != null) {
            return;
        }
        boolean zShouldSpliceIn = HlsMediaChunk.shouldSpliceIn(hlsMediaChunk, uri, cVar, c0841eD, initialStartTimeUs);
        if (zShouldSpliceIn && c0841eD.f59602d) {
            return;
        }
        bVar.f59592a = HlsMediaChunk.createInstance(this.f59569a, this.f59570b, this.f59574f[i10], initialStartTimeUs, cVar, c0841eD, uri, this.f59577i, this.f59587s.getSelectionReason(), this.f59587s.getSelectionData(), this.f59582n, this.f59572d, this.f59581m, hlsMediaChunk, this.f59578j.get(uriB2), this.f59578j.get(uriB), zShouldSpliceIn, this.f59579k, chunkDurationUs);
    }

    public int getPreferredQueueSize(long j10, List<? extends a8.m> list) {
        return (this.f59584p != null || this.f59587s.length() < 2) ? list.size() : this.f59587s.evaluateQueueSize(j10, list);
    }

    public TrackGroup getTrackGroup() {
        return this.f59576h;
    }

    public io.bidmachine.media3.exoplayer.trackselection.t getTrackSelection() {
        return this.f59587s;
    }

    public boolean hasIndependentSegments() {
        return this.f59586r;
    }

    public boolean maybeExcludeTrack(a8.e eVar, long j10) {
        io.bidmachine.media3.exoplayer.trackselection.t tVar = this.f59587s;
        return tVar.excludeTrack(tVar.indexOf(this.f59576h.indexOf(eVar.f3358d)), j10);
    }

    public void maybeThrowError() throws IOException {
        IOException iOException = this.f59584p;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f59585q;
        if (uri == null || !this.f59589u) {
            return;
        }
        this.f59575g.maybeThrowPlaylistRefreshError(uri);
    }

    public boolean obtainsChunksForPlaylist(Uri uri) {
        return Util.contains(this.f59573e, uri);
    }

    public void onChunkLoadCompleted(a8.e eVar) {
        if (eVar instanceof a) {
            a aVar = (a) eVar;
            this.f59583o = aVar.getDataHolder();
            this.f59578j.put(aVar.f3356b.f58256a, (byte[]) Assertions.checkNotNull(aVar.getResult()));
        }
    }

    public boolean onPlaylistError(Uri uri, long j10) {
        int iIndexOf;
        int i10 = 0;
        while (true) {
            Uri[] uriArr = this.f59573e;
            if (i10 >= uriArr.length) {
                i10 = -1;
                break;
            }
            if (uriArr[i10].equals(uri)) {
                break;
            }
            i10++;
        }
        if (i10 == -1 || (iIndexOf = this.f59587s.indexOf(i10)) == -1) {
            return true;
        }
        this.f59589u |= uri.equals(this.f59585q);
        return j10 == -9223372036854775807L || (this.f59587s.excludeTrack(iIndexOf, j10) && this.f59575g.excludeMediaPlaylist(uri, j10));
    }

    public void reset() {
        a();
        this.f59584p = null;
    }

    public void setIsPrimaryTimestampSource(boolean z10) {
        this.f59582n = z10;
    }

    public void setTrackSelection(io.bidmachine.media3.exoplayer.trackselection.t tVar) {
        a();
        this.f59587s = tVar;
    }

    public boolean shouldCancelLoad(long j10, a8.e eVar, List<? extends a8.m> list) {
        if (this.f59584p != null) {
            return false;
        }
        return this.f59587s.shouldCancelChunkLoad(j10, eVar, list);
    }
}

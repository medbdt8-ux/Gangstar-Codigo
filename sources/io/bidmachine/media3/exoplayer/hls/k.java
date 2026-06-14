package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Label;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import io.bidmachine.media3.exoplayer.hls.q;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.x0;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
final class k implements y, HlsPlaylistTracker.b {
    private int A;
    private x0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f59606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HlsPlaylistTracker f59607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f59608c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p7.i f59609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c8.c f59610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f59611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p.a f59612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h0.a f59614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c8.b f59615k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.h f59618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f59619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f59620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f59621q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b2 f59622r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f59624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private y.a f59625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f59626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TrackGroupArray f59627w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final q.b f59623s = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IdentityHashMap f59616l = new IdentityHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s f59617m = new s();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private q[] f59628x = new q[0];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q[] f59629y = new q[0];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int[][] f59630z = new int[0][];

    private class b implements q.b {
        private b() {
        }

        @Override // io.bidmachine.media3.exoplayer.hls.q.b
        public void onPlaylistRefreshRequired(Uri uri) {
            k.this.f59607b.refreshPlaylist(uri);
        }

        @Override // io.bidmachine.media3.exoplayer.hls.q.b
        public void onPrepared() {
            if (k.b(k.this) > 0) {
                return;
            }
            int i10 = 0;
            for (q qVar : k.this.f59628x) {
                i10 += qVar.getTrackGroups().f60510a;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i10];
            int i11 = 0;
            for (q qVar2 : k.this.f59628x) {
                int i12 = qVar2.getTrackGroups().f60510a;
                int i13 = 0;
                while (i13 < i12) {
                    trackGroupArr[i11] = qVar2.getTrackGroups().get(i13);
                    i13++;
                    i11++;
                }
            }
            k.this.f59627w = new TrackGroupArray(trackGroupArr);
            k.this.f59625u.onPrepared(k.this);
        }

        @Override // io.bidmachine.media3.exoplayer.hls.q.b, io.bidmachine.media3.exoplayer.source.x0.a
        public void onContinueLoadingRequested(q qVar) {
            k.this.f59625u.onContinueLoadingRequested(k.this);
        }
    }

    public k(g gVar, HlsPlaylistTracker hlsPlaylistTracker, f fVar, @Nullable p7.i iVar, @Nullable c8.c cVar, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar2, c8.b bVar, io.bidmachine.media3.exoplayer.source.h hVar, boolean z10, int i10, boolean z11, b2 b2Var, long j10) {
        this.f59606a = gVar;
        this.f59607b = hlsPlaylistTracker;
        this.f59608c = fVar;
        this.f59609e = iVar;
        this.f59610f = cVar;
        this.f59611g = qVar;
        this.f59612h = aVar;
        this.f59613i = dVar;
        this.f59614j = aVar2;
        this.f59615k = bVar;
        this.f59618n = hVar;
        this.f59619o = z10;
        this.f59620p = i10;
        this.f59621q = z11;
        this.f59622r = b2Var;
        this.f59624t = j10;
        this.B = hVar.empty();
    }

    static /* synthetic */ int b(k kVar) {
        int i10 = kVar.f59626v - 1;
        kVar.f59626v = i10;
        return i10;
    }

    private void g(long j10, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = ((HlsMultivariantPlaylist.a) list.get(i10)).f59660d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z10 = true;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (Objects.equals(str, ((HlsMultivariantPlaylist.a) list.get(i11)).f59660d)) {
                        HlsMultivariantPlaylist.a aVar = (HlsMultivariantPlaylist.a) list.get(i11);
                        arrayList3.add(Integer.valueOf(i11));
                        arrayList.add(aVar.f59657a);
                        arrayList2.add(aVar.f59658b);
                        z10 &= Util.getCodecCountOfType(aVar.f59658b.f57305k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                q qVarJ = j(str2, 1, (Uri[]) arrayList.toArray((Uri[]) Util.castNonNullTypeArray(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j10);
                list3.add(Ints.toArray(arrayList3));
                list2.add(qVarJ);
                if (this.f59619o && z10) {
                    qVarJ.prepareWithMultivariantPlaylistInfo(new TrackGroup[]{new TrackGroup(str2, (Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void h(HlsMultivariantPlaylist hlsMultivariantPlaylist, long j10, List list, List list2, Map map) {
        int i10;
        boolean z10;
        boolean z11;
        int size = hlsMultivariantPlaylist.f59642e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < hlsMultivariantPlaylist.f59642e.size(); i13++) {
            Format format = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f59642e.get(i13)).f59652b;
            if (format.f57317w > 0 || Util.getCodecsOfType(format.f57305k, 2) != null) {
                iArr[i13] = 2;
                i11++;
            } else if (Util.getCodecsOfType(format.f57305k, 1) != null) {
                iArr[i13] = 1;
                i12++;
            } else {
                iArr[i13] = -1;
            }
        }
        if (i11 > 0) {
            i10 = i11;
            z11 = false;
            z10 = true;
        } else if (i12 < size) {
            i10 = size - i12;
            z10 = false;
            z11 = true;
        } else {
            i10 = size;
            z10 = false;
            z11 = false;
        }
        Uri[] uriArr = new Uri[i10];
        Format[] formatArr = new Format[i10];
        int[] iArr2 = new int[i10];
        int i14 = 0;
        for (int i15 = 0; i15 < hlsMultivariantPlaylist.f59642e.size(); i15++) {
            if ((!z10 || iArr[i15] == 2) && (!z11 || iArr[i15] != 1)) {
                HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f59642e.get(i15);
                uriArr[i14] = variant.f59651a;
                formatArr[i14] = variant.f59652b;
                iArr2[i14] = i15;
                i14++;
            }
        }
        String str = formatArr[0].f57305k;
        int codecCountOfType = Util.getCodecCountOfType(str, 2);
        int codecCountOfType2 = Util.getCodecCountOfType(str, 1);
        boolean z12 = (codecCountOfType2 == 1 || (codecCountOfType2 == 0 && hlsMultivariantPlaylist.f59644g.isEmpty())) && codecCountOfType <= 1 && codecCountOfType2 + codecCountOfType > 0;
        q qVarJ = j(C3411b4.i.Z, (z10 || codecCountOfType2 <= 0) ? 0 : 1, uriArr, formatArr, hlsMultivariantPlaylist.f59647j, hlsMultivariantPlaylist.f59648k, map, j10);
        list.add(qVarJ);
        list2.add(iArr2);
        if (this.f59619o && z12) {
            ArrayList arrayList = new ArrayList();
            if (codecCountOfType > 0) {
                Format[] formatArr2 = new Format[i10];
                for (int i16 = 0; i16 < i10; i16++) {
                    formatArr2[i16] = m(formatArr[i16]);
                }
                arrayList.add(new TrackGroup(C3411b4.i.Z, formatArr2));
                if (codecCountOfType2 > 0 && (hlsMultivariantPlaylist.f59647j != null || hlsMultivariantPlaylist.f59644g.isEmpty())) {
                    arrayList.add(new TrackGroup(C3411b4.i.Z + ":audio", k(formatArr[0], hlsMultivariantPlaylist.f59647j, false)));
                }
                List list3 = hlsMultivariantPlaylist.f59648k;
                if (list3 != null) {
                    for (int i17 = 0; i17 < list3.size(); i17++) {
                        arrayList.add(new TrackGroup(C3411b4.i.Z + ":cc:" + i17, this.f59606a.getOutputTextFormat((Format) list3.get(i17))));
                    }
                }
            } else {
                Format[] formatArr3 = new Format[i10];
                for (int i18 = 0; i18 < i10; i18++) {
                    formatArr3[i18] = k(formatArr[i18], hlsMultivariantPlaylist.f59647j, true);
                }
                arrayList.add(new TrackGroup(C3411b4.i.Z, formatArr3));
            }
            TrackGroup trackGroup = new TrackGroup(C3411b4.i.Z + ":id3", new Format.b().setId("ID3").setSampleMimeType("application/id3").build());
            arrayList.add(trackGroup);
            qVarJ.prepareWithMultivariantPlaylistInfo((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
        }
    }

    private void i(long j10) {
        HlsMultivariantPlaylist hlsMultivariantPlaylist = (HlsMultivariantPlaylist) Assertions.checkNotNull(this.f59607b.getMultivariantPlaylist());
        Map mapL = this.f59621q ? l(hlsMultivariantPlaylist.f59650m) : Collections.emptyMap();
        boolean zIsEmpty = hlsMultivariantPlaylist.f59642e.isEmpty();
        List list = hlsMultivariantPlaylist.f59644g;
        List list2 = hlsMultivariantPlaylist.f59645h;
        int i10 = 0;
        this.f59626v = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            h(hlsMultivariantPlaylist, j10, arrayList, arrayList2, mapL);
        }
        g(j10, list, arrayList, arrayList2, mapL);
        this.A = arrayList.size();
        int i11 = 0;
        while (i11 < list2.size()) {
            HlsMultivariantPlaylist.a aVar = (HlsMultivariantPlaylist.a) list2.get(i11);
            String str = "subtitle:" + i11 + CertificateUtil.DELIMITER + aVar.f59660d;
            Format format = aVar.f59658b;
            int i12 = i11;
            q qVarJ = j(str, 3, new Uri[]{aVar.f59657a}, new Format[]{format}, null, Collections.emptyList(), mapL, j10);
            arrayList2.add(new int[]{i12});
            arrayList.add(qVarJ);
            qVarJ.prepareWithMultivariantPlaylistInfo(new TrackGroup[]{new TrackGroup(str, this.f59606a.getOutputTextFormat(format))}, 0, new int[0]);
            i11 = i12 + 1;
            i10 = 0;
            mapL = mapL;
        }
        int i13 = i10;
        this.f59628x = (q[]) arrayList.toArray(new q[i13]);
        this.f59630z = (int[][]) arrayList2.toArray(new int[i13][]);
        this.f59626v = this.f59628x.length;
        for (int i14 = i13; i14 < this.A; i14++) {
            this.f59628x[i14].setIsPrimaryTimestampSource(true);
        }
        q[] qVarArr = this.f59628x;
        int length = qVarArr.length;
        for (int i15 = i13; i15 < length; i15++) {
            qVarArr[i15].continuePreparing();
        }
        this.f59629y = this.f59628x;
    }

    private q j(String str, int i10, Uri[] uriArr, Format[] formatArr, Format format, List list, Map map, long j10) {
        return new q(str, i10, this.f59623s, new e(this.f59606a, this.f59607b, uriArr, formatArr, this.f59608c, this.f59609e, this.f59617m, this.f59624t, list, this.f59622r, this.f59610f), map, this.f59615k, j10, format, this.f59611g, this.f59612h, this.f59613i, this.f59614j, this.f59620p);
    }

    private static Format k(Format format, Format format2, boolean z10) {
        io.bidmachine.media3.common.r rVar;
        int i10;
        String str;
        int i11;
        int i12;
        String str2;
        String str3;
        List<Label> list;
        List<Label> listOf = ImmutableList.of();
        if (format2 != null) {
            str3 = format2.f57305k;
            rVar = format2.f57306l;
            i11 = format2.E;
            i10 = format2.f57299e;
            i12 = format2.f57300f;
            str = format2.f57298d;
            str2 = format2.f57296b;
            list = format2.f57297c;
        } else {
            String codecsOfType = Util.getCodecsOfType(format.f57305k, 1);
            rVar = format.f57306l;
            if (z10) {
                i11 = format.E;
                i10 = format.f57299e;
                i12 = format.f57300f;
                str = format.f57298d;
                str2 = format.f57296b;
                listOf = format.f57297c;
            } else {
                i10 = 0;
                str = null;
                i11 = -1;
                i12 = 0;
                str2 = null;
            }
            List<Label> list2 = listOf;
            str3 = codecsOfType;
            list = list2;
        }
        return new Format.b().setId(format.f57295a).setLabel(str2).setLabels(list).setContainerMimeType(format.f57308n).setSampleMimeType(MimeTypes.getMediaMimeType(str3)).setCodecs(str3).setMetadata(rVar).setAverageBitrate(z10 ? format.f57302h : -1).setPeakBitrate(z10 ? format.f57303i : -1).setChannelCount(i11).setSelectionFlags(i10).setRoleFlags(i12).setLanguage(str).build();
    }

    private static Map l(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            DrmInitData drmInitDataMerge = (DrmInitData) list.get(i10);
            String str = drmInitDataMerge.f57263c;
            i10++;
            int i11 = i10;
            while (i11 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i11);
                if (TextUtils.equals(drmInitData.f57263c, str)) {
                    drmInitDataMerge = drmInitDataMerge.merge(drmInitData);
                    arrayList.remove(i11);
                } else {
                    i11++;
                }
            }
            map.put(str, drmInitDataMerge);
        }
        return map;
    }

    private static Format m(Format format) {
        String codecsOfType = Util.getCodecsOfType(format.f57305k, 2);
        return new Format.b().setId(format.f57295a).setLabel(format.f57296b).setLabels(format.f57297c).setContainerMimeType(format.f57308n).setSampleMimeType(MimeTypes.getMediaMimeType(codecsOfType)).setCodecs(codecsOfType).setMetadata(format.f57306l).setAverageBitrate(format.f57302h).setPeakBitrate(format.f57303i).setWidth(format.f57316v).setHeight(format.f57317w).setFrameRate(format.f57318x).setSelectionFlags(format.f57299e).setRoleFlags(format.f57300f).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List n(q qVar) {
        return qVar.getTrackGroups().getTrackTypes();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        if (this.f59627w != null) {
            return this.B.continueLoading(l3Var);
        }
        for (q qVar : this.f59628x) {
            qVar.continuePreparing();
        }
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        for (q qVar : this.f59629y) {
            qVar.discardBuffer(j10, z10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        for (q qVar : this.f59629y) {
            if (qVar.isVideoSampleStream()) {
                return qVar.getAdjustedSeekPositionUs(j10, o4Var);
            }
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        return this.B.getBufferedPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return this.B.getNextLoadPositionUs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // io.bidmachine.media3.exoplayer.source.y
    public List<StreamKey> getStreamKeys(List<io.bidmachine.media3.exoplayer.trackselection.t> list) {
        int[] iArr;
        TrackGroupArray trackGroups;
        int primaryTrackGroupIndex;
        k kVar = this;
        HlsMultivariantPlaylist hlsMultivariantPlaylist = (HlsMultivariantPlaylist) Assertions.checkNotNull(kVar.f59607b.getMultivariantPlaylist());
        boolean zIsEmpty = hlsMultivariantPlaylist.f59642e.isEmpty();
        boolean z10 = !zIsEmpty;
        int length = kVar.f59628x.length - hlsMultivariantPlaylist.f59645h.size();
        int i10 = 0;
        if (zIsEmpty) {
            iArr = new int[0];
            trackGroups = TrackGroupArray.f60508d;
            primaryTrackGroupIndex = 0;
        } else {
            q qVar = kVar.f59628x[0];
            iArr = kVar.f59630z[0];
            trackGroups = qVar.getTrackGroups();
            primaryTrackGroupIndex = qVar.getPrimaryTrackGroupIndex();
        }
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        boolean z12 = false;
        for (io.bidmachine.media3.exoplayer.trackselection.t tVar : list) {
            TrackGroup trackGroup = tVar.getTrackGroup();
            int iIndexOf = trackGroups.indexOf(trackGroup);
            if (iIndexOf == -1) {
                ?? r15 = z10;
                while (true) {
                    q[] qVarArr = kVar.f59628x;
                    if (r15 >= qVarArr.length) {
                        break;
                    }
                    if (qVarArr[r15].getTrackGroups().indexOf(trackGroup) != -1) {
                        int i11 = r15 < length ? 1 : 2;
                        int[] iArr2 = kVar.f59630z[r15];
                        for (int i12 = 0; i12 < tVar.length(); i12++) {
                            arrayList.add(new StreamKey(i11, iArr2[tVar.getIndexInTrackGroup(i12)]));
                        }
                    } else {
                        kVar = this;
                        r15++;
                    }
                }
            } else if (iIndexOf == primaryTrackGroupIndex) {
                for (int i13 = i10; i13 < tVar.length(); i13++) {
                    arrayList.add(new StreamKey(i10, iArr[tVar.getIndexInTrackGroup(i13)]));
                }
                z12 = true;
            } else {
                z11 = true;
            }
            kVar = this;
            i10 = 0;
        }
        if (z11 && !z12) {
            int i14 = iArr[0];
            int i15 = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f59642e.get(i14)).f59652b.f57304j;
            for (int i16 = 1; i16 < iArr.length; i16++) {
                int i17 = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f59642e.get(iArr[i16])).f59652b.f57304j;
                if (i17 < i15) {
                    i14 = iArr[i16];
                    i15 = i17;
                }
            }
            arrayList.add(new StreamKey(0, i14));
        }
        return arrayList;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.checkNotNull(this.f59627w);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.B.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        for (q qVar : this.f59628x) {
            qVar.maybeThrowPrepareError();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.b
    public void onPlaylistChanged() {
        for (q qVar : this.f59628x) {
            qVar.onPlaylistUpdated();
        }
        this.f59625u.onContinueLoadingRequested(this);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.b
    public boolean onPlaylistError(Uri uri, d.c cVar, boolean z10) {
        boolean zOnPlaylistError = true;
        for (q qVar : this.f59628x) {
            zOnPlaylistError &= qVar.onPlaylistError(uri, cVar, z10);
        }
        this.f59625u.onContinueLoadingRequested(this);
        return zOnPlaylistError;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f59625u = aVar;
        this.f59607b.addListener(this);
        i(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        this.B.reevaluateBuffer(j10);
    }

    public void release() {
        this.f59607b.removeListener(this);
        for (q qVar : this.f59628x) {
            qVar.release();
        }
        this.f59625u = null;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        q[] qVarArr = this.f59629y;
        if (qVarArr.length > 0) {
            boolean zSeekToUs = qVarArr[0].seekToUs(j10, false);
            int i10 = 1;
            while (true) {
                q[] qVarArr2 = this.f59629y;
                if (i10 >= qVarArr2.length) {
                    break;
                }
                qVarArr2[i10].seekToUs(j10, zSeekToUs);
                i10++;
            }
            if (zSeekToUs) {
                this.f59617m.reset();
            }
        }
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    @Override // io.bidmachine.media3.exoplayer.source.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] r22, boolean[] r23, io.bidmachine.media3.exoplayer.source.w0[] r24, boolean[] r25, long r26) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.hls.k.selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[], boolean[], io.bidmachine.media3.exoplayer.source.w0[], boolean[], long):long");
    }
}

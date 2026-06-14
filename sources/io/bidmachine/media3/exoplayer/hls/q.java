package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.hls.e;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.w0;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.x0;
import io.bidmachine.media3.exoplayer.trackselection.TrackSelectionUtil;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.extractor.k;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class q implements Loader.b, Loader.f, x0, e8.g, SampleQueue.d {
    private static final Set Z = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    private io.bidmachine.media3.extractor.k A;
    private int B;
    private int C;
    private boolean D;
    private boolean E;
    private int F;
    private Format G;
    private Format H;
    private boolean I;
    private TrackGroupArray J;
    private Set K;
    private int[] L;
    private int M;
    private boolean N;
    private boolean[] O;
    private boolean[] P;
    private long Q;
    private long R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private long W;
    private DrmInitData X;
    private HlsMediaChunk Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f59804c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f59805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c8.b f59806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Format f59807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f59808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p.a f59809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59810j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final h0.a f59812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f59813m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f59815o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f59816p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f59817q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f59818r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f59819s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList f59820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f59821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a8.e f59822v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d[] f59823w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Set f59825y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SparseIntArray f59826z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Loader f59811k = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e.b f59814n = new e.b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f59824x = new int[0];

    public interface b extends x0.a {
        @Override // io.bidmachine.media3.exoplayer.source.x0.a
        /* synthetic */ void onContinueLoadingRequested(x0 x0Var);

        void onPlaylistRefreshRequired(Uri uri);

        void onPrepared();
    }

    private static class c implements io.bidmachine.media3.extractor.k {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Format f59827g = new Format.b().setSampleMimeType("application/id3").build();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Format f59828h = new Format.b().setSampleMimeType("application/x-emsg").build();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n8.b f59829a = new n8.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.k f59830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Format f59831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Format f59832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f59833e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f59834f;

        public c(io.bidmachine.media3.extractor.k kVar, int i10) {
            this.f59830b = kVar;
            if (i10 == 1) {
                this.f59831c = f59827g;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i10);
                }
                this.f59831c = f59828h;
            }
            this.f59833e = new byte[0];
            this.f59834f = 0;
        }

        private boolean a(n8.a aVar) {
            Format wrappedMetadataFormat = aVar.getWrappedMetadataFormat();
            return wrappedMetadataFormat != null && Objects.equals(this.f59831c.f57309o, wrappedMetadataFormat.f57309o);
        }

        private void b(int i10) {
            byte[] bArr = this.f59833e;
            if (bArr.length < i10) {
                this.f59833e = Arrays.copyOf(bArr, i10 + (i10 / 2));
            }
        }

        private v c(int i10, int i11) {
            int i12 = this.f59834f - i11;
            v vVar = new v(Arrays.copyOfRange(this.f59833e, i12 - i10, i12));
            byte[] bArr = this.f59833e;
            System.arraycopy(bArr, i12, bArr, 0, i11);
            this.f59834f = i11;
            return vVar;
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void durationUs(long j10) {
            super.durationUs(j10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void format(Format format) {
            this.f59832d = format;
            this.f59830b.format(this.f59831c);
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
            return super.sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
            Assertions.checkNotNull(this.f59832d);
            v vVarC = c(i11, i12);
            if (!Objects.equals(this.f59832d.f57309o, this.f59831c.f57309o)) {
                if (!"application/x-emsg".equals(this.f59832d.f57309o)) {
                    Log.w("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f59832d.f57309o);
                    return;
                }
                n8.a aVarDecode = this.f59829a.decode(vVarC);
                if (!a(aVarDecode)) {
                    Log.w("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f59831c.f57309o, aVarDecode.getWrappedMetadataFormat()));
                    return;
                }
                vVarC = new v((byte[]) Assertions.checkNotNull(aVarDecode.getWrappedMetadataBytes()));
            }
            int iBytesLeft = vVarC.bytesLeft();
            this.f59830b.sampleData(vVarC, iBytesLeft);
            this.f59830b.sampleMetadata(j10, i10, iBytesLeft, 0, aVar);
        }

        @Override // io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
            super.sampleData(vVar, i10);
        }

        @Override // io.bidmachine.media3.extractor.k
        public int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException {
            b(this.f59834f + i10);
            int i12 = fVar.read(this.f59833e, this.f59834f, i10);
            if (i12 != -1) {
                this.f59834f += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // io.bidmachine.media3.extractor.k
        public void sampleData(v vVar, int i10, int i11) {
            b(this.f59834f + i10);
            vVar.readBytes(this.f59833e, this.f59834f, i10);
            this.f59834f += i10;
        }
    }

    private static final class d extends SampleQueue {
        private final Map H;
        private DrmInitData I;

        private io.bidmachine.media3.common.r v(io.bidmachine.media3.common.r rVar) {
            if (rVar == null) {
                return null;
            }
            int length = rVar.length();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                }
                r.a aVar = rVar.get(i11);
                if ((aVar instanceof q8.l) && "com.apple.streaming.transportStreamTimestamp".equals(((q8.l) aVar).f81993b)) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return rVar;
            }
            if (length == 1) {
                return null;
            }
            r.a[] aVarArr = new r.a[length - 1];
            while (i10 < length) {
                if (i10 != i11) {
                    aVarArr[i10 < i11 ? i10 : i10 - 1] = rVar.get(i10);
                }
                i10++;
            }
            return new io.bidmachine.media3.common.r(aVarArr);
        }

        @Override // io.bidmachine.media3.exoplayer.source.SampleQueue, io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void durationUs(long j10) {
            super.durationUs(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.SampleQueue
        public Format getAdjustedUpstreamFormat(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.I;
            if (drmInitData2 == null) {
                drmInitData2 = format.f57313s;
            }
            if (drmInitData2 != null && (drmInitData = (DrmInitData) this.H.get(drmInitData2.f57263c)) != null) {
                drmInitData2 = drmInitData;
            }
            io.bidmachine.media3.common.r rVarV = v(format.f57306l);
            if (drmInitData2 != format.f57313s || rVarV != format.f57306l) {
                format = format.buildUpon().setDrmInitData(drmInitData2).setMetadata(rVarV).build();
            }
            return super.getAdjustedUpstreamFormat(format);
        }

        @Override // io.bidmachine.media3.exoplayer.source.SampleQueue, io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
            return super.sampleData(fVar, i10, z10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.SampleQueue, io.bidmachine.media3.extractor.k
        public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
            super.sampleMetadata(j10, i10, i11, i12, aVar);
        }

        public void setDrmInitData(@Nullable DrmInitData drmInitData) {
            this.I = drmInitData;
            n();
        }

        public void setSourceChunk(HlsMediaChunk hlsMediaChunk) {
            sourceId(hlsMediaChunk.f59499k);
        }

        private d(c8.b bVar, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar, Map map) {
            super(bVar, qVar, aVar);
            this.H = map;
        }

        @Override // io.bidmachine.media3.exoplayer.source.SampleQueue, io.bidmachine.media3.extractor.k
        public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
            super.sampleData(vVar, i10);
        }
    }

    public q(String str, int i10, b bVar, e eVar, Map<String, DrmInitData> map, c8.b bVar2, long j10, @Nullable Format format, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar2, int i11) {
        this.f59802a = str;
        this.f59803b = i10;
        this.f59804c = bVar;
        this.f59805e = eVar;
        this.f59821u = map;
        this.f59806f = bVar2;
        this.f59807g = format;
        this.f59808h = qVar;
        this.f59809i = aVar;
        this.f59810j = dVar;
        this.f59812l = aVar2;
        this.f59813m = i11;
        Set set = Z;
        this.f59825y = new HashSet(set.size());
        this.f59826z = new SparseIntArray(set.size());
        this.f59823w = new d[0];
        this.P = new boolean[0];
        this.O = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f59815o = arrayList;
        this.f59816p = Collections.unmodifiableList(arrayList);
        this.f59820t = new ArrayList();
        this.f59817q = new Runnable() { // from class: io.bidmachine.media3.exoplayer.hls.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f59638a.w();
            }
        };
        this.f59818r = new Runnable() { // from class: io.bidmachine.media3.exoplayer.hls.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f59639a.x();
            }
        };
        this.f59819s = Util.createHandlerForCurrentLooper();
        this.Q = j10;
        this.R = j10;
    }

    private void A() {
        this.E = true;
    }

    private void B(w0[] w0VarArr) {
        this.f59820t.clear();
        for (w0 w0Var : w0VarArr) {
            if (w0Var != null) {
                this.f59820t.add((l) w0Var);
            }
        }
    }

    private void d() {
        Assertions.checkState(this.E);
        Assertions.checkNotNull(this.J);
        Assertions.checkNotNull(this.K);
    }

    private void e() {
        Format format;
        int length = this.f59823w.length;
        int i10 = -2;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            String str = ((Format) Assertions.checkStateNotNull(this.f59823w[i12].getUpstreamFormat())).f57309o;
            int i13 = MimeTypes.isVideo(str) ? 2 : MimeTypes.isAudio(str) ? 1 : MimeTypes.isText(str) ? 3 : -2;
            if (q(i13) > q(i10)) {
                i11 = i12;
                i10 = i13;
            } else if (i13 == i10 && i11 != -1) {
                i11 = -1;
            }
            i12++;
        }
        TrackGroup trackGroup = this.f59805e.getTrackGroup();
        int i14 = trackGroup.f57687a;
        this.M = -1;
        this.L = new int[length];
        for (int i15 = 0; i15 < length; i15++) {
            this.L[i15] = i15;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        int i16 = 0;
        while (i16 < length) {
            Format format2 = (Format) Assertions.checkStateNotNull(this.f59823w[i16].getUpstreamFormat());
            if (i16 == i11) {
                Format[] formatArr = new Format[i14];
                for (int i17 = 0; i17 < i14; i17++) {
                    Format format3 = trackGroup.getFormat(i17);
                    if (i10 == 1 && (format = this.f59807g) != null) {
                        format3 = format3.withManifestFormatInfo(format);
                    }
                    formatArr[i17] = i14 == 1 ? format2.withManifestFormatInfo(format3) : j(format3, format2, true);
                }
                trackGroupArr[i16] = new TrackGroup(this.f59802a, formatArr);
                this.M = i16;
            } else {
                Format format4 = (i10 == 2 && MimeTypes.isAudio(format2.f57309o)) ? this.f59807g : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f59802a);
                sb2.append(":muxed:");
                sb2.append(i16 < i11 ? i16 : i16 - 1);
                trackGroupArr[i16] = new TrackGroup(sb2.toString(), j(format4, format2, false));
            }
            i16++;
        }
        this.J = i(trackGroupArr);
        Assertions.checkState(this.K == null);
        this.K = Collections.emptySet();
    }

    private boolean f(int i10) {
        for (int i11 = i10; i11 < this.f59815o.size(); i11++) {
            if (((HlsMediaChunk) this.f59815o.get(i11)).f59502n) {
                return false;
            }
        }
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f59815o.get(i10);
        for (int i12 = 0; i12 < this.f59823w.length; i12++) {
            if (this.f59823w[i12].getReadIndex() > hlsMediaChunk.getFirstSampleIndex(i12)) {
                return false;
            }
        }
        return true;
    }

    private static io.bidmachine.media3.extractor.c g(int i10, int i11) {
        Log.w("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new io.bidmachine.media3.extractor.c();
    }

    private SampleQueue h(int i10, int i11) {
        int length = this.f59823w.length;
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        d dVar = new d(this.f59806f, this.f59808h, this.f59809i, this.f59821u);
        dVar.setStartTimeUs(this.Q);
        if (z10) {
            dVar.setDrmInitData(this.X);
        }
        dVar.setSampleOffsetUs(this.W);
        HlsMediaChunk hlsMediaChunk = this.Y;
        if (hlsMediaChunk != null) {
            dVar.setSourceChunk(hlsMediaChunk);
        }
        dVar.setUpstreamFormatChangeListener(this);
        int i12 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f59824x, i12);
        this.f59824x = iArrCopyOf;
        iArrCopyOf[length] = i10;
        this.f59823w = (d[]) Util.nullSafeArrayAppend(this.f59823w, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.P, i12);
        this.P = zArrCopyOf;
        zArrCopyOf[length] = z10;
        this.N |= z10;
        this.f59825y.add(Integer.valueOf(i11));
        this.f59826z.append(i11, length);
        if (q(i11) > q(this.B)) {
            this.C = length;
            this.B = i11;
        }
        this.O = Arrays.copyOf(this.O, i12);
        return dVar;
    }

    private TrackGroupArray i(TrackGroup[] trackGroupArr) {
        for (int i10 = 0; i10 < trackGroupArr.length; i10++) {
            TrackGroup trackGroup = trackGroupArr[i10];
            Format[] formatArr = new Format[trackGroup.f57687a];
            for (int i11 = 0; i11 < trackGroup.f57687a; i11++) {
                Format format = trackGroup.getFormat(i11);
                formatArr[i11] = format.copyWithCryptoType(this.f59808h.getCryptoType(format));
            }
            trackGroupArr[i10] = new TrackGroup(trackGroup.f57688b, formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    private static Format j(Format format, Format format2, boolean z10) {
        String codecsCorrespondingToMimeType;
        String mediaMimeType;
        if (format == null) {
            return format2;
        }
        int trackType = MimeTypes.getTrackType(format2.f57309o);
        if (Util.getCodecCountOfType(format.f57305k, trackType) == 1) {
            codecsCorrespondingToMimeType = Util.getCodecsOfType(format.f57305k, trackType);
            mediaMimeType = MimeTypes.getMediaMimeType(codecsCorrespondingToMimeType);
        } else {
            codecsCorrespondingToMimeType = MimeTypes.getCodecsCorrespondingToMimeType(format.f57305k, format2.f57309o);
            mediaMimeType = format2.f57309o;
        }
        Format.b codecs = format2.buildUpon().setId(format.f57295a).setLabel(format.f57296b).setLabels(format.f57297c).setLanguage(format.f57298d).setSelectionFlags(format.f57299e).setRoleFlags(format.f57300f).setAverageBitrate(z10 ? format.f57302h : -1).setPeakBitrate(z10 ? format.f57303i : -1).setCodecs(codecsCorrespondingToMimeType);
        if (trackType == 2) {
            codecs.setWidth(format.f57316v).setHeight(format.f57317w).setFrameRate(format.f57318x);
        }
        if (mediaMimeType != null) {
            codecs.setSampleMimeType(mediaMimeType);
        }
        int i10 = format.E;
        if (i10 != -1 && trackType == 1) {
            codecs.setChannelCount(i10);
        }
        io.bidmachine.media3.common.r rVarCopyWithAppendedEntriesFrom = format.f57306l;
        if (rVarCopyWithAppendedEntriesFrom != null) {
            io.bidmachine.media3.common.r rVar = format2.f57306l;
            if (rVar != null) {
                rVarCopyWithAppendedEntriesFrom = rVar.copyWithAppendedEntriesFrom(rVarCopyWithAppendedEntriesFrom);
            }
            codecs.setMetadata(rVarCopyWithAppendedEntriesFrom);
        }
        return codecs.build();
    }

    private void k(int i10) {
        Assertions.checkState(!this.f59811k.isLoading());
        while (true) {
            if (i10 >= this.f59815o.size()) {
                i10 = -1;
                break;
            } else if (f(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = o().f3362h;
        HlsMediaChunk hlsMediaChunkL = l(i10);
        if (this.f59815o.isEmpty()) {
            this.R = this.Q;
        } else {
            ((HlsMediaChunk) Iterables.getLast(this.f59815o)).invalidateExtractor();
        }
        this.U = false;
        this.f59812l.upstreamDiscarded(this.B, hlsMediaChunkL.f3361g, j10);
    }

    private HlsMediaChunk l(int i10) {
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f59815o.get(i10);
        ArrayList arrayList = this.f59815o;
        Util.removeRange(arrayList, i10, arrayList.size());
        for (int i11 = 0; i11 < this.f59823w.length; i11++) {
            this.f59823w[i11].discardUpstreamSamples(hlsMediaChunk.getFirstSampleIndex(i11));
        }
        return hlsMediaChunk;
    }

    private boolean m(HlsMediaChunk hlsMediaChunk) {
        int i10 = hlsMediaChunk.f59499k;
        int length = this.f59823w.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.O[i11] && this.f59823w[i11].peekSourceId() == i10) {
                return false;
            }
        }
        return true;
    }

    private static boolean n(Format format, Format format2) {
        String str = format.f57309o;
        String str2 = format2.f57309o;
        int trackType = MimeTypes.getTrackType(str);
        if (trackType != 3) {
            return trackType == MimeTypes.getTrackType(str2);
        }
        if (Objects.equals(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || format.J == format2.J;
        }
        return false;
    }

    private HlsMediaChunk o() {
        return (HlsMediaChunk) this.f59815o.get(r0.size() - 1);
    }

    private io.bidmachine.media3.extractor.k p(int i10, int i11) {
        Assertions.checkArgument(Z.contains(Integer.valueOf(i11)));
        int i12 = this.f59826z.get(i11, -1);
        if (i12 == -1) {
            return null;
        }
        if (this.f59825y.add(Integer.valueOf(i11))) {
            this.f59824x[i12] = i10;
        }
        return this.f59824x[i12] == i10 ? this.f59823w[i12] : g(i10, i11);
    }

    private static int q(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(HlsMediaChunk hlsMediaChunk) {
        this.Y = hlsMediaChunk;
        this.G = hlsMediaChunk.f3358d;
        this.R = -9223372036854775807L;
        this.f59815o.add(hlsMediaChunk);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (d dVar : this.f59823w) {
            aVarBuilder.add((Object) Integer.valueOf(dVar.getWriteIndex()));
        }
        hlsMediaChunk.init(this, aVarBuilder.build());
        for (d dVar2 : this.f59823w) {
            dVar2.setSourceChunk(hlsMediaChunk);
            if (hlsMediaChunk.f59502n) {
                dVar2.splice();
            }
        }
    }

    private static boolean s(a8.e eVar) {
        return eVar instanceof HlsMediaChunk;
    }

    private boolean t() {
        return this.R != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(HlsMediaChunk hlsMediaChunk) {
        this.f59804c.onPlaylistRefreshRequired(hlsMediaChunk.f59501m);
    }

    private void v() {
        int i10 = this.J.f60510a;
        int[] iArr = new int[i10];
        this.L = iArr;
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            while (true) {
                d[] dVarArr = this.f59823w;
                if (i12 >= dVarArr.length) {
                    break;
                }
                if (n((Format) Assertions.checkStateNotNull(dVarArr[i12].getUpstreamFormat()), this.J.get(i11).getFormat(0))) {
                    this.L[i11] = i12;
                    break;
                }
                i12++;
            }
        }
        Iterator it = this.f59820t.iterator();
        while (it.hasNext()) {
            ((l) it.next()).bindSampleQueue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (!this.I && this.L == null && this.D) {
            for (d dVar : this.f59823w) {
                if (dVar.getUpstreamFormat() == null) {
                    return;
                }
            }
            if (this.J != null) {
                v();
                return;
            }
            e();
            A();
            this.f59804c.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        this.D = true;
        w();
    }

    private void y() {
        for (d dVar : this.f59823w) {
            dVar.reset(this.S);
        }
        this.S = false;
    }

    private boolean z(long j10, HlsMediaChunk hlsMediaChunk) {
        int length = this.f59823w.length;
        for (int i10 = 0; i10 < length; i10++) {
            d dVar = this.f59823w[i10];
            if (!(hlsMediaChunk != null ? dVar.seekTo(hlsMediaChunk.getFirstSampleIndex(i10)) : dVar.seekTo(j10, false)) && (this.P[i10] || !this.N)) {
                return false;
            }
        }
        return true;
    }

    public int bindSampleQueueToSampleStream(int i10) {
        d();
        Assertions.checkNotNull(this.L);
        int i11 = this.L[i10];
        if (i11 == -1) {
            return this.K.contains(this.J.get(i10)) ? -3 : -2;
        }
        boolean[] zArr = this.O;
        if (zArr[i11]) {
            return -2;
        }
        zArr[i11] = true;
        return i11;
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        List<HlsMediaChunk> listEmptyList;
        long jMax;
        if (this.U || this.f59811k.isLoading() || this.f59811k.hasFatalError()) {
            return false;
        }
        if (t()) {
            listEmptyList = Collections.emptyList();
            jMax = this.R;
            for (d dVar : this.f59823w) {
                dVar.setStartTimeUs(this.R);
            }
        } else {
            listEmptyList = this.f59816p;
            HlsMediaChunk hlsMediaChunkO = o();
            jMax = hlsMediaChunkO.isLoadCompleted() ? hlsMediaChunkO.f3362h : Math.max(this.Q, hlsMediaChunkO.f3361g);
        }
        List<HlsMediaChunk> list = listEmptyList;
        long j10 = jMax;
        this.f59814n.clear();
        this.f59805e.getNextChunk(l3Var, j10, list, this.E || !list.isEmpty(), this.f59814n);
        e.b bVar = this.f59814n;
        boolean z10 = bVar.f59593b;
        a8.e eVar = bVar.f59592a;
        Uri uri = bVar.f59594c;
        if (z10) {
            this.R = -9223372036854775807L;
            this.U = true;
            return true;
        }
        if (eVar == null) {
            if (uri != null) {
                this.f59804c.onPlaylistRefreshRequired(uri);
            }
            return false;
        }
        if (s(eVar)) {
            r((HlsMediaChunk) eVar);
        }
        this.f59822v = eVar;
        this.f59811k.startLoading(eVar, this, this.f59810j.getMinimumLoadableRetryCount(eVar.f3357c));
        return true;
    }

    public void continuePreparing() {
        if (this.E) {
            return;
        }
        continueLoading(new l3.b().setPlaybackPositionUs(this.Q).build());
    }

    public void discardBuffer(long j10, boolean z10) {
        if (!this.D || t()) {
            return;
        }
        int length = this.f59823w.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f59823w[i10].discardTo(j10, z10, this.O[i10]);
        }
    }

    @Override // e8.g
    public void endTracks() {
        this.V = true;
        this.f59819s.post(this.f59818r);
    }

    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        return this.f59805e.getAdjustedSeekPositionUs(j10, o4Var);
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        /*
            r7 = this;
            boolean r0 = r7.U
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.t()
            if (r0 == 0) goto L10
            long r0 = r7.R
            return r0
        L10:
            long r0 = r7.Q
            io.bidmachine.media3.exoplayer.hls.HlsMediaChunk r2 = r7.o()
            boolean r3 = r2.isLoadCompleted()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList r2 = r7.f59815o
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList r2 = r7.f59815o
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            io.bidmachine.media3.exoplayer.hls.HlsMediaChunk r2 = (io.bidmachine.media3.exoplayer.hls.HlsMediaChunk) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.f3362h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.D
            if (r2 == 0) goto L55
            io.bidmachine.media3.exoplayer.hls.q$d[] r2 = r7.f59823w
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.getLargestQueuedTimestampUs()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.hls.q.getBufferedPositionUs():long");
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        if (t()) {
            return this.R;
        }
        if (this.U) {
            return Long.MIN_VALUE;
        }
        return o().f3362h;
    }

    public int getPrimaryTrackGroupIndex() {
        return this.M;
    }

    public TrackGroupArray getTrackGroups() {
        d();
        return this.J;
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f59811k.isLoading();
    }

    public boolean isReady(int i10) {
        return !t() && this.f59823w[i10].isReady(this.U);
    }

    public boolean isVideoSampleStream() {
        return this.B == 2;
    }

    public void maybeThrowError(int i10) throws IOException {
        maybeThrowError();
        this.f59823w[i10].maybeThrowError();
    }

    public void maybeThrowPrepareError() throws IOException {
        maybeThrowError();
        if (this.U && !this.E) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.f
    public void onLoaderReleased() {
        for (d dVar : this.f59823w) {
            dVar.release();
        }
    }

    public void onNewExtractor() {
        this.f59825y.clear();
    }

    public boolean onPlaylistError(Uri uri, d.c cVar, boolean z10) {
        d.b fallbackSelectionFor;
        if (!this.f59805e.obtainsChunksForPlaylist(uri)) {
            return true;
        }
        long j10 = (z10 || (fallbackSelectionFor = this.f59810j.getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.f59805e.getTrackSelection()), cVar)) == null || fallbackSelectionFor.f61067a != 2) ? -9223372036854775807L : fallbackSelectionFor.f61068b;
        return this.f59805e.onPlaylistError(uri, j10) && j10 != -9223372036854775807L;
    }

    public void onPlaylistUpdated() {
        if (this.f59815o.isEmpty()) {
            return;
        }
        final HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.getLast(this.f59815o);
        int chunkPublicationState = this.f59805e.getChunkPublicationState(hlsMediaChunk);
        if (chunkPublicationState == 1) {
            hlsMediaChunk.publish();
            return;
        }
        if (chunkPublicationState == 0) {
            this.f59819s.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.hls.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59636a.u(hlsMediaChunk);
                }
            });
        } else if (chunkPublicationState == 2 && !this.U && this.f59811k.isLoading()) {
            this.f59811k.cancelLoading();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.SampleQueue.d
    public void onUpstreamFormatChanged(Format format) {
        this.f59819s.post(this.f59817q);
    }

    public void prepareWithMultivariantPlaylistInfo(TrackGroup[] trackGroupArr, int i10, int... iArr) {
        this.J = i(trackGroupArr);
        this.K = new HashSet();
        for (int i11 : iArr) {
            this.K.add(this.J.get(i11));
        }
        this.M = i10;
        Handler handler = this.f59819s;
        final b bVar = this.f59804c;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.hls.m
            @Override // java.lang.Runnable
            public final void run() {
                bVar.onPrepared();
            }
        });
        A();
    }

    public int readData(int i10, i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i11) {
        if (t()) {
            return -3;
        }
        int i12 = 0;
        if (!this.f59815o.isEmpty()) {
            int i13 = 0;
            while (i13 < this.f59815o.size() - 1 && m((HlsMediaChunk) this.f59815o.get(i13))) {
                i13++;
            }
            Util.removeRange(this.f59815o, 0, i13);
            HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) this.f59815o.get(0);
            Format format = hlsMediaChunk.f3358d;
            if (!format.equals(this.H)) {
                this.f59812l.downstreamFormatChanged(this.f59803b, format, hlsMediaChunk.f3359e, hlsMediaChunk.f3360f, hlsMediaChunk.f3361g);
            }
            this.H = format;
        }
        if (!this.f59815o.isEmpty() && !((HlsMediaChunk) this.f59815o.get(0)).isPublished()) {
            return -3;
        }
        int i14 = this.f59823w[i10].read(i3Var, decoderInputBuffer, i11, this.U);
        if (i14 == -5) {
            Format formatWithManifestFormatInfo = (Format) Assertions.checkNotNull(i3Var.f59870b);
            if (i10 == this.C) {
                int iCheckedCast = Ints.checkedCast(this.f59823w[i10].peekSourceId());
                while (i12 < this.f59815o.size() && ((HlsMediaChunk) this.f59815o.get(i12)).f59499k != iCheckedCast) {
                    i12++;
                }
                formatWithManifestFormatInfo = formatWithManifestFormatInfo.withManifestFormatInfo(i12 < this.f59815o.size() ? ((HlsMediaChunk) this.f59815o.get(i12)).f3358d : (Format) Assertions.checkNotNull(this.G));
            }
            i3Var.f59870b = formatWithManifestFormatInfo;
        }
        return i14;
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        if (this.f59811k.hasFatalError() || t()) {
            return;
        }
        if (this.f59811k.isLoading()) {
            Assertions.checkNotNull(this.f59822v);
            if (this.f59805e.shouldCancelLoad(j10, this.f59822v, this.f59816p)) {
                this.f59811k.cancelLoading();
                return;
            }
            return;
        }
        int size = this.f59816p.size();
        while (size > 0 && this.f59805e.getChunkPublicationState((HlsMediaChunk) this.f59816p.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f59816p.size()) {
            k(size);
        }
        int preferredQueueSize = this.f59805e.getPreferredQueueSize(j10, this.f59816p);
        if (preferredQueueSize < this.f59815o.size()) {
            k(preferredQueueSize);
        }
    }

    public void release() {
        if (this.E) {
            for (d dVar : this.f59823w) {
                dVar.preRelease();
            }
        }
        this.f59805e.reset();
        this.f59811k.release(this);
        this.f59819s.removeCallbacksAndMessages(null);
        this.I = true;
        this.f59820t.clear();
    }

    @Override // e8.g
    public void seekMap(io.bidmachine.media3.extractor.h hVar) {
    }

    public boolean seekToUs(long j10, boolean z10) {
        HlsMediaChunk hlsMediaChunk;
        this.Q = j10;
        if (t()) {
            this.R = j10;
            return true;
        }
        if (this.f59805e.hasIndependentSegments()) {
            for (int i10 = 0; i10 < this.f59815o.size(); i10++) {
                hlsMediaChunk = (HlsMediaChunk) this.f59815o.get(i10);
                if (hlsMediaChunk.f3361g == j10) {
                    break;
                }
            }
            hlsMediaChunk = null;
        } else {
            hlsMediaChunk = null;
        }
        if (this.D && !z10 && z(j10, hlsMediaChunk)) {
            return false;
        }
        this.R = j10;
        this.U = false;
        this.f59815o.clear();
        if (this.f59811k.isLoading()) {
            if (this.D) {
                for (d dVar : this.f59823w) {
                    dVar.discardToEnd();
                }
            }
            this.f59811k.cancelLoading();
        } else {
            this.f59811k.clearFatalError();
            y();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] r20, boolean[] r21, io.bidmachine.media3.exoplayer.source.w0[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.hls.q.selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[], boolean[], io.bidmachine.media3.exoplayer.source.w0[], boolean[], long, boolean):boolean");
    }

    public void setDrmInitData(@Nullable DrmInitData drmInitData) {
        if (Objects.equals(this.X, drmInitData)) {
            return;
        }
        this.X = drmInitData;
        int i10 = 0;
        while (true) {
            d[] dVarArr = this.f59823w;
            if (i10 >= dVarArr.length) {
                return;
            }
            if (this.P[i10]) {
                dVarArr[i10].setDrmInitData(drmInitData);
            }
            i10++;
        }
    }

    public void setIsPrimaryTimestampSource(boolean z10) {
        this.f59805e.setIsPrimaryTimestampSource(z10);
    }

    public void setSampleOffsetUs(long j10) {
        if (this.W != j10) {
            this.W = j10;
            for (d dVar : this.f59823w) {
                dVar.setSampleOffsetUs(j10);
            }
        }
    }

    public int skipData(int i10, long j10) {
        if (t()) {
            return 0;
        }
        d dVar = this.f59823w[i10];
        int skipCount = dVar.getSkipCount(j10, this.U);
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.getLast(this.f59815o, null);
        if (hlsMediaChunk != null && !hlsMediaChunk.isPublished()) {
            skipCount = Math.min(skipCount, hlsMediaChunk.getFirstSampleIndex(i10) - dVar.getReadIndex());
        }
        dVar.skip(skipCount);
        return skipCount;
    }

    @Override // e8.g
    public io.bidmachine.media3.extractor.k track(int i10, int i11) {
        io.bidmachine.media3.extractor.k kVarH;
        if (!Z.contains(Integer.valueOf(i11))) {
            int i12 = 0;
            while (true) {
                io.bidmachine.media3.extractor.k[] kVarArr = this.f59823w;
                if (i12 >= kVarArr.length) {
                    kVarH = null;
                    break;
                }
                if (this.f59824x[i12] == i10) {
                    kVarH = kVarArr[i12];
                    break;
                }
                i12++;
            }
        } else {
            kVarH = p(i10, i11);
        }
        if (kVarH == null) {
            if (this.V) {
                return g(i10, i11);
            }
            kVarH = h(i10, i11);
        }
        if (i11 != 5) {
            return kVarH;
        }
        if (this.A == null) {
            this.A = new c(kVarH, this.f59813m);
        }
        return this.A;
    }

    public void unbindSampleQueue(int i10) {
        d();
        Assertions.checkNotNull(this.L);
        int i11 = this.L[i10];
        Assertions.checkState(this.O[i11]);
        this.O[i11] = false;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCanceled(a8.e eVar, long j10, long j11, boolean z10) {
        this.f59822v = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded());
        this.f59810j.onLoadTaskConcluded(eVar.f3355a);
        this.f59812l.loadCanceled(loadEventInfo, eVar.f3357c, this.f59803b, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h);
        if (z10) {
            return;
        }
        if (t() || this.F == 0) {
            y();
        }
        if (this.F > 0) {
            this.f59804c.onContinueLoadingRequested(this);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCompleted(a8.e eVar, long j10, long j11) {
        this.f59822v = null;
        this.f59805e.onChunkLoadCompleted(eVar);
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded());
        this.f59810j.onLoadTaskConcluded(eVar.f3355a);
        this.f59812l.loadCompleted(loadEventInfo, eVar.f3357c, this.f59803b, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h);
        if (this.E) {
            this.f59804c.onContinueLoadingRequested(this);
        } else {
            continueLoading(new l3.b().setPlaybackPositionUs(this.Q).build());
        }
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public Loader.c onLoadError(a8.e eVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        int i11;
        boolean zS = s(eVar);
        if (zS && !((HlsMediaChunk) eVar).isPublished() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i11 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode) == 410 || i11 == 404)) {
            return Loader.f61028d;
        }
        long jBytesLoaded = eVar.bytesLoaded();
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, jBytesLoaded);
        d.c cVar = new d.c(loadEventInfo, new x(eVar.f3357c, this.f59803b, eVar.f3358d, eVar.f3359e, eVar.f3360f, Util.usToMs(eVar.f3361g), Util.usToMs(eVar.f3362h)), iOException, i10);
        d.b fallbackSelectionFor = this.f59810j.getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.f59805e.getTrackSelection()), cVar);
        boolean zMaybeExcludeTrack = (fallbackSelectionFor == null || fallbackSelectionFor.f61067a != 2) ? false : this.f59805e.maybeExcludeTrack(eVar, fallbackSelectionFor.f61068b);
        if (zMaybeExcludeTrack) {
            if (zS && jBytesLoaded == 0) {
                ArrayList arrayList = this.f59815o;
                Assertions.checkState(((HlsMediaChunk) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (this.f59815o.isEmpty()) {
                    this.R = this.Q;
                } else {
                    ((HlsMediaChunk) Iterables.getLast(this.f59815o)).invalidateExtractor();
                }
            }
            cVarCreateRetryAction = Loader.f61030f;
        } else {
            long retryDelayMsFor = this.f59810j.getRetryDelayMsFor(cVar);
            cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.f61031g;
        }
        Loader.c cVar2 = cVarCreateRetryAction;
        boolean zIsRetry = cVar2.isRetry();
        this.f59812l.loadError(loadEventInfo, eVar.f3357c, this.f59803b, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f59822v = null;
            this.f59810j.onLoadTaskConcluded(eVar.f3355a);
        }
        if (zMaybeExcludeTrack) {
            if (this.E) {
                this.f59804c.onContinueLoadingRequested(this);
            } else {
                continueLoading(new l3.b().setPlaybackPositionUs(this.Q).build());
            }
        }
        return cVar2;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadStarted(a8.e eVar, long j10, long j11, int i10) {
        this.f59812l.loadStarted(i10 == 0 ? new LoadEventInfo(eVar.f3355a, eVar.f3356b, j10) : new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded()), eVar.f3357c, this.f59803b, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h, i10);
    }

    public void maybeThrowError() throws IOException {
        this.f59811k.maybeThrowError();
        this.f59805e.maybeThrowError();
    }
}

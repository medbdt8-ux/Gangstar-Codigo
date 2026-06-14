package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import c8.d;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.hls.e;
import io.bidmachine.media3.exoplayer.hls.playlist.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
final class HlsMediaChunk extends a8.m {
    private static final AtomicInteger N = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private final b2 C;
    private final long D;
    private i E;
    private q F;
    private int G;
    private boolean H;
    private volatile boolean I;
    private boolean J;
    private ImmutableList K;
    private boolean L;
    private boolean M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f59501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f59502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f59503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f59504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final DataSpec f59505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i f59506r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f59507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f59508t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimestampAdjuster f59509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f59510v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f59511w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DrmInitData f59512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final q8.h f59513y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final v f59514z;

    private HlsMediaChunk(g gVar, io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, boolean z10, io.bidmachine.media3.datasource.a aVar2, DataSpec dataSpec2, boolean z11, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, TimestampAdjuster timestampAdjuster, long j13, DrmInitData drmInitData, i iVar, q8.h hVar, v vVar, boolean z15, b2 b2Var) {
        super(aVar, dataSpec, format, i10, obj, j10, j11, j12);
        this.A = z10;
        this.f59503o = i11;
        this.M = z12;
        this.f59500l = i12;
        this.f59505q = dataSpec2;
        this.f59504p = aVar2;
        this.H = dataSpec2 != null;
        this.B = z11;
        this.f59501m = uri;
        this.f59507s = z14;
        this.f59509u = timestampAdjuster;
        this.D = j13;
        this.f59508t = z13;
        this.f59510v = gVar;
        this.f59511w = list;
        this.f59512x = drmInitData;
        this.f59506r = iVar;
        this.f59513y = hVar;
        this.f59514z = vVar;
        this.f59502n = z15;
        this.C = b2Var;
        this.K = ImmutableList.of();
        this.f59499k = N.getAndIncrement();
    }

    private static io.bidmachine.media3.datasource.a a(io.bidmachine.media3.datasource.a aVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return aVar;
        }
        Assertions.checkNotNull(bArr2);
        return new a(aVar, bArr, bArr2);
    }

    private void b(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10, boolean z11) {
        DataSpec dataSpecSubrange;
        long position;
        long j10;
        if (z10) {
            z = this.G != 0;
            dataSpecSubrange = dataSpec;
        } else {
            dataSpecSubrange = dataSpec.subrange(this.G);
        }
        try {
            e8.a aVarH = h(aVar, dataSpecSubrange, z11);
            if (z) {
                aVarH.skipFully(this.G);
            }
            while (!this.I && this.E.read(aVarH)) {
                try {
                    try {
                    } catch (EOFException e10) {
                        if ((this.f3358d.f57300f & 16384) == 0) {
                            throw e10;
                        }
                        this.E.onTruncatedSegmentParsed();
                        position = aVarH.getPosition();
                        j10 = dataSpec.f58262g;
                    }
                } catch (Throwable th) {
                    this.G = (int) (aVarH.getPosition() - dataSpec.f58262g);
                    throw th;
                }
            }
            position = aVarH.getPosition();
            j10 = dataSpec.f58262g;
            this.G = (int) (position - j10);
        } finally {
            DataSourceUtil.closeQuietly(aVar);
        }
    }

    private static byte[] c(String str) {
        if (Ascii.toLowerCase(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public static HlsMediaChunk createInstance(g gVar, io.bidmachine.media3.datasource.a aVar, Format format, long j10, io.bidmachine.media3.exoplayer.hls.playlist.c cVar, e.C0841e c0841e, Uri uri, @Nullable List<Format> list, int i10, @Nullable Object obj, boolean z10, s sVar, long j11, @Nullable HlsMediaChunk hlsMediaChunk, @Nullable byte[] bArr, @Nullable byte[] bArr2, boolean z11, b2 b2Var, @Nullable d.a aVar2) {
        io.bidmachine.media3.datasource.a aVarA;
        DataSpec dataSpecBuild;
        boolean z12;
        q8.h hVar;
        v vVar;
        i iVar;
        c.g gVar2 = c0841e.f59599a;
        DataSpec dataSpecBuild2 = new DataSpec.b().setUri(UriUtil.resolveToUri(cVar.f82865a, gVar2.f59786a)).setPosition(gVar2.f59794j).setLength(gVar2.f59795k).setFlags(c0841e.f59602d ? 8 : 0).build();
        if (aVar2 != null) {
            dataSpecBuild2 = aVar2.createCmcdData().a(dataSpecBuild2);
        }
        DataSpec dataSpec = dataSpecBuild2;
        boolean z13 = bArr != null;
        io.bidmachine.media3.datasource.a aVarA2 = a(aVar, bArr, z13 ? c((String) Assertions.checkNotNull(gVar2.f59793i)) : null);
        c.f fVar = gVar2.f59787b;
        if (fVar != null) {
            boolean z14 = bArr2 != null;
            byte[] bArrC = z14 ? c((String) Assertions.checkNotNull(fVar.f59793i)) : null;
            boolean z15 = z14;
            dataSpecBuild = new DataSpec.b().setUri(UriUtil.resolveToUri(cVar.f82865a, fVar.f59786a)).setPosition(fVar.f59794j).setLength(fVar.f59795k).build();
            if (aVar2 != null) {
                dataSpecBuild = aVar2.setObjectType("i").createCmcdData().a(dataSpecBuild);
            }
            aVarA = a(aVar, bArr2, bArrC);
            z12 = z15;
        } else {
            aVarA = null;
            dataSpecBuild = null;
            z12 = false;
        }
        long j12 = j10 + gVar2.f59790f;
        long j13 = j12 + gVar2.f59788c;
        int i11 = cVar.f59747j + gVar2.f59789e;
        if (hlsMediaChunk != null) {
            DataSpec dataSpec2 = hlsMediaChunk.f59505q;
            boolean z16 = dataSpecBuild == dataSpec2 || (dataSpecBuild != null && dataSpec2 != null && dataSpecBuild.f58256a.equals(dataSpec2.f58256a) && dataSpecBuild.f58262g == hlsMediaChunk.f59505q.f58262g);
            boolean z17 = uri.equals(hlsMediaChunk.f59501m) && hlsMediaChunk.J;
            hVar = hlsMediaChunk.f59513y;
            vVar = hlsMediaChunk.f59514z;
            iVar = (z16 && z17 && !hlsMediaChunk.L && hlsMediaChunk.f59500l == i11) ? hlsMediaChunk.E : null;
        } else {
            hVar = new q8.h();
            vVar = new v(10);
            iVar = null;
        }
        return new HlsMediaChunk(gVar, aVarA2, dataSpec, format, z13, aVarA, dataSpecBuild, z12, uri, list, i10, obj, j12, j13, c0841e.f59600b, c0841e.f59601c, !c0841e.f59602d, i11, gVar2.f59796l, z10, sVar.getAdjuster(i11), j11, gVar2.f59791g, iVar, hVar, vVar, z11, b2Var);
    }

    private static boolean d(e.C0841e c0841e, io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        c.g gVar = c0841e.f59599a;
        return gVar instanceof c.d ? ((c.d) gVar).f59779m || (c0841e.f59601c == 0 && cVar.f82867c) : cVar.f82867c;
    }

    private void e() {
        b(this.f3363i, this.f3356b, this.A, true);
    }

    private void f() {
        if (this.H) {
            Assertions.checkNotNull(this.f59504p);
            Assertions.checkNotNull(this.f59505q);
            b(this.f59504p, this.f59505q, this.B, false);
            this.G = 0;
            this.H = false;
        }
    }

    private long g(e8.f fVar) throws IOException {
        fVar.resetPeekPosition();
        try {
            this.f59514z.reset(10);
            fVar.peekFully(this.f59514z.getData(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f59514z.readUnsignedInt24() != 4801587) {
            return -9223372036854775807L;
        }
        this.f59514z.skipBytes(3);
        int synchSafeInt = this.f59514z.readSynchSafeInt();
        int i10 = synchSafeInt + 10;
        if (i10 > this.f59514z.capacity()) {
            byte[] data = this.f59514z.getData();
            this.f59514z.reset(i10);
            System.arraycopy(data, 0, this.f59514z.getData(), 0, 10);
        }
        fVar.peekFully(this.f59514z.getData(), 10, synchSafeInt);
        io.bidmachine.media3.common.r rVarDecode = this.f59513y.decode(this.f59514z.getData(), synchSafeInt);
        if (rVarDecode == null) {
            return -9223372036854775807L;
        }
        int length = rVarDecode.length();
        for (int i11 = 0; i11 < length; i11++) {
            r.a aVar = rVarDecode.get(i11);
            if (aVar instanceof q8.l) {
                q8.l lVar = (q8.l) aVar;
                if ("com.apple.streaming.transportStreamTimestamp".equals(lVar.f81993b)) {
                    System.arraycopy(lVar.f81994c, 0, this.f59514z.getData(), 0, 8);
                    this.f59514z.setPosition(0);
                    this.f59514z.setLimit(8);
                    return this.f59514z.readLong() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    private e8.a h(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, boolean z10) throws IOException {
        long jOpen = aVar.open(dataSpec);
        if (z10) {
            try {
                this.f59509u.sharedInitializeOrWait(this.f59507s, this.f3361g, this.D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        e8.a aVar2 = new e8.a(aVar, dataSpec.f58262g, jOpen);
        if (this.E == null) {
            long jG = g(aVar2);
            aVar2.resetPeekPosition();
            i iVar = this.f59506r;
            i iVarRecreate = iVar != null ? iVar.recreate() : this.f59510v.createExtractor(dataSpec.f58256a, this.f3358d, this.f59511w, this.f59509u, aVar.getResponseHeaders(), aVar2, this.C);
            this.E = iVarRecreate;
            if (iVarRecreate.isPackedAudioExtractor()) {
                this.F.setSampleOffsetUs(jG != -9223372036854775807L ? this.f59509u.adjustTsTimestamp(jG) : this.f3361g);
            } else {
                this.F.setSampleOffsetUs(0L);
            }
            this.F.onNewExtractor();
            this.E.init(this.F);
        }
        this.F.setDrmInitData(this.f59512x);
        return aVar2;
    }

    public static boolean shouldSpliceIn(@Nullable HlsMediaChunk hlsMediaChunk, Uri uri, io.bidmachine.media3.exoplayer.hls.playlist.c cVar, e.C0841e c0841e, long j10) {
        if (hlsMediaChunk == null) {
            return false;
        }
        if (uri.equals(hlsMediaChunk.f59501m) && hlsMediaChunk.J) {
            return false;
        }
        return !d(c0841e, cVar) || j10 + c0841e.f59599a.f59790f < hlsMediaChunk.f3362h;
    }

    @Override // a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void cancelLoad() {
        this.I = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getFirstSampleIndex(int i10) {
        Assertions.checkState(!this.f59502n);
        if (i10 >= this.K.size()) {
            return 0;
        }
        return ((Integer) this.K.get(i10)).intValue();
    }

    public void init(q qVar, ImmutableList<Integer> immutableList) {
        this.F = qVar;
        this.K = immutableList;
    }

    public void invalidateExtractor() {
        this.L = true;
    }

    @Override // a8.m
    public boolean isLoadCompleted() {
        return this.J;
    }

    public boolean isPublished() {
        return this.M;
    }

    @Override // a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void load() throws IOException {
        i iVar;
        Assertions.checkNotNull(this.F);
        if (this.E == null && (iVar = this.f59506r) != null && iVar.isReusable()) {
            this.E = this.f59506r;
            this.H = false;
        }
        f();
        if (this.I) {
            return;
        }
        if (!this.f59508t) {
            e();
        }
        this.J = !this.I;
    }

    public void publish() {
        this.M = true;
    }
}

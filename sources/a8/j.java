package a8;

import a8.f;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class j extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f3396o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f3397p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f3398q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f3399r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f3400s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3401t;

    public j(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, f fVar) {
        super(aVar, dataSpec, format, i10, obj, j10, j11, j12, j13, j14);
        this.f3396o = i11;
        this.f3397p = j15;
        this.f3398q = fVar;
    }

    private void c(c cVar) {
        if (MimeTypes.isImage(this.f3358d.f57308n)) {
            Format format = this.f3358d;
            int i10 = format.L;
            if ((i10 <= 1 && format.M <= 1) || i10 == -1 || format.M == -1) {
                return;
            }
            io.bidmachine.media3.extractor.k kVarTrack = cVar.track(0, 4);
            Format format2 = this.f3358d;
            int i11 = format2.M * format2.L;
            long j10 = (this.f3362h - this.f3361g) / ((long) i11);
            for (int i12 = 1; i12 < i11; i12++) {
                kVarTrack.sampleData(new v(), 0);
                kVarTrack.sampleMetadata(((long) i12) * j10, 0, 0, 0, null);
            }
        }
    }

    @Override // a8.a, a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void cancelLoad() {
        this.f3400s = true;
    }

    @Override // a8.m
    public long getNextChunkIndex() {
        return this.f3409j + ((long) this.f3396o);
    }

    public final long getNextLoadPosition() {
        return this.f3399r;
    }

    public final boolean isLoadCanceled() {
        return this.f3400s;
    }

    @Override // a8.m
    public boolean isLoadCompleted() {
        return this.f3401t;
    }

    @Override // a8.a, a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public final void load() throws IOException {
        c cVarA = a();
        if (this.f3399r == 0) {
            cVarA.setSampleOffsetUs(this.f3397p);
            f fVar = this.f3398q;
            f.b bVarB = b(cVarA);
            long j10 = this.f3325k;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f3397p;
            long j12 = this.f3326l;
            fVar.init(bVarB, j11, j12 == -9223372036854775807L ? -9223372036854775807L : j12 - this.f3397p);
        }
        try {
            DataSpec dataSpecSubrange = this.f3356b.subrange(this.f3399r);
            p7.g gVar = this.f3363i;
            e8.a aVar = new e8.a(gVar, dataSpecSubrange.f58262g, gVar.open(dataSpecSubrange));
            do {
                try {
                    if (this.f3400s) {
                        break;
                    }
                } finally {
                    this.f3399r = aVar.getPosition() - this.f3356b.f58262g;
                }
            } while (this.f3398q.read(aVar));
            c(cVarA);
            this.f3399r = aVar.getPosition() - this.f3356b.f58262g;
            d();
            DataSourceUtil.closeQuietly(this.f3363i);
            this.f3401t = !this.f3400s;
        } catch (Throwable th) {
            d();
            DataSourceUtil.closeQuietly(this.f3363i);
            throw th;
        }
    }

    protected void d() {
    }

    protected f.b b(c cVar) {
        return cVar;
    }
}

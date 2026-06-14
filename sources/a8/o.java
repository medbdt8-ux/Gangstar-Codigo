package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f3411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Format f3412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f3413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3414r;

    public o(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, long j10, long j11, long j12, int i11, Format format2) {
        super(aVar, dataSpec, format, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f3411o = i11;
        this.f3412p = format2;
    }

    @Override // a8.m
    public boolean isLoadCompleted() {
        return this.f3414r;
    }

    @Override // a8.a, a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void load() throws IOException {
        c cVarA = a();
        cVarA.setSampleOffsetUs(0L);
        io.bidmachine.media3.extractor.k kVarTrack = cVarA.track(0, this.f3411o);
        kVarTrack.format(this.f3412p);
        try {
            long jOpen = this.f3363i.open(this.f3356b.subrange(this.f3413q));
            if (jOpen != -1) {
                jOpen += this.f3413q;
            }
            e8.a aVar = new e8.a(this.f3363i, this.f3413q, jOpen);
            for (int iSampleData = 0; iSampleData != -1; iSampleData = kVarTrack.sampleData((io.bidmachine.media3.common.f) aVar, Integer.MAX_VALUE, true)) {
                this.f3413q += (long) iSampleData;
            }
            kVarTrack.sampleMetadata(this.f3361g, 1, (int) this.f3413q, 0, null);
            DataSourceUtil.closeQuietly(this.f3363i);
            this.f3414r = true;
        } catch (Throwable th) {
            DataSourceUtil.closeQuietly(this.f3363i);
            throw th;
        }
    }

    @Override // a8.a, a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void cancelLoad() {
    }
}

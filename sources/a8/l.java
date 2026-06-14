package a8;

import a8.f;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class l extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f3404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f.b f3405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.bidmachine.media3.extractor.a f3406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f3408n;

    public l(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, f fVar) {
        super(aVar, dataSpec, 2, format, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f3404j = fVar;
    }

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void cancelLoad() {
        this.f3408n = true;
    }

    @Nullable
    public io.bidmachine.media3.extractor.a getChunkIndex() {
        return this.f3406l;
    }

    public void init(f.b bVar) {
        this.f3405k = bVar;
    }

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public void load() throws IOException {
        if (this.f3407m == 0) {
            this.f3404j.init(this.f3405k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            DataSpec dataSpecSubrange = this.f3356b.subrange(this.f3407m);
            p7.g gVar = this.f3363i;
            e8.a aVar = new e8.a(gVar, dataSpecSubrange.f58262g, gVar.open(dataSpecSubrange));
            while (!this.f3408n && this.f3404j.read(aVar)) {
                try {
                } finally {
                    this.f3407m = aVar.getPosition() - this.f3356b.f58262g;
                    this.f3406l = this.f3404j.getChunkIndex();
                }
            }
        } finally {
            DataSourceUtil.closeQuietly(this.f3363i);
        }
    }
}

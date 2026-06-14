package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3409j;

    public m(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, long j10, long j11, long j12) {
        super(aVar, dataSpec, 1, format, i10, obj, j10, j11);
        Assertions.checkNotNull(format);
        this.f3409j = j12;
    }

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void cancelLoad();

    public long getNextChunkIndex() {
        long j10 = this.f3409j;
        if (j10 != -1) {
            return 1 + j10;
        }
        return -1L;
    }

    public abstract boolean isLoadCompleted();

    @Override // a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void load() throws IOException;
}

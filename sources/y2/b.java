package y2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f83299j;

    public b(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, long j10, long j11, long j12) {
        super(cVar, dataSpec, 1, format, i10, obj, j10, j11);
        Assertions.checkNotNull(format);
        this.f83299j = j12;
    }

    @Override // y2.a, com.google.android.exoplayer2.upstream.Loader.e
    public abstract /* synthetic */ void cancelLoad();

    public long getNextChunkIndex() {
        long j10 = this.f83299j;
        if (j10 != -1) {
            return 1 + j10;
        }
        return -1L;
    }

    public abstract boolean isLoadCompleted();

    @Override // y2.a, com.google.android.exoplayer2.upstream.Loader.e
    public abstract /* synthetic */ void load() throws IOException;
}

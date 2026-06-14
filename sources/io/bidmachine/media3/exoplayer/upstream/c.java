package io.bidmachine.media3.exoplayer.upstream;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61062a;

    public c() {
        this(-1);
    }

    protected boolean a(IOException iOException) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i10 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.d
    @Nullable
    public d.b getFallbackSelectionFor(d.a aVar, d.c cVar) {
        if (!a(cVar.f61071c)) {
            return null;
        }
        if (aVar.isFallbackAvailable(1)) {
            return new d.b(1, 300000L);
        }
        if (aVar.isFallbackAvailable(2)) {
            return new d.b(2, 60000L);
        }
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.d
    public int getMinimumLoadableRetryCount(int i10) {
        int i11 = this.f61062a;
        return i11 == -1 ? i10 == 7 ? 6 : 3 : i11;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.d
    public long getRetryDelayMsFor(d.c cVar) {
        IOException iOException = cVar.f61071c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f61072d - 1) * 1000, 5000);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.d
    public /* bridge */ /* synthetic */ void onLoadTaskConcluded(long j10) {
        super.onLoadTaskConcluded(j10);
    }

    public c(int i10) {
        this.f61062a = i10;
    }
}

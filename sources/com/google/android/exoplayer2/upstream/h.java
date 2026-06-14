package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.i;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25184a;

    public h() {
        this(-1);
    }

    protected boolean a(IOException iOException) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i10 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    @Nullable
    public i.b getFallbackSelectionFor(i.a aVar, i.c cVar) {
        if (!a(cVar.f25193c)) {
            return null;
        }
        if (aVar.isFallbackAvailable(1)) {
            return new i.b(1, 300000L);
        }
        if (aVar.isFallbackAvailable(2)) {
            return new i.b(2, 60000L);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public int getMinimumLoadableRetryCount(int i10) {
        int i11 = this.f25184a;
        return i11 == -1 ? i10 == 7 ? 6 : 3 : i11;
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public long getRetryDelayMsFor(i.c cVar) {
        IOException iOException = cVar.f25193c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f25194d - 1) * 1000, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public /* bridge */ /* synthetic */ void onLoadTaskConcluded(long j10) {
        super.onLoadTaskConcluded(j10);
    }

    public h(int i10) {
        this.f25184a = i10;
    }
}

package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f3327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f3328n;

    public a(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec, Format format, int i10, @Nullable Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(aVar, dataSpec, format, i10, obj, j10, j11, j14);
        this.f3325k = j12;
        this.f3326l = j13;
    }

    protected final c a() {
        return (c) Assertions.checkStateNotNull(this.f3327m);
    }

    @Override // a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void cancelLoad();

    public final int getFirstSampleIndex(int i10) {
        return ((int[]) Assertions.checkStateNotNull(this.f3328n))[i10];
    }

    public void init(c cVar) {
        this.f3327m = cVar;
        this.f3328n = cVar.getWriteIndices();
    }

    @Override // a8.m, a8.e, io.bidmachine.media3.exoplayer.upstream.Loader.e
    public abstract /* synthetic */ void load() throws IOException;
}

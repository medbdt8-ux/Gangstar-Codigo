package a8;

import io.bidmachine.media3.datasource.DataSpec;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3331d;

    public b(long j10, long j11) {
        this.f3329b = j10;
        this.f3330c = j11;
        reset();
    }

    protected final void a() {
        long j10 = this.f3331d;
        if (j10 < this.f3329b || j10 > this.f3330c) {
            throw new NoSuchElementException();
        }
    }

    protected final long b() {
        return this.f3331d;
    }

    @Override // a8.n
    public abstract /* synthetic */ long getChunkEndTimeUs();

    @Override // a8.n
    public abstract /* synthetic */ long getChunkStartTimeUs();

    @Override // a8.n
    public abstract /* synthetic */ DataSpec getDataSpec();

    @Override // a8.n
    public boolean isEnded() {
        return this.f3331d > this.f3330c;
    }

    @Override // a8.n
    public boolean next() {
        this.f3331d++;
        return !isEnded();
    }

    @Override // a8.n
    public void reset() {
        this.f3331d = this.f3329b - 1;
    }
}

package p7;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f81584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityTaskManager f81585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81586c;

    public f(io.bidmachine.media3.datasource.a aVar, PriorityTaskManager priorityTaskManager, int i10) {
        this.f81584a = (io.bidmachine.media3.datasource.a) Assertions.checkNotNull(aVar);
        this.f81585b = (PriorityTaskManager) Assertions.checkNotNull(priorityTaskManager);
        this.f81586c = i10;
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(i iVar) {
        Assertions.checkNotNull(iVar);
        this.f81584a.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        this.f81584a.close();
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        return this.f81584a.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f81584a.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        this.f81585b.proceedOrThrow(this.f81586c);
        return this.f81584a.open(dataSpec);
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f81585b.proceedOrThrow(this.f81586c);
        return this.f81584a.read(bArr, i10, i11);
    }
}

package f3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f54704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityTaskManager f54705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54706c;

    public l(com.google.android.exoplayer2.upstream.c cVar, PriorityTaskManager priorityTaskManager, int i10) {
        this.f54704a = (com.google.android.exoplayer2.upstream.c) Assertions.checkNotNull(cVar);
        this.f54705b = (PriorityTaskManager) Assertions.checkNotNull(priorityTaskManager);
        this.f54706c = i10;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        this.f54704a.addTransferListener(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() throws IOException {
        this.f54704a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        return this.f54704a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f54704a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        this.f54705b.proceedOrThrow(this.f54706c);
        return this.f54704a.open(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f54705b.proceedOrThrow(this.f54706c);
        return this.f54704a.read(bArr, i10, i11);
    }
}

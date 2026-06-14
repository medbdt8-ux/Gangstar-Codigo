package f3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f54682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f54683b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataSpec f54685d;

    protected c(boolean z10) {
        this.f54682a = z10;
    }

    protected final void a(int i10) {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.f54685d);
        for (int i11 = 0; i11 < this.f54684c; i11++) {
            ((r) this.f54683b.get(i11)).onBytesTransferred(this, dataSpec, this.f54682a, i10);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public final void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        if (this.f54683b.contains(rVar)) {
            return;
        }
        this.f54683b.add(rVar);
        this.f54684c++;
    }

    protected final void b() {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.f54685d);
        for (int i10 = 0; i10 < this.f54684c; i10++) {
            ((r) this.f54683b.get(i10)).onTransferEnd(this, dataSpec, this.f54682a);
        }
        this.f54685d = null;
    }

    protected final void c(DataSpec dataSpec) {
        for (int i10 = 0; i10 < this.f54684c; i10++) {
            ((r) this.f54683b.get(i10)).onTransferInitializing(this, dataSpec, this.f54682a);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public abstract /* synthetic */ void close() throws IOException;

    protected final void d(DataSpec dataSpec) {
        this.f54685d = dataSpec;
        for (int i10 = 0; i10 < this.f54684c; i10++) {
            ((r) this.f54683b.get(i10)).onTransferStart(this, dataSpec, this.f54682a);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public abstract /* synthetic */ Uri getUri();

    @Override // com.google.android.exoplayer2.upstream.c
    public abstract /* synthetic */ long open(DataSpec dataSpec) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public abstract /* synthetic */ int read(byte[] bArr, int i10, int i11) throws IOException;
}

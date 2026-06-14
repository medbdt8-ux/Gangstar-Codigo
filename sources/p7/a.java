package p7;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f81570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f81571b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataSpec f81573d;

    protected a(boolean z10) {
        this.f81570a = z10;
    }

    protected final void a(int i10) {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.f81573d);
        for (int i11 = 0; i11 < this.f81572c; i11++) {
            ((i) this.f81571b.get(i11)).onBytesTransferred(this, dataSpec, this.f81570a, i10);
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public final void addTransferListener(i iVar) {
        Assertions.checkNotNull(iVar);
        if (this.f81571b.contains(iVar)) {
            return;
        }
        this.f81571b.add(iVar);
        this.f81572c++;
    }

    protected final void b() {
        DataSpec dataSpec = (DataSpec) Util.castNonNull(this.f81573d);
        for (int i10 = 0; i10 < this.f81572c; i10++) {
            ((i) this.f81571b.get(i10)).onTransferEnd(this, dataSpec, this.f81570a);
        }
        this.f81573d = null;
    }

    protected final void c(DataSpec dataSpec) {
        for (int i10 = 0; i10 < this.f81572c; i10++) {
            ((i) this.f81571b.get(i10)).onTransferInitializing(this, dataSpec, this.f81570a);
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public abstract /* synthetic */ void close() throws IOException;

    protected final void d(DataSpec dataSpec) {
        this.f81573d = dataSpec;
        for (int i10 = 0; i10 < this.f81572c; i10++) {
            ((i) this.f81571b.get(i10)).onTransferStart(this, dataSpec, this.f81570a);
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public abstract /* synthetic */ Uri getUri();

    @Override // io.bidmachine.media3.datasource.a
    public abstract /* synthetic */ long open(DataSpec dataSpec) throws IOException;

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public abstract /* synthetic */ int read(byte[] bArr, int i10, int i11) throws IOException;
}

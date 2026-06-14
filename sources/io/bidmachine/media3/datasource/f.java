package io.bidmachine.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.datasource.a;
import java.io.IOException;
import java.util.Map;
import p7.i;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f58450a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.InterfaceC0832a f58451b = new a.InterfaceC0832a() { // from class: p7.e
        @Override // io.bidmachine.media3.datasource.a.InterfaceC0832a
        public final io.bidmachine.media3.datasource.a createDataSource() {
            return io.bidmachine.media3.datasource.f.a();
        }
    };

    private f() {
    }

    public static /* synthetic */ f a() {
        return new f();
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() {
    }

    @Override // io.bidmachine.media3.datasource.a
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(i iVar) {
    }
}

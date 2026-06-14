package io.bidmachine.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p7.i;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends io.bidmachine.media3.common.f {

    /* JADX INFO: renamed from: io.bidmachine.media3.datasource.a$a, reason: collision with other inner class name */
    public interface InterfaceC0832a {
        a createDataSource();
    }

    void addTransferListener(i iVar);

    void close() throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }

    @Nullable
    Uri getUri();

    long open(DataSpec dataSpec) throws IOException;

    @Override // io.bidmachine.media3.common.f
    /* synthetic */ int read(byte[] bArr, int i10, int i11) throws IOException;
}

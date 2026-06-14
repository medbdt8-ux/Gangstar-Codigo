package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface i extends g {

    public interface a {
        i createDataSource();
    }

    void addTransferListener(b0 b0Var);

    void close() throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }

    @Nullable
    Uri getUri();

    long open(m mVar) throws IOException;

    @Override // io.odeeo.internal.r0.g
    /* synthetic */ int read(byte[] bArr, int i10, int i11) throws IOException;
}

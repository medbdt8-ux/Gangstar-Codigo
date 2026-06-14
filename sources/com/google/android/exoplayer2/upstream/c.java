package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import f3.r;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface c extends f3.d {

    public interface a {
        c createDataSource();
    }

    void addTransferListener(r rVar);

    void close() throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }

    @Nullable
    Uri getUri();

    long open(DataSpec dataSpec) throws IOException;

    @Override // f3.d
    /* synthetic */ int read(byte[] bArr, int i10, int i11) throws IOException;
}

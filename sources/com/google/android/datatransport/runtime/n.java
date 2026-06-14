package com.google.android.datatransport.runtime;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
abstract class n implements Closeable {

    interface a {
        n build();

        a setApplicationContext(Context context);
    }

    n() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        d().close();
    }

    abstract f2.b d();

    abstract TransportRuntime h();
}

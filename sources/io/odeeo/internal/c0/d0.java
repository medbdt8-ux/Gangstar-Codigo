package io.odeeo.internal.c0;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface d0 {
    boolean isReady();

    void maybeThrowError() throws IOException;

    int readData(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10);

    int skipData(long j10);
}

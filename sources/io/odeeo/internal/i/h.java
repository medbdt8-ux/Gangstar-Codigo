package io.odeeo.internal.i;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface h {
    void init(j jVar);

    int read(i iVar, u uVar) throws IOException;

    void release();

    void seek(long j10, long j11);

    boolean sniff(i iVar) throws IOException;
}

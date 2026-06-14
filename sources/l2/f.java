package l2;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface f {
    void init(h hVar);

    int read(g gVar, n nVar) throws IOException;

    void release();

    void seek(long j10, long j11);

    boolean sniff(g gVar) throws IOException;
}

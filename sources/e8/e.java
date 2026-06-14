package e8;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    default List<p> getSniffFailureDetails() {
        return ImmutableList.of();
    }

    void init(g gVar);

    int read(f fVar, n nVar) throws IOException;

    void release();

    void seek(long j10, long j11);

    boolean sniff(f fVar) throws IOException;

    default e getUnderlyingImplementation() {
        return this;
    }
}

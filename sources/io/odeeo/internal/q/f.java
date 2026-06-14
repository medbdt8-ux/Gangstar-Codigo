package io.odeeo.internal.q;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface f {
    @Nullable
    v createSeekMap();

    long read(io.odeeo.internal.i.i iVar) throws IOException;

    void startSeek(long j10);
}

package io.ktor.network.selector;

import java.io.Closeable;
import java.nio.channels.SelectableChannel;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b extends Closeable, z {
    @Override // kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @NotNull
    SelectableChannel getChannel();

    int getInterestedOps();

    @NotNull
    InterestSuspensionsMap getSuspensions();

    void interestOp(@NotNull SelectInterest selectInterest, boolean z10);

    boolean isClosed();
}

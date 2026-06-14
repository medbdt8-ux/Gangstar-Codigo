package io.ktor.websocket;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface k {
    boolean clientNegotiation(@NotNull List<n> list);

    @NotNull
    l getFactory();

    @NotNull
    List<n> getProtocols();

    @NotNull
    Frame processIncomingFrame(@NotNull Frame frame);

    @NotNull
    Frame processOutgoingFrame(@NotNull Frame frame);

    @NotNull
    List<n> serverNegotiation(@NotNull List<n> list);
}

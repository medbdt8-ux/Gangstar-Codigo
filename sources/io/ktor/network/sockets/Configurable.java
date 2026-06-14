package io.ktor.network.sockets;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface Configurable {

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static <T extends Configurable, Options extends o> T configure(@NotNull Configurable configurable, @NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            o oVarCopy$ktor_network = configurable.getOptions().copy$ktor_network();
            Intrinsics.checkNotNull(oVarCopy$ktor_network, "null cannot be cast to non-null type Options of io.ktor.network.sockets.Configurable");
            block.invoke(oVarCopy$ktor_network);
            configurable.setOptions(oVarCopy$ktor_network);
            Intrinsics.checkNotNull(configurable, "null cannot be cast to non-null type T of io.ktor.network.sockets.Configurable");
            return configurable;
        }
    }

    @NotNull
    Configurable configure(@NotNull oc.l lVar);

    @NotNull
    o getOptions();

    void setOptions(@NotNull o oVar);
}

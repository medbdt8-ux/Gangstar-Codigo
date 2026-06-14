package io.ktor.network.sockets;

import java.io.Closeable;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface ASocket extends Closeable, z {

    public static final class DefaultImpls {
        public static void dispose(@NotNull ASocket aSocket) {
            try {
                aSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // kotlinx.coroutines.z
    void dispose();

    @NotNull
    Job getSocketContext();
}

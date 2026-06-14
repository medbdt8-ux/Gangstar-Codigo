package io.ktor.network.sockets;

import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.nio.ByteBuffer;
import kotlinx.io.Source;

/* JADX INFO: loaded from: classes10.dex */
public final class DatagramSendChannelKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final oc.l f69712a = new oc.l() { // from class: io.ktor.network.sockets.i
        @Override // oc.l
        public final Object invoke(Object obj) {
            return DatagramSendChannelKt.c((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final oc.l f69713b = new oc.l() { // from class: io.ktor.network.sockets.j
        @Override // oc.l
        public final Object invoke(Object obj) {
            return DatagramSendChannelKt.d((Throwable) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(Throwable th) {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(Throwable th) {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(oc.l lVar) {
        String str;
        if (lVar == f69713b) {
            str = "Another handler was already registered and successfully invoked";
        } else {
            str = "Another handler was already registered: " + lVar;
        }
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Source source, ByteBuffer byteBuffer) {
        ByteReadPacketExtensions_jvmKt.readFully(source, byteBuffer);
        byteBuffer.flip();
    }
}

package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface SendChannel {

    public static final class DefaultImpls {
        public static /* synthetic */ boolean close$default(SendChannel sendChannel, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return sendChannel.close(th);
        }

        public static /* synthetic */ void isClosedForSend$annotations() {
        }

        public static <E> boolean offer(@NotNull SendChannel sendChannel, E e10) throws Throwable {
            Object objMo8115trySendJP2dKIU = sendChannel.mo8115trySendJP2dKIU(e10);
            if (ChannelResult.m8834isSuccessimpl(objMo8115trySendJP2dKIU)) {
                return true;
            }
            Throwable thM8828exceptionOrNullimpl = ChannelResult.m8828exceptionOrNullimpl(objMo8115trySendJP2dKIU);
            if (thM8828exceptionOrNullimpl == null) {
                return false;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(thM8828exceptionOrNullimpl);
        }
    }

    boolean close(@Nullable Throwable th);

    @NotNull
    kotlinx.coroutines.selects.f getOnSend();

    void invokeOnClose(@NotNull oc.l lVar);

    boolean isClosedForSend();

    boolean offer(Object obj);

    @Nullable
    Object send(Object obj, @NotNull jc.c<? super kotlin.m> cVar);

    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    Object mo8115trySendJP2dKIU(Object obj);
}

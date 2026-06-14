package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Channel extends SendChannel, ReceiveChannel {
    public static final Factory R8 = Factory.f78521a;

    public static final class DefaultImpls {
        @NotNull
        public static <E> kotlinx.coroutines.selects.d getOnReceiveOrNull(@NotNull Channel channel) {
            return ReceiveChannel.DefaultImpls.getOnReceiveOrNull(channel);
        }

        public static <E> boolean offer(@NotNull Channel channel, E e10) {
            return SendChannel.DefaultImpls.offer(channel, e10);
        }

        @Nullable
        public static <E> E poll(@NotNull Channel channel) {
            return (E) ReceiveChannel.DefaultImpls.poll(channel);
        }

        @Nullable
        public static <E> Object receiveOrNull(@NotNull Channel channel, @NotNull jc.c<? super E> cVar) {
            return ReceiveChannel.DefaultImpls.receiveOrNull(channel, cVar);
        }
    }

    public static final class Factory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Factory f78521a = new Factory();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f78522b = SystemPropsKt.systemProp("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private Factory() {
        }

        public static /* synthetic */ void getDEFAULT_BUFFER_PROPERTY_NAME$annotations() {
        }

        public final int getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core() {
            return f78522b;
        }
    }

    /* synthetic */ void cancel();

    /* synthetic */ void cancel(@Nullable CancellationException cancellationException);

    /* synthetic */ boolean cancel(Throwable th);

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ boolean close(@Nullable Throwable th);

    @NotNull
    /* synthetic */ kotlinx.coroutines.selects.d getOnReceive();

    @NotNull
    /* synthetic */ kotlinx.coroutines.selects.d getOnReceiveCatching();

    @NotNull
    /* synthetic */ kotlinx.coroutines.selects.d getOnReceiveOrNull();

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* synthetic */ kotlinx.coroutines.selects.f getOnSend();

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ void invokeOnClose(@NotNull oc.l lVar);

    /* synthetic */ boolean isClosedForReceive();

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ boolean isClosedForSend();

    /* synthetic */ boolean isEmpty();

    @NotNull
    /* synthetic */ ChannelIterator iterator();

    @Override // kotlinx.coroutines.channels.SendChannel
    /* synthetic */ boolean offer(Object obj);

    @Nullable
    /* synthetic */ Object poll();

    @Nullable
    /* synthetic */ Object receive(@NotNull jc.c cVar);

    @Nullable
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    /* synthetic */ Object mo8815receiveCatchingJP2dKIU(@NotNull jc.c cVar);

    @Nullable
    /* synthetic */ Object receiveOrNull(@NotNull jc.c cVar);

    @Override // kotlinx.coroutines.channels.SendChannel
    @Nullable
    /* synthetic */ Object send(Object obj, @NotNull jc.c cVar);

    @NotNull
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    /* synthetic */ Object mo8816tryReceivePtdJZtk();

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    /* synthetic */ Object mo8115trySendJP2dKIU(Object obj);
}

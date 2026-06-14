package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelsKt {
    public static final void cancelConsumed(@NotNull ReceiveChannel receiveChannel, @Nullable Throwable th) {
        ChannelsKt__Channels_commonKt.cancelConsumed(receiveChannel, th);
    }

    public static final <E, R> R consume(@NotNull BroadcastChannel broadcastChannel, @NotNull oc.l lVar) {
        return (R) ChannelsKt__DeprecatedKt.consume(broadcastChannel, lVar);
    }

    @Nullable
    public static final <E> Object consumeEach(@NotNull BroadcastChannel broadcastChannel, @NotNull oc.l lVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return ChannelsKt__DeprecatedKt.consumeEach(broadcastChannel, lVar, cVar);
    }

    @NotNull
    public static final oc.l consumes(@NotNull ReceiveChannel receiveChannel) {
        return ChannelsKt__DeprecatedKt.consumes(receiveChannel);
    }

    @NotNull
    public static final oc.l consumesAll(@NotNull ReceiveChannel... receiveChannelArr) {
        return ChannelsKt__DeprecatedKt.consumesAll(receiveChannelArr);
    }

    @NotNull
    public static final <E, K> ReceiveChannel distinctBy(@NotNull ReceiveChannel receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar) {
        return ChannelsKt__DeprecatedKt.distinctBy(receiveChannel, coroutineContext, pVar);
    }

    @NotNull
    public static final <E> ReceiveChannel filter(@NotNull ReceiveChannel receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar) {
        return ChannelsKt__DeprecatedKt.filter(receiveChannel, coroutineContext, pVar);
    }

    @NotNull
    public static final <E> ReceiveChannel filterNotNull(@NotNull ReceiveChannel receiveChannel) {
        return ChannelsKt__DeprecatedKt.filterNotNull(receiveChannel);
    }

    @NotNull
    public static final <E, R> ReceiveChannel map(@NotNull ReceiveChannel receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar) {
        return ChannelsKt__DeprecatedKt.map(receiveChannel, coroutineContext, pVar);
    }

    @NotNull
    public static final <E, R> ReceiveChannel mapIndexed(@NotNull ReceiveChannel receiveChannel, @NotNull CoroutineContext coroutineContext, @NotNull oc.q qVar) {
        return ChannelsKt__DeprecatedKt.mapIndexed(receiveChannel, coroutineContext, qVar);
    }

    @Nullable
    public static final <E, C extends SendChannel> Object toChannel(@NotNull ReceiveChannel receiveChannel, @NotNull C c10, @NotNull jc.c<? super C> cVar) {
        return ChannelsKt__DeprecatedKt.toChannel(receiveChannel, c10, cVar);
    }

    @Nullable
    public static final <E, C extends Collection<? super E>> Object toCollection(@NotNull ReceiveChannel receiveChannel, @NotNull C c10, @NotNull jc.c<? super C> cVar) {
        return ChannelsKt__DeprecatedKt.toCollection(receiveChannel, c10, cVar);
    }

    @Nullable
    public static final <E> Object toList(@NotNull ReceiveChannel receiveChannel, @NotNull jc.c<? super List<? extends E>> cVar) {
        return ChannelsKt__Channels_commonKt.toList(receiveChannel, cVar);
    }

    @Nullable
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@NotNull ReceiveChannel receiveChannel, @NotNull M m10, @NotNull jc.c<? super M> cVar) {
        return ChannelsKt__DeprecatedKt.toMap(receiveChannel, m10, cVar);
    }

    @Nullable
    public static final <E> Object toMutableSet(@NotNull ReceiveChannel receiveChannel, @NotNull jc.c<? super Set<E>> cVar) {
        return ChannelsKt__DeprecatedKt.toMutableSet(receiveChannel, cVar);
    }

    @NotNull
    public static final <E> Object trySendBlocking(@NotNull SendChannel sendChannel, E e10) {
        return ChannelsKt__ChannelsKt.trySendBlocking(sendChannel, e10);
    }

    public static final <E, R> R consume(@NotNull ReceiveChannel receiveChannel, @NotNull oc.l lVar) {
        return (R) ChannelsKt__Channels_commonKt.consume(receiveChannel, lVar);
    }

    @Nullable
    public static final <E> Object consumeEach(@NotNull ReceiveChannel receiveChannel, @NotNull oc.l lVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return ChannelsKt__Channels_commonKt.consumeEach(receiveChannel, lVar, cVar);
    }

    @NotNull
    public static final <E, R, V> ReceiveChannel zip(@NotNull ReceiveChannel receiveChannel, @NotNull ReceiveChannel receiveChannel2, @NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar) {
        return ChannelsKt__DeprecatedKt.zip(receiveChannel, receiveChannel2, coroutineContext, pVar);
    }
}

package kotlinx.coroutines.channels;

import kotlinx.coroutines.channels.ChannelResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelKt {
    @NotNull
    public static final <E> Channel Channel(int i10, @NotNull BufferOverflow bufferOverflow, @Nullable oc.l lVar) {
        Channel bufferedChannel;
        if (i10 == -2) {
            bufferedChannel = bufferOverflow == BufferOverflow.f78471a ? new BufferedChannel(Channel.R8.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core(), lVar) : new m(1, bufferOverflow, lVar);
        } else {
            if (i10 == -1) {
                if (bufferOverflow == BufferOverflow.f78471a) {
                    return new m(1, BufferOverflow.f78472b, lVar);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i10 != 0) {
                return i10 != Integer.MAX_VALUE ? bufferOverflow == BufferOverflow.f78471a ? new BufferedChannel(i10, lVar) : new m(i10, bufferOverflow, lVar) : new BufferedChannel(Integer.MAX_VALUE, lVar);
            }
            bufferedChannel = bufferOverflow == BufferOverflow.f78471a ? new BufferedChannel(0, lVar) : new m(1, bufferOverflow, lVar);
        }
        return bufferedChannel;
    }

    public static /* synthetic */ Channel Channel$default(int i10, BufferOverflow bufferOverflow, oc.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.f78471a;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return Channel(i10, bufferOverflow, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getOrElse-WpGqRn0, reason: not valid java name */
    public static final <T> T m8820getOrElseWpGqRn0(@NotNull Object obj, @NotNull oc.l lVar) {
        return obj instanceof ChannelResult.c ? (T) lVar.invoke(ChannelResult.m8828exceptionOrNullimpl(obj)) : obj;
    }

    @NotNull
    /* JADX INFO: renamed from: onClosed-WpGqRn0, reason: not valid java name */
    public static final <T> Object m8821onClosedWpGqRn0(@NotNull Object obj, @NotNull oc.l lVar) {
        if (obj instanceof ChannelResult.a) {
            lVar.invoke(ChannelResult.m8828exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @NotNull
    /* JADX INFO: renamed from: onFailure-WpGqRn0, reason: not valid java name */
    public static final <T> Object m8822onFailureWpGqRn0(@NotNull Object obj, @NotNull oc.l lVar) {
        if (obj instanceof ChannelResult.c) {
            lVar.invoke(ChannelResult.m8828exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @NotNull
    /* JADX INFO: renamed from: onSuccess-WpGqRn0, reason: not valid java name */
    public static final <T> Object m8823onSuccessWpGqRn0(@NotNull Object obj, @NotNull oc.l lVar) {
        if (!(obj instanceof ChannelResult.c)) {
            lVar.invoke(obj);
        }
        return obj;
    }

    public static /* synthetic */ Channel Channel$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return Channel(i10);
    }

    public static final /* synthetic */ Channel Channel(int i10) {
        return Channel$default(i10, null, null, 6, null);
    }
}

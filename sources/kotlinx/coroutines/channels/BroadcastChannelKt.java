package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BroadcastChannelKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f78470a = new u("NO_ELEMENT");

    @NotNull
    public static final <E> BroadcastChannel BroadcastChannel(int i10) {
        if (i10 == -2) {
            return new BroadcastChannelImpl(Channel.R8.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core());
        }
        if (i10 == -1) {
            return new l();
        }
        if (i10 == 0) {
            throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
        }
        if (i10 != Integer.MAX_VALUE) {
            return new BroadcastChannelImpl(i10);
        }
        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
    }
}

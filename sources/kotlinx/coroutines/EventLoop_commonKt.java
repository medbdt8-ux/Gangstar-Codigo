package kotlinx.coroutines;

/* JADX INFO: loaded from: classes10.dex */
public final class EventLoop_commonKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78422a = new kotlinx.coroutines.internal.u("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.u f78423b = new kotlinx.coroutines.internal.u("CLOSED_EMPTY");

    public static final long delayNanosToMillis(long j10) {
        return j10 / 1000000;
    }

    public static final long delayToNanos(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j10;
    }
}

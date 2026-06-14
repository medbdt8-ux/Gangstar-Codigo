package kotlin.time;

import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class InstantJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f78330a = PlatformImplementationsKt.f77739a.getSystemClock();

    @NotNull
    public static final Object serializedInstant(@NotNull Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        return new InstantSerialized(instant.getEpochSeconds(), instant.getNanosecondsOfSecond());
    }

    @NotNull
    public static final Instant systemClockNow() {
        return f78330a.now();
    }
}

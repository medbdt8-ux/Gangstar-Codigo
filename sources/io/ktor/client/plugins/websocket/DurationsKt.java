package io.ktor.client.plugins.websocket;

import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.websocket.WebSocketExtensionsConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DurationsKt {
    @NotNull
    /* JADX INFO: renamed from: WebSockets-dnQKTGw, reason: not valid java name */
    public static final WebSockets m8111WebSocketsdnQKTGw(@Nullable Duration duration, long j10) {
        return new WebSockets(duration != null ? Duration.m8709getInWholeMillisecondsimpl(duration.m8739unboximpl()) : 0L, j10, new WebSocketExtensionsConfig(), null, 8, null);
    }

    /* JADX INFO: renamed from: WebSockets-dnQKTGw$default, reason: not valid java name */
    public static /* synthetic */ WebSockets m8112WebSocketsdnQKTGw$default(Duration duration, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 2147483647L;
        }
        return m8111WebSocketsdnQKTGw(duration, j10);
    }

    @Nullable
    public static final Duration getPingInterval(@NotNull WebSockets webSockets) {
        Intrinsics.checkNotNullParameter(webSockets, "<this>");
        Long lValueOf = Long.valueOf(webSockets.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        Duration.Companion companion = Duration.f78311b;
        return Duration.m8696boximpl(DurationKt.toDuration(lValueOf.longValue(), DurationUnit.f78320c));
    }

    /* JADX INFO: renamed from: setPingInterval-6Au4x4Y, reason: not valid java name */
    public static final void m8113setPingInterval6Au4x4Y(@NotNull WebSockets.a pingInterval, @Nullable Duration duration) {
        Intrinsics.checkNotNullParameter(pingInterval, "$this$pingInterval");
        pingInterval.setPingIntervalMillis(duration != null ? Duration.m8709getInWholeMillisecondsimpl(duration.m8739unboximpl()) : 0L);
    }

    @Nullable
    public static final Duration getPingInterval(@NotNull WebSockets.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Long lValueOf = Long.valueOf(aVar.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        Duration.Companion companion = Duration.f78311b;
        return Duration.m8696boximpl(DurationKt.toDuration(lValueOf.longValue(), DurationUnit.f78320c));
    }
}

package io.ktor.websocket;

import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.websocket.CloseReason;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultWebSocketSessionKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f70130a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.websocket.WebSocket");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CoroutineName f70131b = new CoroutineName("ws-incoming-processor");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CoroutineName f70132c = new CoroutineName("ws-outgoing-processor");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final CloseReason f70133d = new CloseReason(CloseReason.Codes.f70101e, "OK");

    @NotNull
    public static final DefaultWebSocketSession DefaultWebSocketSession(@NotNull WebSocketSession session, long j10, long j11) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session instanceof DefaultWebSocketSession) {
            throw new IllegalArgumentException("Cannot wrap other DefaultWebSocketSession");
        }
        return new DefaultWebSocketSessionImpl(session, j10, j11);
    }

    public static /* synthetic */ DefaultWebSocketSession DefaultWebSocketSession$default(WebSocketSession webSocketSession, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        if ((i10 & 4) != 0) {
            j11 = 15000;
        }
        return DefaultWebSocketSession(webSocketSession, j10, j11);
    }

    @NotNull
    public static final vd.c getLOGGER() {
        return f70130a;
    }

    @Nullable
    public static final Duration getPingInterval(@NotNull DefaultWebSocketSession defaultWebSocketSession) {
        Intrinsics.checkNotNullParameter(defaultWebSocketSession, "<this>");
        Long lValueOf = Long.valueOf(defaultWebSocketSession.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        Duration.Companion companion = Duration.f78311b;
        return Duration.m8696boximpl(DurationKt.toDuration(lValueOf.longValue(), DurationUnit.f78320c));
    }

    public static final long getTimeout(@NotNull DefaultWebSocketSession defaultWebSocketSession) {
        Intrinsics.checkNotNullParameter(defaultWebSocketSession, "<this>");
        Duration.Companion companion = Duration.f78311b;
        return DurationKt.toDuration(defaultWebSocketSession.getTimeoutMillis(), DurationUnit.f78320c);
    }

    /* JADX INFO: renamed from: setPingInterval-6Au4x4Y, reason: not valid java name */
    public static final void m8167setPingInterval6Au4x4Y(@NotNull DefaultWebSocketSession pingInterval, @Nullable Duration duration) {
        Intrinsics.checkNotNullParameter(pingInterval, "$this$pingInterval");
        pingInterval.setPingIntervalMillis(duration != null ? Duration.m8709getInWholeMillisecondsimpl(duration.m8739unboximpl()) : 0L);
    }

    /* JADX INFO: renamed from: setTimeout-HG0u8IE, reason: not valid java name */
    public static final void m8168setTimeoutHG0u8IE(@NotNull DefaultWebSocketSession timeout, long j10) {
        Intrinsics.checkNotNullParameter(timeout, "$this$timeout");
        timeout.setTimeoutMillis(Duration.m8709getInWholeMillisecondsimpl(j10));
    }
}

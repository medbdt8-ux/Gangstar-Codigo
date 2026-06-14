package io.ktor.network.util;

import io.ktor.util.date.DateJvmKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UtilsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long b() {
        return DateJvmKt.getTimeMillis();
    }

    @NotNull
    public static final Timeout createTimeout(@NotNull s sVar, @NotNull String name, long j10, @NotNull oc.a clock, @NotNull l onTimeout) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        return new Timeout(name, j10, clock, sVar, onTimeout);
    }

    public static /* synthetic */ Timeout createTimeout$default(s sVar, String str, long j10, oc.a aVar, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            aVar = new oc.a() { // from class: io.ktor.network.util.a
                @Override // oc.a
                public final Object invoke() {
                    return Long.valueOf(UtilsKt.b());
                }
            };
        }
        return createTimeout(sVar, str2, j10, aVar, lVar);
    }

    public static final <T> T withTimeout(@Nullable Timeout timeout, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (timeout == null) {
            return (T) block.invoke();
        }
        timeout.start();
        try {
            return (T) block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            timeout.stop();
            InlineMarker.finallyEnd(1);
        }
    }
}

package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ClocksKt {

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeMark f78309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Instant f78310b;

        a(TimeSource timeSource, Instant instant) {
            this.f78310b = instant;
            this.f78309a = timeSource.markNow();
        }

        @Override // kotlin.time.c
        public Instant now() {
            return this.f78310b.m8770plusLRDsOJo(this.f78309a.mo8691elapsedNowUwyO8pc());
        }
    }

    @NotNull
    public static final c fromTimeSource(@NotNull TimeSource timeSource, @NotNull Instant origin) {
        Intrinsics.checkNotNullParameter(timeSource, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new a(timeSource, origin);
    }
}

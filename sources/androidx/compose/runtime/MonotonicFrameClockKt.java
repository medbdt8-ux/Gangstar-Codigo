package androidx.compose.runtime;

import jc.c;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Lambda;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class MonotonicFrameClockKt {

    /* JADX INFO: renamed from: androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2, reason: invalid class name */
    public static final class AnonymousClass2 extends Lambda implements l {
        final /* synthetic */ l $onFrame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(l lVar) {
            super(1);
            this.$onFrame = lVar;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [R, java.lang.Object] */
        public final R invoke(long j10) {
            return this.$onFrame.invoke(Long.valueOf(j10 / 1000000));
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }
    }

    @NotNull
    public static final MonotonicFrameClock getMonotonicFrameClock(@NotNull CoroutineContext coroutineContext) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(MonotonicFrameClock.Key);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    @ExperimentalComposeApi
    public static /* synthetic */ void getMonotonicFrameClock$annotations(CoroutineContext coroutineContext) {
    }

    @Nullable
    public static final <R> Object withFrameMillis(@NotNull MonotonicFrameClock monotonicFrameClock, @NotNull l lVar, @NotNull c<? super R> cVar) {
        return monotonicFrameClock.withFrameNanos(new AnonymousClass2(lVar), cVar);
    }

    private static final <R> Object withFrameMillis$$forInline(MonotonicFrameClock monotonicFrameClock, l lVar, c<? super R> cVar) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(lVar);
        InlineMarker.mark(0);
        Object objWithFrameNanos = monotonicFrameClock.withFrameNanos(anonymousClass2, cVar);
        InlineMarker.mark(1);
        return objWithFrameNanos;
    }

    @Nullable
    public static final <R> Object withFrameNanos(@NotNull l lVar, @NotNull c<? super R> cVar) {
        return getMonotonicFrameClock(cVar.getContext()).withFrameNanos(lVar, cVar);
    }

    @Nullable
    public static final <R> Object withFrameMillis(@NotNull l lVar, @NotNull c<? super R> cVar) {
        return getMonotonicFrameClock(cVar.getContext()).withFrameNanos(new AnonymousClass2(lVar), cVar);
    }
}

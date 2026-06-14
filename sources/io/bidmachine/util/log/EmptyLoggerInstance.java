package io.bidmachine.util.log;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class EmptyLoggerInstance implements LoggerInstance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f64943a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final LoggerInstance f64944b = new EmptyLoggerInstance();

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final LoggerInstance getINSTANCE() {
            return EmptyLoggerInstance.f64944b;
        }

        private a() {
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void d(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
    }
}

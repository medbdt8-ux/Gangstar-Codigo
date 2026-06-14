package ha;

import io.bidmachine.core.Logger;
import io.bidmachine.util.log.LoggerInstance;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements LoggerInstance {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "$messageBuilder");
        return (String) messageBuilder.invoke();
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull final oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        if (obj == null) {
            Logger.w(new ga.b() { // from class: ha.h
                @Override // ga.b
                public final Object get() {
                    return j.k(messageBuilder);
                }
            });
        } else {
            Logger.w(obj, new ga.b() { // from class: ha.i
                @Override // ga.b
                public final Object get() {
                    return j.l(messageBuilder);
                }
            });
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void d(@Nullable Object obj, @NotNull final oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        if (obj == null) {
            Logger.d(new ga.b() { // from class: ha.d
                @Override // ga.b
                public final Object get() {
                    return j.g(messageBuilder);
                }
            });
        } else {
            Logger.d(obj, new ga.b() { // from class: ha.e
                @Override // ga.b
                public final Object get() {
                    return j.h(messageBuilder);
                }
            });
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull final oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        if (obj == null) {
            Logger.e(new ga.b() { // from class: ha.f
                @Override // ga.b
                public final Object get() {
                    return j.i(messageBuilder);
                }
            });
        } else {
            Logger.e(obj, new ga.b() { // from class: ha.g
                @Override // ga.b
                public final Object get() {
                    return j.j(messageBuilder);
                }
            });
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (obj == null) {
            Logger.w(throwable);
        } else {
            Logger.w(obj, throwable);
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (obj == null) {
            Logger.e(throwable);
        } else {
            Logger.e(obj, throwable);
        }
    }
}

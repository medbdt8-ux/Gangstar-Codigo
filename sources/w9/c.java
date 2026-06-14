package w9;

import io.bidmachine.rendering.internal.n;
import io.bidmachine.util.log.LoggerInstance;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements LoggerInstance {
    private final void a(Object obj, oc.a aVar) {
        if (n.b()) {
            if (obj != null) {
                n.a(obj, (String) aVar.invoke(), new Object[0]);
            } else {
                n.a((String) aVar.invoke(), new Object[0]);
            }
        }
    }

    private final void b(Throwable th) {
        if (n.b()) {
            n.b(th);
        }
    }

    private final void c(Object obj, oc.a aVar) {
        if (n.b()) {
            if (obj != null) {
                n.b(obj, (String) aVar.invoke(), new Object[0]);
            } else {
                n.b((String) aVar.invoke(), new Object[0]);
            }
        }
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void d(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        c(obj, messageBuilder);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        a(obj, messageBuilder);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull oc.a messageBuilder) {
        Intrinsics.checkNotNullParameter(messageBuilder, "messageBuilder");
        c(obj, messageBuilder);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void e(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        b(throwable);
    }

    @Override // io.bidmachine.util.log.LoggerInstance
    public void w(@Nullable Object obj, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        b(throwable);
    }
}

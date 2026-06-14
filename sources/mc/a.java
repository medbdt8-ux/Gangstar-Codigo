package mc;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class a extends lc.a {

    /* JADX INFO: renamed from: mc.a$a, reason: collision with other inner class name */
    private static final class C1086a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1086a f79947a = new C1086a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f79948b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f79948b = num;
        }

        private C1086a() {
        }
    }

    private final boolean a(int i10) {
        Integer num = C1086a.f79948b;
        return num == null || num.intValue() >= i10;
    }

    @Override // lc.a
    public void addSuppressed(@NotNull Throwable cause, @NotNull Throwable exception) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (a(19)) {
            cause.addSuppressed(exception);
        } else {
            super.addSuppressed(cause, exception);
        }
    }

    @Override // lc.a
    @NotNull
    public List<Throwable> getSuppressed(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!a(19)) {
            return super.getSuppressed(exception);
        }
        Throwable[] suppressed = exception.getSuppressed();
        Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
        return n.asList(suppressed);
    }
}

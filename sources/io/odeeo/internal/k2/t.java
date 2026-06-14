package io.odeeo.internal.k2;

import io.odeeo.internal.w1.a;
import java.util.Arrays;
import java.util.IllegalFormatException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t f72922a = new t();

    public final boolean a(Object obj, boolean z10, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String strA = a(str, Arrays.copyOf(objArr, objArr.length));
        if (z10) {
            throw new NullPointerException(strA);
        }
        io.odeeo.internal.w1.b.f76269a.w(strA);
        return false;
    }

    public final void checkNotNull(@Nullable Object obj) {
        a(obj, true, "Object can not be null.", "");
    }

    public final void checkNotNull(@Nullable Object obj, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        a(obj, true, errorMessage, "");
    }

    public final void checkNotNull(@Nullable Object obj, @NotNull String errorMessageTemplate, @NotNull Object... errorMessageArgs) {
        Intrinsics.checkNotNullParameter(errorMessageTemplate, "errorMessageTemplate");
        Intrinsics.checkNotNullParameter(errorMessageArgs, "errorMessageArgs");
        a(obj, true, errorMessageTemplate, errorMessageArgs);
    }

    public final String a(String str, Object... objArr) {
        try {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            return str2;
        } catch (IllegalFormatException e10) {
            a.C1045a.w$default(io.odeeo.internal.w1.b.f76269a, e10, null, 2, null);
            return str;
        }
    }
}

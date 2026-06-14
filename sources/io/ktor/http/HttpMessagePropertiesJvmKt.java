package io.ktor.http;

import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import na.c0;
import na.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpMessagePropertiesJvmKt {
    private static final String a(Date date) {
        String str = b().format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final SimpleDateFormat b() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private static final Date c(String str) throws ParseException {
        Date date = b().parse(str);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        return date;
    }

    @Nullable
    public static final Date date(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getDate());
        if (str != null) {
            return c(str);
        }
        return null;
    }

    @Nullable
    public static final Date expires(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        String str = d0Var.getHeaders().get(HttpHeaders.f69372a.getExpires());
        if (str != null) {
            return c(str);
        }
        return null;
    }

    public static final void ifModifiedSince(@NotNull d0 d0Var, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        d0Var.getHeaders().set(HttpHeaders.f69372a.getIfModifiedSince(), a(date));
    }

    @Nullable
    public static final Date lastModified(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        String str = d0Var.getHeaders().get(HttpHeaders.f69372a.getLastModified());
        if (str != null) {
            return c(str);
        }
        return null;
    }

    @Nullable
    public static final Date expires(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getExpires());
        if (str != null) {
            return c(str);
        }
        return null;
    }

    @Nullable
    public static final Date lastModified(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getLastModified());
        if (str != null) {
            return c(str);
        }
        return null;
    }
}

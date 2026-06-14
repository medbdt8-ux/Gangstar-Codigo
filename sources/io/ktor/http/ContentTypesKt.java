package io.ktor.http;

import com.ironsource.D5;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentTypesKt {
    @Nullable
    public static final Charset charset(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        String strParameter = cVar.parameter(D5.M);
        if (strParameter == null) {
            return null;
        }
        try {
            return CharsetJVMKt.forName(kotlin.text.c.f78270a, strParameter);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @NotNull
    public static final ContentType withCharset(@NotNull ContentType contentType, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(contentType, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return contentType.withParameter(D5.M, CharsetJVMKt.getName(charset));
    }

    @NotNull
    public static final ContentType withCharsetIfNeeded(@NotNull ContentType contentType, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(contentType, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        String lowerCase = contentType.getContentType().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return !Intrinsics.areEqual(lowerCase, "text") ? contentType : contentType.withParameter(D5.M, CharsetJVMKt.getName(charset));
    }
}

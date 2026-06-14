package io.ktor.http.content;

import io.ktor.util.AttributeKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CachingOptionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69593a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CachingOptions.class);
        try {
            kTypeTypeOf = Reflection.typeOf(CachingOptions.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69593a = new AttributeKey("Caching", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    @Nullable
    public static final CachingOptions getCaching(@NotNull OutgoingContent outgoingContent) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        return (CachingOptions) outgoingContent.getProperty(f69593a);
    }

    @NotNull
    public static final AttributeKey<CachingOptions> getCachingProperty() {
        return f69593a;
    }

    public static final void setCaching(@NotNull OutgoingContent outgoingContent, @Nullable CachingOptions cachingOptions) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        outgoingContent.setProperty(f69593a, cachingOptions);
    }
}

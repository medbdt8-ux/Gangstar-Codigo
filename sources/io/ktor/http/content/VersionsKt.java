package io.ktor.http.content;

import io.ktor.util.AttributeKey;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class VersionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69616a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        try {
            kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(q.class)));
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69616a = new AttributeKey("VersionList", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    @NotNull
    public static final EntityTagVersion EntityTagVersion(@NotNull String spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return EntityTagVersion.f69597d.parseSingle(spec);
    }

    @NotNull
    public static final AttributeKey<List<q>> getVersionListProperty() {
        return f69616a;
    }

    @NotNull
    public static final List<q> getVersions(@NotNull OutgoingContent outgoingContent) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        List<q> list = (List) outgoingContent.getProperty(f69616a);
        return list == null ? b0.emptyList() : list;
    }

    public static final void setVersions(@NotNull OutgoingContent outgoingContent, @NotNull List<? extends q> value) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        outgoingContent.setProperty(f69616a, value);
    }
}

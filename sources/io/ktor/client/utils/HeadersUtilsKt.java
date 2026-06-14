package io.ktor.client.utils;

import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import na.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HeadersUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69247a;

    static {
        KType kTypeMutableCollectionType;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        try {
            kTypeMutableCollectionType = Reflection.mutableCollectionType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class))));
        } catch (Throwable unused) {
            kTypeMutableCollectionType = null;
        }
        f69247a = new AttributeKey("DecompressionListAttribute", new ua.a(orCreateKotlinClass, kTypeMutableCollectionType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b() {
        return new ArrayList();
    }

    public static final void dropCompressionHeaders(@NotNull x xVar, @NotNull HttpMethod method, @NotNull Attributes attributes, boolean z10) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        HttpMethod.a aVar = HttpMethod.f69424b;
        if (Intrinsics.areEqual(method, aVar.getHead()) || Intrinsics.areEqual(method, aVar.getOptions())) {
            return;
        }
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        String str = xVar.get(httpHeaders.getContentEncoding());
        if (str != null) {
            ((List) attributes.computeIfAbsent(f69247a, new oc.a() { // from class: io.ktor.client.utils.c
                @Override // oc.a
                public final Object invoke() {
                    return HeadersUtilsKt.b();
                }
            })).add(str);
        } else if (!z10) {
            return;
        }
        xVar.remove(httpHeaders.getContentEncoding());
        xVar.remove(httpHeaders.getContentLength());
    }

    public static /* synthetic */ void dropCompressionHeaders$default(x xVar, HttpMethod httpMethod, Attributes attributes, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        dropCompressionHeaders(xVar, httpMethod, attributes, z10);
    }
}

package io.ktor.http;

import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ApplicationResponsePropertiesKt {
    public static final void etag(@NotNull x xVar, @NotNull String entityTag) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(entityTag, "entityTag");
        xVar.set(HttpHeaders.f69372a.getETag(), entityTag);
    }
}

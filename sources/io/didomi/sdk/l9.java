package io.didomi.sdk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l9 {
    public static final <T> int a(@NotNull List<? extends Object> list, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return kotlin.collections.b0.filterIsInstance(list, clazz).size();
    }
}

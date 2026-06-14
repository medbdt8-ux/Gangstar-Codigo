package io.ktor.util.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CollectionUtilsKt {
    @NotNull
    public static final <V> List<V> sharedList() {
        return new ArrayList();
    }

    @NotNull
    public static final <T> List<T> sharedListOf(@NotNull T... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return b0.mutableListOf(Arrays.copyOf(values, values.length));
    }

    @NotNull
    public static final <K, V> Map<K, V> sharedMap(int i10) {
        return new LinkedHashMap(i10);
    }

    public static /* synthetic */ Map sharedMap$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8;
        }
        return sharedMap(i10);
    }
}

package io.ktor.util;

import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CacheKt {
    @NotNull
    public static final <K, V> Map<K, V> createLRUCache(@NotNull oc.l supplier, @NotNull oc.l close, int i10) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        Intrinsics.checkNotNullParameter(close, "close");
        Map<K, V> mapSynchronizedMap = Collections.synchronizedMap(new LRUCache(supplier, close, i10));
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        return mapSynchronizedMap;
    }
}

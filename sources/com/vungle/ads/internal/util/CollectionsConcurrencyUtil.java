package com.vungle.ads.internal.util;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CollectionsConcurrencyUtil {

    @NotNull
    public static final CollectionsConcurrencyUtil INSTANCE = new CollectionsConcurrencyUtil();

    private CollectionsConcurrencyUtil() {
    }

    public static final synchronized void addToSet(@NotNull HashSet<String> hashset, @NotNull String set) {
        Intrinsics.checkNotNullParameter(hashset, "hashset");
        Intrinsics.checkNotNullParameter(set, "set");
        hashset.add(set);
    }

    @NotNull
    public static final synchronized HashSet<String> getNewHashSet(@Nullable HashSet<String> hashSet) {
        return new HashSet<>(hashSet);
    }
}

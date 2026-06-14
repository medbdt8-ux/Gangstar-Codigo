package io.ktor.util;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d0 {
    void append(@NotNull String str, @NotNull String str2);

    void appendAll(@NotNull StringValues stringValues);

    void appendAll(@NotNull String str, @NotNull Iterable<String> iterable);

    void appendMissing(@NotNull StringValues stringValues);

    void appendMissing(@NotNull String str, @NotNull Iterable<String> iterable);

    @NotNull
    StringValues build();

    void clear();

    boolean contains(@NotNull String str);

    boolean contains(@NotNull String str, @NotNull String str2);

    @NotNull
    Set<Map.Entry<String, List<String>>> entries();

    @Nullable
    String get(@NotNull String str);

    @Nullable
    List<String> getAll(@NotNull String str);

    boolean getCaseInsensitiveName();

    boolean isEmpty();

    @NotNull
    Set<String> names();

    void remove(@NotNull String str);

    boolean remove(@NotNull String str, @NotNull String str2);

    void removeKeysWithNoEntries();

    void set(@NotNull String str, @NotNull String str2);
}

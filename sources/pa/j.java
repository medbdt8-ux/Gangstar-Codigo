package pa;

import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f81612a;

    public j(@NotNull Map<String, ? extends List<String>> mapping) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        this.f81612a = mapping;
    }

    public final boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f81612a.containsKey(key);
    }

    @Nullable
    public final String get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List list = (List) this.f81612a.get(key);
        if (list != null) {
            return (String) b0.firstOrNull(list);
        }
        return null;
    }

    @NotNull
    public final List<String> getAll(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<String> list = (List) this.f81612a.get(key);
        return list == null ? b0.emptyList() : list;
    }
}

package v9;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f82977b;

    public v(@NotNull String name, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f82976a = name;
        this.f82977b = map;
    }

    @NotNull
    public final String getName() {
        return this.f82976a;
    }

    @Nullable
    public final Map<String, String> getParameters() {
        return this.f82977b;
    }

    public /* synthetic */ v(String str, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : map);
    }
}

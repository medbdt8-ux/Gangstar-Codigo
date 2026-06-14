package app.cash.zipline.internal.bridge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements g.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4857c;

    public v(@NotNull String name, @NotNull List<? extends g.e> functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
        this.f4855a = name;
        this.f4856b = functions;
        List<g.e> functions2 = getFunctions();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(functions2, 10)), 16));
        for (Object obj : functions2) {
            linkedHashMap.put(((g.e) obj).getId(), obj);
        }
        this.f4857c = linkedHashMap;
    }

    @Override // g.k
    @NotNull
    public List<g.e> getFunctions() {
        return this.f4856b;
    }

    @NotNull
    public final Map<String, g.e> getFunctionsById() {
        return this.f4857c;
    }

    @Override // g.k
    @NotNull
    public String getName() {
        return this.f4855a;
    }
}

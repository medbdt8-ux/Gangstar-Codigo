package io.ktor.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f69913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f69914b;

    /* JADX WARN: Multi-variable type inference failed */
    public g0() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(g0 g0Var, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        g0Var.appendAll(name, values);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(g0 g0Var, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        g0Var.appendMissing(name, values);
        return kotlin.m.f77947a;
    }

    private final List e(String str) {
        List list = (List) this.f69914b.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        g(str);
        this.f69914b.put(str, arrayList);
        return arrayList;
    }

    @Override // io.ktor.util.d0
    public void append(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        h(value);
        e(name).add(value);
    }

    @Override // io.ktor.util.d0
    public void appendAll(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "stringValues");
        stringValues.forEach(new oc.p() { // from class: io.ktor.util.f0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return g0.c(this.f69912a, (String) obj, (List) obj2);
            }
        });
    }

    @Override // io.ktor.util.d0
    public void appendMissing(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "stringValues");
        stringValues.forEach(new oc.p() { // from class: io.ktor.util.e0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return g0.d(this.f69911a, (String) obj, (List) obj2);
            }
        });
    }

    @Override // io.ktor.util.d0
    @NotNull
    public StringValues build() {
        return new h0(this.f69913a, this.f69914b);
    }

    @Override // io.ktor.util.d0
    public void clear() {
        this.f69914b.clear();
    }

    @Override // io.ktor.util.d0
    public boolean contains(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f69914b.containsKey(name);
    }

    @Override // io.ktor.util.d0
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return CollectionsJvmKt.unmodifiable(this.f69914b.entrySet());
    }

    protected final Map f() {
        return this.f69914b;
    }

    protected void g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // io.ktor.util.d0
    @Nullable
    public String get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<String> all = getAll(name);
        if (all != null) {
            return (String) kotlin.collections.b0.firstOrNull((List) all);
        }
        return null;
    }

    @Override // io.ktor.util.d0
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (List) this.f69914b.get(name);
    }

    @Override // io.ktor.util.d0
    public final boolean getCaseInsensitiveName() {
        return this.f69913a;
    }

    protected void h(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // io.ktor.util.d0
    public boolean isEmpty() {
        return this.f69914b.isEmpty();
    }

    @Override // io.ktor.util.d0
    @NotNull
    public Set<String> names() {
        return this.f69914b.keySet();
    }

    @Override // io.ktor.util.d0
    public void remove(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f69914b.remove(name);
    }

    @Override // io.ktor.util.d0
    public void removeKeysWithNoEntries() {
        Map map = this.f69914b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((List) entry.getValue()).isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            remove((String) ((Map.Entry) it.next()).getKey());
        }
    }

    @Override // io.ktor.util.d0
    public void set(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        h(value);
        List listE = e(name);
        listE.clear();
        listE.add(value);
    }

    public g0(boolean z10, int i10) {
        this.f69913a = z10;
        this.f69914b = z10 ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(i10);
    }

    @Override // io.ktor.util.d0
    public void appendAll(@NotNull String name, @NotNull Iterable<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        List listE = e(name);
        Iterator<String> it = values.iterator();
        while (it.hasNext()) {
            h(it.next());
        }
        kotlin.collections.b0.addAll(listE, values);
    }

    @Override // io.ktor.util.d0
    public void appendMissing(@NotNull String name, @NotNull Iterable<String> values) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        List list = (List) this.f69914b.get(name);
        if (list == null || (setEmptySet = kotlin.collections.b0.toSet(list)) == null) {
            setEmptySet = s0.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : values) {
            if (!setEmptySet.contains(str)) {
                arrayList.add(str);
            }
        }
        appendAll(name, arrayList);
    }

    @Override // io.ktor.util.d0
    public boolean contains(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = (List) this.f69914b.get(name);
        if (list != null) {
            return list.contains(value);
        }
        return false;
    }

    @Override // io.ktor.util.d0
    public boolean remove(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = (List) this.f69914b.get(name);
        if (list != null) {
            return list.remove(value);
        }
        return false;
    }

    public /* synthetic */ g0(boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? 8 : i10);
    }
}

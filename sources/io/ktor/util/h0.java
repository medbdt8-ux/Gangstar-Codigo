package io.ktor.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class h0 implements StringValues {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f69916e;

    /* JADX WARN: Multi-variable type inference failed */
    public h0() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    private final List a(String str) {
        return (List) this.f69916e.get(str);
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return a(name) != null;
    }

    @Override // io.ktor.util.StringValues
    @NotNull
    public Set<Map.Entry<String, List<String>>> entries() {
        return CollectionsJvmKt.unmodifiable(this.f69916e.entrySet());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (this.f69915d != stringValues.getCaseInsensitiveName()) {
            return false;
        }
        return StringValuesKt.d(entries(), stringValues.entries());
    }

    @Override // io.ktor.util.StringValues
    public void forEach(@NotNull oc.p body) {
        Intrinsics.checkNotNullParameter(body, "body");
        for (Map.Entry entry : this.f69916e.entrySet()) {
            body.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    @Override // io.ktor.util.StringValues
    @Nullable
    public String get(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List listA = a(name);
        if (listA != null) {
            return (String) kotlin.collections.b0.firstOrNull(listA);
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    @Nullable
    public List<String> getAll(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return a(name);
    }

    @Override // io.ktor.util.StringValues
    public final boolean getCaseInsensitiveName() {
        return this.f69915d;
    }

    public int hashCode() {
        return StringValuesKt.e(entries(), Boolean.hashCode(this.f69915d) * 31);
    }

    @Override // io.ktor.util.StringValues
    public boolean isEmpty() {
        return this.f69916e.isEmpty();
    }

    @Override // io.ktor.util.StringValues
    @NotNull
    public Set<String> names() {
        return CollectionsJvmKt.unmodifiable(this.f69916e.keySet());
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("StringValues(case=");
        sb2.append(!this.f69915d);
        sb2.append(") ");
        sb2.append(entries());
        return sb2.toString();
    }

    public h0(boolean z10, @NotNull Map<String, ? extends List<String>> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.f69915d = z10;
        Map mapCaseInsensitiveMap = z10 ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap();
        for (Map.Entry<String, ? extends List<String>> entry : values.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            int size = value.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(value.get(i10));
            }
            mapCaseInsensitiveMap.put(key, arrayList);
        }
        this.f69916e = mapCaseInsensitiveMap;
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        List listA = a(name);
        if (listA != null) {
            return listA.contains(value);
        }
        return false;
    }

    public /* synthetic */ h0(boolean z10, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? o0.emptyMap() : map);
    }
}

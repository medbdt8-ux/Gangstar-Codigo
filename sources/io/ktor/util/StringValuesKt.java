package io.ktor.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StringValuesKt {
    @NotNull
    public static final d0 appendAll(@NotNull d0 d0Var, @NotNull d0 builder) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Iterator<T> it = builder.entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            d0Var.appendAll((String) entry.getKey(), (List) entry.getValue());
        }
        return d0Var;
    }

    @NotNull
    public static final d0 appendAllIterable(@NotNull d0 d0Var, @NotNull Pair<String, ? extends Iterable<String>>... values) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        for (Pair<String, ? extends Iterable<String>> pair : values) {
            d0Var.appendAll(pair.component1(), pair.component2());
        }
        return d0Var;
    }

    public static final void appendFiltered(@NotNull final d0 d0Var, @NotNull StringValues source, final boolean z10, @NotNull final oc.p predicate) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        source.forEach(new oc.p() { // from class: io.ktor.util.j0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return StringValuesKt.c(z10, d0Var, predicate, (String) obj, (List) obj2);
            }
        });
    }

    public static /* synthetic */ void appendFiltered$default(d0 d0Var, StringValues stringValues, boolean z10, oc.p pVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        appendFiltered(d0Var, stringValues, z10, pVar);
    }

    @NotNull
    public static final d0 appendIfNameAbsent(@NotNull d0 d0Var, @NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!d0Var.contains(name)) {
            d0Var.append(name, value);
        }
        return d0Var;
    }

    @NotNull
    public static final d0 appendIfNameAndValueAbsent(@NotNull d0 d0Var, @NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!d0Var.contains(name, value)) {
            d0Var.append(name, value);
        }
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(boolean z10, d0 d0Var, oc.p pVar, String name, List value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList(value.size());
        for (Object obj : value) {
            if (((Boolean) pVar.invoke(name, (String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (z10 || !arrayList.isEmpty()) {
            d0Var.appendAll(name, arrayList);
        }
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Set set, Set set2) {
        return Intrinsics.areEqual(set, set2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(Set set, int i10) {
        return (i10 * 31) + set.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(oc.p pVar, String name, List items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (it.hasNext()) {
            pVar.invoke(name, (String) it.next());
        }
        return kotlin.m.f77947a;
    }

    @NotNull
    public static final StringValues filter(@NotNull StringValues stringValues, boolean z10, @NotNull oc.p predicate) {
        Intrinsics.checkNotNullParameter(stringValues, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        Map mapCaseInsensitiveMap = stringValues.getCaseInsensitiveName() ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(setEntries.size());
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(((List) entry.getValue()).size());
            for (Object obj : iterable) {
                if (((Boolean) predicate.invoke(entry.getKey(), (String) obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            if (z10 || !arrayList.isEmpty()) {
                mapCaseInsensitiveMap.put(entry.getKey(), arrayList);
            }
        }
        return new h0(stringValues.getCaseInsensitiveName(), mapCaseInsensitiveMap);
    }

    public static /* synthetic */ StringValues filter$default(StringValues stringValues, boolean z10, oc.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return filter(stringValues, z10, pVar);
    }

    @NotNull
    public static final List<Pair<String, String>> flattenEntries(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "<this>");
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(TuplesKt.to(entry.getKey(), (String) it2.next()));
            }
            kotlin.collections.b0.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    public static final void flattenForEach(@NotNull StringValues stringValues, @NotNull final oc.p block) {
        Intrinsics.checkNotNullParameter(stringValues, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        stringValues.forEach(new oc.p() { // from class: io.ktor.util.i0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return StringValuesKt.f(block, (String) obj, (List) obj2);
            }
        });
    }

    @NotNull
    public static final Map<String, List<String>> toMap(@NotNull StringValues stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "<this>");
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put((String) entry.getKey(), kotlin.collections.b0.toList((Iterable) entry.getValue()));
        }
        return linkedHashMap;
    }

    @NotNull
    public static final StringValues valuesOf(@NotNull Pair<String, ? extends List<String>>[] pairs, boolean z10) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return new h0(z10, o0.toMap(kotlin.collections.n.asList(pairs)));
    }

    public static /* synthetic */ StringValues valuesOf$default(Pair[] pairArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return valuesOf((Pair<String, ? extends List<String>>[]) pairArr, z10);
    }

    @NotNull
    public static final StringValues valuesOf(@NotNull String name, @NotNull String value, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new k0(z10, name, kotlin.collections.b0.listOf(value));
    }

    public static /* synthetic */ StringValues valuesOf$default(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return valuesOf(str, str2, z10);
    }

    @NotNull
    public static final d0 appendAllIterable(@NotNull d0 d0Var, @NotNull Map<String, ? extends Iterable<String>> values) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry<String, ? extends Iterable<String>> entry : values.entrySet()) {
            d0Var.appendAll(entry.getKey(), entry.getValue());
        }
        return d0Var;
    }

    @NotNull
    public static final StringValues valuesOf(@NotNull String name, @NotNull List<String> values, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        return new k0(z10, name, values);
    }

    public static /* synthetic */ StringValues valuesOf$default(String str, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return valuesOf(str, (List<String>) list, z10);
    }

    @NotNull
    public static final d0 appendAll(@NotNull d0 d0Var, @NotNull Pair<String, String>... values) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        for (Pair<String, String> pair : values) {
            d0Var.append(pair.component1(), pair.component2());
        }
        return d0Var;
    }

    @NotNull
    public static final StringValues valuesOf() {
        return StringValues.f69841c.getEmpty();
    }

    public static /* synthetic */ StringValues valuesOf$default(Map map, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return valuesOf((Map<String, ? extends Iterable<String>>) map, z10);
    }

    @NotNull
    public static final StringValues valuesOf(@NotNull Map<String, ? extends Iterable<String>> map, boolean z10) {
        Intrinsics.checkNotNullParameter(map, "map");
        int size = map.size();
        if (size == 1) {
            Map.Entry entry = (Map.Entry) kotlin.collections.b0.single(map.entrySet());
            return new k0(z10, (String) entry.getKey(), kotlin.collections.b0.toList((Iterable) entry.getValue()));
        }
        Map mapCaseInsensitiveMap = z10 ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(size);
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            mapCaseInsensitiveMap.put(entry2.getKey(), kotlin.collections.b0.toList((Iterable) entry2.getValue()));
        }
        return new h0(z10, mapCaseInsensitiveMap);
    }

    @NotNull
    public static final d0 appendAll(@NotNull d0 d0Var, @NotNull Map<String, String> values) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry<String, String> entry : values.entrySet()) {
            d0Var.append(entry.getKey(), entry.getValue());
        }
        return d0Var;
    }
}

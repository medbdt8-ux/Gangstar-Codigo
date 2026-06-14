package io.odeeo.internal.h1;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends ArrayList<Map.Entry<? extends String, ? extends String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f72412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f72413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<String, String> f72414c;

    static {
        e eVar = new e();
        f72412a = eVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(eVar, 10)), 16));
        for (Map.Entry<? extends String, ? extends String> entry : eVar) {
            Pair pair = TuplesKt.to(Intrinsics.stringPlus("x-", entry.getKey()), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        f72414c = linkedHashMap;
    }

    public final void add(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        int length = key.length() + value.length();
        int i10 = f72413b + length;
        f72413b = i10;
        if (i10 <= 200) {
            add(new AbstractMap.SimpleEntry(key, value));
            return;
        }
        io.odeeo.internal.w1.b.f76269a.i("Unable to add Custom Attribute '" + key + "': All added Custom Attributes should be no more than 200 characters long.");
        f72413b = f72413b - length;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        f72413b = 0;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry<String, String>) obj);
        }
        return false;
    }

    @NotNull
    public final List<Map.Entry<String, String>> getAllAttributes() {
        return this;
    }

    @NotNull
    public final List<Map.Entry<String, String>> getAllByKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<? extends String, ? extends String> entry : this) {
            if (Intrinsics.areEqual(entry.getKey(), key)) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    @NotNull
    public final Map<String, String> getAttributeMap() {
        return f72414c;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final int getTotalLength$odeeoSdk_release() {
        return f72413b;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Map.Entry) {
            return indexOf((Map.Entry<String, String>) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Map.Entry) {
            return lastIndexOf((Map.Entry<String, String>) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ Map.Entry<String, String> remove(int i10) {
        return removeAt(i10);
    }

    public /* bridge */ Map.Entry<String, String> removeAt(int i10) {
        return (Map.Entry) super.remove(i10);
    }

    public final void removeByKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int size = size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i10 = size - 1;
            if (Intrinsics.areEqual(get(size).getKey(), key)) {
                f72413b -= key.length() + get(size).getValue().length();
                remove(size);
            }
            if (i10 < 0) {
                return;
            } else {
                size = i10;
            }
        }
    }

    public final void setTotalLength$odeeoSdk_release(int i10) {
        f72413b = i10;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(Map.Entry<String, String> entry) {
        return super.contains((Object) entry);
    }

    public /* bridge */ int indexOf(Map.Entry<String, String> entry) {
        return super.indexOf((Object) entry);
    }

    public /* bridge */ int lastIndexOf(Map.Entry<String, String> entry) {
        return super.lastIndexOf((Object) entry);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return remove((Map.Entry<String, String>) obj);
        }
        return false;
    }

    public /* bridge */ boolean remove(Map.Entry<String, String> entry) {
        return super.remove((Object) entry);
    }
}

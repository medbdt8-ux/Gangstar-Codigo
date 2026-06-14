package io.ktor.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements Map, pc.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f69943a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry e(Map.Entry DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return new q(((k) DelegatingMutableSet.getKey()).getContent(), DelegatingMutableSet.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry f(Map.Entry DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return new q(TextKt.caseInsensitive((String) DelegatingMutableSet.getKey()), DelegatingMutableSet.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(k DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return DelegatingMutableSet.getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k h(String DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return TextKt.caseInsensitive(DelegatingMutableSet);
    }

    @Override // java.util.Map
    public void clear() {
        this.f69943a.clear();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f69943a.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        return Intrinsics.areEqual(((j) obj).f69943a, this.f69943a);
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @NotNull
    public Set<Map.Entry<String, Object>> getEntries() {
        return new DelegatingMutableSet(this.f69943a.entrySet(), new oc.l() { // from class: io.ktor.util.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return j.e((Map.Entry) obj);
            }
        }, new oc.l() { // from class: io.ktor.util.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return j.f((Map.Entry) obj);
            }
        });
    }

    @NotNull
    public Set<String> getKeys() {
        return new DelegatingMutableSet(this.f69943a.keySet(), new oc.l() { // from class: io.ktor.util.h
            @Override // oc.l
            public final Object invoke(Object obj) {
                return j.g((k) obj);
            }
        }, new oc.l() { // from class: io.ktor.util.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return j.h((String) obj);
            }
        });
    }

    public int getSize() {
        return this.f69943a.size();
    }

    @NotNull
    public Collection<Object> getValues() {
        return this.f69943a.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f69943a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f69943a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends String, Object> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        for (Map.Entry<? extends String, Object> entry : from.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public boolean containsKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f69943a.containsKey(new k(key));
    }

    @Nullable
    public Object get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f69943a.get(TextKt.caseInsensitive(key));
    }

    @Override // java.util.Map
    @Nullable
    public Object put(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f69943a.put(TextKt.caseInsensitive(key), value);
    }

    @Nullable
    public Object remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f69943a.remove(TextKt.caseInsensitive(key));
    }
}

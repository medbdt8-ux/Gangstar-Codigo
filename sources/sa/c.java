package sa;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements Map, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f82538a;

    public c() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(oc.a aVar, Object obj) {
        return aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(l lVar, Object obj) {
        return lVar.invoke(obj);
    }

    @Override // java.util.Map
    public void clear() {
        this.f82538a.clear();
    }

    public final Object computeIfAbsent(Object obj, @NotNull final oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ConcurrentHashMap concurrentHashMap = this.f82538a;
        final l lVar = new l() { // from class: sa.a
            @Override // oc.l
            public final Object invoke(Object obj2) {
                return c.c(block, obj2);
            }
        };
        return concurrentHashMap.computeIfAbsent(obj, new Function() { // from class: sa.b
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return c.d(lVar, obj2);
            }
        });
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f82538a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f82538a.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Map) {
            return Intrinsics.areEqual(obj, this.f82538a);
        }
        return false;
    }

    @Override // java.util.Map
    @Nullable
    public Object get(Object obj) {
        return this.f82538a.get(obj);
    }

    @NotNull
    public Set<Map.Entry<Object, Object>> getEntries() {
        Set<Map.Entry<Object, Object>> setEntrySet = this.f82538a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    @NotNull
    public Set<Object> getKeys() {
        Set<Object> setKeySet = this.f82538a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return setKeySet;
    }

    public int getSize() {
        return this.f82538a.size();
    }

    @NotNull
    public Collection<Object> getValues() {
        Collection<Object> collectionValues = this.f82538a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f82538a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f82538a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    @Nullable
    public Object put(Object obj, Object obj2) {
        return this.f82538a.put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<Object, Object> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.f82538a.putAll(from);
    }

    @Override // java.util.Map
    @Nullable
    public Object remove(Object obj) {
        return this.f82538a.remove(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public String toString() {
        return "ConcurrentMapJvm by " + this.f82538a;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public c(int i10) {
        this.f82538a = new ConcurrentHashMap(i10);
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        return this.f82538a.remove(obj, obj2);
    }

    public /* synthetic */ c(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? 32 : i10);
    }
}

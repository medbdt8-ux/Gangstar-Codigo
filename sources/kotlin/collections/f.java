package kotlin.collections;

import com.ironsource.D5;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f implements Map, pc.a {

    @NotNull
    public static final a Companion = new a(null);

    @Nullable
    private volatile Set<Object> _keys;

    @Nullable
    private volatile Collection<Object> _values;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final boolean entryEquals$kotlin_stdlib(@NotNull Map.Entry<?, ?> e10, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.areEqual(e10.getKey(), entry.getKey()) && Intrinsics.areEqual(e10.getValue(), entry.getValue());
        }

        public final int entryHashCode$kotlin_stdlib(@NotNull Map.Entry<?, ?> e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            Object key = e10.getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = e10.getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @NotNull
        public final String entryToString$kotlin_stdlib(@NotNull Map.Entry<?, ?> e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e10.getKey());
            sb2.append(D5.T);
            sb2.append(e10.getValue());
            return sb2.toString();
        }

        private a() {
        }
    }

    public static final class b extends k {

        public static final class a implements Iterator, pc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f77656a;

            a(Iterator it) {
                this.f77656a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f77656a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return ((Map.Entry) this.f77656a.next()).getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        b() {
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return f.this.containsKey(obj);
        }

        @Override // kotlin.collections.b
        public int getSize() {
            return f.this.size();
        }

        @Override // kotlin.collections.k, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<Object> iterator() {
            return new a(f.this.entrySet().iterator());
        }
    }

    public static final class c extends kotlin.collections.b {

        public static final class a implements Iterator, pc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f77658a;

            a(Iterator it) {
                this.f77658a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f77658a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return ((Map.Entry) this.f77658a.next()).getValue();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        c() {
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return f.this.containsValue(obj);
        }

        @Override // kotlin.collections.b
        public int getSize() {
            return f.this.size();
        }

        @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<Object> iterator() {
            return new a(f.this.entrySet().iterator());
        }
    }

    protected f() {
    }

    private final Map.Entry b(Object obj) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getKey(), obj)) {
                break;
            }
        }
        return (Map.Entry) next;
    }

    private final String c(Object obj) {
        return obj == this ? "(this Map)" : String.valueOf(obj);
    }

    private final String d(Map.Entry entry) {
        return c(entry.getKey()) + D5.T + c(entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence e(f fVar, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return fVar.d(it);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean containsEntry$kotlin_stdlib(@Nullable Map.Entry<?, ?> entry) {
        if (entry == null) {
            return false;
        }
        Object key = entry.getKey();
        Object value = entry.getValue();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Object obj = get(key);
        if (!Intrinsics.areEqual(value, obj)) {
            return false;
        }
        if (obj != null) {
            return true;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.containsKey, *>");
        return containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<Object, Object>> setEntrySet = entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return false;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        Set setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (!containsEntry$kotlin_stdlib((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    @Nullable
    public Object get(Object obj) {
        Map.Entry entryB = b(obj);
        if (entryB != null) {
            return entryB.getValue();
        }
        return null;
    }

    public abstract Set<Map.Entry<Object, Object>> getEntries();

    @NotNull
    public Set<Object> getKeys() {
        if (this._keys == null) {
            this._keys = new b();
        }
        Set<Object> set = this._keys;
        Intrinsics.checkNotNull(set);
        return set;
    }

    public int getSize() {
        return entrySet().size();
    }

    @NotNull
    public Collection<Object> getValues() {
        if (this._values == null) {
            this._values = new c();
        }
        Collection<Object> collection = this._values;
        Intrinsics.checkNotNull(collection);
        return collection;
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<Object, Object> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public String toString() {
        return b0.joinToString$default(entrySet(), ", ", "{", "}", 0, null, new oc.l() { // from class: kotlin.collections.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return f.e(this.f77654a, (Map.Entry) obj);
            }
        }, 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }
}

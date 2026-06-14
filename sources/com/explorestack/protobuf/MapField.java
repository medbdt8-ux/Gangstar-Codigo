package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class MapField<K, V> implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f14356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile StorageMode f14357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f14358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f14359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f14360e;

    private enum StorageMode {
        MAP,
        LIST,
        BOTH
    }

    private interface a {
        Message convertKeyAndValueToMessage(Object obj, Object obj2);

        void convertMessageToKeyAndValue(Message message, Map<Object, Object> map);

        Message getMessageDefaultInstance();
    }

    private static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MapEntry f14365a;

        public b(MapEntry<Object, Object> mapEntry) {
            this.f14365a = mapEntry;
        }

        @Override // com.explorestack.protobuf.MapField.a
        public Message convertKeyAndValueToMessage(Object obj, Object obj2) {
            return this.f14365a.newBuilderForType().setKey(obj).setValue(obj2).buildPartial();
        }

        @Override // com.explorestack.protobuf.MapField.a
        public void convertMessageToKeyAndValue(Message message, Map<Object, Object> map) {
            MapEntry mapEntry = (MapEntry) message;
            map.put(mapEntry.getKey(), mapEntry.getValue());
        }

        @Override // com.explorestack.protobuf.MapField.a
        public Message getMessageDefaultInstance() {
            return this.f14365a;
        }
    }

    private static class c implements Map {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t0 f14366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f14367b;

        private static class a implements Collection {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final t0 f14368a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Collection f14369b;

            a(t0 t0Var, Collection collection) {
                this.f14368a = t0Var;
                this.f14369b = collection;
            }

            @Override // java.util.Collection
            public boolean add(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(Collection<Object> collection) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.f14368a.ensureMutable();
                this.f14369b.clear();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.f14369b.contains(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.f14369b.containsAll(collection);
            }

            @Override // java.util.Collection
            public boolean equals(Object obj) {
                return this.f14369b.equals(obj);
            }

            @Override // java.util.Collection
            public int hashCode() {
                return this.f14369b.hashCode();
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.f14369b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public Iterator<Object> iterator() {
                return new b(this.f14368a, this.f14369b.iterator());
            }

            @Override // java.util.Collection
            public boolean remove(Object obj) {
                this.f14368a.ensureMutable();
                return this.f14369b.remove(obj);
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.f14368a.ensureMutable();
                return this.f14369b.removeAll(collection);
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.f14368a.ensureMutable();
                return this.f14369b.retainAll(collection);
            }

            @Override // java.util.Collection
            public int size() {
                return this.f14369b.size();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return this.f14369b.toArray();
            }

            public String toString() {
                return this.f14369b.toString();
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.f14369b.toArray(tArr);
            }
        }

        private static class b implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final t0 f14370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Iterator f14371b;

            b(t0 t0Var, Iterator it) {
                this.f14370a = t0Var;
                this.f14371b = it;
            }

            public boolean equals(Object obj) {
                return this.f14371b.equals(obj);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f14371b.hasNext();
            }

            public int hashCode() {
                return this.f14371b.hashCode();
            }

            @Override // java.util.Iterator
            public Object next() {
                return this.f14371b.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f14370a.ensureMutable();
                this.f14371b.remove();
            }

            public String toString() {
                return this.f14371b.toString();
            }
        }

        /* JADX INFO: renamed from: com.explorestack.protobuf.MapField$c$c, reason: collision with other inner class name */
        private static class C0273c implements Set {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final t0 f14372a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Set f14373b;

            C0273c(t0 t0Var, Set set) {
                this.f14372a = t0Var;
                this.f14373b = set;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(Object obj) {
                this.f14372a.ensureMutable();
                return this.f14373b.add(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<Object> collection) {
                this.f14372a.ensureMutable();
                return this.f14373b.addAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.f14372a.ensureMutable();
                this.f14373b.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.f14373b.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.f14373b.containsAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean equals(Object obj) {
                return this.f14373b.equals(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public int hashCode() {
                return this.f14373b.hashCode();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.f14373b.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public Iterator<Object> iterator() {
                return new b(this.f14372a, this.f14373b.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                this.f14372a.ensureMutable();
                return this.f14373b.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                this.f14372a.ensureMutable();
                return this.f14373b.removeAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                this.f14372a.ensureMutable();
                return this.f14373b.retainAll(collection);
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.f14373b.size();
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                return this.f14373b.toArray();
            }

            public String toString() {
                return this.f14373b.toString();
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.f14373b.toArray(tArr);
            }
        }

        c(t0 t0Var, Map map) {
            this.f14366a = t0Var;
            this.f14367b = map;
        }

        @Override // java.util.Map
        public void clear() {
            this.f14366a.ensureMutable();
            this.f14367b.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.f14367b.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.f14367b.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<Object, Object>> entrySet() {
            return new C0273c(this.f14366a, this.f14367b.entrySet());
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return this.f14367b.equals(obj);
        }

        @Override // java.util.Map
        public Object get(Object obj) {
            return this.f14367b.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return this.f14367b.hashCode();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.f14367b.isEmpty();
        }

        @Override // java.util.Map
        public Set<Object> keySet() {
            return new C0273c(this.f14366a, this.f14367b.keySet());
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            this.f14366a.ensureMutable();
            Internal.a(obj);
            Internal.a(obj2);
            return this.f14367b.put(obj, obj2);
        }

        @Override // java.util.Map
        public void putAll(Map<Object, Object> map) {
            this.f14366a.ensureMutable();
            for (Object obj : map.keySet()) {
                Internal.a(obj);
                Internal.a(map.get(obj));
            }
            this.f14367b.putAll(map);
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            this.f14366a.ensureMutable();
            return this.f14367b.remove(obj);
        }

        @Override // java.util.Map
        public int size() {
            return this.f14367b.size();
        }

        public String toString() {
            return this.f14367b.toString();
        }

        @Override // java.util.Map
        public Collection<Object> values() {
            return new a(this.f14366a, this.f14367b.values());
        }
    }

    private MapField(a aVar, StorageMode storageMode, Map map) {
        this.f14360e = aVar;
        this.f14356a = true;
        this.f14357b = storageMode;
        this.f14358c = new c(this, map);
        this.f14359d = null;
    }

    private Message a(Object obj, Object obj2) {
        return this.f14360e.convertKeyAndValueToMessage(obj, obj2);
    }

    private c b(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d((Message) it.next(), linkedHashMap);
        }
        return new c(this, linkedHashMap);
    }

    private List c(c cVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Object, Object> entry : cVar.entrySet()) {
            arrayList.add(a(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private void d(Message message, Map map) {
        this.f14360e.convertMessageToKeyAndValue(message, map);
    }

    public static <K, V> MapField<K, V> emptyMapField(MapEntry<K, V> mapEntry) {
        return new MapField<>(mapEntry, StorageMode.MAP, Collections.emptyMap());
    }

    public static <K, V> MapField<K, V> newMapField(MapEntry<K, V> mapEntry) {
        return new MapField<>(mapEntry, StorageMode.MAP, new LinkedHashMap());
    }

    public void clear() {
        this.f14358c = new c(this, new LinkedHashMap());
        this.f14357b = StorageMode.MAP;
    }

    public MapField<K, V> copy() {
        return new MapField<>(this.f14360e, StorageMode.MAP, MapFieldLite.e(getMap()));
    }

    List e() {
        StorageMode storageMode = this.f14357b;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode == storageMode2) {
            synchronized (this) {
                try {
                    if (this.f14357b == storageMode2) {
                        this.f14359d = c(this.f14358c);
                        this.f14357b = StorageMode.BOTH;
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableList(this.f14359d);
    }

    @Override // com.explorestack.protobuf.t0
    public void ensureMutable() {
        if (!isMutable()) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof MapField) {
            return MapFieldLite.i(getMap(), ((MapField) obj).getMap());
        }
        return false;
    }

    Message f() {
        return this.f14360e.getMessageDefaultInstance();
    }

    List g() {
        StorageMode storageMode = this.f14357b;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode != storageMode2) {
            if (this.f14357b == StorageMode.MAP) {
                this.f14359d = c(this.f14358c);
            }
            this.f14358c = null;
            this.f14357b = storageMode2;
        }
        return this.f14359d;
    }

    public Map<K, V> getMap() {
        StorageMode storageMode = this.f14357b;
        StorageMode storageMode2 = StorageMode.LIST;
        if (storageMode == storageMode2) {
            synchronized (this) {
                try {
                    if (this.f14357b == storageMode2) {
                        this.f14358c = b(this.f14359d);
                        this.f14357b = StorageMode.BOTH;
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableMap(this.f14358c);
    }

    public Map<K, V> getMutableMap() {
        StorageMode storageMode = this.f14357b;
        StorageMode storageMode2 = StorageMode.MAP;
        if (storageMode != storageMode2) {
            if (this.f14357b == StorageMode.LIST) {
                this.f14358c = b(this.f14359d);
            }
            this.f14359d = null;
            this.f14357b = storageMode2;
        }
        return this.f14358c;
    }

    public int hashCode() {
        return MapFieldLite.a(getMap());
    }

    public boolean isMutable() {
        return this.f14356a;
    }

    public void makeImmutable() {
        this.f14356a = false;
    }

    public void mergeFrom(MapField<K, V> mapField) {
        getMutableMap().putAll(MapFieldLite.e(mapField.getMap()));
    }

    private MapField(MapEntry mapEntry, StorageMode storageMode, Map map) {
        this(new b(mapEntry), storageMode, map);
    }
}

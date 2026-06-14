package com.explorestack.protobuf;

import com.explorestack.protobuf.FieldSet;
import com.ironsource.C3411b4;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
abstract class k1 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f14719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f14720c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile g f14722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f14723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile c f14724h;

    static class a extends k1 {
        a(int i10) {
            super(i10, null);
        }

        @Override // com.explorestack.protobuf.k1
        public void makeImmutable() {
            if (!isImmutable()) {
                for (int i10 = 0; i10 < getNumArrayEntries(); i10++) {
                    Map.Entry<Comparable<Object>, Object> arrayEntryAt = getArrayEntryAt(i10);
                    if (((FieldSet.b) arrayEntryAt.getKey()).isRepeated()) {
                        arrayEntryAt.setValue(Collections.unmodifiableList((List) arrayEntryAt.getValue()));
                    }
                }
                for (Map.Entry<Comparable<Object>, Object> entry : getOverflowEntries()) {
                    if (((FieldSet.b) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.makeImmutable();
        }

        @Override // com.explorestack.protobuf.k1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((Comparable<Object>) obj, obj2);
        }
    }

    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f14726b;

        private b() {
            this.f14725a = k1.this.f14719b.size();
        }

        private Iterator a() {
            if (this.f14726b == null) {
                this.f14726b = k1.this.f14723g.entrySet().iterator();
            }
            return this.f14726b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f14725a;
            return (i10 > 0 && i10 <= k1.this.f14719b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Map.Entry<Comparable<Object>, Object> next() {
            if (a().hasNext()) {
                return (Map.Entry) a().next();
            }
            List list = k1.this.f14719b;
            int i10 = this.f14725a - 1;
            this.f14725a = i10;
            return (Map.Entry) list.get(i10);
        }

        /* synthetic */ b(k1 k1Var, a aVar) {
            this();
        }
    }

    private class c extends g {
        private c() {
            super(k1.this, null);
        }

        @Override // com.explorestack.protobuf.k1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
            return new b(k1.this, null);
        }

        /* synthetic */ c(k1 k1Var, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f14729a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f14730b = new b();

        static class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        static class b implements Iterable {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f14729a;
            }
        }

        static Iterable b() {
            return f14730b;
        }
    }

    private class e implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f14731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14732b;

        e(k1 k1Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean a(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a(this.f14731a, entry.getKey()) && a(this.f14732b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f14732b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f14731a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f14732b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            k1.this.g();
            Object obj2 = this.f14732b;
            this.f14732b = obj;
            return obj2;
        }

        public String toString() {
            return this.f14731a + C3411b4.j.f36696b + this.f14732b;
        }

        e(Comparable comparable, Object obj) {
            this.f14731a = comparable;
            this.f14732b = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(com.explorestack.protobuf.k1.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        public Comparable<Object> getKey() {
            return this.f14731a;
        }
    }

    private class f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f14736c;

        private f() {
            this.f14734a = -1;
        }

        private Iterator a() {
            if (this.f14736c == null) {
                this.f14736c = k1.this.f14720c.entrySet().iterator();
            }
            return this.f14736c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f14734a + 1 >= k1.this.f14719b.size()) {
                return !k1.this.f14720c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f14735b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f14735b = false;
            k1.this.g();
            if (this.f14734a >= k1.this.f14719b.size()) {
                a().remove();
                return;
            }
            k1 k1Var = k1.this;
            int i10 = this.f14734a;
            this.f14734a = i10 - 1;
            k1Var.l(i10);
        }

        @Override // java.util.Iterator
        public Map.Entry<Comparable<Object>, Object> next() {
            this.f14735b = true;
            int i10 = this.f14734a + 1;
            this.f14734a = i10;
            return i10 < k1.this.f14719b.size() ? (Map.Entry) k1.this.f14719b.get(this.f14734a) : (Map.Entry) a().next();
        }

        /* synthetic */ f(k1 k1Var, a aVar) {
            this();
        }
    }

    private class g extends AbstractSet {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            k1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = k1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Comparable<Object>, Object>> iterator() {
            return new f(k1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            k1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return k1.this.size();
        }

        /* synthetic */ g(k1 k1Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Map.Entry<Comparable<Object>, Object> entry) {
            if (contains(entry)) {
                return false;
            }
            k1.this.put(entry.getKey(), entry.getValue());
            return true;
        }
    }

    /* synthetic */ k1(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int f(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f14719b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f14719b
            java.lang.Object r2 = r2.get(r1)
            com.explorestack.protobuf.k1$e r2 = (com.explorestack.protobuf.k1.e) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f14719b
            java.lang.Object r3 = r3.get(r2)
            com.explorestack.protobuf.k1$e r3 = (com.explorestack.protobuf.k1.e) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.k1.f(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f14721e) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f14719b.isEmpty() || (this.f14719b instanceof ArrayList)) {
            return;
        }
        this.f14719b = new ArrayList(this.f14718a);
    }

    private SortedMap j() {
        g();
        if (this.f14720c.isEmpty() && !(this.f14720c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f14720c = treeMap;
            this.f14723g = treeMap.descendingMap();
        }
        return (SortedMap) this.f14720c;
    }

    static k1 k(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object l(int i10) {
        g();
        Object value = ((e) this.f14719b.remove(i10)).getValue();
        if (!this.f14720c.isEmpty()) {
            Iterator it = j().entrySet().iterator();
            this.f14719b.add(new e(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f14719b.isEmpty()) {
            this.f14719b.clear();
        }
        if (this.f14720c.isEmpty()) {
            return;
        }
        this.f14720c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f14720c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Comparable<Object>, Object>> entrySet() {
        if (this.f14722f == null) {
            this.f14722f = new g(this, null);
        }
        return this.f14722f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return super.equals(obj);
        }
        k1 k1Var = (k1) obj;
        int size = size();
        if (size != k1Var.size()) {
            return false;
        }
        int numArrayEntries = getNumArrayEntries();
        if (numArrayEntries != k1Var.getNumArrayEntries()) {
            return entrySet().equals(k1Var.entrySet());
        }
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            if (!getArrayEntryAt(i10).equals(k1Var.getArrayEntryAt(i10))) {
                return false;
            }
        }
        if (numArrayEntries != size) {
            return this.f14720c.equals(k1Var.f14720c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((e) this.f14719b.get(iF)).getValue() : this.f14720c.get(comparable);
    }

    public Map.Entry<Comparable<Object>, Object> getArrayEntryAt(int i10) {
        return (Map.Entry) this.f14719b.get(i10);
    }

    public int getNumArrayEntries() {
        return this.f14719b.size();
    }

    public int getNumOverflowEntries() {
        return this.f14720c.size();
    }

    public Iterable<Map.Entry<Comparable<Object>, Object>> getOverflowEntries() {
        return this.f14720c.isEmpty() ? d.b() : this.f14720c.entrySet();
    }

    Set h() {
        if (this.f14724h == null) {
            this.f14724h = new c(this, null);
        }
        return this.f14724h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int numArrayEntries = getNumArrayEntries();
        int iHashCode = 0;
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            iHashCode += ((e) this.f14719b.get(i10)).hashCode();
        }
        return getNumOverflowEntries() > 0 ? iHashCode + this.f14720c.hashCode() : iHashCode;
    }

    public boolean isImmutable() {
        return this.f14721e;
    }

    public void makeImmutable() {
        if (this.f14721e) {
            return;
        }
        this.f14720c = this.f14720c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f14720c);
        this.f14723g = this.f14723g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f14723g);
        this.f14721e = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return l(iF);
        }
        if (this.f14720c.isEmpty()) {
            return null;
        }
        return this.f14720c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f14719b.size() + this.f14720c.size();
    }

    private k1(int i10) {
        this.f14718a = i10;
        this.f14719b = Collections.emptyList();
        this.f14720c = Collections.emptyMap();
        this.f14723g = Collections.emptyMap();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Comparable<Object> comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((e) this.f14719b.get(iF)).setValue(obj);
        }
        i();
        int i10 = -(iF + 1);
        if (i10 >= this.f14718a) {
            return j().put(comparable, obj);
        }
        int size = this.f14719b.size();
        int i11 = this.f14718a;
        if (size == i11) {
            e eVar = (e) this.f14719b.remove(i11 - 1);
            j().put(eVar.getKey(), eVar.getValue());
        }
        this.f14719b.add(i10, new e(comparable, obj));
        return null;
    }
}

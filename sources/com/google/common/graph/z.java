package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterators;
import com.google.common.collect.z5;
import com.google.common.graph.ElementOrder;
import com.google.common.graph.z;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
final class z implements i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f27598e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27602d;

    class a extends AbstractSet {

        /* JADX INFO: renamed from: com.google.common.graph.z$a$a, reason: collision with other inner class name */
        class C0365a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27604c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Set f27605e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ a f27606f;

            C0365a(a aVar, Iterator it, Set set) {
                this.f27604c = it;
                this.f27605e = set;
                this.f27606f = aVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27604c.hasNext()) {
                    f fVar = (f) this.f27604c.next();
                    if (this.f27605e.add(fVar.f27621a)) {
                        return fVar.f27621a;
                    }
                }
                return a();
            }
        }

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return z.this.f27599a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z.this.f27599a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new C0365a(this, z.this.f27600b.iterator(), new HashSet());
        }
    }

    class b extends AbstractSet {

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27608c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f27609e;

            a(b bVar, Iterator it) {
                this.f27608c = it;
                this.f27609e = bVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27608c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f27608c.next();
                    if (z.j(entry.getValue())) {
                        return entry.getKey();
                    }
                }
                return a();
            }
        }

        /* JADX INFO: renamed from: com.google.common.graph.z$b$b, reason: collision with other inner class name */
        class C0366b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27610c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f27611e;

            C0366b(b bVar, Iterator it) {
                this.f27610c = it;
                this.f27611e = bVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27610c.hasNext()) {
                    f fVar = (f) this.f27610c.next();
                    if (fVar instanceof f.a) {
                        return fVar.f27621a;
                    }
                }
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return z.j(z.this.f27599a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z.this.f27601c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return z.this.f27600b == null ? new a(this, z.this.f27599a.entrySet().iterator()) : new C0366b(this, z.this.f27600b.iterator());
        }
    }

    class c extends AbstractSet {

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27613c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f27614e;

            a(c cVar, Iterator it) {
                this.f27613c = it;
                this.f27614e = cVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27613c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f27613c.next();
                    if (z.k(entry.getValue())) {
                        return entry.getKey();
                    }
                }
                return a();
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27615c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f27616e;

            b(c cVar, Iterator it) {
                this.f27615c = it;
                this.f27616e = cVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27615c.hasNext()) {
                    f fVar = (f) this.f27615c.next();
                    if (fVar instanceof f.b) {
                        return fVar.f27621a;
                    }
                }
                return a();
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return z.k(z.this.f27599a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z.this.f27602d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return z.this.f27600b == null ? new a(this, z.this.f27599a.entrySet().iterator()) : new b(this, z.this.f27600b.iterator());
        }
    }

    class d extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f27617c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f27618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z f27619f;

        d(z zVar, Iterator it, AtomicBoolean atomicBoolean) {
            this.f27617c = it;
            this.f27618e = atomicBoolean;
            this.f27619f = zVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EndpointPair computeNext() {
            while (this.f27617c.hasNext()) {
                EndpointPair endpointPair = (EndpointPair) this.f27617c.next();
                if (!endpointPair.nodeU().equals(endpointPair.nodeV()) || !this.f27618e.getAndSet(true)) {
                    return endpointPair;
                }
            }
            return (EndpointPair) a();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f27620a;

        static {
            int[] iArr = new int[ElementOrder.Type.values().length];
            f27620a = iArr;
            try {
                iArr[ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27620a[ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27621a;

        static final class a extends f {
            a(Object obj) {
                super(obj);
            }

            public boolean equals(Object obj) {
                if (obj instanceof a) {
                    return this.f27621a.equals(((a) obj).f27621a);
                }
                return false;
            }

            public int hashCode() {
                return a.class.hashCode() + this.f27621a.hashCode();
            }
        }

        static final class b extends f {
            b(Object obj) {
                super(obj);
            }

            public boolean equals(Object obj) {
                if (obj instanceof b) {
                    return this.f27621a.equals(((b) obj).f27621a);
                }
                return false;
            }

            public int hashCode() {
                return b.class.hashCode() + this.f27621a.hashCode();
            }
        }

        f(Object obj) {
            this.f27621a = Preconditions.checkNotNull(obj);
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f27622a;

        g(Object obj) {
            this.f27622a = obj;
        }
    }

    private z(Map map, List list, int i10, int i11) {
        this.f27599a = (Map) Preconditions.checkNotNull(map);
        this.f27600b = list;
        this.f27601c = Graphs.b(i10);
        this.f27602d = Graphs.b(i11);
        Preconditions.checkState(i10 <= map.size() && i11 <= map.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j(Object obj) {
        return obj == f27598e || (obj instanceof g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(Object obj) {
        return (obj == f27598e || obj == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ EndpointPair l(Object obj, Object obj2) {
        return EndpointPair.ordered(obj2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ EndpointPair n(Object obj, f fVar) {
        return fVar instanceof f.b ? EndpointPair.ordered(obj, fVar.f27621a) : EndpointPair.ordered(fVar.f27621a, obj);
    }

    static z o(ElementOrder elementOrder) {
        ArrayList arrayList;
        int i10 = e.f27620a[elementOrder.type().ordinal()];
        if (i10 == 1) {
            arrayList = null;
        } else {
            if (i10 != 2) {
                throw new AssertionError(elementOrder.type());
            }
            arrayList = new ArrayList();
        }
        return new z(new HashMap(4, 1.0f), arrayList, 0, 0);
    }

    static z p(Object obj, Iterable iterable, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(dVar);
        HashMap map = new HashMap();
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        Iterator it = iterable.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            EndpointPair endpointPair = (EndpointPair) it.next();
            if (endpointPair.nodeU().equals(obj) && endpointPair.nodeV().equals(obj)) {
                map.put(obj, new g(dVar.apply(obj)));
                aVarBuilder.add((Object) new f.a(obj));
                aVarBuilder.add((Object) new f.b(obj));
                i10++;
            } else if (endpointPair.nodeV().equals(obj)) {
                Object objNodeU = endpointPair.nodeU();
                Object objPut = map.put(objNodeU, f27598e);
                if (objPut != null) {
                    map.put(objNodeU, new g(objPut));
                }
                aVarBuilder.add((Object) new f.a(objNodeU));
                i10++;
            } else {
                Preconditions.checkArgument(endpointPair.nodeU().equals(obj));
                Object objNodeV = endpointPair.nodeV();
                Object objApply = dVar.apply(objNodeV);
                Object objPut2 = map.put(objNodeV, objApply);
                if (objPut2 != null) {
                    Preconditions.checkArgument(objPut2 == f27598e);
                    map.put(objNodeV, new g(objApply));
                }
                aVarBuilder.add((Object) new f.b(objNodeV));
            }
            i11++;
        }
        return new z(map, aVarBuilder.build(), i10, i11);
    }

    @Override // com.google.common.graph.i0
    public void addPredecessor(Object obj, Object obj2) {
        Map map = this.f27599a;
        Object obj3 = f27598e;
        Object objPut = map.put(obj, obj3);
        if (objPut != null) {
            if (objPut instanceof g) {
                this.f27599a.put(obj, objPut);
                return;
            } else if (objPut == obj3) {
                return;
            } else {
                this.f27599a.put(obj, new g(objPut));
            }
        }
        int i10 = this.f27601c + 1;
        this.f27601c = i10;
        Graphs.d(i10);
        List list = this.f27600b;
        if (list != null) {
            list.add(new f.a(obj));
        }
    }

    @Override // com.google.common.graph.i0
    public Object addSuccessor(Object obj, Object obj2) {
        Object objPut = this.f27599a.put(obj, obj2);
        if (objPut == null) {
            objPut = null;
        } else if (objPut instanceof g) {
            this.f27599a.put(obj, new g(obj2));
            objPut = ((g) objPut).f27622a;
        } else if (objPut == f27598e) {
            this.f27599a.put(obj, new g(obj2));
            objPut = null;
        }
        if (objPut == null) {
            int i10 = this.f27602d + 1;
            this.f27602d = i10;
            Graphs.d(i10);
            List list = this.f27600b;
            if (list != null) {
                list.add(new f.b(obj));
            }
        }
        if (objPut == null) {
            return null;
        }
        return objPut;
    }

    @Override // com.google.common.graph.i0
    public Set<Object> adjacentNodes() {
        return this.f27600b == null ? Collections.unmodifiableSet(this.f27599a.keySet()) : new a();
    }

    @Override // com.google.common.graph.i0
    public Iterator<EndpointPair<Object>> incidentEdgeIterator(final Object obj) {
        Preconditions.checkNotNull(obj);
        List list = this.f27600b;
        return new d(this, list == null ? Iterators.concat(Iterators.transform(predecessors().iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.w
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return z.l(obj, obj2);
            }
        }), Iterators.transform(successors().iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.x
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return EndpointPair.ordered(obj, obj2);
            }
        })) : Iterators.transform(list.iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.y
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return z.n(obj, (z.f) obj2);
            }
        }), new AtomicBoolean(false));
    }

    @Override // com.google.common.graph.i0
    public Set<Object> predecessors() {
        return new b();
    }

    @Override // com.google.common.graph.i0
    public void removePredecessor(Object obj) {
        Preconditions.checkNotNull(obj);
        Object obj2 = this.f27599a.get(obj);
        if (obj2 == f27598e) {
            this.f27599a.remove(obj);
        } else if (!(obj2 instanceof g)) {
            return;
        } else {
            this.f27599a.put(obj, ((g) obj2).f27622a);
        }
        int i10 = this.f27601c - 1;
        this.f27601c = i10;
        Graphs.b(i10);
        List list = this.f27600b;
        if (list != null) {
            list.remove(new f.a(obj));
        }
    }

    @Override // com.google.common.graph.i0
    public Object removeSuccessor(Object obj) {
        Object obj2;
        Preconditions.checkNotNull(obj);
        Object obj3 = this.f27599a.get(obj);
        if (obj3 == null || obj3 == (obj2 = f27598e)) {
            obj3 = null;
        } else if (obj3 instanceof g) {
            this.f27599a.put(obj, obj2);
            obj3 = ((g) obj3).f27622a;
        } else {
            this.f27599a.remove(obj);
        }
        if (obj3 != null) {
            int i10 = this.f27602d - 1;
            this.f27602d = i10;
            Graphs.b(i10);
            List list = this.f27600b;
            if (list != null) {
                list.remove(new f.b(obj));
            }
        }
        if (obj3 == null) {
            return null;
        }
        return obj3;
    }

    @Override // com.google.common.graph.i0
    public Set<Object> successors() {
        return new c();
    }

    @Override // com.google.common.graph.i0
    public Object value(Object obj) {
        Preconditions.checkNotNull(obj);
        Object obj2 = this.f27599a.get(obj);
        if (obj2 == f27598e) {
            return null;
        }
        return obj2 instanceof g ? ((g) obj2).f27622a : obj2;
    }
}

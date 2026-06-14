package kotlinx.coroutines.debug.internal;

import com.google.common.util.concurrent.a1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class ConcurrentWeakMap<K, V> extends kotlin.collections.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78560b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f78561c = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f78562a;
    private volatile /* synthetic */ Object core$volatile;

    private final class Core {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f78563g = AtomicIntegerFieldUpdater.newUpdater(Core.class, "load$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f78564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f78566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final /* synthetic */ AtomicReferenceArray f78567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final /* synthetic */ AtomicReferenceArray f78568e;
        private volatile /* synthetic */ int load$volatile;

        private final class a implements Iterator, pc.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final p f78570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f78571b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object f78572c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Object f78573e;

            public a(@NotNull p pVar) {
                this.f78570a = pVar;
                a();
            }

            private final void a() {
                T t10;
                while (true) {
                    int i10 = this.f78571b + 1;
                    this.f78571b = i10;
                    if (i10 >= Core.this.f78564a) {
                        return;
                    }
                    i iVar = (i) Core.this.a().get(this.f78571b);
                    if (iVar != null && (t10 = iVar.get()) != 0) {
                        this.f78572c = t10;
                        Object obj = Core.this.c().get(this.f78571b);
                        if (obj instanceof j) {
                            obj = ((j) obj).f78611a;
                        }
                        if (obj != null) {
                            this.f78573e = obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f78571b < Core.this.f78564a;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.f78571b >= Core.this.f78564a) {
                    throw new NoSuchElementException();
                }
                p pVar = this.f78570a;
                Object obj = this.f78572c;
                if (obj == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("key");
                    obj = m.f77947a;
                }
                Object obj2 = this.f78573e;
                if (obj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("value");
                    obj2 = m.f77947a;
                }
                Object objInvoke = pVar.invoke(obj, obj2);
                a();
                return objInvoke;
            }

            @Override // java.util.Iterator
            @NotNull
            public Void remove() {
                ConcurrentWeakMapKt.b();
                throw new KotlinNothingValueException();
            }
        }

        public Core(int i10) {
            this.f78564a = i10;
            this.f78565b = Integer.numberOfLeadingZeros(i10) + 1;
            this.f78566c = (i10 * 2) / 3;
            this.f78567d = new AtomicReferenceArray(i10);
            this.f78568e = new AtomicReferenceArray(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final /* synthetic */ AtomicReferenceArray a() {
            return this.f78567d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final /* synthetic */ AtomicReferenceArray c() {
            return this.f78568e;
        }

        private final int d(int i10) {
            return (i10 * (-1640531527)) >>> this.f78565b;
        }

        private final void e(int i10) {
            Object obj;
            do {
                obj = c().get(i10);
                if (obj == null || (obj instanceof j)) {
                    return;
                }
            } while (!a1.a(c(), i10, obj, null));
            ConcurrentWeakMap.this.f();
        }

        public static /* synthetic */ Object putImpl$default(Core core, Object obj, Object obj2, i iVar, int i10, Object obj3) {
            if ((i10 & 4) != 0) {
                iVar = null;
            }
            return core.putImpl(obj, obj2, iVar);
        }

        public final void cleanWeakRef(@NotNull i iVar) {
            int iD = d(iVar.f78610a);
            while (true) {
                i iVar2 = (i) a().get(iD);
                if (iVar2 == null) {
                    return;
                }
                if (iVar2 == iVar) {
                    e(iD);
                    return;
                } else {
                    if (iD == 0) {
                        iD = this.f78564a;
                    }
                    iD--;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        public final V getImpl(@NotNull K k10) {
            int iD = d(k10.hashCode());
            while (true) {
                i iVar = (i) a().get(iD);
                if (iVar == null) {
                    return null;
                }
                T t10 = iVar.get();
                if (Intrinsics.areEqual(k10, t10)) {
                    V v10 = (V) c().get(iD);
                    return v10 instanceof j ? (V) ((j) v10).f78611a : v10;
                }
                if (t10 == 0) {
                    e(iD);
                }
                if (iD == 0) {
                    iD = this.f78564a;
                }
                iD--;
            }
        }

        @NotNull
        public final <E> Iterator<E> keyValueIterator(@NotNull p pVar) {
            return new a(pVar);
        }

        @Nullable
        public final Object putImpl(@NotNull K k10, @Nullable V v10, @Nullable i iVar) {
            int i10;
            Object obj;
            int iD = d(k10.hashCode());
            boolean z10 = false;
            while (true) {
                i iVar2 = (i) a().get(iD);
                if (iVar2 != null) {
                    T t10 = iVar2.get();
                    if (!Intrinsics.areEqual(k10, t10)) {
                        if (t10 == 0) {
                            e(iD);
                        }
                        if (iD == 0) {
                            iD = this.f78564a;
                        }
                        iD--;
                    } else if (z10) {
                        f78563g.decrementAndGet(this);
                    }
                } else if (v10 != null) {
                    if (!z10) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f78563g;
                        do {
                            i10 = atomicIntegerFieldUpdater.get(this);
                            if (i10 >= this.f78566c) {
                                return ConcurrentWeakMapKt.f78579a;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1));
                        z10 = true;
                    }
                    if (iVar == null) {
                        iVar = new i(k10, ConcurrentWeakMap.this.f78562a);
                    }
                    if (a1.a(a(), iD, null, iVar)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = c().get(iD);
                if (obj instanceof j) {
                    return ConcurrentWeakMapKt.f78579a;
                }
            } while (!a1.a(c(), iD, obj, v10));
            return obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final ConcurrentWeakMap<K, V>.Core rehash() {
            int i10;
            Object obj;
            while (true) {
                ConcurrentWeakMap<K, V>.Core core = (ConcurrentWeakMap<K, V>.Core) new Core(Integer.highestOneBit(kotlin.ranges.m.coerceAtLeast(ConcurrentWeakMap.this.size(), 4)) * 4);
                int i11 = this.f78564a;
                while (i10 < i11) {
                    i iVar = (i) a().get(i10);
                    Object obj2 = iVar != null ? iVar.get() : null;
                    if (iVar != null && obj2 == null) {
                        e(i10);
                    }
                    while (true) {
                        obj = c().get(i10);
                        if (obj instanceof j) {
                            obj = ((j) obj).f78611a;
                            break;
                        }
                        if (a1.a(c(), i10, obj, ConcurrentWeakMapKt.a(obj))) {
                            break;
                        }
                    }
                    i10 = (obj2 == null || obj == null || core.putImpl(obj2, obj, iVar) != ConcurrentWeakMapKt.f78579a) ? i10 + 1 : 0;
                }
                return core;
            }
        }
    }

    private static final class a implements Map.Entry, g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f78575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f78576b;

        public a(Object obj, Object obj2) {
            this.f78575a = obj;
            this.f78576b = obj2;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f78575a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f78576b;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            ConcurrentWeakMapKt.b();
            throw new KotlinNothingValueException();
        }
    }

    private final class b extends kotlin.collections.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f78577a;

        public b(@NotNull p pVar) {
            this.f78577a = pVar;
        }

        @Override // kotlin.collections.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            ConcurrentWeakMapKt.b();
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.collections.j
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public Iterator<Object> iterator() {
            return ((Core) ConcurrentWeakMap.g().get(ConcurrentWeakMap.this)).keyValueIterator(this.f78577a);
        }
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry c(Object obj, Object obj2) {
        return new a(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, Object obj2) {
        return obj;
    }

    private final void e(i iVar) {
        ((Core) f78561c.get(this)).cleanWeakRef(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        f78560b.decrementAndGet(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater g() {
        return f78561c;
    }

    private final synchronized Object i(Object obj, Object obj2) {
        Object objPutImpl$default;
        Core coreRehash = (Core) f78561c.get(this);
        while (true) {
            objPutImpl$default = Core.putImpl$default(coreRehash, obj, obj2, null, 4, null);
            if (objPutImpl$default == ConcurrentWeakMapKt.f78579a) {
                coreRehash = coreRehash.rehash();
                f78561c.set(this, coreRehash);
            }
        }
        return objPutImpl$default;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<Object> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V get(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((Core) f78561c.get(this)).getImpl(obj);
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        return new b(new p() { // from class: kotlinx.coroutines.debug.internal.d
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return ConcurrentWeakMap.c(obj, obj2);
            }
        });
    }

    @Override // kotlin.collections.i
    @NotNull
    public Set<K> getKeys() {
        return new b(new p() { // from class: kotlinx.coroutines.debug.internal.c
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return ConcurrentWeakMap.d(obj, obj2);
            }
        });
    }

    @Override // kotlin.collections.i
    public int getSize() {
        return f78560b.get(this);
    }

    @Override // kotlin.collections.i, java.util.AbstractMap, java.util.Map
    @Nullable
    public V put(@NotNull K k10, @NotNull V v10) {
        V v11 = (V) Core.putImpl$default((Core) f78561c.get(this), k10, v10, null, 4, null);
        if (v11 == ConcurrentWeakMapKt.f78579a) {
            v11 = (V) i(k10, v10);
        }
        if (v11 == null) {
            f78560b.incrementAndGet(this);
        }
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V remove(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        V v10 = (V) Core.putImpl$default((Core) f78561c.get(this), obj, null, null, 4, null);
        if (v10 == ConcurrentWeakMapKt.f78579a) {
            v10 = (V) i(obj, null);
        }
        if (v10 != null) {
            f78560b.decrementAndGet(this);
        }
        return v10;
    }

    public final void runWeakRefQueueCleaningLoopUntilInterrupted() {
        if (this.f78562a == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true");
        }
        while (true) {
            try {
                Reference referenceRemove = this.f78562a.remove();
                Intrinsics.checkNotNull(referenceRemove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                e((i) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public /* synthetic */ ConcurrentWeakMap(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public ConcurrentWeakMap(boolean z10) {
        this.core$volatile = new Core(16);
        this.f78562a = z10 ? new ReferenceQueue() : null;
    }
}

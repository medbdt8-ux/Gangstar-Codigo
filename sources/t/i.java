package t;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f82553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f82554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f82555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f82556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f82557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f82558f;

    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f82559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f82561c;

        a(b bVar) {
            this.f82559a = bVar;
        }

        void a(int i10, Class cls) {
            this.f82560b = i10;
            this.f82561c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f82560b == aVar.f82560b && this.f82561c == aVar.f82561c;
        }

        public int hashCode() {
            int i10 = this.f82560b * 31;
            Class cls = this.f82561c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        @Override // t.l
        public void offer() {
            this.f82559a.offer(this);
        }

        public String toString() {
            return "Key{size=" + this.f82560b + "array=" + this.f82561c + '}';
        }
    }

    private static final class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // t.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a d(int i10, Class cls) {
            a aVar = (a) b();
            aVar.a(i10, cls);
            return aVar;
        }
    }

    @VisibleForTesting
    public i() {
        this.f82553a = new g();
        this.f82554b = new b();
        this.f82555c = new HashMap();
        this.f82556d = new HashMap();
        this.f82557e = 4194304;
    }

    private void a(int i10, Class cls) {
        NavigableMap navigableMapH = h(cls);
        Integer num = (Integer) navigableMapH.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void b() {
        c(this.f82557e);
    }

    private void c(int i10) {
        while (this.f82558f > i10) {
            Object objRemoveLast = this.f82553a.removeLast();
            Preconditions.checkNotNull(objRemoveLast);
            t.a aVarD = d(objRemoveLast);
            this.f82558f -= aVarD.getArrayLength(objRemoveLast) * aVarD.getElementSizeInBytes();
            a(aVarD.getArrayLength(objRemoveLast), objRemoveLast.getClass());
            if (Log.isLoggable(aVarD.getTag(), 2)) {
                Log.v(aVarD.getTag(), "evicted: " + aVarD.getArrayLength(objRemoveLast));
            }
        }
    }

    private t.a d(Object obj) {
        return e(obj.getClass());
    }

    private t.a e(Class cls) {
        t.a fVar = (t.a) this.f82556d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                fVar = new f();
            }
            this.f82556d.put(cls, fVar);
        }
        return fVar;
    }

    private Object f(a aVar) {
        return this.f82553a.get(aVar);
    }

    private Object g(a aVar, Class cls) {
        t.a aVarE = e(cls);
        Object objF = f(aVar);
        if (objF != null) {
            this.f82558f -= aVarE.getArrayLength(objF) * aVarE.getElementSizeInBytes();
            a(aVarE.getArrayLength(objF), cls);
        }
        if (objF != null) {
            return objF;
        }
        if (Log.isLoggable(aVarE.getTag(), 2)) {
            Log.v(aVarE.getTag(), "Allocated " + aVar.f82560b + " bytes");
        }
        return aVarE.newArray(aVar.f82560b);
    }

    private NavigableMap h(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f82555c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f82555c.put(cls, treeMap);
        return treeMap;
    }

    private boolean i() {
        int i10 = this.f82558f;
        return i10 == 0 || this.f82557e / i10 >= 2;
    }

    private boolean j(int i10) {
        return i10 <= this.f82557e / 2;
    }

    private boolean k(int i10, Integer num) {
        return num != null && (i() || num.intValue() <= i10 * 8);
    }

    @Override // t.b
    public synchronized void clearMemory() {
        c(0);
    }

    @Override // t.b
    public synchronized <T> T get(int i10, Class<T> cls) {
        Integer num;
        try {
            num = (Integer) h(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return (T) g(k(i10, num) ? this.f82554b.d(num.intValue(), cls) : this.f82554b.d(i10, cls), cls);
    }

    @Override // t.b
    public synchronized <T> T getExact(int i10, Class<T> cls) {
        return (T) g(this.f82554b.d(i10, cls), cls);
    }

    @Override // t.b
    @Deprecated
    public <T> void put(T t10, Class<T> cls) {
        put(t10);
    }

    @Override // t.b
    public synchronized void trimMemory(int i10) {
        try {
            if (i10 >= 40) {
                clearMemory();
            } else if (i10 >= 20 || i10 == 15) {
                c(this.f82557e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t.b
    public synchronized <T> void put(T t10) {
        Class<?> cls = t10.getClass();
        t.a aVarE = e(cls);
        int arrayLength = aVarE.getArrayLength(t10);
        int elementSizeInBytes = aVarE.getElementSizeInBytes() * arrayLength;
        if (j(elementSizeInBytes)) {
            a aVarD = this.f82554b.d(arrayLength, cls);
            this.f82553a.put(aVarD, t10);
            NavigableMap navigableMapH = h(cls);
            Integer num = (Integer) navigableMapH.get(Integer.valueOf(aVarD.f82560b));
            Integer numValueOf = Integer.valueOf(aVarD.f82560b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.f82558f += elementSizeInBytes;
            b();
        }
    }

    public i(int i10) {
        this.f82553a = new g();
        this.f82554b = new b();
        this.f82555c = new HashMap();
        this.f82556d = new HashMap();
        this.f82557e = i10;
    }
}

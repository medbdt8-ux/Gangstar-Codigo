package org.greenrobot.eventbus;

import com.ironsource.C3411b4;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.AndroidDependenciesDetector;

/* JADX INFO: loaded from: classes10.dex */
public class EventBus {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile EventBus f81342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final org.greenrobot.eventbus.c f81343t = new org.greenrobot.eventbus.c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map f81344u = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f81345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f81346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f81347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f81348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final rd.a f81349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f81350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final org.greenrobot.eventbus.b f81351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final org.greenrobot.eventbus.a f81352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i f81353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f81354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f81355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f81356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f81357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f81358n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f81359o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f81360p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f81361q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Logger f81362r;

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c initialValue() {
            return new c();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81364a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f81364a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81364a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81364a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f81364a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f81364a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f81365a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f81366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f81367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        j f81368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f81369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f81370f;

        c() {
        }
    }

    public EventBus() {
        this(f81343t);
    }

    static void a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    private void b(j jVar, Object obj) {
        if (obj != null) {
            k(jVar, obj, g());
        }
    }

    public static org.greenrobot.eventbus.c builder() {
        return new org.greenrobot.eventbus.c();
    }

    public static void clearCaches() {
        i.a();
        f81344u.clear();
    }

    private void d(j jVar, Object obj, Throwable th) {
        if (!(obj instanceof rd.d)) {
            if (this.f81355k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f81356l) {
                this.f81362r.log(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + jVar.f81422a.getClass(), th);
            }
            if (this.f81358n) {
                post(new rd.d(this, th, obj, jVar.f81422a));
                return;
            }
            return;
        }
        if (this.f81356l) {
            Logger logger = this.f81362r;
            Level level = Level.SEVERE;
            logger.log(level, "SubscriberExceptionEvent subscriber " + jVar.f81422a.getClass() + " threw an exception", th);
            rd.d dVar = (rd.d) obj;
            this.f81362r.log(level, "Initial event " + dVar.f82354c + " caused exception in " + dVar.f82355d, dVar.f82353b);
        }
    }

    private boolean g() {
        rd.a aVar = this.f81349e;
        return aVar == null || aVar.isMainThread();
    }

    public static EventBus getDefault() {
        EventBus eventBus = f81342s;
        if (eventBus == null) {
            synchronized (EventBus.class) {
                try {
                    eventBus = f81342s;
                    if (eventBus == null) {
                        eventBus = new EventBus();
                        f81342s = eventBus;
                    }
                } finally {
                }
            }
        }
        return eventBus;
    }

    private static List h(Class cls) {
        List arrayList;
        Map map = f81344u;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f81344u.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private void i(Object obj, c cVar) {
        boolean zJ;
        Class<?> cls = obj.getClass();
        if (this.f81360p) {
            List listH = h(cls);
            int size = listH.size();
            zJ = false;
            for (int i10 = 0; i10 < size; i10++) {
                zJ |= j(obj, cVar, (Class) listH.get(i10));
            }
        } else {
            zJ = j(obj, cVar, cls);
        }
        if (zJ) {
            return;
        }
        if (this.f81357m) {
            this.f81362r.log(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f81359o || cls == rd.b.class || cls == rd.d.class) {
            return;
        }
        post(new rd.b(this, obj));
    }

    private boolean j(Object obj, c cVar, Class cls) {
        CopyOnWriteArrayList<j> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f81345a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (j jVar : copyOnWriteArrayList) {
            cVar.f81369e = obj;
            cVar.f81368d = jVar;
            try {
                k(jVar, obj, cVar.f81367c);
                if (cVar.f81370f) {
                    return true;
                }
            } finally {
                cVar.f81369e = null;
                cVar.f81368d = null;
                cVar.f81370f = false;
            }
        }
        return true;
    }

    private void k(j jVar, Object obj, boolean z10) {
        int i10 = b.f81364a[jVar.f81423b.f81405b.ordinal()];
        if (i10 == 1) {
            f(jVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                f(jVar, obj);
                return;
            } else {
                this.f81350f.enqueue(jVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            g gVar = this.f81350f;
            if (gVar != null) {
                gVar.enqueue(jVar, obj);
                return;
            } else {
                f(jVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            if (z10) {
                this.f81351g.enqueue(jVar, obj);
                return;
            } else {
                f(jVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f81352h.enqueue(jVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + jVar.f81423b.f81405b);
    }

    private void l(Object obj, h hVar) {
        Class cls = hVar.f81406c;
        j jVar = new j(obj, hVar);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f81345a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f81345a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(jVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || hVar.f81407d > ((j) copyOnWriteArrayList.get(i10)).f81423b.f81407d) {
                copyOnWriteArrayList.add(i10, jVar);
                break;
            }
        }
        List arrayList = (List) this.f81346b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f81346b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (hVar.f81408e) {
            if (!this.f81360p) {
                b(jVar, this.f81347c.get(cls));
                return;
            }
            for (Map.Entry entry : this.f81347c.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    b(jVar, entry.getValue());
                }
            }
        }
    }

    private void m(Object obj, Class cls) {
        List list = (List) this.f81345a.get(cls);
        if (list != null) {
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                j jVar = (j) list.get(i10);
                if (jVar.f81422a == obj) {
                    jVar.f81424c = false;
                    list.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    ExecutorService c() {
        return this.f81354j;
    }

    public void cancelEventDelivery(Object obj) {
        c cVar = (c) this.f81348d.get();
        if (!cVar.f81366b) {
            throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
        }
        if (obj == null) {
            throw new EventBusException("Event may not be null");
        }
        if (cVar.f81369e != obj) {
            throw new EventBusException("Only the currently handled event may be aborted");
        }
        if (cVar.f81368d.f81423b.f81405b != ThreadMode.POSTING) {
            throw new EventBusException(" event handlers may only abort the incoming event");
        }
        cVar.f81370f = true;
    }

    void e(e eVar) {
        Object obj = eVar.f81399a;
        j jVar = eVar.f81400b;
        e.b(eVar);
        if (jVar.f81424c) {
            f(jVar, obj);
        }
    }

    void f(j jVar, Object obj) {
        try {
            jVar.f81423b.f81404a.invoke(jVar.f81422a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            d(jVar, obj, e11.getCause());
        }
    }

    public Logger getLogger() {
        return this.f81362r;
    }

    public <T> T getStickyEvent(Class<T> cls) {
        T tCast;
        synchronized (this.f81347c) {
            tCast = cls.cast(this.f81347c.get(cls));
        }
        return tCast;
    }

    public boolean hasSubscriberForEvent(Class<?> cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        List listH = h(cls);
        if (listH != null) {
            int size = listH.size();
            for (int i10 = 0; i10 < size; i10++) {
                Class cls2 = (Class) listH.get(i10);
                synchronized (this) {
                    copyOnWriteArrayList = (CopyOnWriteArrayList) this.f81345a.get(cls2);
                }
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public synchronized boolean isRegistered(Object obj) {
        return this.f81346b.containsKey(obj);
    }

    public void post(Object obj) {
        c cVar = (c) this.f81348d.get();
        List list = cVar.f81365a;
        list.add(obj);
        if (cVar.f81366b) {
            return;
        }
        cVar.f81367c = g();
        cVar.f81366b = true;
        if (cVar.f81370f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    i(list.remove(0), cVar);
                }
            } finally {
                cVar.f81366b = false;
                cVar.f81367c = false;
            }
        }
    }

    public void postSticky(Object obj) {
        synchronized (this.f81347c) {
            this.f81347c.put(obj.getClass(), obj);
        }
        post(obj);
    }

    public void register(Object obj) {
        if (AndroidDependenciesDetector.isAndroidSDKAvailable() && !AndroidDependenciesDetector.areAndroidComponentsAvailable()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listB = this.f81353i.b(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    l(obj, (h) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllStickyEvents() {
        synchronized (this.f81347c) {
            this.f81347c.clear();
        }
    }

    public <T> T removeStickyEvent(Class<T> cls) {
        T tCast;
        synchronized (this.f81347c) {
            tCast = cls.cast(this.f81347c.remove(cls));
        }
        return tCast;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f81361q + ", eventInheritance=" + this.f81360p + C3411b4.j.f36702e;
    }

    public synchronized void unregister(Object obj) {
        try {
            List list = (List) this.f81346b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m(obj, (Class) it.next());
                }
                this.f81346b.remove(obj);
            } else {
                this.f81362r.log(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    EventBus(org.greenrobot.eventbus.c cVar) {
        this.f81348d = new a();
        this.f81362r = cVar.a();
        this.f81345a = new HashMap();
        this.f81346b = new HashMap();
        this.f81347c = new ConcurrentHashMap();
        rd.a aVarB = cVar.b();
        this.f81349e = aVarB;
        this.f81350f = aVarB != null ? aVarB.createPoster(this) : null;
        this.f81351g = new org.greenrobot.eventbus.b(this);
        this.f81352h = new org.greenrobot.eventbus.a(this);
        List list = cVar.f81391k;
        this.f81361q = list != null ? list.size() : 0;
        this.f81353i = new i(cVar.f81391k, cVar.f81388h, cVar.f81387g);
        this.f81356l = cVar.f81381a;
        this.f81357m = cVar.f81382b;
        this.f81358n = cVar.f81383c;
        this.f81359o = cVar.f81384d;
        this.f81355k = cVar.f81385e;
        this.f81360p = cVar.f81386f;
        this.f81354j = cVar.f81389i;
    }

    public boolean removeStickyEvent(Object obj) {
        synchronized (this.f81347c) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f81347c.get(cls))) {
                    return false;
                }
                this.f81347c.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

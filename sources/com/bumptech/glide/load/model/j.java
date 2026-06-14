package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f10925e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f10926f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f10929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f10930d;

    private static class a implements g {
        a() {
        }

        @Override // com.bumptech.glide.load.model.g
        @Nullable
        public g.a buildLoadData(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.model.g
        public boolean handles(@NonNull Object obj) {
            return false;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f10931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f10932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final w.g f10933c;

        public b(@NonNull Class<Object> cls, @NonNull Class<Object> cls2, @NonNull w.g gVar) {
            this.f10931a = cls;
            this.f10932b = cls2;
            this.f10933c = gVar;
        }

        public boolean handles(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return handles(cls) && this.f10932b.isAssignableFrom(cls2);
        }

        public boolean handles(@NonNull Class<?> cls) {
            return this.f10931a.isAssignableFrom(cls);
        }
    }

    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> i build(@NonNull List<g> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            return new i(list, pool);
        }
    }

    public j(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(pool, f10925e);
    }

    private void a(Class cls, Class cls2, w.g gVar, boolean z10) {
        b bVar = new b(cls, cls2, gVar);
        List list = this.f10927a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private g c(b bVar) {
        return (g) Preconditions.checkNotNull(bVar.f10933c.build(this));
    }

    private static g e() {
        return f10926f;
    }

    private w.g g(b bVar) {
        return bVar.f10933c;
    }

    synchronized void b(Class cls, Class cls2, w.g gVar) {
        a(cls, cls2, gVar, true);
    }

    @NonNull
    public synchronized <Model, Data> g build(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b bVar : this.f10927a) {
                if (this.f10929c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.handles(cls, cls2)) {
                    this.f10929c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f10929c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f10928b.build(arrayList, this.f10930d);
            }
            if (arrayList.size() == 1) {
                return (g) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return e();
        } catch (Throwable th) {
            this.f10929c.clear();
            throw th;
        }
    }

    synchronized List d(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f10927a) {
                if (!this.f10929c.contains(bVar) && bVar.handles(cls)) {
                    this.f10929c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f10929c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    synchronized List f(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f10927a) {
            if (!arrayList.contains(bVar.f10932b) && bVar.handles(cls)) {
                arrayList.add(bVar.f10932b);
            }
        }
        return arrayList;
    }

    synchronized void h(Class cls, Class cls2, w.g gVar) {
        a(cls, cls2, gVar, false);
    }

    synchronized List i(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f10927a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.handles(cls, cls2)) {
                it.remove();
                arrayList.add(g(bVar));
            }
        }
        return arrayList;
    }

    synchronized List j(Class cls, Class cls2, w.g gVar) {
        List listI;
        listI = i(cls, cls2);
        b(cls, cls2, gVar);
        return listI;
    }

    j(Pools.Pool pool, c cVar) {
        this.f10927a = new ArrayList();
        this.f10929c = new HashSet();
        this.f10930d = pool;
        this.f10928b = cVar;
    }
}

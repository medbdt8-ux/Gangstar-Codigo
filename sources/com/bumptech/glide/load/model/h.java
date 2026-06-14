package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f10912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10913b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f10914a = new HashMap();

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.h$a$a, reason: collision with other inner class name */
        private static class C0162a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f10915a;

            public C0162a(List<g> list) {
                this.f10915a = list;
            }
        }

        a() {
        }

        public void clear() {
            this.f10914a.clear();
        }

        @Nullable
        public <Model> List<g> get(Class<Model> cls) {
            C0162a c0162a = (C0162a) this.f10914a.get(cls);
            if (c0162a == null) {
                return null;
            }
            return c0162a.f10915a;
        }

        public <Model> void put(Class<Model> cls, List<g> list) {
            if (((C0162a) this.f10914a.put(cls, new C0162a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public h(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new j(pool));
    }

    private static Class a(Object obj) {
        return obj.getClass();
    }

    private synchronized List b(Class cls) {
        List<g> listUnmodifiableList;
        listUnmodifiableList = this.f10913b.get(cls);
        if (listUnmodifiableList == null) {
            listUnmodifiableList = Collections.unmodifiableList(this.f10912a.d(cls));
            this.f10913b.put(cls, listUnmodifiableList);
        }
        return listUnmodifiableList;
    }

    private void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((w.g) it.next()).teardown();
        }
    }

    public synchronized <Model, Data> void append(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        this.f10912a.b(cls, cls2, gVar);
        this.f10913b.clear();
    }

    public synchronized <Model, Data> g build(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f10912a.build(cls, cls2);
    }

    @NonNull
    public synchronized List<Class<?>> getDataClasses(@NonNull Class<?> cls) {
        return this.f10912a.f(cls);
    }

    @NonNull
    public <A> List<g> getModelLoaders(@NonNull A a10) {
        List listB = b(a(a10));
        if (listB.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10);
        }
        int size = listB.size();
        List<g> listEmptyList = Collections.emptyList();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = (g) listB.get(i10);
            if (gVar.handles(a10)) {
                if (z10) {
                    listEmptyList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                listEmptyList.add(gVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10, (List<g>) listB);
        }
        return listEmptyList;
    }

    public synchronized <Model, Data> void prepend(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        this.f10912a.h(cls, cls2, gVar);
        this.f10913b.clear();
    }

    public synchronized <Model, Data> void remove(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        c(this.f10912a.i(cls, cls2));
        this.f10913b.clear();
    }

    public synchronized <Model, Data> void replace(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        c(this.f10912a.j(cls, cls2, gVar));
        this.f10913b.clear();
    }

    private h(j jVar) {
        this.f10913b = new a();
        this.f10912a = jVar;
    }
}

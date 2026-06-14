package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f10917b;

    static class a implements com.bumptech.glide.load.data.d, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f10918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pools.Pool f10919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10920c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Priority f10921e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d.a f10922f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f10923g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f10924h;

        a(List list, Pools.Pool pool) {
            this.f10919b = pool;
            Preconditions.checkNotEmpty(list);
            this.f10918a = list;
            this.f10920c = 0;
        }

        private void a() {
            if (this.f10924h) {
                return;
            }
            if (this.f10920c < this.f10918a.size() - 1) {
                this.f10920c++;
                loadData(this.f10921e, this.f10922f);
            } else {
                Preconditions.checkNotNull(this.f10923g);
                this.f10922f.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.f10923g)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f10924h = true;
            Iterator it = this.f10918a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
            List list = this.f10923g;
            if (list != null) {
                this.f10919b.release(list);
            }
            this.f10923g = null;
            Iterator it = this.f10918a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cleanup();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return ((com.bumptech.glide.load.data.d) this.f10918a.get(0)).getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return ((com.bumptech.glide.load.data.d) this.f10918a.get(0)).getDataSource();
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            this.f10921e = priority;
            this.f10922f = aVar;
            this.f10923g = (List) this.f10919b.acquire();
            ((com.bumptech.glide.load.data.d) this.f10918a.get(this.f10920c)).loadData(priority, this);
            if (this.f10924h) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onDataReady(@Nullable Object obj) {
            if (obj != null) {
                this.f10922f.onDataReady(obj);
            } else {
                a();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onLoadFailed(@NonNull Exception exc) {
            ((List) Preconditions.checkNotNull(this.f10923g)).add(exc);
            a();
        }
    }

    i(List list, Pools.Pool pool) {
        this.f10916a = list;
        this.f10917b = pool;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar) {
        g.a aVarBuildLoadData;
        int size = this.f10916a.size();
        ArrayList arrayList = new ArrayList(size);
        s.b bVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = (g) this.f10916a.get(i12);
            if (gVar.handles(obj) && (aVarBuildLoadData = gVar.buildLoadData(obj, i10, i11, dVar)) != null) {
                bVar = aVarBuildLoadData.f10909a;
                arrayList.add(aVarBuildLoadData.f10911c);
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new g.a(bVar, new a(arrayList, this.f10917b));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Object obj) {
        Iterator it = this.f10916a.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).handles(obj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f10916a.toArray()) + '}';
    }
}

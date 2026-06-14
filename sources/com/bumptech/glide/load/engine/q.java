package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f10826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f10827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f10828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10829d;

    public q(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<g> list, Pools.Pool<List<Throwable>> pool) {
        this.f10826a = cls;
        this.f10827b = pool;
        this.f10828c = (List) Preconditions.checkNotEmpty(list);
        this.f10829d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s a(com.bumptech.glide.load.data.e eVar, s.d dVar, int i10, int i11, g.a aVar, List list) throws GlideException {
        int size = this.f10828c.size();
        s sVarDecode = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                sVarDecode = ((g) this.f10828c.get(i12)).decode(eVar, i10, i11, dVar, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (sVarDecode != null) {
                break;
            }
        }
        if (sVarDecode != null) {
            return sVarDecode;
        }
        throw new GlideException(this.f10829d, new ArrayList(list));
    }

    public Class<Object> getDataClass() {
        return this.f10826a;
    }

    public s load(com.bumptech.glide.load.data.e eVar, @NonNull s.d dVar, int i10, int i11, g.a aVar) throws GlideException {
        List list = (List) Preconditions.checkNotNull(this.f10827b.acquire());
        try {
            return a(eVar, dVar, i10, i11, aVar, list);
        } finally {
            this.f10827b.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f10828c.toArray()) + '}';
    }
}

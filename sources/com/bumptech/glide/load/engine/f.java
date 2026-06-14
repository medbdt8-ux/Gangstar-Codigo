package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10722a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f10723b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.b f10724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f10725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f10728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DecodeJob.e f10729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s.d f10730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f10731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f10732k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private s.b f10735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Priority f10736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h f10737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10739r;

    f() {
    }

    void a() {
        this.f10724c = null;
        this.f10725d = null;
        this.f10735n = null;
        this.f10728g = null;
        this.f10732k = null;
        this.f10730i = null;
        this.f10736o = null;
        this.f10731j = null;
        this.f10737p = null;
        this.f10722a.clear();
        this.f10733l = false;
        this.f10723b.clear();
        this.f10734m = false;
    }

    t.b b() {
        return this.f10724c.getArrayPool();
    }

    List c() {
        if (!this.f10734m) {
            this.f10734m = true;
            this.f10723b.clear();
            List listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                g.a aVar = (g.a) listG.get(i10);
                if (!this.f10723b.contains(aVar.f10909a)) {
                    this.f10723b.add(aVar.f10909a);
                }
                for (int i11 = 0; i11 < aVar.f10910b.size(); i11++) {
                    if (!this.f10723b.contains(aVar.f10910b.get(i11))) {
                        this.f10723b.add(aVar.f10910b.get(i11));
                    }
                }
            }
        }
        return this.f10723b;
    }

    com.bumptech.glide.load.engine.cache.a d() {
        return this.f10729h.getDiskCache();
    }

    h e() {
        return this.f10737p;
    }

    int f() {
        return this.f10727f;
    }

    List g() {
        if (!this.f10733l) {
            this.f10733l = true;
            this.f10722a.clear();
            List<com.bumptech.glide.load.model.g> modelLoaders = this.f10724c.getRegistry().getModelLoaders(this.f10725d);
            int size = modelLoaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                g.a aVarBuildLoadData = modelLoaders.get(i10).buildLoadData(this.f10725d, this.f10726e, this.f10727f, this.f10730i);
                if (aVarBuildLoadData != null) {
                    this.f10722a.add(aVarBuildLoadData);
                }
            }
        }
        return this.f10722a;
    }

    q h(Class cls) {
        return this.f10724c.getRegistry().getLoadPath(cls, this.f10728g, this.f10732k);
    }

    Class i() {
        return this.f10725d.getClass();
    }

    List j(File file) {
        return this.f10724c.getRegistry().getModelLoaders(file);
    }

    s.d k() {
        return this.f10730i;
    }

    Priority l() {
        return this.f10736o;
    }

    List m() {
        return this.f10724c.getRegistry().getRegisteredResourceClasses(this.f10725d.getClass(), this.f10728g, this.f10732k);
    }

    s.f n(s sVar) {
        return this.f10724c.getRegistry().getResultEncoder(sVar);
    }

    com.bumptech.glide.load.data.e o(Object obj) {
        return this.f10724c.getRegistry().getRewinder(obj);
    }

    s.b p() {
        return this.f10735n;
    }

    s.a q(Object obj) {
        return this.f10724c.getRegistry().getSourceEncoder(obj);
    }

    Class r() {
        return this.f10732k;
    }

    s.g s(Class cls) {
        s.g gVar = (s.g) this.f10731j.get(cls);
        if (gVar == null) {
            Iterator it = this.f10731j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    gVar = (s.g) entry.getValue();
                    break;
                }
            }
        }
        if (gVar != null) {
            return gVar;
        }
        if (!this.f10731j.isEmpty() || !this.f10738q) {
            return UnitTransformation.get();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f10726e;
    }

    boolean u(Class cls) {
        return h(cls) != null;
    }

    void v(com.bumptech.glide.b bVar, Object obj, s.b bVar2, int i10, int i11, h hVar, Class cls, Class cls2, Priority priority, s.d dVar, Map map, boolean z10, boolean z11, DecodeJob.e eVar) {
        this.f10724c = bVar;
        this.f10725d = obj;
        this.f10735n = bVar2;
        this.f10726e = i10;
        this.f10727f = i11;
        this.f10737p = hVar;
        this.f10728g = cls;
        this.f10729h = eVar;
        this.f10732k = cls2;
        this.f10736o = priority;
        this.f10730i = dVar;
        this.f10731j = map;
        this.f10738q = z10;
        this.f10739r = z11;
    }

    boolean w(s sVar) {
        return this.f10724c.getRegistry().isResourceEncoderAvailable(sVar);
    }

    boolean x() {
        return this.f10739r;
    }

    boolean y(s.b bVar) {
        List listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((g.a) listG.get(i10)).f10909a.equals(bVar)) {
                return true;
            }
        }
        return false;
    }
}

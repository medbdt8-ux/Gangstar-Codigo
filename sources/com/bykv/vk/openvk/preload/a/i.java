package com.bykv.vk.openvk.preload.a;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f11293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h> f11295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f11296d;

    static final class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }

    i(List<h> list, int i10, e eVar, d dVar) {
        this.f11295c = list;
        this.f11294b = i10;
        this.f11293a = eVar;
        this.f11296d = dVar;
    }

    private d c(Class cls) {
        d dVar = this.f11296d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.f11275a;
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object a(Object obj) throws Exception {
        d dVar = this.f11296d;
        if (dVar != null) {
            dVar.f11277c = obj;
            dVar.e();
        }
        if (this.f11294b >= this.f11295c.size()) {
            return obj;
        }
        h hVar = this.f11295c.get(this.f11294b);
        Class<? extends d> cls = hVar.f11287a;
        d dVar2 = (d) this.f11293a.a(cls);
        if (dVar2 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
        com.bykv.vk.openvk.preload.a.b.a aVarA = hVar.a();
        i iVar = new i(this.f11295c, this.f11294b + 1, this.f11293a, dVar2);
        dVar2.a(iVar, this.f11296d, obj, aVarA, hVar.b());
        dVar2.c();
        try {
            Object objA = dVar2.a(iVar, obj);
            dVar2.d();
            return objA;
        } catch (a e10) {
            dVar2.c(e10.getCause());
            throw e10;
        } catch (Throwable th) {
            dVar2.b(th);
            throw new a(th);
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object b(Class cls) {
        d dVarC = c(cls);
        if (dVarC != null) {
            return dVarC.f11277c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object a(Class cls) {
        d dVarC = c(cls);
        if (dVarC != null) {
            return dVarC.f11276b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }
}

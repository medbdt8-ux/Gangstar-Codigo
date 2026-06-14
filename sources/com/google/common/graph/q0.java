package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class q0 extends p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile transient a f27578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile transient a f27579d;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f27581b;

        a(Object obj, Object obj2) {
            this.f27580a = obj;
            this.f27581b = obj2;
        }
    }

    q0(Map map) {
        super(map);
    }

    private void k(a aVar) {
        this.f27579d = this.f27578c;
        this.f27578c = aVar;
    }

    private void l(Object obj, Object obj2) {
        k(new a(obj, obj2));
    }

    @Override // com.google.common.graph.p0
    void c() {
        super.c();
        this.f27578c = null;
        this.f27579d = null;
    }

    @Override // com.google.common.graph.p0
    Object e(Object obj) {
        Preconditions.checkNotNull(obj);
        Object objF = f(obj);
        if (objF != null) {
            return objF;
        }
        Object objG = g(obj);
        if (objG != null) {
            l(obj, objG);
        }
        return objG;
    }

    @Override // com.google.common.graph.p0
    Object f(Object obj) {
        Object objF = super.f(obj);
        if (objF != null) {
            return objF;
        }
        a aVar = this.f27578c;
        if (aVar != null && aVar.f27580a == obj) {
            return aVar.f27581b;
        }
        a aVar2 = this.f27579d;
        if (aVar2 == null || aVar2.f27580a != obj) {
            return null;
        }
        k(aVar2);
        return aVar2.f27581b;
    }
}

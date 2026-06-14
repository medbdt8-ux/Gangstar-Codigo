package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f14691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e0 f14692b;

    private static final class b extends e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class f14693c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static List f(Object obj, long j10) {
            return (List) y1.H(obj, j10);
        }

        private static List g(Object obj, long j10, int i10) {
            List list;
            List listF = f(obj, j10);
            if (listF.isEmpty()) {
                List c0Var = listF instanceof d0 ? new c0(i10) : ((listF instanceof b1) && (listF instanceof Internal.j)) ? ((Internal.j) listF).mutableCopyWithCapacity(i10) : new ArrayList(i10);
                y1.Z(obj, j10, c0Var);
                return c0Var;
            }
            if (f14693c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i10);
                arrayList.addAll(listF);
                y1.Z(obj, j10, arrayList);
                list = arrayList;
            } else {
                if (!(listF instanceof x1)) {
                    if (!(listF instanceof b1) || !(listF instanceof Internal.j)) {
                        return listF;
                    }
                    Internal.j jVar = (Internal.j) listF;
                    if (jVar.isModifiable()) {
                        return listF;
                    }
                    Internal.j jVarMutableCopyWithCapacity = jVar.mutableCopyWithCapacity(listF.size() + i10);
                    y1.Z(obj, j10, jVarMutableCopyWithCapacity);
                    return jVarMutableCopyWithCapacity;
                }
                c0 c0Var2 = new c0(listF.size() + i10);
                c0Var2.addAll((x1) listF);
                y1.Z(obj, j10, c0Var2);
                list = c0Var2;
            }
            return list;
        }

        @Override // com.explorestack.protobuf.e0
        void c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) y1.H(obj, j10);
            if (list instanceof d0) {
                objUnmodifiableList = ((d0) list).getUnmodifiableView();
            } else {
                if (f14693c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof b1) && (list instanceof Internal.j)) {
                    Internal.j jVar = (Internal.j) list;
                    if (jVar.isModifiable()) {
                        jVar.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            y1.Z(obj, j10, objUnmodifiableList);
        }

        @Override // com.explorestack.protobuf.e0
        void d(Object obj, Object obj2, long j10) {
            List listF = f(obj2, j10);
            List listG = g(obj, j10, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            y1.Z(obj, j10, listF);
        }

        @Override // com.explorestack.protobuf.e0
        List e(Object obj, long j10) {
            return g(obj, j10, 10);
        }
    }

    private static final class c extends e0 {
        private c() {
            super();
        }

        static Internal.j f(Object obj, long j10) {
            return (Internal.j) y1.H(obj, j10);
        }

        @Override // com.explorestack.protobuf.e0
        void c(Object obj, long j10) {
            f(obj, j10).makeImmutable();
        }

        @Override // com.explorestack.protobuf.e0
        void d(Object obj, Object obj2, long j10) {
            Internal.j jVarF = f(obj, j10);
            Internal.j jVarF2 = f(obj2, j10);
            int size = jVarF.size();
            int size2 = jVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!jVarF.isModifiable()) {
                    jVarF = jVarF.mutableCopyWithCapacity(size2 + size);
                }
                jVarF.addAll(jVarF2);
            }
            if (size > 0) {
                jVarF2 = jVarF;
            }
            y1.Z(obj, j10, jVarF2);
        }

        @Override // com.explorestack.protobuf.e0
        List e(Object obj, long j10) {
            Internal.j jVarF = f(obj, j10);
            if (jVarF.isModifiable()) {
                return jVarF;
            }
            int size = jVarF.size();
            Internal.j jVarMutableCopyWithCapacity = jVarF.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            y1.Z(obj, j10, jVarMutableCopyWithCapacity);
            return jVarMutableCopyWithCapacity;
        }
    }

    static {
        f14691a = new b();
        f14692b = new c();
    }

    static e0 a() {
        return f14691a;
    }

    static e0 b() {
        return f14692b;
    }

    abstract void c(Object obj, long j10);

    abstract void d(Object obj, Object obj2, long j10);

    abstract List e(Object obj, long j10);

    private e0() {
    }
}

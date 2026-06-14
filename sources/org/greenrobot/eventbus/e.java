package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f81398d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f81399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f81400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f81401c;

    private e(Object obj, j jVar) {
        this.f81399a = obj;
        this.f81400b = jVar;
    }

    static e a(j jVar, Object obj) {
        List list = f81398d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new e(obj, jVar);
                }
                e eVar = (e) list.remove(size - 1);
                eVar.f81399a = obj;
                eVar.f81400b = jVar;
                eVar.f81401c = null;
                return eVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(e eVar) {
        eVar.f81399a = null;
        eVar.f81400b = null;
        eVar.f81401c = null;
        List list = f81398d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

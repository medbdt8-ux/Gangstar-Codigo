package com.mbridge.msdk.foundation.same.directory;

import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile e f42518c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f42519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<a> f42520b = new ArrayList<>();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public File f42521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f42522b;

        public a(c cVar, File file) {
            this.f42522b = cVar;
            this.f42521a = file;
        }
    }

    private e(b bVar) {
        this.f42519a = bVar;
    }

    public static File a(c cVar) {
        try {
            if (b() == null || b().f42520b == null || b().f42520b.isEmpty()) {
                return null;
            }
            for (a aVar : b().f42520b) {
                if (aVar.f42522b.equals(cVar)) {
                    return aVar.f42521a;
                }
            }
            return null;
        } catch (Throwable th) {
            q0.b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static String b(c cVar) {
        File fileA = a(cVar);
        if (fileA != null) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public static synchronized e b() {
        try {
            if (f42518c == null && com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                t0.a(com.mbridge.msdk.foundation.controller.c.n().d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f42518c;
    }

    public static synchronized void a(b bVar) {
        if (f42518c == null) {
            f42518c = new e(bVar);
        }
    }

    public boolean a() {
        return a(this.f42519a.a());
    }

    private boolean a(com.mbridge.msdk.foundation.same.directory.a aVar) {
        String strB;
        com.mbridge.msdk.foundation.same.directory.a aVarC = aVar.c();
        if (aVarC == null) {
            strB = aVar.b();
        } else {
            File fileA = a(aVarC.d());
            if (fileA == null) {
                return false;
            }
            strB = fileA.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(strB);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f42520b.add(new a(aVar.d(), file));
        List<com.mbridge.msdk.foundation.same.directory.a> listA = aVar.a();
        if (listA != null) {
            Iterator<com.mbridge.msdk.foundation.same.directory.a> it = listA.iterator();
            while (it.hasNext()) {
                if (!a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}

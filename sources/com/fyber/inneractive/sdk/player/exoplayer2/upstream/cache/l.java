package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f17931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f17932b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f17934d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f17936f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f17933c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f17935e = new HashMap();

    public l(File file, j jVar) {
        this.f17931a = file;
        this.f17932b = jVar;
        this.f17934d = new i(file);
        ConditionVariable conditionVariable = new ConditionVariable();
        new k(this, conditionVariable).start();
        conditionVariable.block();
    }

    public final synchronized m a(String str, long j10) {
        m mVarA;
        m mVar;
        try {
            a aVar = this.f17936f;
            if (aVar != null) {
                throw aVar;
            }
            h hVar = (h) this.f17934d.f17920a.get(str);
            if (hVar == null) {
                mVar = new m(str, j10, -1L, -9223372036854775807L, null);
            } else {
                while (true) {
                    mVarA = hVar.a(j10);
                    if (!mVarA.f17913d || mVarA.f17914e.length() == mVarA.f17912c) {
                        break;
                    }
                    a();
                }
                mVar = mVarA;
            }
            if (!mVar.f17913d) {
                if (this.f17933c.containsKey(str)) {
                    return null;
                }
                this.f17933c.put(str, mVar);
                return mVar;
            }
            h hVar2 = (h) this.f17934d.f17920a.get(str);
            if (!hVar2.f17918c.remove(mVar)) {
                throw new IllegalStateException();
            }
            int i10 = hVar2.f17916a;
            if (!mVar.f17913d) {
                throw new IllegalStateException();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            File parentFile = mVar.f17914e.getParentFile();
            long j11 = mVar.f17911b;
            Pattern pattern = m.f17937g;
            File file = new File(parentFile, i10 + "." + j11 + "." + jCurrentTimeMillis + ".v3.exo");
            m mVar2 = new m(mVar.f17910a, mVar.f17911b, mVar.f17912c, jCurrentTimeMillis, file);
            if (!mVar.f17914e.renameTo(file)) {
                throw new a("Renaming of " + mVar.f17914e + " to " + file + " failed.");
            }
            hVar2.f17918c.add(mVar2);
            ArrayList arrayList = (ArrayList) this.f17935e.get(mVar.f17910a);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    j jVar = (j) arrayList.get(size);
                    jVar.f17927a.remove(mVar);
                    jVar.f17928b -= mVar.f17912c;
                    jVar.f17927a.add(mVar2);
                    jVar.f17928b += mVar2.f17912c;
                    jVar.a(this, 0L);
                }
            }
            j jVar2 = this.f17932b;
            jVar2.f17927a.remove(mVar);
            jVar2.f17928b -= mVar.f17912c;
            jVar2.f17927a.add(mVar2);
            jVar2.f17928b += mVar2.f17912c;
            jVar2.a(this, 0L);
            return mVar2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(m mVar) {
        if (mVar != this.f17933c.remove(mVar.f17910a)) {
            throw new IllegalStateException();
        }
        notifyAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.l r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.l.a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.l):void");
    }

    public final void a(m mVar) {
        i iVar = this.f17934d;
        String str = mVar.f17910a;
        h hVarA = (h) iVar.f17920a.get(str);
        if (hVarA == null) {
            hVarA = iVar.a(str, -1L);
        }
        hVarA.f17918c.add(mVar);
        ArrayList arrayList = (ArrayList) this.f17935e.get(mVar.f17910a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j jVar = (j) arrayList.get(size);
                jVar.f17927a.add(mVar);
                jVar.f17928b += mVar.f17912c;
                jVar.a(this, 0L);
            }
        }
        j jVar2 = this.f17932b;
        jVar2.f17927a.add(mVar);
        jVar2.f17928b += mVar.f17912c;
        jVar2.a(this, 0L);
    }

    public final void a(g gVar, boolean z10) throws Throwable {
        h hVar = (h) this.f17934d.f17920a.get(gVar.f17910a);
        if (hVar == null || !hVar.f17918c.remove(gVar)) {
            return;
        }
        gVar.f17914e.delete();
        if (z10 && hVar.f17918c.isEmpty()) {
            i iVar = this.f17934d;
            h hVar2 = (h) iVar.f17920a.remove(hVar.f17917b);
            if (hVar2 != null) {
                if (hVar2.f17918c.isEmpty()) {
                    iVar.f17921b.remove(hVar2.f17916a);
                    iVar.f17925f = true;
                } else {
                    throw new IllegalStateException();
                }
            }
            this.f17934d.b();
        }
        ArrayList arrayList = (ArrayList) this.f17935e.get(gVar.f17910a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j jVar = (j) arrayList.get(size);
                jVar.f17927a.remove(gVar);
                jVar.f17928b -= gVar.f17912c;
            }
        }
        j jVar2 = this.f17932b;
        jVar2.f17927a.remove(gVar);
        jVar2.f17928b -= gVar.f17912c;
    }

    public final void a() throws Throwable {
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f17934d.f17920a.values().iterator();
        while (it.hasNext()) {
            for (g gVar : ((h) it.next()).f17918c) {
                if (gVar.f17914e.length() != gVar.f17912c) {
                    linkedList.add(gVar);
                }
            }
        }
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            a((g) it2.next(), false);
        }
        this.f17934d.a();
        this.f17934d.b();
    }

    public final synchronized long a(String str) {
        h hVar;
        hVar = (h) this.f17934d.f17920a.get(str);
        return hVar == null ? -1L : hVar.f17919d;
    }
}

package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10685a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10686b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f10687a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10688b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f10689a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f10689a) {
                aVar = (a) this.f10689a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f10689a) {
                try {
                    if (this.f10689a.size() < 10) {
                        this.f10689a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = (a) this.f10685a.get(str);
                if (aVarA == null) {
                    aVarA = this.f10686b.a();
                    this.f10685a.put(str, aVarA);
                }
                aVarA.f10688b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f10687a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) Preconditions.checkNotNull(this.f10685a.get(str));
                int i10 = aVar.f10688b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f10688b);
                }
                int i11 = i10 - 1;
                aVar.f10688b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f10685a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f10686b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f10687a.unlock();
    }
}

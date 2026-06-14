package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f11437a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ReentrantLock f11438b = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileLock f11440d;

    private b(String str, FileLock fileLock) {
        this.f11439c = str;
        this.f11440d = fileLock;
    }

    public static b a(String str) throws Exception {
        f11438b.lock();
        try {
            FileLock fileLockA = FileLock.a(str);
            Map<String, Lock> map = f11437a;
            Lock reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            reentrantLock.lock();
            return new b(str, fileLockA);
        } catch (Exception e10) {
            f11438b.unlock();
            throw e10;
        }
    }

    public final void a() {
        try {
            this.f11440d.a();
            this.f11440d.b();
            Lock lock = f11437a.get(this.f11439c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f11438b.unlock();
        }
    }
}

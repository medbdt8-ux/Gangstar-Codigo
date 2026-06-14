package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f11503a;

    public static f a() {
        if (f11503a == null) {
            synchronized (f.class) {
                try {
                    if (f11503a == null) {
                        f11503a = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11503a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bykv.vk.openvk.preload.geckox.b.t().execute(runnable);
    }
}

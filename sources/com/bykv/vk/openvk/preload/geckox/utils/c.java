package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f11501a;

    public static c a() {
        if (f11501a == null) {
            synchronized (c.class) {
                try {
                    if (f11501a == null) {
                        f11501a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11501a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bykv.vk.openvk.preload.geckox.b.t().execute(runnable);
    }
}

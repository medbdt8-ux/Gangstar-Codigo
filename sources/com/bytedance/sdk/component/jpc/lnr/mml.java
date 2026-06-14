package com.bytedance.sdk.component.jpc.lnr;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class mml implements ThreadFactory {
    public static volatile boolean lnr;
    private final AtomicInteger mml = new AtomicInteger(1);
    protected final ThreadGroup qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    protected final String f12131ud;

    public mml(String str) {
        this.qdl = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.f12131ud = qdl(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (lnr) {
            return null;
        }
        Thread threadQdl = qdl(this.qdl, runnable, this.f12131ud + "_" + this.mml.getAndIncrement());
        if (threadQdl.isDaemon()) {
            threadQdl.setDaemon(false);
        }
        return threadQdl;
    }

    protected Thread qdl(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    public static String qdl(String str) {
        return "pag_".concat(String.valueOf(str));
    }
}

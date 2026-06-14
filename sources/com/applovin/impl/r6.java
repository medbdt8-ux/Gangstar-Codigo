package com.applovin.impl;

/* JADX INFO: loaded from: classes3.dex */
public class r6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f8883g;

    public r6(com.applovin.impl.sdk.k kVar, String str, Runnable runnable) {
        this(kVar, false, str, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8883g.run();
    }

    public r6(com.applovin.impl.sdk.k kVar, boolean z10, String str, Runnable runnable) {
        super("TaskRunnable:" + str, kVar, z10);
        this.f8883g = runnable;
    }
}

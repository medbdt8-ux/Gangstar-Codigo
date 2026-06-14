package com.fyber.inneractive.sdk.util;

import com.ironsource.N6;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f18826b;

    public q1(s1 s1Var, String str) {
        this.f18826b = s1Var;
        this.f18825a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18826b.f18837c.getSharedPreferences("fyber.ua", 0).edit().putString(N6.f35389d0, this.f18825a).apply();
    }
}

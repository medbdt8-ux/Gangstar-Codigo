package com.fyber.inneractive.sdk.web;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.fyber.inneractive.sdk.util.e f18880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.util.d f18881d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f18884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f18885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f18886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f18887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f18888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f18889l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f18879b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f18882e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18883f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f18878a = Executors.newSingleThreadExecutor(new com.fyber.inneractive.sdk.util.b());

    public e(i1 i1Var, String str, boolean z10, String str2, String str3, String str4) {
        this.f18889l = i1Var;
        this.f18884g = str;
        this.f18885h = z10;
        this.f18886i = str2;
        this.f18887j = str3;
        this.f18888k = str4;
    }

    public final Handler a() {
        if (this.f18879b == null) {
            synchronized (this.f18882e) {
                this.f18879b = new Handler(Looper.getMainLooper());
            }
        }
        return this.f18879b;
    }
}

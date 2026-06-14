package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f9462a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9463b = new Object();

    q() {
    }

    void a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f9463b) {
            try {
                if (b() <= 25) {
                    this.f9462a.offer(appLovinAdImpl);
                } else {
                    o.h("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    int b() {
        int size;
        synchronized (this.f9463b) {
            size = this.f9462a.size();
        }
        return size;
    }

    boolean c() {
        boolean z10;
        synchronized (this.f9463b) {
            z10 = b() == 0;
        }
        return z10;
    }

    AppLovinAdImpl d() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f9463b) {
            appLovinAdImpl = (AppLovinAdImpl) this.f9462a.peek();
        }
        return appLovinAdImpl;
    }

    void b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f9463b) {
            this.f9462a.remove(appLovinAdImpl);
        }
    }

    AppLovinAdImpl a() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f9463b) {
            try {
                appLovinAdImpl = !c() ? (AppLovinAdImpl) this.f9462a.poll() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinAdImpl;
    }
}

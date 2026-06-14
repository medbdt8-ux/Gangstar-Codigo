package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
public class R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35670a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IronSourceError f35671b = null;

    public void a(IronSourceError ironSourceError) {
        this.f35670a = false;
        this.f35671b = ironSourceError;
    }

    public boolean b() {
        return this.f35670a;
    }

    public void c() {
        this.f35670a = true;
        this.f35671b = null;
    }

    public String toString() {
        if (b()) {
            return "valid:" + this.f35670a;
        }
        return "valid:" + this.f35670a + ", IronSourceError:" + this.f35671b;
    }

    public IronSourceError a() {
        return this.f35671b;
    }
}

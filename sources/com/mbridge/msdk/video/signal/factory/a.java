package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.e;
import com.mbridge.msdk.video.signal.impl.h;
import com.mbridge.msdk.video.signal.j;

/* JADX INFO: loaded from: classes8.dex */
public class a implements IJSFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.video.signal.b f46962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected d f46963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected j f46964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected g f46965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected f f46966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected i f46967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected c f46968g;

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        if (this.f46962a == null) {
            this.f46962a = new com.mbridge.msdk.video.signal.impl.b();
        }
        return this.f46962a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public i getIJSRewardVideoV1() {
        if (this.f46967f == null) {
            this.f46967f = new com.mbridge.msdk.video.signal.impl.g();
        }
        return this.f46967f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSBTModule() {
        if (this.f46968g == null) {
            this.f46968g = new com.mbridge.msdk.video.signal.impl.c();
        }
        return this.f46968g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        if (this.f46963b == null) {
            this.f46963b = new com.mbridge.msdk.video.signal.impl.d();
        }
        return this.f46963b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSContainerModule() {
        if (this.f46966e == null) {
            this.f46966e = new e();
        }
        return this.f46966e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        if (this.f46965d == null) {
            this.f46965d = new com.mbridge.msdk.video.signal.impl.f();
        }
        return this.f46965d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public j getJSVideoModule() {
        if (this.f46964c == null) {
            this.f46964c = new h();
        }
        return this.f46964c;
    }
}

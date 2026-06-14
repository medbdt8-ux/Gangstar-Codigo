package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class MetadataBackendRegistry_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20799b;

    public MetadataBackendRegistry_Factory(gc.a aVar, gc.a aVar2) {
        this.f20798a = aVar;
        this.f20799b = aVar2;
    }

    public static MetadataBackendRegistry_Factory create(gc.a aVar, gc.a aVar2) {
        return new MetadataBackendRegistry_Factory(aVar, aVar2);
    }

    public static e newInstance(Context context, Object obj) {
        return new e(context, (d) obj);
    }

    @Override // b2.a, gc.a
    public e get() {
        return newInstance((Context) this.f20798a.get(), this.f20799b.get());
    }
}

package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class CreationContextFactory_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20797c;

    public CreationContextFactory_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3) {
        this.f20795a = aVar;
        this.f20796b = aVar2;
        this.f20797c = aVar3;
    }

    public static CreationContextFactory_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3) {
        return new CreationContextFactory_Factory(aVar, aVar2, aVar3);
    }

    public static d newInstance(Context context, h2.a aVar, h2.a aVar2) {
        return new d(context, aVar, aVar2);
    }

    @Override // b2.a, gc.a
    public d get() {
        return newInstance((Context) this.f20795a.get(), (h2.a) this.f20796b.get(), (h2.a) this.f20797c.get());
    }
}

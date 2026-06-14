package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class SchemaManager_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20943c;

    public SchemaManager_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3) {
        this.f20941a = aVar;
        this.f20942b = aVar2;
        this.f20943c = aVar3;
    }

    public static SchemaManager_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3) {
        return new SchemaManager_Factory(aVar, aVar2, aVar3);
    }

    public static o0 newInstance(Context context, String str, int i10) {
        return new o0(context, str, i10);
    }

    @Override // b2.a, gc.a
    public o0 get() {
        return newInstance((Context) this.f20941a.get(), (String) this.f20942b.get(), ((Integer) this.f20943c.get()).intValue());
    }
}

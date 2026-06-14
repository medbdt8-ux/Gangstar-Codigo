package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.a f20811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h2.a f20812c;

    d(Context context, h2.a aVar, h2.a aVar2) {
        this.f20810a = context;
        this.f20811b = aVar;
        this.f20812c = aVar2;
    }

    CreationContext a(String str) {
        return CreationContext.create(this.f20810a, this.f20811b, this.f20812c, str);
    }
}

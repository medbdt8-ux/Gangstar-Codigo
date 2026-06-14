package com.tapjoy.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53273a;

    public c0(Object obj, Object obj2, ReferenceQueue referenceQueue) {
        super(obj2, referenceQueue);
        this.f53273a = obj;
    }
}

package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class EventStoreModule_PackageNameFactory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20933a;

    public EventStoreModule_PackageNameFactory(gc.a aVar) {
        this.f20933a = aVar;
    }

    public static EventStoreModule_PackageNameFactory create(gc.a aVar) {
        return new EventStoreModule_PackageNameFactory(aVar);
    }

    public static String packageName(Context context) {
        return (String) Preconditions.checkNotNullFromProvides(d.b(context));
    }

    @Override // b2.a, gc.a
    public String get() {
        return packageName((Context) this.f20933a.get());
    }
}

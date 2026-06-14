package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class EventStoreModule_StoreConfigFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_StoreConfigFactory f20935a = new EventStoreModule_StoreConfigFactory();
    }

    public static EventStoreModule_StoreConfigFactory create() {
        return a.f20935a;
    }

    public static c storeConfig() {
        return (c) Preconditions.checkNotNullFromProvides(d.d());
    }

    @Override // b2.a, gc.a
    public c get() {
        return storeConfig();
    }
}

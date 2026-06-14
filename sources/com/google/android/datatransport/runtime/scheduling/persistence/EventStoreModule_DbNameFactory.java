package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class EventStoreModule_DbNameFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_DbNameFactory f20932a = new EventStoreModule_DbNameFactory();
    }

    public static EventStoreModule_DbNameFactory create() {
        return a.f20932a;
    }

    public static String dbName() {
        return (String) Preconditions.checkNotNullFromProvides(d.a());
    }

    @Override // b2.a, gc.a
    public String get() {
        return dbName();
    }
}

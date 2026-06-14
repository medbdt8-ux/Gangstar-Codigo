package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes5.dex */
public final class EventStoreModule_SchemaVersionFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_SchemaVersionFactory f20934a = new EventStoreModule_SchemaVersionFactory();
    }

    public static EventStoreModule_SchemaVersionFactory create() {
        return a.f20934a;
    }

    public static int schemaVersion() {
        return d.c();
    }

    @Override // b2.a, gc.a
    public Integer get() {
        return Integer.valueOf(schemaVersion());
    }
}

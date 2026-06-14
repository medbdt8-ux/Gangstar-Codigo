package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* JADX INFO: loaded from: classes5.dex */
final class b extends PersistedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TransportContext f20955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventInternal f20956c;

    b(long j10, TransportContext transportContext, EventInternal eventInternal) {
        this.f20954a = j10;
        if (transportContext == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f20955b = transportContext;
        if (eventInternal == null) {
            throw new NullPointerException("Null event");
        }
        this.f20956c = eventInternal;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedEvent)) {
            return false;
        }
        PersistedEvent persistedEvent = (PersistedEvent) obj;
        return this.f20954a == persistedEvent.getId() && this.f20955b.equals(persistedEvent.getTransportContext()) && this.f20956c.equals(persistedEvent.getEvent());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public EventInternal getEvent() {
        return this.f20956c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public long getId() {
        return this.f20954a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    public TransportContext getTransportContext() {
        return this.f20955b;
    }

    public int hashCode() {
        long j10 = this.f20954a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f20955b.hashCode()) * 1000003) ^ this.f20956c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f20954a + ", transportContext=" + this.f20955b + ", event=" + this.f20956c + "}";
    }
}

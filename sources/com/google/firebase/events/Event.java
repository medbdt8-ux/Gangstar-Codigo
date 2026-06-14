package com.google.firebase.events;

import com.google.firebase.components.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class Event<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f29680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f29681b;

    public Event(Class<T> cls, T t10) {
        this.f29680a = (Class) Preconditions.checkNotNull(cls);
        this.f29681b = Preconditions.checkNotNull(t10);
    }

    public T getPayload() {
        return (T) this.f29681b;
    }

    public Class<T> getType() {
        return this.f29680a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f29680a, this.f29681b);
    }
}

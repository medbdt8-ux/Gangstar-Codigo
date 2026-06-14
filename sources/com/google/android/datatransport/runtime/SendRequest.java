package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.runtime.c;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
abstract class SendRequest {

    public static abstract class a {
        abstract a a(Encoding encoding);

        abstract a b(Event event);

        public abstract SendRequest build();

        abstract a c(y1.a aVar);

        public <T> a setEvent(Event<T> event, Encoding encoding, y1.a aVar) {
            b(event);
            a(encoding);
            c(aVar);
            return this;
        }

        public abstract a setTransportContext(TransportContext transportContext);

        public abstract a setTransportName(String str);
    }

    SendRequest() {
    }

    public static a builder() {
        return new c.b();
    }

    abstract Event a();

    abstract y1.a b();

    public abstract Encoding getEncoding();

    public byte[] getPayload() {
        return (byte[]) b().apply(a().getPayload());
    }

    public abstract TransportContext getTransportContext();

    public abstract String getTransportName();
}

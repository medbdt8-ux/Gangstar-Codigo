package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.runtime.SendRequest;

/* JADX INFO: loaded from: classes5.dex */
final class c extends SendRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransportContext f20818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Event f20820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y1.a f20821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Encoding f20822e;

    static final class b extends SendRequest.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TransportContext f20823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Event f20825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private y1.a f20826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Encoding f20827e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        SendRequest.a a(Encoding encoding) {
            if (encoding == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f20827e = encoding;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        SendRequest.a b(Event event) {
            if (event == null) {
                throw new NullPointerException("Null event");
            }
            this.f20825c = event;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        public SendRequest build() {
            String str = "";
            if (this.f20823a == null) {
                str = " transportContext";
            }
            if (this.f20824b == null) {
                str = str + " transportName";
            }
            if (this.f20825c == null) {
                str = str + " event";
            }
            if (this.f20826d == null) {
                str = str + " transformer";
            }
            if (this.f20827e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f20823a, this.f20824b, this.f20825c, this.f20826d, this.f20827e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        SendRequest.a c(y1.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f20826d = aVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        public SendRequest.a setTransportContext(TransportContext transportContext) {
            if (transportContext == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f20823a = transportContext;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.a
        public SendRequest.a setTransportName(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f20824b = str;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    Event a() {
        return this.f20820c;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    y1.a b() {
        return this.f20821d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendRequest)) {
            return false;
        }
        SendRequest sendRequest = (SendRequest) obj;
        return this.f20818a.equals(sendRequest.getTransportContext()) && this.f20819b.equals(sendRequest.getTransportName()) && this.f20820c.equals(sendRequest.a()) && this.f20821d.equals(sendRequest.b()) && this.f20822e.equals(sendRequest.getEncoding());
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public Encoding getEncoding() {
        return this.f20822e;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public TransportContext getTransportContext() {
        return this.f20818a;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public String getTransportName() {
        return this.f20819b;
    }

    public int hashCode() {
        return ((((((((this.f20818a.hashCode() ^ 1000003) * 1000003) ^ this.f20819b.hashCode()) * 1000003) ^ this.f20820c.hashCode()) * 1000003) ^ this.f20821d.hashCode()) * 1000003) ^ this.f20822e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f20818a + ", transportName=" + this.f20819b + ", event=" + this.f20820c + ", transformer=" + this.f20821d + ", encoding=" + this.f20822e + "}";
    }

    private c(TransportContext transportContext, String str, Event event, y1.a aVar, Encoding encoding) {
        this.f20818a = transportContext;
        this.f20819b = str;
        this.f20820c = event;
        this.f20821d = aVar;
        this.f20822e = encoding;
    }
}

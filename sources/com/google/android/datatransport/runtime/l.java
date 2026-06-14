package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;

/* JADX INFO: loaded from: classes5.dex */
final class l implements y1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransportContext f20886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Encoding f20888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y1.a f20889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f20890e;

    l(TransportContext transportContext, String str, Encoding encoding, y1.a aVar, m mVar) {
        this.f20886a = transportContext;
        this.f20887b = str;
        this.f20888c = encoding;
        this.f20889d = aVar;
        this.f20890e = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Exception exc) {
    }

    TransportContext b() {
        return this.f20886a;
    }

    @Override // y1.b
    public void schedule(Event<Object> event, y1.d dVar) {
        this.f20890e.send(SendRequest.builder().setTransportContext(this.f20886a).b(event).setTransportName(this.f20887b).c(this.f20889d).a(this.f20888c).build(), dVar);
    }

    @Override // y1.b
    public void send(Event<Object> event) {
        schedule(event, new y1.d() { // from class: com.google.android.datatransport.runtime.k
            @Override // y1.d
            public final void onSchedule(Exception exc) {
                l.c(exc);
            }
        });
    }
}

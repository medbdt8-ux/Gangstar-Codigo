package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class j implements y1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f20883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TransportContext f20884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f20885c;

    j(Set set, TransportContext transportContext, m mVar) {
        this.f20883a = set;
        this.f20884b = transportContext;
        this.f20885c = mVar;
    }

    @Override // y1.c
    public <T> y1.b getTransport(String str, Class<T> cls, y1.a aVar) {
        return getTransport(str, cls, Encoding.of("proto"), aVar);
    }

    @Override // y1.c
    public <T> y1.b getTransport(String str, Class<T> cls, Encoding encoding, y1.a aVar) {
        if (this.f20883a.contains(encoding)) {
            return new l(this.f20884b, str, encoding, aVar, this.f20885c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", encoding, this.f20883a));
    }
}

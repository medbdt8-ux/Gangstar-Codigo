package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.EventContext;
import com.google.android.datatransport.runtime.EventInternal;
import e2.o;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class TransportRuntime implements m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile n f20738e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.a f20739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.a f20740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d2.d f20741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f20742d;

    TransportRuntime(h2.a aVar, h2.a aVar2, d2.d dVar, o oVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.c cVar) {
        this.f20739a = aVar;
        this.f20740b = aVar2;
        this.f20741c = dVar;
        this.f20742d = oVar;
        cVar.ensureContextsScheduled();
    }

    private EventInternal a(SendRequest sendRequest) {
        EventInternal.a code = EventInternal.builder().setEventMillis(this.f20739a.getTime()).setUptimeMillis(this.f20740b.getTime()).setTransportName(sendRequest.getTransportName()).setEncodedPayload(new g(sendRequest.getEncoding(), sendRequest.getPayload())).setCode(sendRequest.a().getCode());
        if (sendRequest.a().getProductData() != null && sendRequest.a().getProductData().getProductId() != null) {
            code.setProductId(sendRequest.a().getProductData().getProductId());
        }
        if (sendRequest.a().getEventContext() != null) {
            EventContext eventContext = sendRequest.a().getEventContext();
            if (eventContext.getPseudonymousId() != null) {
                code.setPseudonymousId(eventContext.getPseudonymousId());
            }
            if (eventContext.getExperimentIdsClear() != null) {
                code.setExperimentIdsClear(eventContext.getExperimentIdsClear());
            }
            if (eventContext.getExperimentIdsEncrypted() != null) {
                code.setExperimentIdsEncrypted(eventContext.getExperimentIdsEncrypted());
            }
        }
        return code.build();
    }

    private static Set b(e eVar) {
        return eVar instanceof f ? Collections.unmodifiableSet(((f) eVar).getSupportedEncodings()) : Collections.singleton(Encoding.of("proto"));
    }

    public static TransportRuntime getInstance() {
        n nVar = f20738e;
        if (nVar != null) {
            return nVar.h();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void initialize(Context context) {
        if (f20738e == null) {
            synchronized (TransportRuntime.class) {
                try {
                    if (f20738e == null) {
                        f20738e = DaggerTransportRuntimeComponent.builder().setApplicationContext(context).build();
                    }
                } finally {
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o getUploader() {
        return this.f20742d;
    }

    @Deprecated
    public y1.c newFactory(String str) {
        return new j(b(null), TransportContext.builder().setBackendName(str).build(), this);
    }

    @Override // com.google.android.datatransport.runtime.m
    public void send(SendRequest sendRequest, y1.d dVar) {
        this.f20741c.schedule(sendRequest.getTransportContext().withPriority(sendRequest.a().getPriority()), a(sendRequest), dVar);
    }

    public y1.c newFactory(e eVar) {
        return new j(b(eVar), TransportContext.builder().setBackendName(eVar.getName()).setExtras(eVar.getExtras()).build(), this);
    }
}

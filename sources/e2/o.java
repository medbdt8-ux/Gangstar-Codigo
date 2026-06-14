package e2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import g2.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1.b f54439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2.b f54440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f54441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f54442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g2.a f54443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h2.a f54444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h2.a f54445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f2.a f54446i;

    public o(Context context, z1.b bVar, f2.b bVar2, r rVar, Executor executor, g2.a aVar, h2.a aVar2, h2.a aVar3, f2.a aVar4) {
        this.f54438a = context;
        this.f54439b = bVar;
        this.f54440c = bVar2;
        this.f54441d = rVar;
        this.f54442e = executor;
        this.f54443f = aVar;
        this.f54444g = aVar2;
        this.f54445h = aVar3;
        this.f54446i = aVar4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean k(TransportContext transportContext) {
        return Boolean.valueOf(this.f54440c.hasPendingEventsFor(transportContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable l(TransportContext transportContext) {
        return this.f54440c.loadBatch(transportContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m(Iterable iterable, TransportContext transportContext, long j10) {
        this.f54440c.recordFailure(iterable);
        this.f54440c.recordNextCallTime(transportContext, this.f54444g.getTime() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable) {
        this.f54440c.recordSuccess(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o() {
        this.f54446i.resetClientMetrics();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            this.f54446i.recordLogEventDropped(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(TransportContext transportContext, long j10) {
        this.f54440c.recordNextCallTime(transportContext, this.f54444g.getTime() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(TransportContext transportContext, int i10) {
        this.f54441d.schedule(transportContext, i10 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(final TransportContext transportContext, final int i10, Runnable runnable) {
        try {
            try {
                g2.a aVar = this.f54443f;
                final f2.b bVar = this.f54440c;
                Objects.requireNonNull(bVar);
                aVar.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.n
                    @Override // g2.a.InterfaceC0772a
                    public final Object execute() {
                        return Integer.valueOf(bVar.cleanUp());
                    }
                });
                if (j()) {
                    logAndUpdateState(transportContext, i10);
                } else {
                    this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.e
                        @Override // g2.a.InterfaceC0772a
                        public final Object execute() {
                            return this.f54417a.r(transportContext, i10);
                        }
                    });
                }
            } catch (SynchronizationException unused) {
                this.f54441d.schedule(transportContext, i10 + 1);
            }
            runnable.run();
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    @VisibleForTesting
    public EventInternal createMetricsEvent(z1.c cVar) {
        g2.a aVar = this.f54443f;
        final f2.a aVar2 = this.f54446i;
        Objects.requireNonNull(aVar2);
        return cVar.decorate(EventInternal.builder().setEventMillis(this.f54444g.getTime()).setUptimeMillis(this.f54445h.getTime()).setTransportName("GDT_CLIENT_METRICS").setEncodedPayload(new com.google.android.datatransport.runtime.g(Encoding.of("proto"), ((ClientMetrics) aVar.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.f
            @Override // g2.a.InterfaceC0772a
            public final Object execute() {
                return aVar2.loadClientMetrics();
            }
        })).toByteArray())).build());
    }

    boolean j() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f54438a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public BackendResponse logAndUpdateState(final TransportContext transportContext, int i10) {
        BackendResponse backendResponseSend;
        z1.c cVar = this.f54439b.get(transportContext.getBackendName());
        long jMax = 0;
        BackendResponse backendResponseOk = BackendResponse.ok(0L);
        while (true) {
            final long j10 = jMax;
            while (((Boolean) this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.g
                @Override // g2.a.InterfaceC0772a
                public final Object execute() {
                    return this.f54421a.k(transportContext);
                }
            })).booleanValue()) {
                final Iterable iterable = (Iterable) this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.h
                    @Override // g2.a.InterfaceC0772a
                    public final Object execute() {
                        return this.f54423a.l(transportContext);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return backendResponseOk;
                }
                if (cVar == null) {
                    Logging.d("Uploader", "Unknown backend for %s, deleting event batch for it...", transportContext);
                    backendResponseSend = BackendResponse.fatalError();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((PersistedEvent) it.next()).getEvent());
                    }
                    if (transportContext.shouldUploadClientHealthMetrics()) {
                        arrayList.add(createMetricsEvent(cVar));
                    }
                    backendResponseSend = cVar.send(BackendRequest.builder().setEvents(arrayList).setExtras(transportContext.getExtras()).build());
                }
                backendResponseOk = backendResponseSend;
                if (backendResponseOk.getStatus() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.i
                        @Override // g2.a.InterfaceC0772a
                        public final Object execute() {
                            return this.f54425a.m(iterable, transportContext, j10);
                        }
                    });
                    this.f54441d.schedule(transportContext, i10 + 1, true);
                    return backendResponseOk;
                }
                this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.j
                    @Override // g2.a.InterfaceC0772a
                    public final Object execute() {
                        return this.f54429a.n(iterable);
                    }
                });
                if (backendResponseOk.getStatus() == BackendResponse.Status.OK) {
                    jMax = Math.max(j10, backendResponseOk.getNextRequestWaitMillis());
                    if (transportContext.shouldUploadClientHealthMetrics()) {
                        this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.k
                            @Override // g2.a.InterfaceC0772a
                            public final Object execute() {
                                return this.f54431a.o();
                            }
                        });
                    }
                } else if (backendResponseOk.getStatus() == BackendResponse.Status.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String transportName = ((PersistedEvent) it2.next()).getEvent().getTransportName();
                        if (map.containsKey(transportName)) {
                            map.put(transportName, Integer.valueOf(((Integer) map.get(transportName)).intValue() + 1));
                        } else {
                            map.put(transportName, 1);
                        }
                    }
                    this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.l
                        @Override // g2.a.InterfaceC0772a
                        public final Object execute() {
                            return this.f54432a.p(map);
                        }
                    });
                }
            }
            this.f54443f.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.m
                @Override // g2.a.InterfaceC0772a
                public final Object execute() {
                    return this.f54434a.q(transportContext, j10);
                }
            });
            return backendResponseOk;
        }
    }

    public void upload(final TransportContext transportContext, final int i10, final Runnable runnable) {
        this.f54442e.execute(new Runnable() { // from class: e2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54413a.s(transportContext, i10, runnable);
            }
        });
    }
}

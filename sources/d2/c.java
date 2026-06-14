package d2;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import e2.r;
import g2.a;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class c implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f54216f = Logger.getLogger(TransportRuntime.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f54217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f54218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1.b f54219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f2.b f54220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g2.a f54221e;

    public c(Executor executor, z1.b bVar, r rVar, f2.b bVar2, g2.a aVar) {
        this.f54218b = executor;
        this.f54219c = bVar;
        this.f54217a = rVar;
        this.f54220d = bVar2;
        this.f54221e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object c(TransportContext transportContext, EventInternal eventInternal) {
        this.f54220d.persist(transportContext, eventInternal);
        this.f54217a.schedule(transportContext, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final TransportContext transportContext, y1.d dVar, EventInternal eventInternal) {
        try {
            z1.c cVar = this.f54219c.get(transportContext.getBackendName());
            if (cVar == null) {
                String str = String.format("Transport backend '%s' is not registered", transportContext.getBackendName());
                f54216f.warning(str);
                dVar.onSchedule(new IllegalArgumentException(str));
            } else {
                final EventInternal eventInternalDecorate = cVar.decorate(eventInternal);
                this.f54221e.runCriticalSection(new a.InterfaceC0772a() { // from class: d2.b
                    @Override // g2.a.InterfaceC0772a
                    public final Object execute() {
                        return this.f54213a.c(transportContext, eventInternalDecorate);
                    }
                });
                dVar.onSchedule(null);
            }
        } catch (Exception e10) {
            f54216f.warning("Error scheduling event " + e10.getMessage());
            dVar.onSchedule(e10);
        }
    }

    @Override // d2.d
    public void schedule(final TransportContext transportContext, final EventInternal eventInternal, final y1.d dVar) {
        this.f54218b.execute(new Runnable() { // from class: d2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54209a.d(transportContext, dVar, eventInternal);
            }
        });
    }
}

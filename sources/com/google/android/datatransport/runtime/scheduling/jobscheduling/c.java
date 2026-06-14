package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import e2.r;
import g2.a;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f20928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.b f20929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f20930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2.a f20931d;

    c(Executor executor, f2.b bVar, r rVar, g2.a aVar) {
        this.f20928a = executor;
        this.f20929b = bVar;
        this.f20930c = rVar;
        this.f20931d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object c() {
        Iterator<TransportContext> it = this.f20929b.loadActiveContexts().iterator();
        while (it.hasNext()) {
            this.f20930c.schedule(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f20931d.runCriticalSection(new a.InterfaceC0772a() { // from class: e2.q
            @Override // g2.a.InterfaceC0772a
            public final Object execute() {
                return this.f54448a.c();
            }
        });
    }

    public void ensureContextsScheduled() {
        this.f20928a.execute(new Runnable() { // from class: e2.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f54447a.d();
            }
        });
    }
}

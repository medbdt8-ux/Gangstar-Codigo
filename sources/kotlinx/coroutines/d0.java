package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.EventLoopImplBase;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d0 extends EventLoop {
    protected abstract Thread h();

    protected void i(long j10, EventLoopImplBase.c cVar) {
        t.f79139k.schedule(j10, cVar);
    }

    protected final void k() {
        Thread threadH = h();
        if (Thread.currentThread() != threadH) {
            a aVar = AbstractTimeSourceKt.f78370a;
            if (aVar != null) {
                aVar.unpark(threadH);
            } else {
                LockSupport.unpark(threadH);
            }
        }
    }
}

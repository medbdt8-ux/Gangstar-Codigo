package p4;

import com.helpshift.log.HSLogger;
import com.helpshift.user.s;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f81556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f81557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f81558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f81559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81561f;

    public f(c cVar, s sVar, b bVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f81556a = cVar;
        this.f81559d = sVar;
        this.f81558c = bVar;
        this.f81557b = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        c(this.f81556a.execute("sdkx_polling", this.f81559d.getHashForActiveUser(), true));
    }

    private void c(int i10) {
        if (this.f81561f || !this.f81559d.shouldPoll() || i10 == -1) {
            HSLogger.d("PolerCntlr", "Stopping poller, shouldPoll is false or STOP_POLLING received.");
            return;
        }
        this.f81558c.b(this.f81559d.getPollingBaseInterval(), this.f81559d.getPollingMaxInterval());
        int iA = this.f81558c.a(i10);
        if (iA == -1) {
            HSLogger.d("PolerCntlr", "Stopping poller, request failed");
            return;
        }
        HSLogger.d("PolerCntlr", "Scheduling next poll with interval: " + iA);
        try {
            this.f81557b.schedule(new t4.f(new Runnable() { // from class: p4.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81555a.b();
                }
            }), iA, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            HSLogger.e("PolerCntlr", "Error in scheduling next poll", e10);
        }
    }

    void d() {
        this.f81561f = false;
        if (this.f81560e) {
            return;
        }
        c(0);
        this.f81560e = true;
    }

    void e() {
        this.f81561f = true;
        this.f81560e = false;
        this.f81558c.c();
        try {
            this.f81557b.getQueue().clear();
        } catch (Exception e10) {
            HSLogger.e("PolerCntlr", "Error in clearing the polling queue.", e10);
        }
    }
}

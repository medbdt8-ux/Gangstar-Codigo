package p4;

import com.helpshift.log.HSLogger;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f81563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f81564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f81565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81568f;

    public h(d dVar, long j10, String str, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f81563a = scheduledThreadPoolExecutor;
        this.f81564b = j10;
        this.f81565c = dVar;
        this.f81568f = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (this.f81565c.execute()) {
            c();
        } else {
            this.f81566d = false;
            this.f81567e = true;
        }
    }

    private void c() {
        if (this.f81567e) {
            HSLogger.d("SimplePoller", "Stop signalled, stopping poller: " + this.f81568f);
            return;
        }
        HSLogger.d("SimplePoller", "Scheduling next poll: " + this.f81568f);
        try {
            this.f81563a.schedule(new t4.f(new Runnable() { // from class: p4.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81562a.b();
                }
            }), this.f81564b, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            HSLogger.e("SimplePoller", "Error in scheduling next poll: " + this.f81568f, e10);
        }
    }

    public void start() {
        this.f81567e = false;
        if (this.f81566d) {
            HSLogger.d("SimplePoller", "Poller already running, skipping start again: " + this.f81568f);
            return;
        }
        HSLogger.d("SimplePoller", "Starting poller: " + this.f81568f);
        c();
        this.f81566d = true;
    }

    public void stop() {
        HSLogger.d("SimplePoller", "Stopping poller: " + this.f81568f);
        this.f81567e = true;
        this.f81566d = false;
        try {
            this.f81563a.getQueue().clear();
        } catch (Exception e10) {
            HSLogger.e("SimplePoller", "Error in clearing the polling queue.", e10);
        }
    }
}

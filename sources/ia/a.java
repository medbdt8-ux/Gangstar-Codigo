package ia;

import androidx.annotation.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f55341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55342d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f55343a = new ScheduledThreadPoolExecutor(f55342d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f55344b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    private class RunnableC0785a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f55345a;

        public RunnableC0785a(@NonNull Runnable runnable) {
            this.f55345a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b(this.f55345a);
            this.f55345a.run();
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f55341c = iAvailableProcessors;
        f55342d = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Future b(Runnable runnable) {
        try {
            return (Future) this.f55344b.remove(runnable);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // ia.c
    public void cancel(@NonNull b bVar) {
        try {
            bVar.setCancel(true);
            Future futureB = b(bVar);
            if (futureB == null) {
                return;
            }
            futureB.cancel(false);
        } catch (Throwable unused) {
        }
    }

    @Override // ia.c
    public void execute(@NonNull Runnable runnable) {
        try {
            this.f55343a.execute(runnable);
        } catch (Throwable unused) {
        }
    }

    @Override // ia.c
    public /* bridge */ /* synthetic */ void schedule(@NonNull b bVar, long j10) {
        super.schedule(bVar, j10);
    }

    @Override // ia.c
    public void schedule(@NonNull b bVar, long j10, @NonNull TimeUnit timeUnit) {
        try {
            bVar.setCancel(false);
            this.f55344b.put(bVar, this.f55343a.schedule(new RunnableC0785a(bVar), j10, timeUnit));
        } catch (Throwable unused) {
        }
    }
}

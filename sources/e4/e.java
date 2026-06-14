package e4;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f54464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f54465d = new Object();

    public e(b bVar, b bVar2, b bVar3) {
        this.f54462a = bVar;
        this.f54463b = bVar2;
        this.f54464c = bVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Runnable runnable) {
        this.f54464c.submit(runnable);
    }

    public void awaitForSyncExecution() {
        runSync(new Runnable() { // from class: e4.d
            @Override // java.lang.Runnable
            public final void run() {
                e.c();
            }
        });
    }

    public b getNetworkService() {
        return this.f54462a;
    }

    public void runOnUIThread(final Runnable runnable) {
        this.f54463b.submit(new Runnable() { // from class: e4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f54460a.d(runnable);
            }
        });
    }

    public void runSerial(Runnable runnable) {
        this.f54463b.submit(runnable);
    }

    public void runSync(Runnable runnable) {
        h hVar = new h(runnable);
        synchronized (this.f54465d) {
            runSerial(hVar);
            hVar.waitForCompletion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
    }
}

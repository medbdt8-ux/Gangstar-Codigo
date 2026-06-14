package androidx.work.impl.background.systemalarm;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DelayMetCommandHandler f4556a;

    public /* synthetic */ b(DelayMetCommandHandler delayMetCommandHandler) {
        this.f4556a = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4556a.startWork();
    }
}

package androidx.work.impl.background.systemalarm;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DelayMetCommandHandler f4555a;

    public /* synthetic */ a(DelayMetCommandHandler delayMetCommandHandler) {
        this.f4555a = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4555a.stopWork();
    }
}

package t4;

import com.helpshift.log.HSLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4.e f82603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f82604b = new AtomicBoolean(false);

    protected c(e4.e eVar) {
        this.f82603a = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i10, Object obj) {
        HSLogger.d("ConsumeOnceListener", "Executing consume of event in callback: " + i10);
        consume(obj);
    }

    public abstract void consume(Object obj);

    public void emit(final Object obj) {
        final int iHashCode = hashCode();
        if (!this.f82604b.get()) {
            this.f82604b.set(true);
            this.f82603a.runOnUIThread(new Runnable() { // from class: t4.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82600a.b(iHashCode, obj);
                }
            });
        } else {
            HSLogger.d("ConsumeOnceListener", "Skipping consume of event in callback: " + iHashCode);
        }
    }
}

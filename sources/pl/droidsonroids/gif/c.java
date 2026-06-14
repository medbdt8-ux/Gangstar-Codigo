package pl.droidsonroids.gif;

import android.os.SystemClock;
import io.odeeo.internal.o2.i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class c extends i {
    public c(a aVar) {
        super(aVar);
    }

    @Override // io.odeeo.internal.o2.i
    public void doWork() {
        a aVar = this.f73628a;
        long jA = aVar.f81631h.a(aVar.f81630g);
        if (jA >= 0) {
            this.f73628a.f81627c = SystemClock.uptimeMillis() + jA;
            if (this.f73628a.isVisible() && this.f73628a.f81626b) {
                a aVar2 = this.f73628a;
                if (!aVar2.f81636m) {
                    aVar2.f81625a.remove(this);
                    a aVar3 = this.f73628a;
                    aVar3.f81640q = aVar3.f81625a.schedule(this, jA, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f73628a.f81632i.isEmpty() && this.f73628a.getCurrentFrameIndex() == this.f73628a.f81631h.k() - 1) {
                a aVar4 = this.f73628a;
                aVar4.f81637n.sendEmptyMessageAtTime(aVar4.getCurrentLoop(), this.f73628a.f81627c);
            }
        } else {
            a aVar5 = this.f73628a;
            aVar5.f81627c = Long.MIN_VALUE;
            aVar5.f81626b = false;
        }
        if (!this.f73628a.isVisible() || this.f73628a.f81637n.hasMessages(-1)) {
            return;
        }
        this.f73628a.f81637n.sendEmptyMessageAtTime(-1, 0L);
    }
}

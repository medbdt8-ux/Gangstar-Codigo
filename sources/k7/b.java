package k7;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f77430a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f77431b;

    a a(View view, io.bidmachine.core.e eVar, p pVar) {
        return new o(view, eVar, pVar);
    }

    public void startTracking(@NonNull View view, @NonNull io.bidmachine.core.e eVar, @NonNull p pVar) {
        synchronized (this.f77430a) {
            stopTracking();
            a aVarA = a(view, eVar, pVar);
            this.f77431b = aVarA;
            aVarA.start();
        }
    }

    public void stopTracking() {
        synchronized (this.f77430a) {
            try {
                a aVar = this.f77431b;
                if (aVar != null) {
                    aVar.stop();
                    this.f77431b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package e4;

import android.os.Handler;
import android.os.Looper;
import com.helpshift.log.HSLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class f implements b {
    @Override // e4.b
    public AtomicBoolean submit(Runnable runnable) {
        try {
            t4.f fVar = new t4.f(runnable);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                fVar.run();
            } else {
                new Handler(Looper.getMainLooper()).post(fVar);
            }
            return fVar.f82608b;
        } catch (Exception e10) {
            HSLogger.e("HSUIThreader", "Error executing task in UI threader", e10);
            return new AtomicBoolean(false);
        }
    }
}

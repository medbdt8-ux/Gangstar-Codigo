package s1;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import r1.k;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {
    public f(k kVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAConfigManager iAConfigManager;
        int i10 = 0;
        while (true) {
            iAConfigManager = IAConfigManager.O;
            if (!iAConfigManager.f15254y.f18835a.get() || iAConfigManager.f15254y.f18838d.compareAndSet(true, true) || i10 >= 100) {
                break;
            }
            IAlog.a("UserAgentProvider | waiting on user agent", new Object[0]);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            i10++;
        }
        if (iAConfigManager.f15254y.a().isEmpty()) {
            return;
        }
        IAlog.a("UserAgentAvailable", new Object[0]);
        throw null;
    }
}

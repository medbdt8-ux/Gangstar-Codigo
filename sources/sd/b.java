package sd;

import android.os.Looper;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.d;
import org.greenrobot.eventbus.g;

/* JADX INFO: loaded from: classes10.dex */
public class b implements rd.a {
    @Override // rd.a
    public g createPoster(EventBus eventBus) {
        return new d(eventBus, Looper.getMainLooper(), 10);
    }

    @Override // rd.a
    public boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}

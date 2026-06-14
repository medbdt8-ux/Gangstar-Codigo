package rd;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.g;

/* JADX INFO: loaded from: classes10.dex */
public interface a {
    g createPoster(EventBus eventBus);

    boolean isMainThread();
}

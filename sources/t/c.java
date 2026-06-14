package t;

import com.bumptech.glide.util.Util;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f82546a = Util.createQueue(20);

    c() {
    }

    abstract l a();

    l b() {
        l lVar = (l) this.f82546a.poll();
        return lVar == null ? a() : lVar;
    }

    public void offer(l lVar) {
        if (this.f82546a.size() < 20) {
            this.f82546a.offer(lVar);
        }
    }
}

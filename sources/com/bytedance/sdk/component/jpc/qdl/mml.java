package com.bytedance.sdk.component.jpc.qdl;

import com.bytedance.sdk.component.jpc.qdl.lnr;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class mml<T extends lnr> {
    private int qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private BlockingQueue<T> f12144ud = new LinkedBlockingQueue();

    private mml(int i10) {
        this.qdl = i10;
    }

    public static mml qdl(int i10) {
        return new mml(i10);
    }

    public T qdl() {
        return this.f12144ud.poll();
    }

    public boolean qdl(T t10) {
        if (t10 == null) {
            return false;
        }
        t10.qdl();
        if (this.f12144ud.size() >= this.qdl) {
            return false;
        }
        return this.f12144ud.offer(t10);
    }
}

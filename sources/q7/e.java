package q7;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes9.dex */
public abstract class e extends q7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f81929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f81930c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81931e;

    public interface a {
        void releaseOutputBuffer(e eVar);
    }

    @Override // q7.a
    @CallSuper
    public void clear() {
        super.clear();
        this.f81929b = 0L;
        this.f81930c = 0;
        this.f81931e = false;
    }

    public abstract void release();
}

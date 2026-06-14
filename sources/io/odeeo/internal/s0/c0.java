package io.odeeo.internal.s0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class c0 implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("messagePool")
    public static final List<b> f74860b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f74861a;

    public static final class b implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Message f74862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public c0 f74863b;

        public b() {
        }

        public final void a() {
            this.f74862a = null;
            this.f74863b = null;
            c0.b(this);
        }

        @Override // io.odeeo.internal.s0.n.a
        public n getTarget() {
            return (n) io.odeeo.internal.s0.a.checkNotNull(this.f74863b);
        }

        public boolean sendAtFrontOfQueue(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) io.odeeo.internal.s0.a.checkNotNull(this.f74862a));
            a();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // io.odeeo.internal.s0.n.a
        public void sendToTarget() {
            ((Message) io.odeeo.internal.s0.a.checkNotNull(this.f74862a)).sendToTarget();
            a();
        }

        public b setMessage(Message message, c0 c0Var) {
            this.f74862a = message;
            this.f74863b = c0Var;
            return this;
        }
    }

    public c0(Handler handler) {
        this.f74861a = handler;
    }

    public static void b(b bVar) {
        List<b> list = f74860b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.odeeo.internal.s0.n
    public Looper getLooper() {
        return this.f74861a.getLooper();
    }

    @Override // io.odeeo.internal.s0.n
    public boolean hasMessages(int i10) {
        return this.f74861a.hasMessages(i10);
    }

    @Override // io.odeeo.internal.s0.n
    public n.a obtainMessage(int i10) {
        return a().setMessage(this.f74861a.obtainMessage(i10), this);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean post(Runnable runnable) {
        return this.f74861a.post(runnable);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f74861a.postAtFrontOfQueue(runnable);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean postDelayed(Runnable runnable, long j10) {
        return this.f74861a.postDelayed(runnable, j10);
    }

    @Override // io.odeeo.internal.s0.n
    public void removeCallbacksAndMessages(@Nullable Object obj) {
        this.f74861a.removeCallbacksAndMessages(obj);
    }

    @Override // io.odeeo.internal.s0.n
    public void removeMessages(int i10) {
        this.f74861a.removeMessages(i10);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean sendEmptyMessage(int i10) {
        return this.f74861a.sendEmptyMessage(i10);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean sendEmptyMessageAtTime(int i10, long j10) {
        return this.f74861a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean sendEmptyMessageDelayed(int i10, int i11) {
        return this.f74861a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // io.odeeo.internal.s0.n
    public boolean sendMessageAtFrontOfQueue(n.a aVar) {
        return ((b) aVar).sendAtFrontOfQueue(this.f74861a);
    }

    public static b a() {
        b bVar;
        List<b> list = f74860b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // io.odeeo.internal.s0.n
    public n.a obtainMessage(int i10, @Nullable Object obj) {
        return a().setMessage(this.f74861a.obtainMessage(i10, obj), this);
    }

    @Override // io.odeeo.internal.s0.n
    public n.a obtainMessage(int i10, int i11, int i12) {
        return a().setMessage(this.f74861a.obtainMessage(i10, i11, i12), this);
    }

    @Override // io.odeeo.internal.s0.n
    public n.a obtainMessage(int i10, int i11, int i12, @Nullable Object obj) {
        return a().setMessage(this.f74861a.obtainMessage(i10, i11, i12, obj), this);
    }
}

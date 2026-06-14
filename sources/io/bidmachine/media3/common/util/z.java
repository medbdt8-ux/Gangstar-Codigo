package io.bidmachine.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class z implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f58141b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f58142a;

    private static final class b implements l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f58143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z f58144b;

        private b() {
        }

        private void a() {
            this.f58143a = null;
            this.f58144b = null;
            z.c(this);
        }

        @Override // io.bidmachine.media3.common.util.l.a
        public l getTarget() {
            return (l) Assertions.checkNotNull(this.f58144b);
        }

        public boolean sendAtFrontOfQueue(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) Assertions.checkNotNull(this.f58143a));
            a();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // io.bidmachine.media3.common.util.l.a
        public void sendToTarget() {
            ((Message) Assertions.checkNotNull(this.f58143a)).sendToTarget();
            a();
        }

        public b setMessage(Message message, z zVar) {
            this.f58143a = message;
            this.f58144b = zVar;
            return this;
        }
    }

    public z(Handler handler) {
        this.f58142a = handler;
    }

    private static b b() {
        b bVar;
        List list = f58141b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(b bVar) {
        List list = f58141b;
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

    @Override // io.bidmachine.media3.common.util.l
    public Looper getLooper() {
        return this.f58142a.getLooper();
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean hasMessages(int i10) {
        Assertions.checkArgument(i10 != 0);
        return this.f58142a.hasMessages(i10);
    }

    @Override // io.bidmachine.media3.common.util.l
    public l.a obtainMessage(int i10) {
        return b().setMessage(this.f58142a.obtainMessage(i10), this);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean post(Runnable runnable) {
        return this.f58142a.post(runnable);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f58142a.postAtFrontOfQueue(runnable);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean postDelayed(Runnable runnable, long j10) {
        return this.f58142a.postDelayed(runnable, j10);
    }

    @Override // io.bidmachine.media3.common.util.l
    public void removeCallbacksAndMessages(@Nullable Object obj) {
        this.f58142a.removeCallbacksAndMessages(obj);
    }

    @Override // io.bidmachine.media3.common.util.l
    public void removeMessages(int i10) {
        Assertions.checkArgument(i10 != 0);
        this.f58142a.removeMessages(i10);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean sendEmptyMessage(int i10) {
        return this.f58142a.sendEmptyMessage(i10);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean sendEmptyMessageAtTime(int i10, long j10) {
        return this.f58142a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean sendEmptyMessageDelayed(int i10, int i11) {
        return this.f58142a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // io.bidmachine.media3.common.util.l
    public boolean sendMessageAtFrontOfQueue(l.a aVar) {
        return ((b) aVar).sendAtFrontOfQueue(this.f58142a);
    }

    @Override // io.bidmachine.media3.common.util.l
    public l.a obtainMessage(int i10, @Nullable Object obj) {
        return b().setMessage(this.f58142a.obtainMessage(i10, obj), this);
    }

    @Override // io.bidmachine.media3.common.util.l
    public l.a obtainMessage(int i10, int i11, int i12) {
        return b().setMessage(this.f58142a.obtainMessage(i10, i11, i12), this);
    }

    @Override // io.bidmachine.media3.common.util.l
    public l.a obtainMessage(int i10, int i11, int i12, @Nullable Object obj) {
        return b().setMessage(this.f58142a.obtainMessage(i10, i11, i12, obj), this);
    }
}

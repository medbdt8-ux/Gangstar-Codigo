package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class w implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f25372b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f25373a;

    private static final class b implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f25374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w f25375b;

        private b() {
        }

        private void a() {
            this.f25374a = null;
            this.f25375b = null;
            w.c(this);
        }

        @Override // com.google.android.exoplayer2.util.i.a
        public i getTarget() {
            return (i) Assertions.checkNotNull(this.f25375b);
        }

        public boolean sendAtFrontOfQueue(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) Assertions.checkNotNull(this.f25374a));
            a();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // com.google.android.exoplayer2.util.i.a
        public void sendToTarget() {
            ((Message) Assertions.checkNotNull(this.f25374a)).sendToTarget();
            a();
        }

        public b setMessage(Message message, w wVar) {
            this.f25374a = message;
            this.f25375b = wVar;
            return this;
        }
    }

    public w(Handler handler) {
        this.f25373a = handler;
    }

    private static b b() {
        b bVar;
        List list = f25372b;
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
        List list = f25372b;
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

    @Override // com.google.android.exoplayer2.util.i
    public Looper getLooper() {
        return this.f25373a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean hasMessages(int i10) {
        return this.f25373a.hasMessages(i10);
    }

    @Override // com.google.android.exoplayer2.util.i
    public i.a obtainMessage(int i10) {
        return b().setMessage(this.f25373a.obtainMessage(i10), this);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean post(Runnable runnable) {
        return this.f25373a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f25373a.postAtFrontOfQueue(runnable);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean postDelayed(Runnable runnable, long j10) {
        return this.f25373a.postDelayed(runnable, j10);
    }

    @Override // com.google.android.exoplayer2.util.i
    public void removeCallbacksAndMessages(@Nullable Object obj) {
        this.f25373a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.i
    public void removeMessages(int i10) {
        this.f25373a.removeMessages(i10);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean sendEmptyMessage(int i10) {
        return this.f25373a.sendEmptyMessage(i10);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean sendEmptyMessageAtTime(int i10, long j10) {
        return this.f25373a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean sendEmptyMessageDelayed(int i10, int i11) {
        return this.f25373a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // com.google.android.exoplayer2.util.i
    public boolean sendMessageAtFrontOfQueue(i.a aVar) {
        return ((b) aVar).sendAtFrontOfQueue(this.f25373a);
    }

    @Override // com.google.android.exoplayer2.util.i
    public i.a obtainMessage(int i10, @Nullable Object obj) {
        return b().setMessage(this.f25373a.obtainMessage(i10, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.i
    public i.a obtainMessage(int i10, int i11, int i12) {
        return b().setMessage(this.f25373a.obtainMessage(i10, i11, i12), this);
    }

    @Override // com.google.android.exoplayer2.util.i
    public i.a obtainMessage(int i10, int i11, int i12, @Nullable Object obj) {
        return b().setMessage(this.f25373a.obtainMessage(i10, i11, i12, obj), this);
    }
}

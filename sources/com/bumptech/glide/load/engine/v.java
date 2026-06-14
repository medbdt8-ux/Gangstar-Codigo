package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10855b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((s) message.obj).recycle();
            return true;
        }
    }

    v() {
    }

    synchronized void a(s sVar, boolean z10) {
        try {
            if (this.f10854a || z10) {
                this.f10855b.obtainMessage(1, sVar).sendToTarget();
            } else {
                this.f10854a = true;
                sVar.recycle();
                this.f10854a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

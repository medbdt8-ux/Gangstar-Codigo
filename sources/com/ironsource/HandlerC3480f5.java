package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;

/* JADX INFO: renamed from: com.ironsource.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class HandlerC3480f5 extends Handler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f37125b = "DownloadHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Lc f37126a;

    public HandlerC3480f5(Looper looper) {
        super(looper);
    }

    public void a(Lc lc2) {
        if (lc2 == null) {
            throw new IllegalArgumentException();
        }
        this.f37126a = lc2;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Lc lc2 = this.f37126a;
        if (lc2 == null) {
            Logger.i(f37125b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i10 = message.what;
            if (i10 == 1016) {
                lc2.a((C3823z8) message.obj);
            } else {
                this.f37126a.a((C3823z8) message.obj, new C3687r8(i10, Zf.a(i10)));
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            Logger.i(f37125b, "handleMessage | Got exception: " + th.getMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public void a() {
        this.f37126a = null;
    }
}

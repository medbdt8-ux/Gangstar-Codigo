package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class W5 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, Lc> f35957a;

    public W5(Looper looper) {
        super(looper);
        this.f35957a = new ConcurrentHashMap<>();
    }

    private boolean a(int i10) {
        return i10 == 1016 || i10 == 1015;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            C3823z8 c3823z8 = (C3823z8) message.obj;
            String path = c3823z8.getPath();
            Lc lc2 = this.f35957a.get(path);
            if (lc2 == null) {
                return;
            }
            if (a(message.what)) {
                lc2.a(c3823z8);
            } else {
                int i10 = message.what;
                lc2.a(c3823z8, new C3687r8(i10, Zf.a(i10)));
            }
            this.f35957a.remove(path);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    void a(String str, Lc lc2) {
        if (str == null || lc2 == null) {
            return;
        }
        this.f35957a.put(str, lc2);
    }
}

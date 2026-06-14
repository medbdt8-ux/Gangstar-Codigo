package com.ironsource;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

/* JADX INFO: renamed from: com.ironsource.if, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
class Cif implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f37412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3446d5 f37413b;

    Cif(C3446d5 c3446d5, Handler handler) {
        this.f37413b = c3446d5;
        this.f37412a = handler;
    }

    Z5 a(C3446d5 c3446d5, String str, long j10) {
        return new Z5(c3446d5, str, j10);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        C3823z8 c3823z8 = new C3823z8(this.f37413b.b().getParent(), this.f37413b.b().getName());
        Message messageA = a();
        messageA.obj = c3823z8;
        String strA = a(c3823z8.getParent());
        if (strA == null) {
            messageA.what = 1020;
            this.f37412a.sendMessage(messageA);
        } else {
            C3463e5 c3463e5Call = a(new C3446d5(c3823z8, this.f37413b.e(), this.f37413b.a(), this.f37413b.c(), this.f37413b.f(), this.f37413b.d()), strA, 3L).call();
            messageA.what = c3463e5Call.b() == 200 ? 1016 : c3463e5Call.b();
            this.f37412a.sendMessage(messageA);
        }
    }

    Message a() {
        return new Message();
    }

    String a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }
}

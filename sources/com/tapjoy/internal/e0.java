package com.tapjoy.internal;

import androidx.browser.trusted.sharing.ShareTarget;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f53286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f53287b;

    public e0(g0 g0Var, HashMap map) {
        this.f53287b = g0Var;
        this.f53286a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        super.run();
        d2 d2Var = this.f53287b.f53313e;
        String url = this.f53287b.f53309a + this.f53287b.f53311c;
        HashMap map = this.f53286a;
        d2Var.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        d2.a(url, "", null, ShareTarget.ENCODING_TYPE_URL_ENCODED, d2.a(map));
    }
}

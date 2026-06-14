package com.tapjoy.internal;

import androidx.browser.trusted.sharing.ShareTarget;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f53295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f53296b;

    public f0(g0 g0Var, HashMap map) {
        this.f53296b = g0Var;
        this.f53295a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        d2 d2Var = this.f53296b.f53313e;
        String url = this.f53296b.f53309a + this.f53296b.f53312d;
        HashMap map = this.f53295a;
        d2Var.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        d2.a(url, "", null, ShareTarget.ENCODING_TYPE_URL_ENCODED, d2.a(map));
    }
}

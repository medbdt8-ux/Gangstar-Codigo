package com.tapjoy.internal;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f53370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f53371b;

    public m0() {
        f1 purchase = new f1();
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        this.f53370a = null;
        this.f53371b = purchase;
        this.f53370a = Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime()));
    }
}

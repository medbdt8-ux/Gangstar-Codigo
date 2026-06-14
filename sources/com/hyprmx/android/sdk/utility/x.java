package com.hyprmx.android.sdk.utility;

import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f32296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f32297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f32298d;

    public x(com.hyprmx.android.sdk.core.js.a jsEngine, kotlinx.coroutines.s coroutineScope) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f32295a = jsEngine;
        this.f32296b = coroutineScope;
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRNativeTimer", this);
        this.f32297c = new HashMap();
        this.f32298d = new HashMap();
    }

    @Override // com.hyprmx.android.sdk.utility.y
    public final void startNativeTimer(String id2, long j10, String callback) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HyprMXLog.d("startNativeTimer(" + id2 + ", " + j10 + ')');
        this.f32298d.put(id2, callback);
        this.f32297c.put(id2, BuildersKt__Builders_commonKt.launch$default(this.f32296b, null, null, new w(j10, this, id2, null), 3, null));
    }

    @Override // com.hyprmx.android.sdk.utility.y
    public final void stopTimer(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        HyprMXLog.d("stopTimer(" + id2 + ')');
        Job job = (Job) this.f32297c.get(id2);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f32297c.put(id2, null);
    }

    @Override // com.hyprmx.android.sdk.utility.y
    public final void updateTimer(String id2, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        HyprMXLog.d("updateTimer(" + id2 + ", " + j10 + ')');
        Job job = (Job) this.f32297c.get(id2);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f32297c.put(id2, BuildersKt__Builders_commonKt.launch$default(this.f32296b, null, null, new w(j10, this, id2, null), 3, null));
    }
}

package com.hyprmx.android.sdk.audio;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f31547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f31548c;

    public l(Context applicationContext, d sharedAM, com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(sharedAM, "sharedAM");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f31546a = applicationContext;
        this.f31547b = sharedAM;
        new c(jsEngine, this);
        this.f31548c = kotlin.g.lazy(new k(this));
    }

    @Override // com.hyprmx.android.sdk.audio.d
    public final void a(m volume) {
        Intrinsics.checkNotNullParameter(volume, "volume");
        this.f31547b.a(volume);
    }
}

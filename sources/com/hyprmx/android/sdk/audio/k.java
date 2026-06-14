package com.hyprmx.android.sdk.audio;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f31545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f31545a = lVar;
    }

    @Override // oc.a
    public final Object invoke() {
        l lVar = this.f31545a;
        return new j(lVar, lVar.f31546a, new Handler(Looper.getMainLooper()));
    }
}

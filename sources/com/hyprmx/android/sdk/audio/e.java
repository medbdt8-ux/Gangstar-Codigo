package com.hyprmx.android.sdk.audio;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f31538a;

    public e(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f31538a = jsEngine;
    }

    @Override // com.hyprmx.android.sdk.audio.d
    public final void a(m volume) {
        float f10;
        Intrinsics.checkNotNullParameter(volume, "volume");
        com.hyprmx.android.sdk.core.js.a aVar = this.f31538a;
        StringBuilder sb2 = new StringBuilder("HYPRAudioStatusManager.onVolumeChange(");
        Intrinsics.checkNotNullParameter(volume, "<this>");
        try {
            f10 = volume.f31549a / (volume.f31550b - volume.f31551c);
        } catch (ArithmeticException unused) {
            f10 = 0.0f;
        }
        sb2.append(f10);
        sb2.append(");");
        ((com.hyprmx.android.sdk.core.js.c) aVar).a(sb2.toString());
    }
}

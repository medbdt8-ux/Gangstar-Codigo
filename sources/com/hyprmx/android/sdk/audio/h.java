package com.hyprmx.android.sdk.audio;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements a, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f31539a;

    public h(com.hyprmx.android.sdk.core.js.a jsEngine, s scope) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31539a = scope;
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRAudioEventPublisherNative", this);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31539a.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.audio.a
    public final void onAudioEnd() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new f(null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.audio.a
    public final void onAudioStart() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new g(null), 3, null);
    }
}

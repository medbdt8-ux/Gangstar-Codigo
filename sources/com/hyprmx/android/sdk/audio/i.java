package com.hyprmx.android.sdk.audio;

import android.media.AudioManager;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31540a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f31540a = jVar;
    }

    @Override // oc.a
    public final Object invoke() {
        Object systemService = ContextCompat.getSystemService(this.f31540a.f31541a, AudioManager.class);
        Intrinsics.checkNotNull(systemService);
        return (AudioManager) systemService;
    }
}

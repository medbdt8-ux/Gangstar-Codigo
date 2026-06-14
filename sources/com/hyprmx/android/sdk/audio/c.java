package com.hyprmx.android.sdk.audio;

import android.provider.Settings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f31537a;

    public c(com.hyprmx.android.sdk.core.js.a jsEngine, l audioManager) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        this.f31537a = audioManager;
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRNativeAudioListener", this);
    }

    @Override // com.hyprmx.android.sdk.audio.b
    public final String getAudioCategory() {
        ((j) this.f31537a.f31548c.getValue()).getClass();
        return "STREAM_MUSIC";
    }

    @Override // com.hyprmx.android.sdk.audio.b
    public final boolean getIsMuted() {
        ((j) this.f31537a.f31548c.getValue()).getClass();
        return false;
    }

    @Override // com.hyprmx.android.sdk.audio.b
    public final double getVolume() {
        j jVar = (j) this.f31537a.f31548c.getValue();
        return ((double) j.a(jVar.a())) / ((double) j.b(jVar.a()));
    }

    @Override // com.hyprmx.android.sdk.audio.b
    public final void setActive(boolean z10, long j10) {
        l lVar = this.f31537a;
        if (z10) {
            lVar.f31546a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, (j) lVar.f31548c.getValue());
        } else {
            lVar.f31546a.getContentResolver().unregisterContentObserver((j) lVar.f31548c.getValue());
        }
    }

    @Override // com.hyprmx.android.sdk.audio.b
    public final String startAudioSession() {
        this.f31537a.getClass();
        return null;
    }
}

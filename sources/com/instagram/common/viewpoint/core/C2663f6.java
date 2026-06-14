package com.instagram.common.viewpoint.core;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2663f6 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C15403r A00;

    public C2663f6(C15403r c15403r) {
        this.A00 = c15403r;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i10) {
        new Handler(Looper.getMainLooper()).post(new C1775Dl(this, i10));
    }
}

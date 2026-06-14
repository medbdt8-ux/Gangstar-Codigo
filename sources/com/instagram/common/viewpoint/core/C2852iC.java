package com.instagram.common.viewpoint.core;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2852iC implements InterfaceC2058Ol {
    public final SharedPreferences.Editor A00;

    public C2852iC(SharedPreferences.Editor editor) {
        this.A00 = editor;
    }

    public final C2852iC A00(String str, long j10) {
        this.A00.putLong(str, j10);
        return this;
    }

    public final C2852iC A01(String str, String str2) {
        this.A00.putString(str, str2);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}

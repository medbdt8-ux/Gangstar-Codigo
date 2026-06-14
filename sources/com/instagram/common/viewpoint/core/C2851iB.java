package com.instagram.common.viewpoint.core;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2851iB implements InterfaceC2059Om {
    public final SharedPreferences A00;

    public C2851iB(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2059Om
    public final C2852iC A6I() {
        return new C2852iC(this.A00.edit());
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2059Om
    public final long A8Q(String str, long j10) {
        return this.A00.getLong(str, j10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2059Om
    public final String A9E(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}

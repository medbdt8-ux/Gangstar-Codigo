package com.fyber.inneractive.sdk.player.exoplayer2.mediacodec;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17675b;

    public e(boolean z10, String str) {
        this.f17674a = str;
        this.f17675b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != e.class) {
            return false;
        }
        e eVar = (e) obj;
        return TextUtils.equals(this.f17674a, eVar.f17674a) && this.f17675b == eVar.f17675b;
    }

    public final int hashCode() {
        String str = this.f17674a;
        return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f17675b ? 1231 : 1237);
    }
}

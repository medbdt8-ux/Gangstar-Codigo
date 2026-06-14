package com.hyprmx.android.sdk.audio;

/* JADX INFO: loaded from: classes7.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31551c;

    public /* synthetic */ m(int i10, int i11) {
        this(i10, i11, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f31549a == mVar.f31549a && this.f31550b == mVar.f31550b && this.f31551c == mVar.f31551c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31551c) + ((Integer.hashCode(this.f31550b) + (Integer.hashCode(this.f31549a) * 31)) * 31);
    }

    public final String toString() {
        return "Volume(currentVolume=" + this.f31549a + ", maxVolumeLevel=" + this.f31550b + ", minVolumeLevel=" + this.f31551c + ')';
    }

    public m(int i10, int i11, int i12) {
        this.f31549a = i10;
        this.f31550b = i11;
        this.f31551c = i12;
    }
}

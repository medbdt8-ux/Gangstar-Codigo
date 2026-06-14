package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i3 f22958b = new i3(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22959a;

    public i3(boolean z10) {
        this.f22959a = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i3.class == obj.getClass() && this.f22959a == ((i3) obj).f22959a;
    }

    public int hashCode() {
        return !this.f22959a ? 1 : 0;
    }
}

package com.google.firebase.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class InternalTokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f29821a;

    @KeepForSdk
    public InternalTokenResult(@Nullable String str) {
        this.f29821a = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof InternalTokenResult) {
            return Objects.equal(this.f29821a, ((InternalTokenResult) obj).f29821a);
        }
        return false;
    }

    @Nullable
    @KeepForSdk
    public String getToken() {
        return this.f29821a;
    }

    public int hashCode() {
        return Objects.hashCode(this.f29821a);
    }

    @NonNull
    public String toString() {
        return Objects.toStringHelper(this).add("token", this.f29821a).toString();
    }
}

package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Encoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20495a;

    private Encoding(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f20495a = str;
    }

    public static Encoding of(@NonNull String str) {
        return new Encoding(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Encoding) {
            return this.f20495a.equals(((Encoding) obj).f20495a);
        }
        return false;
    }

    public String getName() {
        return this.f20495a;
    }

    public int hashCode() {
        return this.f20495a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f20495a + "\"}";
    }
}

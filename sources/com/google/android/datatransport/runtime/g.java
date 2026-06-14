package com.google.android.datatransport.runtime;

import androidx.annotation.NonNull;
import com.google.android.datatransport.Encoding;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Encoding f20879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20880b;

    public g(@NonNull Encoding encoding, @NonNull byte[] bArr) {
        if (encoding == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f20879a = encoding;
        this.f20880b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f20879a.equals(gVar.f20879a)) {
            return Arrays.equals(this.f20880b, gVar.f20880b);
        }
        return false;
    }

    public byte[] getBytes() {
        return this.f20880b;
    }

    public Encoding getEncoding() {
        return this.f20879a;
    }

    public int hashCode() {
        return ((this.f20879a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20880b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f20879a + ", bytes=[...]}";
    }
}

package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import s.b;

/* JADX INFO: loaded from: classes.dex */
public final class EmptySignature implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final EmptySignature f11244b = new EmptySignature();

    private EmptySignature() {
    }

    @NonNull
    public static EmptySignature obtain() {
        return f11244b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}

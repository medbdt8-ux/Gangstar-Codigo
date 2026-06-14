package com.bumptech.glide.load.resource;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import s.g;

/* JADX INFO: loaded from: classes.dex */
public final class UnitTransformation<T> implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f10947b = new UnitTransformation();

    private UnitTransformation() {
    }

    @NonNull
    public static <T> UnitTransformation<T> get() {
        return (UnitTransformation) f10947b;
    }

    @Override // s.g
    @NonNull
    public s transform(@NonNull Context context, @NonNull s sVar, int i10, int i11) {
        return sVar;
    }

    @Override // s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}

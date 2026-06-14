package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import d0.e;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class UnitTranscoder<Z> implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final UnitTranscoder f11067a = new UnitTranscoder();

    public static <Z> e get() {
        return f11067a;
    }

    @Override // d0.e
    @Nullable
    public s transcode(@NonNull s sVar, @NonNull d dVar) {
        return sVar;
    }
}

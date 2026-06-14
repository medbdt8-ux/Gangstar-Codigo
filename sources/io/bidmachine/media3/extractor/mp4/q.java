package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.common.primitives.ImmutableIntArray;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements e8.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableIntArray f62098b;

    public q(int i10, @Nullable int[] iArr) {
        this.f62097a = i10;
        this.f62098b = iArr != null ? ImmutableIntArray.copyOf(iArr) : ImmutableIntArray.of();
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public static final boolean b(Job job) {
        return job == null || job.isCancelled() || job.isCompleted();
    }

    public static final d.a b(int i10) {
        return i10 == 0 ? d.a.C0720a.f52282a : new d.a.b(i10, null);
    }

    public static final int b(IntRange intRange, int i10) {
        return UnsignedKt.doubleToUInt(kotlin.ranges.m.coerceAtLeast((((double) (kotlin.ranges.m.coerceAtLeast(intRange.getLast() - intRange.getFirst(), 0) * i10)) / 100.0d) / ((double) 1000), 0.0d));
    }

    @NotNull
    public static final l a(@Nullable Boolean bool, int i10, @Nullable t tVar) {
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            tVar = null;
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            tVar = new t.b(((long) i10) * 1000);
        } else if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        return new h(tVar);
    }

    public static final long b(long j10) {
        return j10 / 1000;
    }

    public static final int a(LongRange longRange) {
        return UInt.m8266constructorimpl((int) kotlin.ranges.m.coerceAtLeast((longRange.getLast() - longRange.getFirst()) / ((long) 1000), 0L));
    }
}

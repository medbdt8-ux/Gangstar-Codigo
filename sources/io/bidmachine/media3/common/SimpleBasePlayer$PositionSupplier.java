package io.bidmachine.media3.common;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes9.dex */
public interface SimpleBasePlayer$PositionSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleBasePlayer$PositionSupplier f57624a = getConstant(0);

    static SimpleBasePlayer$PositionSupplier getConstant(final long j10) {
        return new SimpleBasePlayer$PositionSupplier() { // from class: io.bidmachine.media3.common.u
            @Override // io.bidmachine.media3.common.SimpleBasePlayer$PositionSupplier
            public final long get() {
                return SimpleBasePlayer$PositionSupplier.lambda$getConstant$0(j10);
            }
        };
    }

    static SimpleBasePlayer$PositionSupplier getExtrapolating(final long j10, final float f10) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer$PositionSupplier() { // from class: io.bidmachine.media3.common.v
            @Override // io.bidmachine.media3.common.SimpleBasePlayer$PositionSupplier
            public final long get() {
                return SimpleBasePlayer$PositionSupplier.lambda$getExtrapolating$1(j10, jElapsedRealtime, f10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ long lambda$getConstant$0(long j10) {
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ long lambda$getExtrapolating$1(long j10, long j11, float f10) {
        return j10 + ((long) ((SystemClock.elapsedRealtime() - j11) * f10));
    }

    long get();
}

package io.odeeo.internal.p0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends g {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k0 f73870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f73871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73872c;

        public a(k0 k0Var, int... iArr) {
            this(k0Var, iArr, 0);
        }

        public a(k0 k0Var, int[] iArr, int i10) {
            this.f73870a = k0Var;
            this.f73871b = iArr;
            this.f73872c = i10;
        }
    }

    public interface b {
        d[] createTrackSelections(a[] aVarArr, io.odeeo.internal.r0.d dVar, t.a aVar, y0 y0Var);
    }

    boolean blacklist(int i10, long j10);

    void disable();

    void enable();

    int evaluateQueueSize(long j10, List<? extends io.odeeo.internal.e0.b> list);

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ io.odeeo.internal.d.t getFormat(int i10);

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ int getIndexInTrackGroup(int i10);

    io.odeeo.internal.d.t getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ k0 getTrackGroup();

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ int getType();

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ int indexOf(int i10);

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ int indexOf(io.odeeo.internal.d.t tVar);

    boolean isBlacklisted(int i10, long j10);

    @Override // io.odeeo.internal.p0.g
    /* synthetic */ int length();

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z10) {
    }

    void onPlaybackSpeed(float f10);

    default void onRebuffer() {
    }

    default boolean shouldCancelChunkLoad(long j10, io.odeeo.internal.e0.a aVar, List<? extends io.odeeo.internal.e0.b> list) {
        return false;
    }

    void updateSelectedTrack(long j10, long j11, long j12, List<? extends io.odeeo.internal.e0.b> list, io.odeeo.internal.e0.c[] cVarArr);
}

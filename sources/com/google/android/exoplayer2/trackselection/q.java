package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface q extends t {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z0 f24380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f24381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24382c;

        public a(z0 z0Var, int... iArr) {
            this(z0Var, iArr, 0);
        }

        public a(z0 z0Var, int[] iArr, int i10) {
            if (iArr.length == 0) {
                Log.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f24380a = z0Var;
            this.f24381b = iArr;
            this.f24382c = i10;
        }
    }

    public interface b {
        q[] createTrackSelections(a[] aVarArr, com.google.android.exoplayer2.upstream.b bVar, w.b bVar2, s3 s3Var);
    }

    boolean blacklist(int i10, long j10);

    void disable();

    void enable();

    int evaluateQueueSize(long j10, List<? extends y2.b> list);

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ Format getFormat(int i10);

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ int getIndexInTrackGroup(int i10);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ z0 getTrackGroup();

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ int getType();

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ int indexOf(int i10);

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ int indexOf(Format format);

    boolean isBlacklisted(int i10, long j10);

    @Override // com.google.android.exoplayer2.trackselection.t
    /* synthetic */ int length();

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z10) {
    }

    void onPlaybackSpeed(float f10);

    default void onRebuffer() {
    }

    default boolean shouldCancelChunkLoad(long j10, y2.a aVar, List<? extends y2.b> list) {
        return false;
    }

    void updateSelectedTrack(long j10, long j11, long j12, List<? extends y2.b> list, y2.c[] cVarArr);
}

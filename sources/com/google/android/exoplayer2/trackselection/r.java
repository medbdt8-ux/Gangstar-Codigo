package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.z0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f24383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f24384i;

    public r(z0 z0Var, int i10) {
        this(z0Var, i10, 0);
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public int getSelectedIndex() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    @Nullable
    public Object getSelectionData() {
        return this.f24384i;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public int getSelectionReason() {
        return this.f24383h;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10) {
        super.onPlayWhenReadyChanged(z10);
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, y2.a aVar, List list) {
        return super.shouldCancelChunkLoad(j10, aVar, list);
    }

    public r(z0 z0Var, int i10, int i11) {
        this(z0Var, i10, i11, 0, null);
    }

    public r(z0 z0Var, int i10, int i11, int i12, @Nullable Object obj) {
        super(z0Var, new int[]{i10}, i11);
        this.f24383h = i12;
        this.f24384i = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends y2.b> list, y2.c[] cVarArr) {
    }
}

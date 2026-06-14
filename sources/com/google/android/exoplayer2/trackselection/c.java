package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final z0 f24365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f24366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f24367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Format[] f24369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f24370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24371g;

    public c(z0 z0Var, int... iArr) {
        this(z0Var, iArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(Format format, Format format2) {
        return format2.f21094i - format.f21094i;
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public boolean blacklist(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsBlacklisted = isBlacklisted(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f24366b && !zIsBlacklisted) {
            zIsBlacklisted = (i11 == i10 || isBlacklisted(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zIsBlacklisted) {
            return false;
        }
        long[] jArr = this.f24370f;
        jArr[i10] = Math.max(jArr[i10], Util.addWithOverflowDefault(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public void disable() {
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public void enable() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24365a == cVar.f24365a && Arrays.equals(this.f24367c, cVar.f24367c);
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public int evaluateQueueSize(long j10, List<? extends y2.b> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final Format getFormat(int i10) {
        return this.f24369e[i10];
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final int getIndexInTrackGroup(int i10) {
        return this.f24367c[i10];
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public final Format getSelectedFormat() {
        return this.f24369e[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public abstract /* synthetic */ int getSelectedIndex();

    @Override // com.google.android.exoplayer2.trackselection.q
    public final int getSelectedIndexInTrackGroup() {
        return this.f24367c[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    @Nullable
    public abstract /* synthetic */ Object getSelectionData();

    @Override // com.google.android.exoplayer2.trackselection.q
    public abstract /* synthetic */ int getSelectionReason();

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final z0 getTrackGroup() {
        return this.f24365a;
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final int getType() {
        return this.f24368d;
    }

    public int hashCode() {
        if (this.f24371g == 0) {
            this.f24371g = (System.identityHashCode(this.f24365a) * 31) + Arrays.hashCode(this.f24367c);
        }
        return this.f24371g;
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final int indexOf(Format format) {
        for (int i10 = 0; i10 < this.f24366b; i10++) {
            if (this.f24369e[i10] == format) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public boolean isBlacklisted(int i10, long j10) {
        return this.f24370f[i10] > j10;
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final int length() {
        return this.f24367c.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10) {
        super.onPlayWhenReadyChanged(z10);
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public void onPlaybackSpeed(float f10) {
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, y2.a aVar, List list) {
        return super.shouldCancelChunkLoad(j10, aVar, list);
    }

    @Override // com.google.android.exoplayer2.trackselection.q
    public abstract /* synthetic */ void updateSelectedTrack(long j10, long j11, long j12, List list, y2.c[] cVarArr);

    public c(z0 z0Var, int[] iArr, int i10) {
        int i11 = 0;
        Assertions.checkState(iArr.length > 0);
        this.f24368d = i10;
        this.f24365a = (z0) Assertions.checkNotNull(z0Var);
        int length = iArr.length;
        this.f24366b = length;
        this.f24369e = new Format[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f24369e[i12] = z0Var.getFormat(iArr[i12]);
        }
        Arrays.sort(this.f24369e, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.b((Format) obj, (Format) obj2);
            }
        });
        this.f24367c = new int[this.f24366b];
        while (true) {
            int i13 = this.f24366b;
            if (i11 >= i13) {
                this.f24370f = new long[i13];
                return;
            } else {
                this.f24367c[i11] = z0Var.indexOf(this.f24369e[i11]);
                i11++;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.q, com.google.android.exoplayer2.trackselection.t
    public final int indexOf(int i10) {
        for (int i11 = 0; i11 < this.f24366b; i11++) {
            if (this.f24367c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }
}

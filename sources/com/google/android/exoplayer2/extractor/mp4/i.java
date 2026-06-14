package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f22384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Format f22385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f22387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f22388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j[] f22390k;

    public i(int i10, int i11, long j10, long j11, long j12, Format format, int i12, @Nullable j[] jVarArr, int i13, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f22380a = i10;
        this.f22381b = i11;
        this.f22382c = j10;
        this.f22383d = j11;
        this.f22384e = j12;
        this.f22385f = format;
        this.f22386g = i12;
        this.f22390k = jVarArr;
        this.f22389j = i13;
        this.f22387h = jArr;
        this.f22388i = jArr2;
    }

    public i copyWithFormat(Format format) {
        return new i(this.f22380a, this.f22381b, this.f22382c, this.f22383d, this.f22384e, format, this.f22386g, this.f22390k, this.f22389j, this.f22387h, this.f22388i);
    }

    @Nullable
    public j getSampleDescriptionEncryptionBox(int i10) {
        j[] jVarArr = this.f22390k;
        if (jVarArr == null) {
            return null;
        }
        return jVarArr[i10];
    }
}

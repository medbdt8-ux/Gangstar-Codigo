package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;

/* JADX INFO: loaded from: classes9.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f62056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f62057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f62058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f62059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Format f62060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f62061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f62062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f62063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f62064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n[] f62065l;

    public m(int i10, int i11, long j10, long j11, long j12, long j13, Format format, int i12, @Nullable n[] nVarArr, int i13, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f62054a = i10;
        this.f62055b = i11;
        this.f62056c = j10;
        this.f62057d = j11;
        this.f62058e = j12;
        this.f62059f = j13;
        this.f62060g = format;
        this.f62061h = i12;
        this.f62065l = nVarArr;
        this.f62064k = i13;
        this.f62062i = jArr;
        this.f62063j = jArr2;
    }

    public m copyWithFormat(Format format) {
        return new m(this.f62054a, this.f62055b, this.f62056c, this.f62057d, this.f62058e, this.f62059f, format, this.f62061h, this.f62065l, this.f62064k, this.f62062i, this.f62063j);
    }

    public m copyWithoutEditLists() {
        return new m(this.f62054a, this.f62055b, this.f62056c, this.f62057d, this.f62058e, this.f62059f, this.f62060g, this.f62061h, this.f62065l, this.f62064k, null, null);
    }

    @Nullable
    public n getSampleDescriptionEncryptionBox(int i10) {
        n[] nVarArr = this.f62065l;
        if (nVarArr == null) {
            return null;
        }
        return nVarArr[i10];
    }
}

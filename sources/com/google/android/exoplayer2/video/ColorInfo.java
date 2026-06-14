package com.google.android.exoplayer2.video;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ColorInfo implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ColorInfo f25395g = new ColorInfo(1, 2, 3, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g.a f25396h = new g.a() { // from class: com.google.android.exoplayer2.video.a
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return ColorInfo.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25399c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f25400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25401f;

    public ColorInfo(int i10, int i11, int i12, @Nullable byte[] bArr) {
        this.f25397a = i10;
        this.f25398b = i11;
        this.f25399c = i12;
        this.f25400e = bArr;
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ColorInfo c(Bundle bundle) {
        return new ColorInfo(bundle.getInt(b(0), -1), bundle.getInt(b(1), -1), bundle.getInt(b(2), -1), bundle.getByteArray(b(3)));
    }

    public static boolean isTransferHdr(@Nullable ColorInfo colorInfo) {
        int i10;
        return (colorInfo == null || (i10 = colorInfo.f25399c) == -1 || i10 == 3) ? false : true;
    }

    public static int isoColorPrimariesToColorSpace(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int isoTransferCharacteristicsToColorTransfer(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f25397a == colorInfo.f25397a && this.f25398b == colorInfo.f25398b && this.f25399c == colorInfo.f25399c && Arrays.equals(this.f25400e, colorInfo.f25400e);
    }

    public int hashCode() {
        if (this.f25401f == 0) {
            this.f25401f = ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f25397a) * 31) + this.f25398b) * 31) + this.f25399c) * 31) + Arrays.hashCode(this.f25400e);
        }
        return this.f25401f;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(0), this.f25397a);
        bundle.putInt(b(1), this.f25398b);
        bundle.putInt(b(2), this.f25399c);
        bundle.putByteArray(b(3), this.f25400e);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(this.f25397a);
        sb2.append(", ");
        sb2.append(this.f25398b);
        sb2.append(", ");
        sb2.append(this.f25399c);
        sb2.append(", ");
        sb2.append(this.f25400e != null);
        sb2.append(")");
        return sb2.toString();
    }
}

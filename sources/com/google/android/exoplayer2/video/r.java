package com.google.android.exoplayer2.video;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f25531f = new r(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g.a f25532g = new g.a() { // from class: com.google.android.exoplayer2.video.q
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return r.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25535c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25536e;

    public r(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        this(i10, i11, 0, 1.0f);
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r c(Bundle bundle) {
        return new r(bundle.getInt(b(0), 0), bundle.getInt(b(1), 0), bundle.getInt(b(2), 0), bundle.getFloat(b(3), 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f25533a == rVar.f25533a && this.f25534b == rVar.f25534b && this.f25535c == rVar.f25535c && this.f25536e == rVar.f25536e;
    }

    public int hashCode() {
        return ((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f25533a) * 31) + this.f25534b) * 31) + this.f25535c) * 31) + Float.floatToRawIntBits(this.f25536e);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(0), this.f25533a);
        bundle.putInt(b(1), this.f25534b);
        bundle.putInt(b(2), this.f25535c);
        bundle.putFloat(b(3), this.f25536e);
        return bundle;
    }

    public r(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0, to = 359) int i12, @FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f25533a = i10;
        this.f25534b = i11;
        this.f25535c = i12;
        this.f25536e = f10;
    }
}

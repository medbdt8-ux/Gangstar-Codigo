package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23928e;

    public v(Object obj) {
        this(obj, -1L);
    }

    public v copyWithPeriodUid(Object obj) {
        return this.f23924a.equals(obj) ? this : new v(obj, this.f23925b, this.f23926c, this.f23927d, this.f23928e);
    }

    public v copyWithWindowSequenceNumber(long j10) {
        return this.f23927d == j10 ? this : new v(this.f23924a, this.f23925b, this.f23926c, j10, this.f23928e);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f23924a.equals(vVar.f23924a) && this.f23925b == vVar.f23925b && this.f23926c == vVar.f23926c && this.f23927d == vVar.f23927d && this.f23928e == vVar.f23928e;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23924a.hashCode()) * 31) + this.f23925b) * 31) + this.f23926c) * 31) + ((int) this.f23927d)) * 31) + this.f23928e;
    }

    public boolean isAd() {
        return this.f23925b != -1;
    }

    public v(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public v(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }

    public v(Object obj, int i10, int i11, long j10) {
        this(obj, i10, i11, j10, -1);
    }

    protected v(v vVar) {
        this.f23924a = vVar.f23924a;
        this.f23925b = vVar.f23925b;
        this.f23926c = vVar.f23926c;
        this.f23927d = vVar.f23927d;
        this.f23928e = vVar.f23928e;
    }

    private v(Object obj, int i10, int i11, long j10, int i12) {
        this.f23924a = obj;
        this.f23925b = i10;
        this.f23926c = i11;
        this.f23927d = j10;
        this.f23928e = i12;
    }
}

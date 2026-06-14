package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes10.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f70664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f70667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f70668e;

    public s(Object obj) {
        this(obj, -1L);
    }

    public s copyWithPeriodUid(Object obj) {
        return this.f70664a.equals(obj) ? this : new s(obj, this.f70665b, this.f70666c, this.f70667d, this.f70668e);
    }

    public s copyWithWindowSequenceNumber(long j10) {
        return this.f70667d == j10 ? this : new s(this.f70664a, this.f70665b, this.f70666c, j10, this.f70668e);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f70664a.equals(sVar.f70664a) && this.f70665b == sVar.f70665b && this.f70666c == sVar.f70666c && this.f70667d == sVar.f70667d && this.f70668e == sVar.f70668e;
    }

    public int hashCode() {
        return ((((((((this.f70664a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f70665b) * 31) + this.f70666c) * 31) + ((int) this.f70667d)) * 31) + this.f70668e;
    }

    public boolean isAd() {
        return this.f70665b != -1;
    }

    public s(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public s(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }

    public s(Object obj, int i10, int i11, long j10) {
        this(obj, i10, i11, j10, -1);
    }

    public s(s sVar) {
        this.f70664a = sVar.f70664a;
        this.f70665b = sVar.f70665b;
        this.f70666c = sVar.f70666c;
        this.f70667d = sVar.f70667d;
        this.f70668e = sVar.f70668e;
    }

    public s(Object obj, int i10, int i11, long j10, int i12) {
        this.f70664a = obj;
        this.f70665b = i10;
        this.f70666c = i11;
        this.f70667d = j10;
        this.f70668e = i12;
    }
}

package com.fyber.inneractive.sdk.player.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f18132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18133e;

    public c(int i10, int i11, int i12, byte[] bArr) {
        this.f18129a = i10;
        this.f18130b = i11;
        this.f18131c = i12;
        this.f18132d = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f18129a == cVar.f18129a && this.f18130b == cVar.f18130b && this.f18131c == cVar.f18131c && Arrays.equals(this.f18132d, cVar.f18132d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18133e == 0) {
            this.f18133e = Arrays.hashCode(this.f18132d) + ((((((this.f18129a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f18130b) * 31) + this.f18131c) * 31);
        }
        return this.f18133e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(this.f18129a);
        sb2.append(", ");
        sb2.append(this.f18130b);
        sb2.append(", ");
        sb2.append(this.f18131c);
        sb2.append(", ");
        sb2.append(this.f18132d != null);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18129a);
        parcel.writeInt(this.f18130b);
        parcel.writeInt(this.f18131c);
        parcel.writeInt(this.f18132d != null ? 1 : 0);
        byte[] bArr = this.f18132d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public c(Parcel parcel) {
        this.f18129a = parcel.readInt();
        this.f18130b = parcel.readInt();
        this.f18131c = parcel.readInt();
        this.f18132d = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }
}

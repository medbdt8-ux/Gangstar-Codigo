package com.fyber.inneractive.sdk.player.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f16657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16660e;

    public c(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.f16657b = uuid;
        this.f16658c = str;
        bArr.getClass();
        this.f16659d = bArr;
        this.f16660e = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        c cVar = (c) obj;
        return this.f16658c.equals(cVar.f16658c) && z.a(this.f16657b, cVar.f16657b) && Arrays.equals(this.f16659d, cVar.f16659d);
    }

    public final int hashCode() {
        if (this.f16656a == 0) {
            this.f16656a = Arrays.hashCode(this.f16659d) + ((this.f16658c.hashCode() + (this.f16657b.hashCode() * 31)) * 31);
        }
        return this.f16656a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f16657b.getMostSignificantBits());
        parcel.writeLong(this.f16657b.getLeastSignificantBits());
        parcel.writeString(this.f16658c);
        parcel.writeByteArray(this.f16659d);
        parcel.writeByte(this.f16660e ? (byte) 1 : (byte) 0);
    }

    public c(Parcel parcel) {
        this.f16657b = new UUID(parcel.readLong(), parcel.readLong());
        this.f16658c = parcel.readString();
        this.f16659d = parcel.createByteArray();
        this.f16660e = parcel.readByte() != 0;
    }
}

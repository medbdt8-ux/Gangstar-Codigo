package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends o {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17688e;

    public b(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f17685b = str;
        this.f17686c = str2;
        this.f17687d = i10;
        this.f17688e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f17687d == bVar.f17687d && z.a(this.f17685b, bVar.f17685b) && z.a(this.f17686c, bVar.f17686c) && Arrays.equals(this.f17688e, bVar.f17688e);
    }

    public final int hashCode() {
        int i10 = (this.f17687d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f17685b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17686c;
        return Arrays.hashCode(this.f17688e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17685b);
        parcel.writeString(this.f17686c);
        parcel.writeInt(this.f17687d);
        parcel.writeByteArray(this.f17688e);
    }

    public b(Parcel parcel) {
        super("APIC");
        this.f17685b = parcel.readString();
        this.f17686c = parcel.readString();
        this.f17687d = parcel.readInt();
        this.f17688e = parcel.createByteArray();
    }
}

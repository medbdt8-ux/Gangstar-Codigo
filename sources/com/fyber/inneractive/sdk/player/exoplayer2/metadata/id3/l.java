package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends o {
    public static final Parcelable.Creator<l> CREATOR = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17707e;

    public l(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f17704b = str;
        this.f17705c = str2;
        this.f17706d = str3;
        this.f17707e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return z.a(this.f17704b, lVar.f17704b) && z.a(this.f17705c, lVar.f17705c) && z.a(this.f17706d, lVar.f17706d) && Arrays.equals(this.f17707e, lVar.f17707e);
    }

    public final int hashCode() {
        String str = this.f17704b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f17705c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17706d;
        return Arrays.hashCode(this.f17707e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17704b);
        parcel.writeString(this.f17705c);
        parcel.writeString(this.f17706d);
        parcel.writeByteArray(this.f17707e);
    }

    public l(Parcel parcel) {
        super("GEOB");
        this.f17704b = parcel.readString();
        this.f17705c = parcel.readString();
        this.f17706d = parcel.readString();
        this.f17707e = parcel.createByteArray();
    }
}

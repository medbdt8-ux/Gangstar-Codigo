package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends o {
    public static final Parcelable.Creator<s> CREATOR = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17717c;

    public s(String str, String str2, String str3) {
        super(str);
        this.f17716b = str2;
        this.f17717c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f17713a.equals(sVar.f17713a) && z.a(this.f17716b, sVar.f17716b) && z.a(this.f17717c, sVar.f17717c);
    }

    public final int hashCode() {
        int iHashCode = (this.f17713a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f17716b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17717c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17713a);
        parcel.writeString(this.f17716b);
        parcel.writeString(this.f17717c);
    }

    public s(Parcel parcel) {
        super(parcel.readString());
        this.f17716b = parcel.readString();
        this.f17717c = parcel.readString();
    }
}

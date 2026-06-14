package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends o {
    public static final Parcelable.Creator<u> CREATOR = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17719c;

    public u(String str, String str2, String str3) {
        super(str);
        this.f17718b = str2;
        this.f17719c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.f17713a.equals(uVar.f17713a) && z.a(this.f17718b, uVar.f17718b) && z.a(this.f17719c, uVar.f17719c);
    }

    public final int hashCode() {
        int iHashCode = (this.f17713a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f17718b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17719c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17713a);
        parcel.writeString(this.f17718b);
        parcel.writeString(this.f17719c);
    }

    public u(Parcel parcel) {
        super(parcel.readString());
        this.f17718b = parcel.readString();
        this.f17719c = parcel.readString();
    }
}

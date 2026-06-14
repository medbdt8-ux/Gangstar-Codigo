package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends o {
    public static final Parcelable.Creator<j> CREATOR = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17703d;

    public j(String str, String str2, String str3) {
        super("COMM");
        this.f17701b = str;
        this.f17702c = str2;
        this.f17703d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return z.a(this.f17702c, jVar.f17702c) && z.a(this.f17701b, jVar.f17701b) && z.a(this.f17703d, jVar.f17703d);
    }

    public final int hashCode() {
        String str = this.f17701b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f17702c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17703d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17713a);
        parcel.writeString(this.f17701b);
        parcel.writeString(this.f17703d);
    }

    public j(Parcel parcel) {
        super("COMM");
        this.f17701b = parcel.readString();
        this.f17702c = parcel.readString();
        this.f17703d = parcel.readString();
    }
}

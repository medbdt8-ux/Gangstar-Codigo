package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends o {
    public static final Parcelable.Creator<h> CREATOR = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f17699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o[] f17700f;

    public h(String str, boolean z10, boolean z11, String[] strArr, o[] oVarArr) {
        super("CTOC");
        this.f17696b = str;
        this.f17697c = z10;
        this.f17698d = z11;
        this.f17699e = strArr;
        this.f17700f = oVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f17697c == hVar.f17697c && this.f17698d == hVar.f17698d && z.a(this.f17696b, hVar.f17696b) && Arrays.equals(this.f17699e, hVar.f17699e) && Arrays.equals(this.f17700f, hVar.f17700f);
    }

    public final int hashCode() {
        int i10 = ((((this.f17697c ? 1 : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (this.f17698d ? 1 : 0)) * 31;
        String str = this.f17696b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17696b);
        parcel.writeByte(this.f17697c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17698d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f17699e);
        parcel.writeInt(this.f17700f.length);
        int i11 = 0;
        while (true) {
            o[] oVarArr = this.f17700f;
            if (i11 >= oVarArr.length) {
                return;
            }
            parcel.writeParcelable(oVarArr[i11], 0);
            i11++;
        }
    }

    public h(Parcel parcel) {
        super("CTOC");
        this.f17696b = parcel.readString();
        this.f17697c = parcel.readByte() != 0;
        this.f17698d = parcel.readByte() != 0;
        this.f17699e = parcel.createStringArray();
        int i10 = parcel.readInt();
        this.f17700f = new o[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f17700f[i11] = (o) parcel.readParcelable(o.class.getClassLoader());
        }
    }
}

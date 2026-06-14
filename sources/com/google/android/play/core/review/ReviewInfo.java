package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"RestrictedApi"})
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = new a();

    public static ReviewInfo zzc(PendingIntent pendingIntent, boolean z10) {
        return new zza(pendingIntent, false);
    }

    abstract PendingIntent c();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(c(), 0);
        parcel.writeInt(zzb() ? 1 : 0);
    }

    abstract boolean zzb();
}

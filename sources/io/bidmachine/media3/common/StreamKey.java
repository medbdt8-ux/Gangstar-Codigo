package io.bidmachine.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57629e = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57630f = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57631g = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57634c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public StreamKey[] newArray(int i10) {
            return new StreamKey[i10];
        }
    }

    public StreamKey(int i10, int i11) {
        this(0, i10, i11);
    }

    public static StreamKey fromBundle(Bundle bundle) {
        return new StreamKey(bundle.getInt(f57629e, 0), bundle.getInt(f57630f, 0), bundle.getInt(f57631g, 0));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f57632a == streamKey.f57632a && this.f57633b == streamKey.f57633b && this.f57634c == streamKey.f57634c;
    }

    public int hashCode() {
        return (((this.f57632a * 31) + this.f57633b) * 31) + this.f57634c;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i10 = this.f57632a;
        if (i10 != 0) {
            bundle.putInt(f57629e, i10);
        }
        int i11 = this.f57633b;
        if (i11 != 0) {
            bundle.putInt(f57630f, i11);
        }
        int i12 = this.f57634c;
        if (i12 != 0) {
            bundle.putInt(f57631g, i12);
        }
        return bundle;
    }

    public String toString() {
        return this.f57632a + "." + this.f57633b + "." + this.f57634c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f57632a);
        parcel.writeInt(this.f57633b);
        parcel.writeInt(this.f57634c);
    }

    public StreamKey(int i10, int i11, int i12) {
        this.f57632a = i10;
        this.f57633b = i11;
        this.f57634c = i12;
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamKey streamKey) {
        int i10 = this.f57632a - streamKey.f57632a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f57633b - streamKey.f57633b;
        return i11 == 0 ? this.f57634c - streamKey.f57634c : i11;
    }

    StreamKey(Parcel parcel) {
        this.f57632a = parcel.readInt();
        this.f57633b = parcel.readInt();
        this.f57634c = parcel.readInt();
    }
}

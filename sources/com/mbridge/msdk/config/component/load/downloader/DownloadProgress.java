package com.mbridge.msdk.config.component.load.downloader;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadProgress implements Parcelable {
    public static final Parcelable.Creator<DownloadProgress> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f40792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f40794c;

    class a implements Parcelable.Creator<DownloadProgress> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadProgress createFromParcel(Parcel parcel) {
            return new DownloadProgress(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadProgress[] newArray(int i10) {
            return new DownloadProgress[i10];
        }
    }

    public DownloadProgress(long j10, long j11, int i10) {
        this.f40792a = j10;
        this.f40794c = j11;
        this.f40793b = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCurrent() {
        return this.f40792a;
    }

    public int getCurrentDownloadRate() {
        return this.f40793b;
    }

    public long getTotal() {
        return this.f40794c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f40792a);
        parcel.writeLong(this.f40794c);
        parcel.writeInt(this.f40793b);
    }

    protected DownloadProgress(Parcel parcel) {
        this.f40792a = parcel.readLong();
        this.f40794c = parcel.readLong();
        this.f40793b = parcel.readInt();
    }
}

package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.common.primitives.Longs;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23213c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23215f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata[] newArray(int i10) {
            return new MotionPhotoMetadata[i10];
        }
    }

    /* synthetic */ MotionPhotoMetadata(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f23211a == motionPhotoMetadata.f23211a && this.f23212b == motionPhotoMetadata.f23212b && this.f23213c == motionPhotoMetadata.f23213c && this.f23214e == motionPhotoMetadata.f23214e && this.f23215f == motionPhotoMetadata.f23215f;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.hashCode(this.f23211a)) * 31) + Longs.hashCode(this.f23212b)) * 31) + Longs.hashCode(this.f23213c)) * 31) + Longs.hashCode(this.f23214e)) * 31) + Longs.hashCode(this.f23215f);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f23211a + ", photoSize=" + this.f23212b + ", photoPresentationTimestampUs=" + this.f23213c + ", videoStartPosition=" + this.f23214e + ", videoSize=" + this.f23215f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f23211a);
        parcel.writeLong(this.f23212b);
        parcel.writeLong(this.f23213c);
        parcel.writeLong(this.f23214e);
        parcel.writeLong(this.f23215f);
    }

    public MotionPhotoMetadata(long j10, long j11, long j12, long j13, long j14) {
        this.f23211a = j10;
        this.f23212b = j11;
        this.f23213c = j12;
        this.f23214e = j13;
        this.f23215f = j14;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f23211a = parcel.readLong();
        this.f23212b = parcel.readLong();
        this.f23213c = parcel.readLong();
        this.f23214e = parcel.readLong();
        this.f23215f = parcel.readLong();
    }
}

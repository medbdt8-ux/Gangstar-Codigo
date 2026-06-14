package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23152c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f23156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f23157i;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PictureFrame[] newArray(int i10) {
            return new PictureFrame[i10];
        }
    }

    public PictureFrame(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f23150a = i10;
        this.f23151b = str;
        this.f23152c = str2;
        this.f23153e = i11;
        this.f23154f = i12;
        this.f23155g = i13;
        this.f23156h = i14;
        this.f23157i = bArr;
    }

    public static PictureFrame fromPictureBlock(q qVar) {
        int i10 = qVar.readInt();
        String string = qVar.readString(qVar.readInt(), com.google.common.base.a.f26135a);
        String string2 = qVar.readString(qVar.readInt());
        int i11 = qVar.readInt();
        int i12 = qVar.readInt();
        int i13 = qVar.readInt();
        int i14 = qVar.readInt();
        int i15 = qVar.readInt();
        byte[] bArr = new byte[i15];
        qVar.readBytes(bArr, 0, i15);
        return new PictureFrame(i10, string, string2, i11, i12, i13, i14, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f23150a == pictureFrame.f23150a && this.f23151b.equals(pictureFrame.f23151b) && this.f23152c.equals(pictureFrame.f23152c) && this.f23153e == pictureFrame.f23153e && this.f23154f == pictureFrame.f23154f && this.f23155g == pictureFrame.f23155g && this.f23156h == pictureFrame.f23156h && Arrays.equals(this.f23157i, pictureFrame.f23157i);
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
        return ((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23150a) * 31) + this.f23151b.hashCode()) * 31) + this.f23152c.hashCode()) * 31) + this.f23153e) * 31) + this.f23154f) * 31) + this.f23155g) * 31) + this.f23156h) * 31) + Arrays.hashCode(this.f23157i);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void populateMediaMetadata(n2.b bVar) {
        bVar.maybeSetArtworkData(this.f23157i, this.f23150a);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f23151b + ", description=" + this.f23152c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23150a);
        parcel.writeString(this.f23151b);
        parcel.writeString(this.f23152c);
        parcel.writeInt(this.f23153e);
        parcel.writeInt(this.f23154f);
        parcel.writeInt(this.f23155g);
        parcel.writeInt(this.f23156h);
        parcel.writeByteArray(this.f23157i);
    }

    PictureFrame(Parcel parcel) {
        this.f23150a = parcel.readInt();
        this.f23151b = (String) Util.castNonNull(parcel.readString());
        this.f23152c = (String) Util.castNonNull(parcel.readString());
        this.f23153e = parcel.readInt();
        this.f23154f = parcel.readInt();
        this.f23155g = parcel.readInt();
        this.f23156h = parcel.readInt();
        this.f23157i = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}

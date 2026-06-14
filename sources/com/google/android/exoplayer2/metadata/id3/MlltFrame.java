package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23197c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f23199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f23200g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MlltFrame[] newArray(int i10) {
            return new MlltFrame[i10];
        }
    }

    public MlltFrame(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(androidx.media3.extractor.metadata.id3.MlltFrame.ID);
        this.f23196b = i10;
        this.f23197c = i11;
        this.f23198e = i12;
        this.f23199f = iArr;
        this.f23200g = iArr2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f23196b == mlltFrame.f23196b && this.f23197c == mlltFrame.f23197c && this.f23198e == mlltFrame.f23198e && Arrays.equals(this.f23199f, mlltFrame.f23199f) && Arrays.equals(this.f23200g, mlltFrame.f23200g);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23196b) * 31) + this.f23197c) * 31) + this.f23198e) * 31) + Arrays.hashCode(this.f23199f)) * 31) + Arrays.hashCode(this.f23200g);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23196b);
        parcel.writeInt(this.f23197c);
        parcel.writeInt(this.f23198e);
        parcel.writeIntArray(this.f23199f);
        parcel.writeIntArray(this.f23200g);
    }

    MlltFrame(Parcel parcel) {
        super(androidx.media3.extractor.metadata.id3.MlltFrame.ID);
        this.f23196b = parcel.readInt();
        this.f23197c = parcel.readInt();
        this.f23198e = parcel.readInt();
        this.f23199f = (int[]) Util.castNonNull(parcel.createIntArray());
        this.f23200g = (int[]) Util.castNonNull(parcel.createIntArray());
    }
}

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
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23170c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f23172f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ApicFrame[] newArray(int i10) {
            return new ApicFrame[i10];
        }
    }

    public ApicFrame(String str, @Nullable String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f23169b = str;
        this.f23170c = str2;
        this.f23171e = i10;
        this.f23172f = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.f23171e == apicFrame.f23171e && Util.areEqual(this.f23169b, apicFrame.f23169b) && Util.areEqual(this.f23170c, apicFrame.f23170c) && Arrays.equals(this.f23172f, apicFrame.f23172f);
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
        int i10 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23171e) * 31;
        String str = this.f23169b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f23170c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f23172f);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public void populateMediaMetadata(n2.b bVar) {
        bVar.maybeSetArtworkData(this.f23172f, this.f23171e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f23192a + ": mimeType=" + this.f23169b + ", description=" + this.f23170c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23169b);
        parcel.writeString(this.f23170c);
        parcel.writeInt(this.f23171e);
        parcel.writeByteArray(this.f23172f);
    }

    ApicFrame(Parcel parcel) {
        super("APIC");
        this.f23169b = (String) Util.castNonNull(parcel.readString());
        this.f23170c = parcel.readString();
        this.f23171e = parcel.readInt();
        this.f23172f = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}

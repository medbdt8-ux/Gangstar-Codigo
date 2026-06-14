package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f23208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23209c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23210e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public MdtaMetadataEntry[] newArray(int i10) {
            return new MdtaMetadataEntry[i10];
        }
    }

    /* synthetic */ MdtaMetadataEntry(Parcel parcel, a aVar) {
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
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f23207a.equals(mdtaMetadataEntry.f23207a) && Arrays.equals(this.f23208b, mdtaMetadataEntry.f23208b) && this.f23209c == mdtaMetadataEntry.f23209c && this.f23210e == mdtaMetadataEntry.f23210e;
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
        return ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23207a.hashCode()) * 31) + Arrays.hashCode(this.f23208b)) * 31) + this.f23209c) * 31) + this.f23210e;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "mdta: key=" + this.f23207a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23207a);
        parcel.writeByteArray(this.f23208b);
        parcel.writeInt(this.f23209c);
        parcel.writeInt(this.f23210e);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i10, int i11) {
        this.f23207a = str;
        this.f23208b = bArr;
        this.f23209c = i10;
        this.f23210e = i11;
    }

    private MdtaMetadataEntry(Parcel parcel) {
        this.f23207a = (String) Util.castNonNull(parcel.readString());
        this.f23208b = (byte[]) Util.castNonNull(parcel.createByteArray());
        this.f23209c = parcel.readInt();
        this.f23210e = parcel.readInt();
    }
}

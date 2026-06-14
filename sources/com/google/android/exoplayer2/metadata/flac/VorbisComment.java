package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23159b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VorbisComment[] newArray(int i10) {
            return new VorbisComment[i10];
        }
    }

    public VorbisComment(String str, String str2) {
        this.f23158a = str;
        this.f23159b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f23158a.equals(vorbisComment.f23158a) && this.f23159b.equals(vorbisComment.f23159b);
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
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23158a.hashCode()) * 31) + this.f23159b.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void populateMediaMetadata(n2.b bVar) {
        String str = this.f23158a;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.setAlbumTitle(this.f23159b);
                break;
            case "TITLE":
                bVar.setTitle(this.f23159b);
                break;
            case "DESCRIPTION":
                bVar.setDescription(this.f23159b);
                break;
            case "ALBUMARTIST":
                bVar.setAlbumArtist(this.f23159b);
                break;
            case "ARTIST":
                bVar.setArtist(this.f23159b);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f23158a + C3411b4.j.f36696b + this.f23159b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23158a);
        parcel.writeString(this.f23159b);
    }

    protected VorbisComment(Parcel parcel) {
        this.f23158a = (String) Util.castNonNull(parcel.readString());
        this.f23159b = (String) Util.castNonNull(parcel.readString());
    }
}

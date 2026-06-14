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
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23175c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f23178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Id3Frame[] f23179h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ChapterFrame[] newArray(int i10) {
            return new ChapterFrame[i10];
        }
    }

    public ChapterFrame(String str, int i10, int i11, long j10, long j11, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f23174b = str;
        this.f23175c = i10;
        this.f23176e = i11;
        this.f23177f = j10;
        this.f23178g = j11;
        this.f23179h = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f23175c == chapterFrame.f23175c && this.f23176e == chapterFrame.f23176e && this.f23177f == chapterFrame.f23177f && this.f23178g == chapterFrame.f23178g && Util.areEqual(this.f23174b, chapterFrame.f23174b) && Arrays.equals(this.f23179h, chapterFrame.f23179h);
    }

    public Id3Frame getSubFrame(int i10) {
        return this.f23179h[i10];
    }

    public int getSubFrameCount() {
        return this.f23179h.length;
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
        int i10 = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23175c) * 31) + this.f23176e) * 31) + ((int) this.f23177f)) * 31) + ((int) this.f23178g)) * 31;
        String str = this.f23174b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23174b);
        parcel.writeInt(this.f23175c);
        parcel.writeInt(this.f23176e);
        parcel.writeLong(this.f23177f);
        parcel.writeLong(this.f23178g);
        parcel.writeInt(this.f23179h.length);
        for (Id3Frame id3Frame : this.f23179h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f23174b = (String) Util.castNonNull(parcel.readString());
        this.f23175c = parcel.readInt();
        this.f23176e = parcel.readInt();
        this.f23177f = parcel.readLong();
        this.f23178g = parcel.readLong();
        int i10 = parcel.readInt();
        this.f23179h = new Id3Frame[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23179h[i11] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}

package com.google.android.exoplayer2.metadata.emsg;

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
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23146c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f23148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Format f23142h = new Format.b().setSampleMimeType("application/id3").build();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Format f23143i = new Format.b().setSampleMimeType("application/x-scte35").build();
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public EventMessage[] newArray(int i10) {
            return new EventMessage[i10];
        }
    }

    public EventMessage(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f23144a = str;
        this.f23145b = str2;
        this.f23146c = j10;
        this.f23147e = j11;
        this.f23148f = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f23146c == eventMessage.f23146c && this.f23147e == eventMessage.f23147e && Util.areEqual(this.f23144a, eventMessage.f23144a) && Util.areEqual(this.f23145b, eventMessage.f23145b) && Arrays.equals(this.f23148f, eventMessage.f23148f);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f23148f;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public Format getWrappedMetadataFormat() {
        String str = this.f23144a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f23143i;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f23142h;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f23149g == 0) {
            String str = this.f23144a;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f23145b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f23146c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f23147e;
            this.f23149g = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f23148f);
        }
        return this.f23149g;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f23144a + ", id=" + this.f23147e + ", durationMs=" + this.f23146c + ", value=" + this.f23145b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23144a);
        parcel.writeString(this.f23145b);
        parcel.writeLong(this.f23146c);
        parcel.writeLong(this.f23147e);
        parcel.writeByteArray(this.f23148f);
    }

    EventMessage(Parcel parcel) {
        this.f23144a = (String) Util.castNonNull(parcel.readString());
        this.f23145b = (String) Util.castNonNull(parcel.readString());
        this.f23146c = parcel.readLong();
        this.f23147e = parcel.readLong();
        this.f23148f = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}

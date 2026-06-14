package io.odeeo.internal.w;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f75559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f75560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f75554g = new t.b().setSampleMimeType("application/id3").build();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f75555h = new t.b().setSampleMimeType("application/x-scte35").build();
    public static final Parcelable.Creator<a> CREATOR = new C1026a();

    /* JADX INFO: renamed from: io.odeeo.internal.w.a$a, reason: collision with other inner class name */
    public class C1026a implements Parcelable.Creator<a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f75556a = str;
        this.f75557b = str2;
        this.f75558c = j10;
        this.f75559d = j11;
        this.f75560e = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f75558c == aVar.f75558c && this.f75559d == aVar.f75559d && g0.areEqual(this.f75556a, aVar.f75556a) && g0.areEqual(this.f75557b, aVar.f75557b) && Arrays.equals(this.f75560e, aVar.f75560e);
    }

    @Override // io.odeeo.internal.u.a.b
    @Nullable
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f75560e;
        }
        return null;
    }

    @Override // io.odeeo.internal.u.a.b
    @Nullable
    public t getWrappedMetadataFormat() {
        String str = this.f75556a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f75555h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f75554g;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f75561f == 0) {
            String str = this.f75556a;
            int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f75557b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j10 = this.f75558c;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f75559d;
            this.f75561f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f75560e);
        }
        return this.f75561f;
    }

    @Override // io.odeeo.internal.u.a.b
    public /* bridge */ /* synthetic */ void populateMediaMetadata(a0.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f75556a + ", id=" + this.f75559d + ", durationMs=" + this.f75558c + ", value=" + this.f75557b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f75556a);
        parcel.writeString(this.f75557b);
        parcel.writeLong(this.f75558c);
        parcel.writeLong(this.f75559d);
        parcel.writeByteArray(this.f75560e);
    }

    public a(Parcel parcel) {
        this.f75556a = (String) g0.castNonNull(parcel.readString());
        this.f75557b = (String) g0.castNonNull(parcel.readString());
        this.f75558c = parcel.readLong();
        this.f75559d = parcel.readLong();
        this.f75560e = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}

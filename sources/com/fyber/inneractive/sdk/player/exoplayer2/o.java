package com.fyber.inneractive.sdk.player.exoplayer2;

import android.media.MediaFormat;
import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new n();
    public int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.metadata.b f17723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f17727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.drm.d f17728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f17730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f17731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f17732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f17733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f17734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final byte[] f17735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.video.c f17736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f17737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f17738s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f17739t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f17740u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f17741v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f17742w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f17743x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f17744y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f17745z;

    public o(String str, String str2, String str3, String str4, int i10, int i11, int i12, int i13, float f10, int i14, float f11, byte[] bArr, int i15, com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar, int i16, int i17, int i18, int i19, int i20, int i21, String str5, int i22, long j10, List list, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar) {
        this.f17720a = str;
        this.f17724e = str2;
        this.f17725f = str3;
        this.f17722c = str4;
        this.f17721b = i10;
        this.f17726g = i11;
        this.f17729j = i12;
        this.f17730k = i13;
        this.f17731l = f10;
        this.f17732m = i14;
        this.f17733n = f11;
        this.f17735p = bArr;
        this.f17734o = i15;
        this.f17736q = cVar;
        this.f17737r = i16;
        this.f17738s = i17;
        this.f17739t = i18;
        this.f17740u = i19;
        this.f17741v = i20;
        this.f17743x = i21;
        this.f17744y = str5;
        this.f17745z = i22;
        this.f17742w = j10;
        this.f17727h = list == null ? Collections.emptyList() : list;
        this.f17728i = dVar;
        this.f17723d = bVar;
    }

    public static o a(String str, String str2, int i10, int i11, int i12, List list, int i13, float f10, byte[] bArr, int i14, com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar) {
        return new o(str, null, str2, null, -1, i10, i11, i12, -1.0f, i13, f10, bArr, i14, cVar, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, dVar, null);
    }

    public final int b() {
        int i10;
        int i11 = this.f17729j;
        if (i11 == -1 || (i10 = this.f17730k) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f17721b == oVar.f17721b && this.f17726g == oVar.f17726g && this.f17729j == oVar.f17729j && this.f17730k == oVar.f17730k && this.f17731l == oVar.f17731l && this.f17732m == oVar.f17732m && this.f17733n == oVar.f17733n && this.f17734o == oVar.f17734o && this.f17737r == oVar.f17737r && this.f17738s == oVar.f17738s && this.f17739t == oVar.f17739t && this.f17740u == oVar.f17740u && this.f17741v == oVar.f17741v && this.f17742w == oVar.f17742w && this.f17743x == oVar.f17743x && z.a(this.f17720a, oVar.f17720a) && z.a(this.f17744y, oVar.f17744y) && this.f17745z == oVar.f17745z && z.a(this.f17724e, oVar.f17724e) && z.a(this.f17725f, oVar.f17725f) && z.a(this.f17722c, oVar.f17722c) && z.a(this.f17728i, oVar.f17728i) && z.a(this.f17723d, oVar.f17723d) && z.a(this.f17736q, oVar.f17736q) && Arrays.equals(this.f17735p, oVar.f17735p) && this.f17727h.size() == oVar.f17727h.size()) {
                for (int i10 = 0; i10 < this.f17727h.size(); i10++) {
                    if (!Arrays.equals((byte[]) this.f17727h.get(i10), (byte[]) oVar.f17727h.get(i10))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.A == 0) {
            String str = this.f17720a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f17724e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f17725f;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f17722c;
            int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f17721b) * 31) + this.f17729j) * 31) + this.f17730k) * 31) + this.f17737r) * 31) + this.f17738s) * 31;
            String str5 = this.f17744y;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f17745z) * 31;
            com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar = this.f17728i;
            int iHashCode6 = (iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31;
            com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar = this.f17723d;
            this.A = iHashCode6 + (bVar != null ? Arrays.hashCode(bVar.f17684a) : 0);
        }
        return this.A;
    }

    public final String toString() {
        return "Format(" + this.f17720a + ", " + this.f17724e + ", " + this.f17725f + ", " + this.f17721b + ", " + this.f17744y + ", [" + this.f17729j + ", " + this.f17730k + ", " + this.f17731l + "], [" + this.f17737r + ", " + this.f17738s + "])";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17720a);
        parcel.writeString(this.f17724e);
        parcel.writeString(this.f17725f);
        parcel.writeString(this.f17722c);
        parcel.writeInt(this.f17721b);
        parcel.writeInt(this.f17726g);
        parcel.writeInt(this.f17729j);
        parcel.writeInt(this.f17730k);
        parcel.writeFloat(this.f17731l);
        parcel.writeInt(this.f17732m);
        parcel.writeFloat(this.f17733n);
        parcel.writeInt(this.f17735p != null ? 1 : 0);
        byte[] bArr = this.f17735p;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f17734o);
        parcel.writeParcelable(this.f17736q, i10);
        parcel.writeInt(this.f17737r);
        parcel.writeInt(this.f17738s);
        parcel.writeInt(this.f17739t);
        parcel.writeInt(this.f17740u);
        parcel.writeInt(this.f17741v);
        parcel.writeInt(this.f17743x);
        parcel.writeString(this.f17744y);
        parcel.writeInt(this.f17745z);
        parcel.writeLong(this.f17742w);
        int size = this.f17727h.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeByteArray((byte[]) this.f17727h.get(i11));
        }
        parcel.writeParcelable(this.f17728i, 0);
        parcel.writeParcelable(this.f17723d, 0);
    }

    public static o a(String str, String str2, int i10, int i11, int i12, int i13, List list, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, String str3) {
        return a(str, str2, i10, i11, i12, i13, -1, -1, -1, list, dVar, 0, str3, null);
    }

    public static o a(String str, String str2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, List list, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, int i17, String str3, com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar) {
        return new o(str, null, str2, null, i10, i11, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i12, i13, i14, i15, i16, i17, str3, -1, Long.MAX_VALUE, list, dVar, bVar);
    }

    public static o a(String str, String str2, int i10, String str3, int i11, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, long j10, List list) {
        return new o(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i10, str3, i11, j10, list, dVar, null);
    }

    public static o a(String str, String str2, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar) {
        return new o(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, dVar, null);
    }

    public final MediaFormat a() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", this.f17725f);
        String str = this.f17744y;
        if (str != null) {
            mediaFormat.setString("language", str);
        }
        a(mediaFormat, "max-input-size", this.f17726g);
        a(mediaFormat, "width", this.f17729j);
        a(mediaFormat, "height", this.f17730k);
        float f10 = this.f17731l;
        if (f10 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f10);
        }
        a(mediaFormat, "rotation-degrees", this.f17732m);
        a(mediaFormat, "channel-count", this.f17737r);
        a(mediaFormat, "sample-rate", this.f17738s);
        a(mediaFormat, "encoder-delay", this.f17740u);
        a(mediaFormat, "encoder-padding", this.f17741v);
        for (int i10 = 0; i10 < this.f17727h.size(); i10++) {
            mediaFormat.setByteBuffer(m.a("csd-", i10), ByteBuffer.wrap((byte[]) this.f17727h.get(i10)));
        }
        com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar = this.f17736q;
        if (cVar != null) {
            a(mediaFormat, "color-transfer", cVar.f18131c);
            a(mediaFormat, "color-standard", cVar.f18129a);
            a(mediaFormat, "color-range", cVar.f18130b);
            byte[] bArr = cVar.f18132d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        return mediaFormat;
    }

    public o(Parcel parcel) {
        this.f17720a = parcel.readString();
        this.f17724e = parcel.readString();
        this.f17725f = parcel.readString();
        this.f17722c = parcel.readString();
        this.f17721b = parcel.readInt();
        this.f17726g = parcel.readInt();
        this.f17729j = parcel.readInt();
        this.f17730k = parcel.readInt();
        this.f17731l = parcel.readFloat();
        this.f17732m = parcel.readInt();
        this.f17733n = parcel.readFloat();
        this.f17735p = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.f17734o = parcel.readInt();
        this.f17736q = (com.fyber.inneractive.sdk.player.exoplayer2.video.c) parcel.readParcelable(com.fyber.inneractive.sdk.player.exoplayer2.video.c.class.getClassLoader());
        this.f17737r = parcel.readInt();
        this.f17738s = parcel.readInt();
        this.f17739t = parcel.readInt();
        this.f17740u = parcel.readInt();
        this.f17741v = parcel.readInt();
        this.f17743x = parcel.readInt();
        this.f17744y = parcel.readString();
        this.f17745z = parcel.readInt();
        this.f17742w = parcel.readLong();
        int i10 = parcel.readInt();
        this.f17727h = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f17727h.add(parcel.createByteArray());
        }
        this.f17728i = (com.fyber.inneractive.sdk.player.exoplayer2.drm.d) parcel.readParcelable(com.fyber.inneractive.sdk.player.exoplayer2.drm.d.class.getClassLoader());
        this.f17723d = (com.fyber.inneractive.sdk.player.exoplayer2.metadata.b) parcel.readParcelable(com.fyber.inneractive.sdk.player.exoplayer2.metadata.b.class.getClassLoader());
    }

    public static void a(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }
}

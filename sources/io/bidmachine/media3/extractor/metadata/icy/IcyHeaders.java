package io.bidmachine.media3.extractor.metadata.icy;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class IcyHeaders implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61770f;

    public IcyHeaders(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, int i11) {
        Assertions.checkArgument(i11 == -1 || i11 > 0);
        this.f61765a = i10;
        this.f61766b = str;
        this.f61767c = str2;
        this.f61768d = str3;
        this.f61769e = z10;
        this.f61770f = i11;
    }

    @Nullable
    public static IcyHeaders parse(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        Log.w("IcyHeaders", "Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        Log.w("IcyHeaders", "Invalid bitrate header: " + str4);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        Log.w("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        Log.w("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z10) {
            return new IcyHeaders(i10, str, str2, str3, zEquals, i12);
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.f61765a == icyHeaders.f61765a && Objects.equals(this.f61766b, icyHeaders.f61766b) && Objects.equals(this.f61767c, icyHeaders.f61767c) && Objects.equals(this.f61768d, icyHeaders.f61768d) && this.f61769e == icyHeaders.f61769e && this.f61770f == icyHeaders.f61770f;
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        int i10 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f61765a) * 31;
        String str = this.f61766b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f61767c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f61768d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f61769e ? 1 : 0)) * 31) + this.f61770f;
    }

    @Override // io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        String str = this.f61767c;
        if (str != null) {
            bVar.setStation(str);
        }
        String str2 = this.f61766b;
        if (str2 != null) {
            bVar.setGenre(str2);
        }
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f61767c + "\", genre=\"" + this.f61766b + "\", bitrate=" + this.f61765a + ", metadataInterval=" + this.f61770f;
    }
}

package io.bidmachine.media3.exoplayer.hls;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f59836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f59837c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f59840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f59842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f59843f;

        public a(int i10, int i11, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.f59838a = i10;
            this.f59839b = i11;
            this.f59840c = str;
            this.f59841d = str2;
            this.f59842e = str3;
            this.f59843f = str4;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59838a == aVar.f59838a && this.f59839b == aVar.f59839b && TextUtils.equals(this.f59840c, aVar.f59840c) && TextUtils.equals(this.f59841d, aVar.f59841d) && TextUtils.equals(this.f59842e, aVar.f59842e) && TextUtils.equals(this.f59843f, aVar.f59843f);
        }

        public int hashCode() {
            int i10 = ((this.f59838a * 31) + this.f59839b) * 31;
            String str = this.f59840c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f59841d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f59842e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f59843f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public r(@Nullable String str, @Nullable String str2, List<a> list) {
        this.f59835a = str;
        this.f59836b = str2;
        this.f59837c = Collections.unmodifiableList(new ArrayList(list));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return TextUtils.equals(this.f59835a, rVar.f59835a) && TextUtils.equals(this.f59836b, rVar.f59836b) && this.f59837c.equals(rVar.f59837c);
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
        String str = this.f59835a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f59836b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f59837c.hashCode();
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HlsTrackMetadataEntry");
        if (this.f59835a != null) {
            str = " [" + this.f59835a + ", " + this.f59836b + C3411b4.j.f36702e;
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}

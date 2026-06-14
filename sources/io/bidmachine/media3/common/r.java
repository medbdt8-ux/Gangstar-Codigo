package io.bidmachine.media3.common;

import androidx.annotation.Nullable;
import com.google.common.primitives.Longs;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.Util;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[] f57904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57905b;

    public interface a {
        @Nullable
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @Nullable
        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.b bVar) {
        }
    }

    public r(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    public r copyWithAppendedEntries(a... aVarArr) {
        return aVarArr.length == 0 ? this : new r(this.f57905b, (a[]) Util.nullSafeArrayConcatenation(this.f57904a, aVarArr));
    }

    public r copyWithAppendedEntriesFrom(@Nullable r rVar) {
        return rVar == null ? this : copyWithAppendedEntries(rVar.f57904a);
    }

    public r copyWithPresentationTimeUs(long j10) {
        return this.f57905b == j10 ? this : new r(j10, this.f57904a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return Arrays.equals(this.f57904a, rVar.f57904a) && this.f57905b == rVar.f57905b;
    }

    public a get(int i10) {
        return this.f57904a[i10];
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f57904a) * 31) + Longs.hashCode(this.f57905b);
    }

    public int length() {
        return this.f57904a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("entries=");
        sb2.append(Arrays.toString(this.f57904a));
        if (this.f57905b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f57905b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public r(long j10, a... aVarArr) {
        this.f57905b = j10;
        this.f57904a = aVarArr;
    }

    public r(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    public r(long j10, List<? extends a> list) {
        this(j10, (a[]) list.toArray(new a[0]));
    }
}

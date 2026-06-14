package r8;

import androidx.annotation.Nullable;
import com.google.common.collect.ComparisonChain;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import r8.c;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82340a;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator f82341d = new Comparator() { // from class: r8.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.a.b((c.a) obj, (c.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f82342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f82343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82344c;

        public a(long j10, long j11, int i10) {
            Assertions.checkArgument(j10 < j11);
            this.f82342a = j10;
            this.f82343b = j11;
            this.f82344c = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(a aVar, a aVar2) {
            return ComparisonChain.start().compare(aVar.f82342a, aVar2.f82342a).compare(aVar.f82343b, aVar2.f82343b).compare(aVar.f82344c, aVar2.f82344c).result();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f82342a == aVar.f82342a && this.f82343b == aVar.f82343b && this.f82344c == aVar.f82344c;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f82342a), Long.valueOf(this.f82343b), Integer.valueOf(this.f82344c));
        }

        public String toString() {
            return Util.formatInvariant("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f82342a), Long.valueOf(this.f82343b), Integer.valueOf(this.f82344c));
        }
    }

    public c(List<a> list) {
        this.f82340a = list;
        Assertions.checkArgument(!a(list));
    }

    private static boolean a(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = ((a) list.get(0)).f82343b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (((a) list.get(i10)).f82342a < j10) {
                return true;
            }
            j10 = ((a) list.get(i10)).f82343b;
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f82340a.equals(((c) obj).f82340a);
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
        return this.f82340a.hashCode();
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f82340a;
    }
}

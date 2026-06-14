package io.bidmachine.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends v7.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f59742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f59744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f59745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f59746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f59748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f59750m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f59751n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f59752o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f59753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final DrmInitData f59754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f59755r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f59756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map f59757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f59758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final h f59759v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImmutableList f59760w;

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.hls.playlist.c$c, reason: collision with other inner class name */
    public static final class C0843c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f59766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f59767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f59768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f59769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f59770f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f59771g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f59772h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f59773i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f59774j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f59775k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ImmutableList f59776l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ImmutableList f59777m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final ImmutableList f59778n;

        public C0843c(String str, @Nullable Uri uri, @Nullable Uri uri2, long j10, long j11, long j12, long j13, List<String> list, boolean z10, long j14, long j15, List<String> list2, List<String> list3, List<b> list4) {
            Assertions.checkArgument((uri == null || uri2 == null) && !(uri == null && uri2 == null));
            this.f59765a = str;
            this.f59766b = uri;
            this.f59767c = uri2;
            this.f59768d = j10;
            this.f59769e = j11;
            this.f59770f = j12;
            this.f59771g = j13;
            this.f59772h = list;
            this.f59773i = z10;
            this.f59774j = j14;
            this.f59775k = j15;
            this.f59776l = ImmutableList.copyOf((Collection) list2);
            this.f59777m = ImmutableList.copyOf((Collection) list3);
            this.f59778n = ImmutableList.copyOf((Collection) list4);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0843c)) {
                return false;
            }
            C0843c c0843c = (C0843c) obj;
            return this.f59768d == c0843c.f59768d && this.f59769e == c0843c.f59769e && this.f59770f == c0843c.f59770f && this.f59771g == c0843c.f59771g && this.f59773i == c0843c.f59773i && this.f59774j == c0843c.f59774j && this.f59775k == c0843c.f59775k && Objects.equals(this.f59765a, c0843c.f59765a) && Objects.equals(this.f59766b, c0843c.f59766b) && Objects.equals(this.f59767c, c0843c.f59767c) && Objects.equals(this.f59772h, c0843c.f59772h) && Objects.equals(this.f59776l, c0843c.f59776l) && Objects.equals(this.f59777m, c0843c.f59777m) && Objects.equals(this.f59778n, c0843c.f59778n);
        }

        public int hashCode() {
            return Objects.hash(this.f59765a, this.f59766b, this.f59767c, Long.valueOf(this.f59768d), Long.valueOf(this.f59769e), Long.valueOf(this.f59770f), Long.valueOf(this.f59771g), this.f59772h, Boolean.valueOf(this.f59773i), Long.valueOf(this.f59774j), Long.valueOf(this.f59775k), this.f59776l, this.f59777m, this.f59778n);
        }
    }

    public static final class d extends g {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f59779m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f59780n;

        public d(String str, @Nullable f fVar, long j10, int i10, long j11, @Nullable DrmInitData drmInitData, @Nullable String str2, @Nullable String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, fVar, j10, i10, j11, drmInitData, str2, str3, j12, j13, z10);
            this.f59779m = z11;
            this.f59780n = z12;
        }

        public d copyWith(long j10, int i10) {
            return new d(this.f59786a, this.f59787b, this.f59788c, i10, j10, this.f59791g, this.f59792h, this.f59793i, this.f59794j, this.f59795k, this.f59796l, this.f59779m, this.f59780n);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f59781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59783c;

        public e(Uri uri, long j10, int i10) {
            this.f59781a = uri;
            this.f59782b = j10;
            this.f59783c = i10;
        }
    }

    public static class g implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f59787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f59788c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f59789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f59790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final DrmInitData f59791g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f59792h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f59793i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f59794j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f59795k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f59796l;

        private g(String str, f fVar, long j10, int i10, long j11, DrmInitData drmInitData, String str2, String str3, long j12, long j13, boolean z10) {
            this.f59786a = str;
            this.f59787b = fVar;
            this.f59788c = j10;
            this.f59789e = i10;
            this.f59790f = j11;
            this.f59791g = drmInitData;
            this.f59792h = str2;
            this.f59793i = str3;
            this.f59794j = j12;
            this.f59795k = j13;
            this.f59796l = z10;
        }

        @Override // java.lang.Comparable
        public int compareTo(Long l10) {
            if (this.f59790f > l10.longValue()) {
                return 1;
            }
            return this.f59790f < l10.longValue() ? -1 : 0;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f59798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f59799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f59800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f59801e;

        public h(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f59797a = j10;
            this.f59798b = z10;
            this.f59799c = j11;
            this.f59800d = j12;
            this.f59801e = z11;
        }
    }

    public c(int i10, String str, List<String> list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, @Nullable DrmInitData drmInitData, List<f> list2, List<d> list3, h hVar, Map<Uri, e> map, List<C0843c> list4) {
        super(str, list, z12);
        this.f59741d = i10;
        this.f59745h = j11;
        this.f59744g = z10;
        this.f59746i = z11;
        this.f59747j = i11;
        this.f59748k = j12;
        this.f59749l = i12;
        this.f59750m = j13;
        this.f59751n = j14;
        this.f59752o = z13;
        this.f59753p = z14;
        this.f59754q = drmInitData;
        this.f59755r = ImmutableList.copyOf((Collection) list2);
        this.f59756s = ImmutableList.copyOf((Collection) list3);
        this.f59757t = ImmutableMap.copyOf((Map) map);
        this.f59760w = ImmutableList.copyOf((Collection) list4);
        if (!list3.isEmpty()) {
            d dVar = (d) Iterables.getLast(list3);
            this.f59758u = dVar.f59790f + dVar.f59788c;
        } else if (list2.isEmpty()) {
            this.f59758u = 0L;
        } else {
            f fVar = (f) Iterables.getLast(list2);
            this.f59758u = fVar.f59790f + fVar.f59788c;
        }
        this.f59742e = j10 != -9223372036854775807L ? j10 >= 0 ? Math.min(this.f59758u, j10) : Math.max(0L, this.f59758u + j10) : -9223372036854775807L;
        this.f59743f = j10 >= 0;
        this.f59759v = hVar;
    }

    @Override // v7.d, io.bidmachine.media3.exoplayer.offline.u
    public c copy(List<StreamKey> list) {
        return this;
    }

    public c copyWith(long j10, int i10) {
        return new c(this.f59741d, this.f82865a, this.f82866b, this.f59742e, this.f59744g, j10, true, i10, this.f59748k, this.f59749l, this.f59750m, this.f59751n, this.f82867c, this.f59752o, this.f59753p, this.f59754q, this.f59755r, this.f59756s, this.f59759v, this.f59757t, this.f59760w);
    }

    public c copyWithEndTag() {
        return this.f59752o ? this : new c(this.f59741d, this.f82865a, this.f82866b, this.f59742e, this.f59744g, this.f59745h, this.f59746i, this.f59747j, this.f59748k, this.f59749l, this.f59750m, this.f59751n, this.f82867c, true, this.f59753p, this.f59754q, this.f59755r, this.f59756s, this.f59759v, this.f59757t, this.f59760w);
    }

    public long getEndTimeUs() {
        return this.f59745h + this.f59758u;
    }

    public boolean isNewerThan(@Nullable c cVar) {
        if (cVar == null) {
            return true;
        }
        long j10 = this.f59748k;
        long j11 = cVar.f59748k;
        if (j10 > j11) {
            return true;
        }
        if (j10 < j11) {
            return false;
        }
        int size = this.f59755r.size() - cVar.f59755r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f59756s.size();
        int size3 = cVar.f59756s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f59752o && !cVar.f59752o;
        }
        return true;
    }

    public static final class f extends g {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final String f59784m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final List f59785n;

        public f(String str, long j10, long j11, @Nullable String str2, @Nullable String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, ImmutableList.of());
        }

        public f copyWith(long j10, int i10) {
            ArrayList arrayList = new ArrayList();
            long j11 = j10;
            for (int i11 = 0; i11 < this.f59785n.size(); i11++) {
                d dVar = (d) this.f59785n.get(i11);
                arrayList.add(dVar.copyWith(j11, i10));
                j11 += dVar.f59788c;
            }
            return new f(this.f59786a, this.f59787b, this.f59784m, this.f59788c, i10, j10, this.f59791g, this.f59792h, this.f59793i, this.f59794j, this.f59795k, this.f59796l, arrayList);
        }

        public f(String str, @Nullable f fVar, String str2, long j10, int i10, long j11, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j12, long j13, boolean z10, List<d> list) {
            super(str, fVar, j10, i10, j11, drmInitData, str3, str4, j12, j13, z10);
            this.f59784m = str2;
            this.f59785n = ImmutableList.copyOf((Collection) list);
        }
    }

    @Override // v7.d, io.bidmachine.media3.exoplayer.offline.u
    public /* bridge */ /* synthetic */ Object copy(List list) {
        return copy((List<StreamKey>) list);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final double f59763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f59764d;

        public b(String str, double d10) {
            this.f59761a = str;
            this.f59762b = 2;
            this.f59763c = d10;
            this.f59764d = null;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f59762b == bVar.f59762b && Double.compare(this.f59763c, bVar.f59763c) == 0 && Objects.equals(this.f59761a, bVar.f59761a) && Objects.equals(this.f59764d, bVar.f59764d);
        }

        public double getDoubleValue() {
            Assertions.checkState(this.f59762b == 2);
            return this.f59763c;
        }

        public String getTextValue() {
            Assertions.checkState(this.f59762b != 2);
            return (String) Assertions.checkNotNull(this.f59764d);
        }

        public int hashCode() {
            return Objects.hash(this.f59761a, Integer.valueOf(this.f59762b), Double.valueOf(this.f59763c), this.f59764d);
        }

        public b(String str, String str2, int i10) {
            boolean z10 = true;
            if (i10 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
                z10 = false;
            }
            Assertions.checkState(z10);
            this.f59761a = str;
            this.f59762b = i10;
            this.f59764d = str2;
            this.f59763c = 0.0d;
        }
    }
}

package io.odeeo.internal.d;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.d.g;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.d0.a;
import io.odeeo.internal.w0.h1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public abstract class y0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f71349a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g.a<y0> f71350b = new g.a() { // from class: za.s1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.y0.a(bundle);
        }
    };

    public class a extends y0 {
        @Override // io.odeeo.internal.d.y0
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // io.odeeo.internal.d.y0
        public b getPeriod(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.odeeo.internal.d.y0
        public int getPeriodCount() {
            return 0;
        }

        @Override // io.odeeo.internal.d.y0
        public Object getUidOfPeriod(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.odeeo.internal.d.y0
        public d getWindow(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.odeeo.internal.d.y0
        public int getWindowCount() {
            return 0;
        }
    }

    public static final class b implements g {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g.a<b> f71351h = new g.a() { // from class: za.t1
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return y0.b.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Object f71352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Object f71353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f71354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f71355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f71356e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f71357f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public io.odeeo.internal.d0.a f71358g = io.odeeo.internal.d0.a.f71482g;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return io.odeeo.internal.s0.g0.areEqual(this.f71352a, bVar.f71352a) && io.odeeo.internal.s0.g0.areEqual(this.f71353b, bVar.f71353b) && this.f71354c == bVar.f71354c && this.f71355d == bVar.f71355d && this.f71356e == bVar.f71356e && this.f71357f == bVar.f71357f && io.odeeo.internal.s0.g0.areEqual(this.f71358g, bVar.f71358g);
        }

        public int getAdCountInAdGroup(int i10) {
            return this.f71358g.getAdGroup(i10).f71493b;
        }

        public long getAdDurationUs(int i10, int i11) {
            a.C0949a adGroup = this.f71358g.getAdGroup(i10);
            if (adGroup.f71493b != -1) {
                return adGroup.f71496e[i11];
            }
            return -9223372036854775807L;
        }

        public int getAdGroupCount() {
            return this.f71358g.f71486b;
        }

        public int getAdGroupIndexAfterPositionUs(long j10) {
            return this.f71358g.getAdGroupIndexAfterPositionUs(j10, this.f71355d);
        }

        public int getAdGroupIndexForPositionUs(long j10) {
            return this.f71358g.getAdGroupIndexForPositionUs(j10, this.f71355d);
        }

        public long getAdGroupTimeUs(int i10) {
            return this.f71358g.getAdGroup(i10).f71492a;
        }

        public long getAdResumePositionUs() {
            return this.f71358g.f71487c;
        }

        @Nullable
        public Object getAdsId() {
            return this.f71358g.f71485a;
        }

        public long getContentResumeOffsetUs(int i10) {
            return this.f71358g.getAdGroup(i10).f71497f;
        }

        public long getDurationMs() {
            return io.odeeo.internal.s0.g0.usToMs(this.f71355d);
        }

        public long getDurationUs() {
            return this.f71355d;
        }

        public int getFirstAdIndexToPlay(int i10) {
            return this.f71358g.getAdGroup(i10).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i10, int i11) {
            return this.f71358g.getAdGroup(i10).getNextAdIndexToPlay(i11);
        }

        public long getPositionInWindowMs() {
            return io.odeeo.internal.s0.g0.usToMs(this.f71356e);
        }

        public long getPositionInWindowUs() {
            return this.f71356e;
        }

        public int getRemovedAdGroupCount() {
            return this.f71358g.f71489e;
        }

        public boolean hasPlayedAdGroup(int i10) {
            return !this.f71358g.getAdGroup(i10).hasUnplayedAds();
        }

        public int hashCode() {
            Object obj = this.f71352a;
            int iHashCode = ((obj == null ? 0 : obj.hashCode()) + Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31;
            Object obj2 = this.f71353b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f71354c) * 31;
            long j10 = this.f71355d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f71356e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f71357f ? 1 : 0)) * 31) + this.f71358g.hashCode();
        }

        public boolean isServerSideInsertedAdGroup(int i10) {
            return this.f71358g.getAdGroup(i10).f71498g;
        }

        public b set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11) {
            return set(obj, obj2, i10, j10, j11, io.odeeo.internal.d0.a.f71482g, false);
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(a(0), this.f71354c);
            bundle.putLong(a(1), this.f71355d);
            bundle.putLong(a(2), this.f71356e);
            bundle.putBoolean(a(3), this.f71357f);
            bundle.putBundle(a(4), this.f71358g.toBundle());
            return bundle;
        }

        public static b a(Bundle bundle) {
            int i10 = bundle.getInt(a(0), 0);
            long j10 = bundle.getLong(a(1), -9223372036854775807L);
            long j11 = bundle.getLong(a(2), 0L);
            boolean z10 = bundle.getBoolean(a(3));
            Bundle bundle2 = bundle.getBundle(a(4));
            io.odeeo.internal.d0.a aVar = bundle2 != null ? (io.odeeo.internal.d0.a) io.odeeo.internal.d0.a.f71484i.fromBundle(bundle2) : io.odeeo.internal.d0.a.f71482g;
            b bVar = new b();
            bVar.set(null, null, i10, j10, j11, aVar, z10);
            return bVar;
        }

        public b set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11, io.odeeo.internal.d0.a aVar, boolean z10) {
            this.f71352a = obj;
            this.f71353b = obj2;
            this.f71354c = i10;
            this.f71355d = j10;
            this.f71356e = j11;
            this.f71358g = aVar;
            this.f71357f = z10;
            return this;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public static final class c extends y0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h1<d> f71359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h1<b> f71360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f71361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f71362f;

        public c(h1<d> h1Var, h1<b> h1Var2, int[] iArr) {
            io.odeeo.internal.s0.a.checkArgument(h1Var.size() == iArr.length);
            this.f71359c = h1Var;
            this.f71360d = h1Var2;
            this.f71361e = iArr;
            this.f71362f = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f71362f[iArr[i10]] = i10;
            }
        }

        @Override // io.odeeo.internal.d.y0
        public int getFirstWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            if (z10) {
                return this.f71361e[0];
            }
            return 0;
        }

        @Override // io.odeeo.internal.d.y0
        public int getIndexOfPeriod(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.d.y0
        public int getLastWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            return z10 ? this.f71361e[getWindowCount() - 1] : getWindowCount() - 1;
        }

        @Override // io.odeeo.internal.d.y0
        public int getNextWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getLastWindowIndex(z10)) {
                return z10 ? this.f71361e[this.f71362f[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return getFirstWindowIndex(z10);
            }
            return -1;
        }

        @Override // io.odeeo.internal.d.y0
        public b getPeriod(int i10, b bVar, boolean z10) {
            b bVar2 = this.f71360d.get(i10);
            bVar.set(bVar2.f71352a, bVar2.f71353b, bVar2.f71354c, bVar2.f71355d, bVar2.f71356e, bVar2.f71358g, bVar2.f71357f);
            return bVar;
        }

        @Override // io.odeeo.internal.d.y0
        public int getPeriodCount() {
            return this.f71360d.size();
        }

        @Override // io.odeeo.internal.d.y0
        public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getFirstWindowIndex(z10)) {
                return z10 ? this.f71361e[this.f71362f[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return getLastWindowIndex(z10);
            }
            return -1;
        }

        @Override // io.odeeo.internal.d.y0
        public Object getUidOfPeriod(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.d.y0
        public d getWindow(int i10, d dVar, long j10) {
            d dVar2 = this.f71359c.get(i10);
            dVar.set(dVar2.f71367a, dVar2.f71369c, dVar2.f71370d, dVar2.f71371e, dVar2.f71372f, dVar2.f71373g, dVar2.f71374h, dVar2.f71375i, dVar2.f71377k, dVar2.f71379m, dVar2.f71380n, dVar2.f71381o, dVar2.f71382p, dVar2.f71383q);
            dVar.f71378l = dVar2.f71378l;
            return dVar;
        }

        @Override // io.odeeo.internal.d.y0
        public int getWindowCount() {
            return this.f71359c.size();
        }
    }

    public static final class d implements g {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Object f71363r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Object f71364s = new Object();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final z f71365t = new z.c().setMediaId("com.google.android.exoplayer2.Timeline").setUri(Uri.EMPTY).build();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final g.a<d> f71366u = new g.a() { // from class: za.u1
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return y0.d.a(bundle);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        @Deprecated
        public Object f71368b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f71370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f71371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f71372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f71373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f71374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f71375i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Deprecated
        public boolean f71376j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public z.g f71377k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f71378l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f71379m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f71380n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f71381o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f71382p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f71383q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f71367a = f71363r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z f71369c = f71365t;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return io.odeeo.internal.s0.g0.areEqual(this.f71367a, dVar.f71367a) && io.odeeo.internal.s0.g0.areEqual(this.f71369c, dVar.f71369c) && io.odeeo.internal.s0.g0.areEqual(this.f71370d, dVar.f71370d) && io.odeeo.internal.s0.g0.areEqual(this.f71377k, dVar.f71377k) && this.f71371e == dVar.f71371e && this.f71372f == dVar.f71372f && this.f71373g == dVar.f71373g && this.f71374h == dVar.f71374h && this.f71375i == dVar.f71375i && this.f71378l == dVar.f71378l && this.f71379m == dVar.f71379m && this.f71380n == dVar.f71380n && this.f71381o == dVar.f71381o && this.f71382p == dVar.f71382p && this.f71383q == dVar.f71383q;
        }

        public long getCurrentUnixTimeMs() {
            return io.odeeo.internal.s0.g0.getNowUnixTimeMs(this.f71373g);
        }

        public long getDefaultPositionMs() {
            return io.odeeo.internal.s0.g0.usToMs(this.f71379m);
        }

        public long getDefaultPositionUs() {
            return this.f71379m;
        }

        public long getDurationMs() {
            return io.odeeo.internal.s0.g0.usToMs(this.f71380n);
        }

        public long getDurationUs() {
            return this.f71380n;
        }

        public long getPositionInFirstPeriodMs() {
            return io.odeeo.internal.s0.g0.usToMs(this.f71383q);
        }

        public long getPositionInFirstPeriodUs() {
            return this.f71383q;
        }

        public int hashCode() {
            int iHashCode = (((this.f71367a.hashCode() + Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31) + this.f71369c.hashCode()) * 31;
            Object obj = this.f71370d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            z.g gVar = this.f71377k;
            int iHashCode3 = gVar != null ? gVar.hashCode() : 0;
            long j10 = this.f71371e;
            int i10 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f71372f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f71373g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f71374h ? 1 : 0)) * 31) + (this.f71375i ? 1 : 0)) * 31) + (this.f71378l ? 1 : 0)) * 31;
            long j13 = this.f71379m;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f71380n;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f71381o) * 31) + this.f71382p) * 31;
            long j15 = this.f71383q;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public boolean isLive() {
            io.odeeo.internal.s0.a.checkState(this.f71376j == (this.f71377k != null));
            return this.f71377k != null;
        }

        public d set(Object obj, @Nullable z zVar, @Nullable Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, @Nullable z.g gVar, long j13, long j14, int i10, int i11, long j15) {
            z.h hVar;
            this.f71367a = obj;
            this.f71369c = zVar != null ? zVar : f71365t;
            this.f71368b = (zVar == null || (hVar = zVar.f71387b) == null) ? null : hVar.f71461i;
            this.f71370d = obj2;
            this.f71371e = j10;
            this.f71372f = j11;
            this.f71373g = j12;
            this.f71374h = z10;
            this.f71375i = z11;
            this.f71376j = gVar != null;
            this.f71377k = gVar;
            this.f71379m = j13;
            this.f71380n = j14;
            this.f71381o = i10;
            this.f71382p = i11;
            this.f71383q = j15;
            this.f71378l = false;
            return this;
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            return a(false);
        }

        public final Bundle a(boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putBundle(a(1), (z10 ? z.f71384h : this.f71369c).toBundle());
            bundle.putLong(a(2), this.f71371e);
            bundle.putLong(a(3), this.f71372f);
            bundle.putLong(a(4), this.f71373g);
            bundle.putBoolean(a(5), this.f71374h);
            bundle.putBoolean(a(6), this.f71375i);
            z.g gVar = this.f71377k;
            if (gVar != null) {
                bundle.putBundle(a(7), gVar.toBundle());
            }
            bundle.putBoolean(a(8), this.f71378l);
            bundle.putLong(a(9), this.f71379m);
            bundle.putLong(a(10), this.f71380n);
            bundle.putInt(a(11), this.f71381o);
            bundle.putInt(a(12), this.f71382p);
            bundle.putLong(a(13), this.f71383q);
            return bundle;
        }

        public static d a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(a(1));
            z zVar = bundle2 != null ? (z) z.f71385i.fromBundle(bundle2) : null;
            long j10 = bundle.getLong(a(2), -9223372036854775807L);
            long j11 = bundle.getLong(a(3), -9223372036854775807L);
            long j12 = bundle.getLong(a(4), -9223372036854775807L);
            boolean z10 = bundle.getBoolean(a(5), false);
            boolean z11 = bundle.getBoolean(a(6), false);
            Bundle bundle3 = bundle.getBundle(a(7));
            z.g gVar = bundle3 != null ? (z.g) z.g.f71442g.fromBundle(bundle3) : null;
            boolean z12 = bundle.getBoolean(a(8), false);
            long j13 = bundle.getLong(a(9), 0L);
            long j14 = bundle.getLong(a(10), -9223372036854775807L);
            int i10 = bundle.getInt(a(11), 0);
            int i11 = bundle.getInt(a(12), 0);
            long j15 = bundle.getLong(a(13), 0L);
            d dVar = new d();
            dVar.set(f71364s, zVar, null, j10, j11, j12, z10, z11, gVar, j13, j14, i10, i11, j15);
            dVar.f71378l = z12;
            return dVar;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public static y0 a(Bundle bundle) {
        h1 h1VarA = a(d.f71366u, io.odeeo.internal.s0.b.getBinder(bundle, b(0)));
        h1 h1VarA2 = a(b.f71351h, io.odeeo.internal.s0.b.getBinder(bundle, b(1)));
        int[] intArray = bundle.getIntArray(b(2));
        if (intArray == null) {
            intArray = a(h1VarA.size());
        }
        return new c(h1VarA, h1VarA2, intArray);
    }

    public static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (y0Var.getWindowCount() != getWindowCount() || y0Var.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            if (!getWindow(i10, dVar).equals(y0Var.getWindow(i10, dVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            if (!getPeriod(i11, bVar, true).equals(y0Var.getPeriod(i11, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public int getFirstWindowIndex(boolean z10) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z10) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = getPeriod(i10, bVar).f71354c;
        if (getWindow(i12, dVar).f71382p != i10) {
            return i10 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i12, i11, z10);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, dVar).f71381o;
    }

    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == getLastWindowIndex(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == getLastWindowIndex(z10) ? getFirstWindowIndex(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public final b getPeriod(int i10, b bVar) {
        return getPeriod(i10, bVar, false);
    }

    public abstract b getPeriod(int i10, b bVar, boolean z10);

    public b getPeriodByUid(Object obj, b bVar) {
        return getPeriod(getIndexOfPeriod(obj), bVar, true);
    }

    public abstract int getPeriodCount();

    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(d dVar, b bVar, int i10, long j10) {
        return getPeriodPositionUs(dVar, bVar, i10, j10);
    }

    public final Pair<Object, Long> getPeriodPositionUs(d dVar, b bVar, int i10, long j10) {
        return (Pair) io.odeeo.internal.s0.a.checkNotNull(getPeriodPosition(dVar, bVar, i10, j10, 0L));
    }

    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == getFirstWindowIndex(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == getFirstWindowIndex(z10) ? getLastWindowIndex(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object getUidOfPeriod(int i10);

    public final d getWindow(int i10, d dVar) {
        return getWindow(i10, dVar, 0L);
    }

    public abstract d getWindow(int i10, d dVar, long j10);

    public abstract int getWindowCount();

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int windowCount = getWindowCount() + Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            windowCount = (windowCount * 31) + getWindow(i10, dVar).hashCode();
        }
        int periodCount = (windowCount * 31) + getPeriodCount();
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            periodCount = (periodCount * 31) + getPeriod(i11, bVar, true).hashCode();
        }
        return periodCount;
    }

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i10, b bVar, d dVar, int i11, boolean z10) {
        return getNextPeriodIndex(i10, bVar, dVar, i11, z10) == -1;
    }

    public final Bundle toBundle(boolean z10) {
        ArrayList arrayList = new ArrayList();
        int windowCount = getWindowCount();
        d dVar = new d();
        for (int i10 = 0; i10 < windowCount; i10++) {
            arrayList.add(getWindow(i10, dVar, 0L).a(z10));
        }
        ArrayList arrayList2 = new ArrayList();
        int periodCount = getPeriodCount();
        b bVar = new b();
        for (int i11 = 0; i11 < periodCount; i11++) {
            arrayList2.add(getPeriod(i11, bVar, false).toBundle());
        }
        int[] iArr = new int[windowCount];
        if (windowCount > 0) {
            iArr[0] = getFirstWindowIndex(true);
        }
        for (int i12 = 1; i12 < windowCount; i12++) {
            iArr[i12] = getNextWindowIndex(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        io.odeeo.internal.s0.b.putBinder(bundle, b(0), new f(arrayList));
        io.odeeo.internal.s0.b.putBinder(bundle, b(1), new f(arrayList2));
        bundle.putIntArray(b(2), iArr);
        return bundle;
    }

    @Nullable
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(d dVar, b bVar, int i10, long j10, long j11) {
        return getPeriodPositionUs(dVar, bVar, i10, j10, j11);
    }

    @Nullable
    public final Pair<Object, Long> getPeriodPositionUs(d dVar, b bVar, int i10, long j10, long j11) {
        io.odeeo.internal.s0.a.checkIndex(i10, 0, getWindowCount());
        getWindow(i10, dVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.getDefaultPositionUs();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f71381o;
        getPeriod(i11, bVar);
        while (i11 < dVar.f71382p && bVar.f71356e != j10) {
            int i12 = i11 + 1;
            if (getPeriod(i12, bVar).f71356e > j10) {
                break;
            }
            i11 = i12;
        }
        getPeriod(i11, bVar, true);
        long jMin = j10 - bVar.f71356e;
        long j12 = bVar.f71355d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(io.odeeo.internal.s0.a.checkNotNull(bVar.f71353b), Long.valueOf(Math.max(0L, jMin)));
    }

    public static <T extends g> h1<T> a(g.a<T> aVar, @Nullable IBinder iBinder) {
        if (iBinder == null) {
            return h1.of();
        }
        h1.a aVar2 = new h1.a();
        h1<Bundle> list = f.getList(iBinder);
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVar2.add(aVar.fromBundle(list.get(i10)));
        }
        return aVar2.build();
    }

    public static int[] a(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    @Override // io.odeeo.internal.d.g
    public final Bundle toBundle() {
        return toBundle(false);
    }
}

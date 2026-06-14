package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s3 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s3 f23544a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g.a f23545b = new g.a() { // from class: com.google.android.exoplayer2.r3
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return s3.b(bundle);
        }
    };

    class a extends s3 {
        a() {
        }

        @Override // com.google.android.exoplayer2.s3
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.s3
        public b getPeriod(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.s3
        public int getPeriodCount() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.s3
        public Object getUidOfPeriod(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.s3
        public d getWindow(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.s3
        public int getWindowCount() {
            return 0;
        }
    }

    public static final class b implements g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final g.a f23546i = new g.a() { // from class: com.google.android.exoplayer2.t3
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return s3.b.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f23547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f23548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23549c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f23550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f23551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f23552g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AdPlaybackState f23553h = AdPlaybackState.f23671h;

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Bundle bundle) {
            int i10 = bundle.getInt(d(0), 0);
            long j10 = bundle.getLong(d(1), -9223372036854775807L);
            long j11 = bundle.getLong(d(2), 0L);
            boolean z10 = bundle.getBoolean(d(3));
            Bundle bundle2 = bundle.getBundle(d(4));
            AdPlaybackState adPlaybackState = bundle2 != null ? (AdPlaybackState) AdPlaybackState.f23673j.fromBundle(bundle2) : AdPlaybackState.f23671h;
            b bVar = new b();
            bVar.set(null, null, i10, j10, j11, adPlaybackState, z10);
            return bVar;
        }

        private static String d(int i10) {
            return Integer.toString(i10, 36);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return Util.areEqual(this.f23547a, bVar.f23547a) && Util.areEqual(this.f23548b, bVar.f23548b) && this.f23549c == bVar.f23549c && this.f23550e == bVar.f23550e && this.f23551f == bVar.f23551f && this.f23552g == bVar.f23552g && Util.areEqual(this.f23553h, bVar.f23553h);
        }

        public int getAdCountInAdGroup(int i10) {
            return this.f23553h.getAdGroup(i10).f23682b;
        }

        public long getAdDurationUs(int i10, int i11) {
            AdPlaybackState.b adGroup = this.f23553h.getAdGroup(i10);
            if (adGroup.f23682b != -1) {
                return adGroup.f23686g[i11];
            }
            return -9223372036854775807L;
        }

        public int getAdGroupCount() {
            return this.f23553h.f23675b;
        }

        public int getAdGroupIndexAfterPositionUs(long j10) {
            return this.f23553h.getAdGroupIndexAfterPositionUs(j10, this.f23550e);
        }

        public int getAdGroupIndexForPositionUs(long j10) {
            return this.f23553h.getAdGroupIndexForPositionUs(j10, this.f23550e);
        }

        public long getAdGroupTimeUs(int i10) {
            return this.f23553h.getAdGroup(i10).f23681a;
        }

        public long getAdResumePositionUs() {
            return this.f23553h.f23676c;
        }

        public int getAdState(int i10, int i11) {
            AdPlaybackState.b adGroup = this.f23553h.getAdGroup(i10);
            if (adGroup.f23682b != -1) {
                return adGroup.f23685f[i11];
            }
            return 0;
        }

        @Nullable
        public Object getAdsId() {
            return this.f23553h.f23674a;
        }

        public long getContentResumeOffsetUs(int i10) {
            return this.f23553h.getAdGroup(i10).f23687h;
        }

        public long getDurationMs() {
            return Util.usToMs(this.f23550e);
        }

        public long getDurationUs() {
            return this.f23550e;
        }

        public int getFirstAdIndexToPlay(int i10) {
            return this.f23553h.getAdGroup(i10).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i10, int i11) {
            return this.f23553h.getAdGroup(i10).getNextAdIndexToPlay(i11);
        }

        public long getPositionInWindowMs() {
            return Util.usToMs(this.f23551f);
        }

        public long getPositionInWindowUs() {
            return this.f23551f;
        }

        public int getRemovedAdGroupCount() {
            return this.f23553h.f23678f;
        }

        public boolean hasPlayedAdGroup(int i10) {
            return !this.f23553h.getAdGroup(i10).hasUnplayedAds();
        }

        public int hashCode() {
            Object obj = this.f23547a;
            int iHashCode = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f23548b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f23549c) * 31;
            long j10 = this.f23550e;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f23551f;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f23552g ? 1 : 0)) * 31) + this.f23553h.hashCode();
        }

        public boolean isServerSideInsertedAdGroup(int i10) {
            return this.f23553h.getAdGroup(i10).f23688i;
        }

        public b set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11) {
            return set(obj, obj2, i10, j10, j11, AdPlaybackState.f23671h, false);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(d(0), this.f23549c);
            bundle.putLong(d(1), this.f23550e);
            bundle.putLong(d(2), this.f23551f);
            bundle.putBoolean(d(3), this.f23552g);
            bundle.putBundle(d(4), this.f23553h.toBundle());
            return bundle;
        }

        public b set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11, AdPlaybackState adPlaybackState, boolean z10) {
            this.f23547a = obj;
            this.f23548b = obj2;
            this.f23549c = i10;
            this.f23550e = j10;
            this.f23551f = j11;
            this.f23553h = adPlaybackState;
            this.f23552g = z10;
            return this;
        }
    }

    public static final class c extends s3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImmutableList f23554c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ImmutableList f23555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f23556f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f23557g;

        public c(ImmutableList<d> immutableList, ImmutableList<b> immutableList2, int[] iArr) {
            Assertions.checkArgument(immutableList.size() == iArr.length);
            this.f23554c = immutableList;
            this.f23555e = immutableList2;
            this.f23556f = iArr;
            this.f23557g = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f23557g[iArr[i10]] = i10;
            }
        }

        @Override // com.google.android.exoplayer2.s3
        public int getFirstWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            if (z10) {
                return this.f23556f[0];
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getIndexOfPeriod(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.s3
        public int getLastWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            return z10 ? this.f23556f[getWindowCount() - 1] : getWindowCount() - 1;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getNextWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getLastWindowIndex(z10)) {
                return z10 ? this.f23556f[this.f23557g[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return getFirstWindowIndex(z10);
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.s3
        public b getPeriod(int i10, b bVar, boolean z10) {
            b bVar2 = (b) this.f23555e.get(i10);
            bVar.set(bVar2.f23547a, bVar2.f23548b, bVar2.f23549c, bVar2.f23550e, bVar2.f23551f, bVar2.f23553h, bVar2.f23552g);
            return bVar;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getPeriodCount() {
            return this.f23555e.size();
        }

        @Override // com.google.android.exoplayer2.s3
        public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getFirstWindowIndex(z10)) {
                return z10 ? this.f23556f[this.f23557g[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return getLastWindowIndex(z10);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.s3
        public Object getUidOfPeriod(int i10) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.s3
        public d getWindow(int i10, d dVar, long j10) {
            d dVar2 = (d) this.f23554c.get(i10);
            dVar.set(dVar2.f23562a, dVar2.f23564c, dVar2.f23565e, dVar2.f23566f, dVar2.f23567g, dVar2.f23568h, dVar2.f23569i, dVar2.f23570j, dVar2.f23572l, dVar2.f23574n, dVar2.f23575o, dVar2.f23576p, dVar2.f23577q, dVar2.f23578r);
            dVar.f23573m = dVar2.f23573m;
            return dVar;
        }

        @Override // com.google.android.exoplayer2.s3
        public int getWindowCount() {
            return this.f23554c.size();
        }
    }

    public static final class d implements g {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Object f23558s = new Object();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final Object f23559t = new Object();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final MediaItem f23560u = new MediaItem.c().setMediaId("com.google.android.exoplayer2.Timeline").setUri(Uri.EMPTY).build();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final g.a f23561v = new g.a() { // from class: com.google.android.exoplayer2.u3
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return s3.d.c(bundle);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f23563b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f23565e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f23566f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f23567g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f23568h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f23569i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f23570j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f23571k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public MediaItem.g f23572l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f23573m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f23574n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f23575o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f23576p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f23577q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f23578r;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f23562a = f23558s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MediaItem f23564c = f23560u;

        /* JADX INFO: Access modifiers changed from: private */
        public static d c(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(d(1));
            MediaItem mediaItem = bundle2 != null ? (MediaItem) MediaItem.f21139k.fromBundle(bundle2) : null;
            long j10 = bundle.getLong(d(2), -9223372036854775807L);
            long j11 = bundle.getLong(d(3), -9223372036854775807L);
            long j12 = bundle.getLong(d(4), -9223372036854775807L);
            boolean z10 = bundle.getBoolean(d(5), false);
            boolean z11 = bundle.getBoolean(d(6), false);
            Bundle bundle3 = bundle.getBundle(d(7));
            MediaItem.g gVar = bundle3 != null ? (MediaItem.g) MediaItem.g.f21198h.fromBundle(bundle3) : null;
            boolean z12 = bundle.getBoolean(d(8), false);
            long j13 = bundle.getLong(d(9), 0L);
            long j14 = bundle.getLong(d(10), -9223372036854775807L);
            int i10 = bundle.getInt(d(11), 0);
            int i11 = bundle.getInt(d(12), 0);
            long j15 = bundle.getLong(d(13), 0L);
            d dVar = new d();
            dVar.set(f23559t, mediaItem, null, j10, j11, j12, z10, z11, gVar, j13, j14, i10, i11, j15);
            dVar.f23573m = z12;
            return dVar;
        }

        private static String d(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle e(boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putBundle(d(1), (z10 ? MediaItem.f21138j : this.f23564c).toBundle());
            bundle.putLong(d(2), this.f23566f);
            bundle.putLong(d(3), this.f23567g);
            bundle.putLong(d(4), this.f23568h);
            bundle.putBoolean(d(5), this.f23569i);
            bundle.putBoolean(d(6), this.f23570j);
            MediaItem.g gVar = this.f23572l;
            if (gVar != null) {
                bundle.putBundle(d(7), gVar.toBundle());
            }
            bundle.putBoolean(d(8), this.f23573m);
            bundle.putLong(d(9), this.f23574n);
            bundle.putLong(d(10), this.f23575o);
            bundle.putInt(d(11), this.f23576p);
            bundle.putInt(d(12), this.f23577q);
            bundle.putLong(d(13), this.f23578r);
            return bundle;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return Util.areEqual(this.f23562a, dVar.f23562a) && Util.areEqual(this.f23564c, dVar.f23564c) && Util.areEqual(this.f23565e, dVar.f23565e) && Util.areEqual(this.f23572l, dVar.f23572l) && this.f23566f == dVar.f23566f && this.f23567g == dVar.f23567g && this.f23568h == dVar.f23568h && this.f23569i == dVar.f23569i && this.f23570j == dVar.f23570j && this.f23573m == dVar.f23573m && this.f23574n == dVar.f23574n && this.f23575o == dVar.f23575o && this.f23576p == dVar.f23576p && this.f23577q == dVar.f23577q && this.f23578r == dVar.f23578r;
        }

        public long getCurrentUnixTimeMs() {
            return Util.getNowUnixTimeMs(this.f23568h);
        }

        public long getDefaultPositionMs() {
            return Util.usToMs(this.f23574n);
        }

        public long getDefaultPositionUs() {
            return this.f23574n;
        }

        public long getDurationMs() {
            return Util.usToMs(this.f23575o);
        }

        public long getDurationUs() {
            return this.f23575o;
        }

        public long getPositionInFirstPeriodMs() {
            return Util.usToMs(this.f23578r);
        }

        public long getPositionInFirstPeriodUs() {
            return this.f23578r;
        }

        public int hashCode() {
            int iHashCode = (((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f23562a.hashCode()) * 31) + this.f23564c.hashCode()) * 31;
            Object obj = this.f23565e;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.g gVar = this.f23572l;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f23566f;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f23567g;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f23568h;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f23569i ? 1 : 0)) * 31) + (this.f23570j ? 1 : 0)) * 31) + (this.f23573m ? 1 : 0)) * 31;
            long j13 = this.f23574n;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f23575o;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f23576p) * 31) + this.f23577q) * 31;
            long j15 = this.f23578r;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public boolean isLive() {
            Assertions.checkState(this.f23571k == (this.f23572l != null));
            return this.f23572l != null;
        }

        public d set(Object obj, @Nullable MediaItem mediaItem, @Nullable Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, @Nullable MediaItem.g gVar, long j13, long j14, int i10, int i11, long j15) {
            MediaItem.h hVar;
            this.f23562a = obj;
            this.f23564c = mediaItem != null ? mediaItem : f23560u;
            this.f23563b = (mediaItem == null || (hVar = mediaItem.f21141b) == null) ? null : hVar.f21217i;
            this.f23565e = obj2;
            this.f23566f = j10;
            this.f23567g = j11;
            this.f23568h = j12;
            this.f23569i = z10;
            this.f23570j = z11;
            this.f23571k = gVar != null;
            this.f23572l = gVar;
            this.f23574n = j13;
            this.f23575o = j14;
            this.f23576p = i10;
            this.f23577q = i11;
            this.f23578r = j15;
            this.f23573m = false;
            return this;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            return e(false);
        }
    }

    protected s3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s3 b(Bundle bundle) {
        ImmutableList immutableListC = c(d.f23561v, BundleUtil.getBinder(bundle, e(0)));
        ImmutableList immutableListC2 = c(b.f23546i, BundleUtil.getBinder(bundle, e(1)));
        int[] intArray = bundle.getIntArray(e(2));
        if (intArray == null) {
            intArray = d(immutableListC.size());
        }
        return new c(immutableListC, immutableListC2, intArray);
    }

    private static ImmutableList c(g.a aVar, IBinder iBinder) {
        if (iBinder == null) {
            return ImmutableList.of();
        }
        ImmutableList.a aVar2 = new ImmutableList.a();
        ImmutableList<Bundle> list = BundleListRetriever.getList(iBinder);
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVar2.add((Object) aVar.fromBundle(list.get(i10)));
        }
        return aVar2.build();
    }

    private static int[] d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    private static String e(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(@Nullable Object obj) {
        int lastWindowIndex;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        if (s3Var.getWindowCount() != getWindowCount() || s3Var.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            if (!getWindow(i10, dVar).equals(s3Var.getWindow(i10, dVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            if (!getPeriod(i11, bVar, true).equals(s3Var.getPeriod(i11, bVar2, true))) {
                return false;
            }
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        if (firstWindowIndex != s3Var.getFirstWindowIndex(true) || (lastWindowIndex = getLastWindowIndex(true)) != s3Var.getLastWindowIndex(true)) {
            return false;
        }
        while (firstWindowIndex != lastWindowIndex) {
            int nextWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
            if (nextWindowIndex != s3Var.getNextWindowIndex(firstWindowIndex, 0, true)) {
                return false;
            }
            firstWindowIndex = nextWindowIndex;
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
        int i12 = getPeriod(i10, bVar).f23549c;
        if (getWindow(i12, dVar).f23577q != i10) {
            return i10 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i12, i11, z10);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, dVar).f23576p;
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
        return (Pair) Assertions.checkNotNull(getPeriodPositionUs(dVar, bVar, i10, j10, 0L));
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
        int windowCount = Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + getWindowCount();
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            windowCount = (windowCount * 31) + getWindow(i10, dVar).hashCode();
        }
        int periodCount = (windowCount * 31) + getPeriodCount();
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            periodCount = (periodCount * 31) + getPeriod(i11, bVar, true).hashCode();
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        while (firstWindowIndex != -1) {
            periodCount = (periodCount * 31) + firstWindowIndex;
            firstWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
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
            arrayList.add(getWindow(i10, dVar, 0L).e(z10));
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
        BundleUtil.putBinder(bundle, e(0), new BundleListRetriever(arrayList));
        BundleUtil.putBinder(bundle, e(1), new BundleListRetriever(arrayList2));
        bundle.putIntArray(e(2), iArr);
        return bundle;
    }

    @Nullable
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(d dVar, b bVar, int i10, long j10, long j11) {
        return getPeriodPositionUs(dVar, bVar, i10, j10, j11);
    }

    @Nullable
    public final Pair<Object, Long> getPeriodPositionUs(d dVar, b bVar, int i10, long j10, long j11) {
        Assertions.checkIndex(i10, 0, getWindowCount());
        getWindow(i10, dVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.getDefaultPositionUs();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f23576p;
        getPeriod(i11, bVar);
        while (i11 < dVar.f23577q && bVar.f23551f != j10) {
            int i12 = i11 + 1;
            if (getPeriod(i12, bVar).f23551f > j10) {
                break;
            }
            i11 = i12;
        }
        getPeriod(i11, bVar, true);
        long jMin = j10 - bVar.f23551f;
        long j12 = bVar.f23550e;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(Assertions.checkNotNull(bVar.f23548b), Long.valueOf(Math.max(0L, jMin)));
    }

    @Override // com.google.android.exoplayer2.g
    public final Bundle toBundle() {
        return toBundle(false);
    }
}

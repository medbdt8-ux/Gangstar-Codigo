package io.bidmachine.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Timeline {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Timeline f57639a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f57640b = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57641c = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57642d = Util.intToStringMaxRadix(2);

    public static final class Period {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f57643h = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f57644i = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f57645j = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f57646k = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57647l = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f57648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f57649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f57651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f57652e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f57653f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AdPlaybackState f57654g = AdPlaybackState.f57168g;

        public static Period fromBundle(Bundle bundle) {
            int i10 = bundle.getInt(f57643h, 0);
            long j10 = bundle.getLong(f57644i, -9223372036854775807L);
            long j11 = bundle.getLong(f57645j, 0L);
            boolean z10 = bundle.getBoolean(f57646k, false);
            Bundle bundle2 = bundle.getBundle(f57647l);
            AdPlaybackState adPlaybackStateFromBundle = bundle2 != null ? AdPlaybackState.fromBundle(bundle2) : AdPlaybackState.f57168g;
            Period period = new Period();
            period.set(null, null, i10, j10, j11, adPlaybackStateFromBundle, z10);
            return period;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Period.class.equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Objects.equals(this.f57648a, period.f57648a) && Objects.equals(this.f57649b, period.f57649b) && this.f57650c == period.f57650c && this.f57651d == period.f57651d && this.f57652e == period.f57652e && this.f57653f == period.f57653f && Objects.equals(this.f57654g, period.f57654g);
        }

        public int getAdCountInAdGroup(int i10) {
            return this.f57654g.getAdGroup(i10).f57192b;
        }

        public long getAdDurationUs(int i10, int i11) {
            AdPlaybackState.AdGroup adGroup = this.f57654g.getAdGroup(i10);
            if (adGroup.f57192b != -1) {
                return adGroup.f57197g[i11];
            }
            return -9223372036854775807L;
        }

        public int getAdGroupCount() {
            return this.f57654g.f57175b;
        }

        public int getAdGroupIndexAfterPositionUs(long j10) {
            return this.f57654g.getAdGroupIndexAfterPositionUs(j10, this.f57651d);
        }

        public int getAdGroupIndexForPositionUs(long j10) {
            return this.f57654g.getAdGroupIndexForPositionUs(j10, this.f57651d);
        }

        public long getAdGroupTimeUs(int i10) {
            return this.f57654g.getAdGroup(i10).f57191a;
        }

        public long getAdResumePositionUs() {
            return this.f57654g.f57176c;
        }

        public int getAdState(int i10, int i11) {
            AdPlaybackState.AdGroup adGroup = this.f57654g.getAdGroup(i10);
            if (adGroup.f57192b != -1) {
                return adGroup.f57196f[i11];
            }
            return 0;
        }

        @Nullable
        public Object getAdsId() {
            return this.f57654g.f57174a;
        }

        public long getContentResumeOffsetUs(int i10) {
            return this.f57654g.getAdGroup(i10).f57199i;
        }

        public long getDurationMs() {
            return Util.usToMs(this.f57651d);
        }

        public long getDurationUs() {
            return this.f57651d;
        }

        public int getFirstAdIndexToPlay(int i10) {
            return this.f57654g.getAdGroup(i10).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i10, int i11) {
            return this.f57654g.getAdGroup(i10).getNextAdIndexToPlay(i11);
        }

        public long getPositionInWindowMs() {
            return Util.usToMs(this.f57652e);
        }

        public long getPositionInWindowUs() {
            return this.f57652e;
        }

        public int getRemovedAdGroupCount() {
            return this.f57654g.f57178e;
        }

        public boolean hasPlayedAdGroup(int i10) {
            return !this.f57654g.getAdGroup(i10).hasUnplayedAds();
        }

        public int hashCode() {
            Object obj = this.f57648a;
            int iHashCode = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f57649b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f57650c) * 31;
            long j10 = this.f57651d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f57652e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f57653f ? 1 : 0)) * 31) + this.f57654g.hashCode();
        }

        public boolean isLivePostrollPlaceholder(int i10) {
            return i10 == getAdGroupCount() - 1 && this.f57654g.isLivePostrollPlaceholder(i10);
        }

        public boolean isServerSideInsertedAdGroup(int i10) {
            return this.f57654g.getAdGroup(i10).f57200j;
        }

        public Period set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11) {
            return set(obj, obj2, i10, j10, j11, AdPlaybackState.f57168g, false);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i10 = this.f57650c;
            if (i10 != 0) {
                bundle.putInt(f57643h, i10);
            }
            long j10 = this.f57651d;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f57644i, j10);
            }
            long j11 = this.f57652e;
            if (j11 != 0) {
                bundle.putLong(f57645j, j11);
            }
            boolean z10 = this.f57653f;
            if (z10) {
                bundle.putBoolean(f57646k, z10);
            }
            if (!this.f57654g.equals(AdPlaybackState.f57168g)) {
                bundle.putBundle(f57647l, this.f57654g.toBundle());
            }
            return bundle;
        }

        public Period set(@Nullable Object obj, @Nullable Object obj2, int i10, long j10, long j11, AdPlaybackState adPlaybackState, boolean z10) {
            this.f57648a = obj;
            this.f57649b = obj2;
            this.f57650c = i10;
            this.f57651d = j10;
            this.f57652e = j11;
            this.f57654g = adPlaybackState;
            this.f57653f = z10;
            return this;
        }
    }

    public static final class Window {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f57666b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f57668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f57669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f57670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f57671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f57672h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f57673i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public MediaItem.LiveConfiguration f57674j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f57675k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f57676l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f57677m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f57678n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f57679o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f57680p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f57655q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f57656r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final MediaItem f57657s = new MediaItem.b().setMediaId("io.bidmachine.media3.common.Timeline").setUri(Uri.EMPTY).build();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f57658t = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f57659u = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f57660v = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f57661w = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f57662x = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f57663y = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f57664z = Util.intToStringMaxRadix(7);
        private static final String A = Util.intToStringMaxRadix(8);
        private static final String B = Util.intToStringMaxRadix(9);
        private static final String C = Util.intToStringMaxRadix(10);
        private static final String D = Util.intToStringMaxRadix(11);
        private static final String E = Util.intToStringMaxRadix(12);
        private static final String F = Util.intToStringMaxRadix(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f57665a = f57655q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MediaItem f57667c = f57657s;

        public static Window fromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f57658t);
            MediaItem mediaItemFromBundle = bundle2 != null ? MediaItem.fromBundle(bundle2) : MediaItem.f57355i;
            long j10 = bundle.getLong(f57659u, -9223372036854775807L);
            long j11 = bundle.getLong(f57660v, -9223372036854775807L);
            long j12 = bundle.getLong(f57661w, -9223372036854775807L);
            boolean z10 = bundle.getBoolean(f57662x, false);
            boolean z11 = bundle.getBoolean(f57663y, false);
            Bundle bundle3 = bundle.getBundle(f57664z);
            MediaItem.LiveConfiguration liveConfigurationFromBundle = bundle3 != null ? MediaItem.LiveConfiguration.fromBundle(bundle3) : null;
            boolean z12 = bundle.getBoolean(A, false);
            long j13 = bundle.getLong(B, 0L);
            long j14 = bundle.getLong(C, -9223372036854775807L);
            int i10 = bundle.getInt(D, 0);
            int i11 = bundle.getInt(E, 0);
            long j15 = bundle.getLong(F, 0L);
            Window window = new Window();
            window.set(f57656r, mediaItemFromBundle, null, j10, j11, j12, z10, z11, liveConfigurationFromBundle, j13, j14, i10, i11, j15);
            window.f57675k = z12;
            return window;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Window.class.equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Objects.equals(this.f57665a, window.f57665a) && Objects.equals(this.f57667c, window.f57667c) && Objects.equals(this.f57668d, window.f57668d) && Objects.equals(this.f57674j, window.f57674j) && this.f57669e == window.f57669e && this.f57670f == window.f57670f && this.f57671g == window.f57671g && this.f57672h == window.f57672h && this.f57673i == window.f57673i && this.f57675k == window.f57675k && this.f57676l == window.f57676l && this.f57677m == window.f57677m && this.f57678n == window.f57678n && this.f57679o == window.f57679o && this.f57680p == window.f57680p;
        }

        public long getCurrentUnixTimeMs() {
            return Util.getNowUnixTimeMs(this.f57671g);
        }

        public long getDefaultPositionMs() {
            return Util.usToMs(this.f57676l);
        }

        public long getDefaultPositionUs() {
            return this.f57676l;
        }

        public long getDurationMs() {
            return Util.usToMs(this.f57677m);
        }

        public long getDurationUs() {
            return this.f57677m;
        }

        public long getPositionInFirstPeriodMs() {
            return Util.usToMs(this.f57680p);
        }

        public long getPositionInFirstPeriodUs() {
            return this.f57680p;
        }

        public int hashCode() {
            int iHashCode = (((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f57665a.hashCode()) * 31) + this.f57667c.hashCode()) * 31;
            Object obj = this.f57668d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f57674j;
            int iHashCode3 = (iHashCode2 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j10 = this.f57669e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f57670f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f57671g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f57672h ? 1 : 0)) * 31) + (this.f57673i ? 1 : 0)) * 31) + (this.f57675k ? 1 : 0)) * 31;
            long j13 = this.f57676l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f57677m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f57678n) * 31) + this.f57679o) * 31;
            long j15 = this.f57680p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public boolean isLive() {
            return this.f57674j != null;
        }

        public Window set(Object obj, @Nullable MediaItem mediaItem, @Nullable Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, @Nullable MediaItem.LiveConfiguration liveConfiguration, long j13, long j14, int i10, int i11, long j15) {
            MediaItem.LocalConfiguration localConfiguration;
            this.f57665a = obj;
            this.f57667c = mediaItem != null ? mediaItem : f57657s;
            this.f57666b = (mediaItem == null || (localConfiguration = mediaItem.f57363b) == null) ? null : localConfiguration.f57454i;
            this.f57668d = obj2;
            this.f57669e = j10;
            this.f57670f = j11;
            this.f57671g = j12;
            this.f57672h = z10;
            this.f57673i = z11;
            this.f57674j = liveConfiguration;
            this.f57676l = j13;
            this.f57677m = j14;
            this.f57678n = i10;
            this.f57679o = i11;
            this.f57680p = j15;
            this.f57675k = false;
            return this;
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!MediaItem.f57355i.equals(this.f57667c)) {
                bundle.putBundle(f57658t, this.f57667c.toBundle());
            }
            long j10 = this.f57669e;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f57659u, j10);
            }
            long j11 = this.f57670f;
            if (j11 != -9223372036854775807L) {
                bundle.putLong(f57660v, j11);
            }
            long j12 = this.f57671g;
            if (j12 != -9223372036854775807L) {
                bundle.putLong(f57661w, j12);
            }
            boolean z10 = this.f57672h;
            if (z10) {
                bundle.putBoolean(f57662x, z10);
            }
            boolean z11 = this.f57673i;
            if (z11) {
                bundle.putBoolean(f57663y, z11);
            }
            MediaItem.LiveConfiguration liveConfiguration = this.f57674j;
            if (liveConfiguration != null) {
                bundle.putBundle(f57664z, liveConfiguration.toBundle());
            }
            boolean z12 = this.f57675k;
            if (z12) {
                bundle.putBoolean(A, z12);
            }
            long j13 = this.f57676l;
            if (j13 != 0) {
                bundle.putLong(B, j13);
            }
            long j14 = this.f57677m;
            if (j14 != -9223372036854775807L) {
                bundle.putLong(C, j14);
            }
            int i10 = this.f57678n;
            if (i10 != 0) {
                bundle.putInt(D, i10);
            }
            int i11 = this.f57679o;
            if (i11 != 0) {
                bundle.putInt(E, i11);
            }
            long j15 = this.f57680p;
            if (j15 != 0) {
                bundle.putLong(F, j15);
            }
            return bundle;
        }
    }

    class a extends Timeline {
        a() {
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Period getPeriod(int i10, Period period, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getPeriodCount() {
            return 0;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Object getUidOfPeriod(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Window getWindow(int i10, Window window, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getWindowCount() {
            return 0;
        }
    }

    public static final class b extends Timeline {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ImmutableList f57681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ImmutableList f57682f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f57683g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f57684h;

        public b(ImmutableList<Window> immutableList, ImmutableList<Period> immutableList2, int[] iArr) {
            Assertions.checkArgument(immutableList.size() == iArr.length);
            this.f57681e = immutableList;
            this.f57682f = immutableList2;
            this.f57683g = iArr;
            this.f57684h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f57684h[iArr[i10]] = i10;
            }
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getFirstWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            if (z10) {
                return this.f57683g[0];
            }
            return 0;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getLastWindowIndex(boolean z10) {
            if (isEmpty()) {
                return -1;
            }
            return z10 ? this.f57683g[getWindowCount() - 1] : getWindowCount() - 1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getNextWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getLastWindowIndex(z10)) {
                return z10 ? this.f57683g[this.f57684h[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return getFirstWindowIndex(z10);
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.bidmachine.media3.common.Timeline
        public Period getPeriod(int i10, Period period, boolean z10) {
            Period period2 = (Period) this.f57682f.get(i10);
            period.set(period2.f57648a, period2.f57649b, period2.f57650c, period2.f57651d, period2.f57652e, period2.f57654g, period2.f57653f);
            return period;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getPeriodCount() {
            return this.f57682f.size();
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != getFirstWindowIndex(z10)) {
                return z10 ? this.f57683g[this.f57684h[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return getLastWindowIndex(z10);
            }
            return -1;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public Object getUidOfPeriod(int i10) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.bidmachine.media3.common.Timeline
        public Window getWindow(int i10, Window window, long j10) {
            Window window2 = (Window) this.f57681e.get(i10);
            window.set(window2.f57665a, window2.f57667c, window2.f57668d, window2.f57669e, window2.f57670f, window2.f57671g, window2.f57672h, window2.f57673i, window2.f57674j, window2.f57676l, window2.f57677m, window2.f57678n, window2.f57679o, window2.f57680p);
            window.f57675k = window2.f57675k;
            return window;
        }

        @Override // io.bidmachine.media3.common.Timeline
        public int getWindowCount() {
            return this.f57681e.size();
        }
    }

    protected Timeline() {
    }

    private static ImmutableList a(com.google.common.base.d dVar, IBinder iBinder) {
        return iBinder == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(dVar, BundleListRetriever.getList(iBinder));
    }

    private static int[] b(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public static Timeline fromBundle(Bundle bundle) {
        ImmutableList immutableListA = a(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.w
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Timeline.Window.fromBundle((Bundle) obj);
            }
        }, bundle.getBinder(f57640b));
        ImmutableList immutableListA2 = a(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.x
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Timeline.Period.fromBundle((Bundle) obj);
            }
        }, bundle.getBinder(f57641c));
        int[] intArray = bundle.getIntArray(f57642d);
        if (intArray == null) {
            intArray = b(immutableListA.size());
        }
        return new b(immutableListA, immutableListA2, intArray);
    }

    public final Timeline copyWithSingleWindow(int i10) {
        if (getWindowCount() == 1) {
            return this;
        }
        Window window = getWindow(i10, new Window(), 0L);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        int i11 = window.f57678n;
        while (true) {
            int i12 = window.f57679o;
            if (i11 > i12) {
                window.f57679o = i12 - window.f57678n;
                window.f57678n = 0;
                return new b(ImmutableList.of(window), aVarBuilder.build(), new int[]{0});
            }
            Period period = getPeriod(i11, new Period(), true);
            period.f57650c = 0;
            aVarBuilder.add((Object) period);
            i11++;
        }
    }

    public boolean equals(@Nullable Object obj) {
        int lastWindowIndex;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.getWindowCount() != getWindowCount() || timeline.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            if (!getWindow(i10, window).equals(timeline.getWindow(i10, window2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            if (!getPeriod(i11, period, true).equals(timeline.getPeriod(i11, period2, true))) {
                return false;
            }
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        if (firstWindowIndex != timeline.getFirstWindowIndex(true) || (lastWindowIndex = getLastWindowIndex(true)) != timeline.getLastWindowIndex(true)) {
            return false;
        }
        while (firstWindowIndex != lastWindowIndex) {
            int nextWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
            if (nextWindowIndex != timeline.getNextWindowIndex(firstWindowIndex, 0, true)) {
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

    public final int getNextPeriodIndex(int i10, Period period, Window window, int i11, boolean z10) {
        int i12 = getPeriod(i10, period).f57650c;
        if (getWindow(i12, window).f57679o != i10) {
            return i10 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i12, i11, z10);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, window).f57678n;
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

    public final Period getPeriod(int i10, Period period) {
        return getPeriod(i10, period, false);
    }

    public abstract Period getPeriod(int i10, Period period, boolean z10);

    public Period getPeriodByUid(Object obj, Period period) {
        return getPeriod(getIndexOfPeriod(obj), period, true);
    }

    public abstract int getPeriodCount();

    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(Window window, Period period, int i10, long j10) {
        return getPeriodPositionUs(window, period, i10, j10);
    }

    public final Pair<Object, Long> getPeriodPositionUs(Window window, Period period, int i10, long j10) {
        return (Pair) Assertions.checkNotNull(getPeriodPositionUs(window, period, i10, j10, 0L));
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

    public final Window getWindow(int i10, Window window) {
        return getWindow(i10, window, 0L);
    }

    public abstract Window getWindow(int i10, Window window, long j10);

    public abstract int getWindowCount();

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int windowCount = Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + getWindowCount();
        for (int i10 = 0; i10 < getWindowCount(); i10++) {
            windowCount = (windowCount * 31) + getWindow(i10, window).hashCode();
        }
        int periodCount = (windowCount * 31) + getPeriodCount();
        for (int i11 = 0; i11 < getPeriodCount(); i11++) {
            periodCount = (periodCount * 31) + getPeriod(i11, period, true).hashCode();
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

    public final boolean isLastPeriod(int i10, Period period, Window window, int i11, boolean z10) {
        return getNextPeriodIndex(i10, period, window, i11, z10) == -1;
    }

    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int windowCount = getWindowCount();
        Window window = new Window();
        for (int i10 = 0; i10 < windowCount; i10++) {
            arrayList.add(getWindow(i10, window, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int periodCount = getPeriodCount();
        Period period = new Period();
        for (int i11 = 0; i11 < periodCount; i11++) {
            arrayList2.add(getPeriod(i11, period, false).toBundle());
        }
        int[] iArr = new int[windowCount];
        if (windowCount > 0) {
            iArr[0] = getFirstWindowIndex(true);
        }
        for (int i12 = 1; i12 < windowCount; i12++) {
            iArr[i12] = getNextWindowIndex(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(f57640b, new BundleListRetriever(arrayList));
        bundle.putBinder(f57641c, new BundleListRetriever(arrayList2));
        bundle.putIntArray(f57642d, iArr);
        return bundle;
    }

    @Nullable
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(Window window, Period period, int i10, long j10, long j11) {
        return getPeriodPositionUs(window, period, i10, j10, j11);
    }

    @Nullable
    public final Pair<Object, Long> getPeriodPositionUs(Window window, Period period, int i10, long j10, long j11) {
        Assertions.checkIndex(i10, 0, getWindowCount());
        getWindow(i10, window, j11);
        if (j10 == -9223372036854775807L) {
            j10 = window.getDefaultPositionUs();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = window.f57678n;
        getPeriod(i11, period);
        while (i11 < window.f57679o && period.f57652e != j10) {
            int i12 = i11 + 1;
            if (getPeriod(i12, period).f57652e > j10) {
                break;
            }
            i11 = i12;
        }
        getPeriod(i11, period, true);
        long jMin = j10 - period.f57652e;
        long j12 = period.f57651d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(Assertions.checkNotNull(period.f57649b), Long.valueOf(Math.max(0L, jMin)));
    }
}

package io.bidmachine.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BundleCollectionUtil;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaItem {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MediaItem f57355i = new b().build();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57356j = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57357k = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f57358l = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f57359m = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f57360n = Util.intToStringMaxRadix(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f57361o = Util.intToStringMaxRadix(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocalConfiguration f57363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LocalConfiguration f57364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveConfiguration f57365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaMetadata f57366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ClippingConfiguration f57367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f57368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RequestMetadata f57369h;

    public static final class AdsConfiguration {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f57370c = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f57371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f57372b;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f57373a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f57374b;

            public a(Uri uri) {
                this.f57373a = uri;
            }

            public AdsConfiguration build() {
                return new AdsConfiguration(this);
            }

            public a setAdTagUri(Uri uri) {
                this.f57373a = uri;
                return this;
            }

            public a setAdsId(@Nullable Object obj) {
                this.f57374b = obj;
                return this;
            }
        }

        public static AdsConfiguration fromBundle(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f57370c);
            Assertions.checkNotNull(uri);
            return new a(uri).build();
        }

        public a buildUpon() {
            return new a(this.f57371a).setAdsId(this.f57372b);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.f57371a.equals(adsConfiguration.f57371a) && Objects.equals(this.f57372b, adsConfiguration.f57372b);
        }

        public int hashCode() {
            int iHashCode = this.f57371a.hashCode() * 31;
            Object obj = this.f57372b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f57370c, this.f57371a);
            return bundle;
        }

        private AdsConfiguration(a aVar) {
            this.f57371a = aVar.f57373a;
            this.f57372b = aVar.f57374b;
        }
    }

    public static class ClippingConfiguration {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ClippingConfiguration f57375h = new a().build();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f57376i = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f57377j = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f57378k = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57379l = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f57380m = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f57381n = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f57382o = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f57383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f57384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f57385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f57386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f57387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f57388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f57389g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f57390a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f57391b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f57392c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f57393d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f57394e;

            public ClippingConfiguration build() {
                return new ClippingConfiguration(this);
            }

            @Deprecated
            public c buildClippingProperties() {
                return new c(this);
            }

            public a setEndPositionMs(long j10) {
                return setEndPositionUs(Util.msToUs(j10));
            }

            public a setEndPositionUs(long j10) {
                Assertions.checkArgument(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f57391b = j10;
                return this;
            }

            public a setRelativeToDefaultPosition(boolean z10) {
                this.f57393d = z10;
                return this;
            }

            public a setRelativeToLiveWindow(boolean z10) {
                this.f57392c = z10;
                return this;
            }

            public a setStartPositionMs(@IntRange(from = 0) long j10) {
                return setStartPositionUs(Util.msToUs(j10));
            }

            public a setStartPositionUs(@IntRange(from = 0) long j10) {
                Assertions.checkArgument(j10 >= 0);
                this.f57390a = j10;
                return this;
            }

            public a setStartsAtKeyFrame(boolean z10) {
                this.f57394e = z10;
                return this;
            }

            public a() {
                this.f57391b = Long.MIN_VALUE;
            }

            private a(ClippingConfiguration clippingConfiguration) {
                this.f57390a = clippingConfiguration.f57384b;
                this.f57391b = clippingConfiguration.f57386d;
                this.f57392c = clippingConfiguration.f57387e;
                this.f57393d = clippingConfiguration.f57388f;
                this.f57394e = clippingConfiguration.f57389g;
            }
        }

        public static c fromBundle(Bundle bundle) {
            a aVar = new a();
            String str = f57376i;
            ClippingConfiguration clippingConfiguration = f57375h;
            a startsAtKeyFrame = aVar.setStartPositionMs(bundle.getLong(str, clippingConfiguration.f57383a)).setEndPositionMs(bundle.getLong(f57377j, clippingConfiguration.f57385c)).setRelativeToLiveWindow(bundle.getBoolean(f57378k, clippingConfiguration.f57387e)).setRelativeToDefaultPosition(bundle.getBoolean(f57379l, clippingConfiguration.f57388f)).setStartsAtKeyFrame(bundle.getBoolean(f57380m, clippingConfiguration.f57389g));
            long j10 = bundle.getLong(f57381n, clippingConfiguration.f57384b);
            if (j10 != clippingConfiguration.f57384b) {
                startsAtKeyFrame.setStartPositionUs(j10);
            }
            long j11 = bundle.getLong(f57382o, clippingConfiguration.f57386d);
            if (j11 != clippingConfiguration.f57386d) {
                startsAtKeyFrame.setEndPositionUs(j11);
            }
            return startsAtKeyFrame.buildClippingProperties();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.f57384b == clippingConfiguration.f57384b && this.f57386d == clippingConfiguration.f57386d && this.f57387e == clippingConfiguration.f57387e && this.f57388f == clippingConfiguration.f57388f && this.f57389g == clippingConfiguration.f57389g;
        }

        public int hashCode() {
            long j10 = this.f57384b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f57386d;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f57387e ? 1 : 0)) * 31) + (this.f57388f ? 1 : 0)) * 31) + (this.f57389g ? 1 : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j10 = this.f57383a;
            ClippingConfiguration clippingConfiguration = f57375h;
            if (j10 != clippingConfiguration.f57383a) {
                bundle.putLong(f57376i, j10);
            }
            long j11 = this.f57385c;
            if (j11 != clippingConfiguration.f57385c) {
                bundle.putLong(f57377j, j11);
            }
            long j12 = this.f57384b;
            if (j12 != clippingConfiguration.f57384b) {
                bundle.putLong(f57381n, j12);
            }
            long j13 = this.f57386d;
            if (j13 != clippingConfiguration.f57386d) {
                bundle.putLong(f57382o, j13);
            }
            boolean z10 = this.f57387e;
            if (z10 != clippingConfiguration.f57387e) {
                bundle.putBoolean(f57378k, z10);
            }
            boolean z11 = this.f57388f;
            if (z11 != clippingConfiguration.f57388f) {
                bundle.putBoolean(f57379l, z11);
            }
            boolean z12 = this.f57389g;
            if (z12 != clippingConfiguration.f57389g) {
                bundle.putBoolean(f57380m, z12);
            }
            return bundle;
        }

        private ClippingConfiguration(a aVar) {
            this.f57383a = Util.usToMs(aVar.f57390a);
            this.f57385c = Util.usToMs(aVar.f57391b);
            this.f57384b = aVar.f57390a;
            this.f57386d = aVar.f57391b;
            this.f57387e = aVar.f57392c;
            this.f57388f = aVar.f57393d;
            this.f57389g = aVar.f57394e;
        }
    }

    public static final class DrmConfiguration {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57395l = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f57396m = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f57397n = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f57398o = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f57399p = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f57400q = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f57401r = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f57402s = Util.intToStringMaxRadix(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f57403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f57404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f57405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImmutableMap f57406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImmutableMap f57407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f57408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f57409g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f57410h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ImmutableList f57411i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ImmutableList f57412j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f57413k;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f57414a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f57415b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ImmutableMap f57416c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f57417d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f57418e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f57419f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private ImmutableList f57420g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f57421h;

            /* JADX INFO: Access modifiers changed from: private */
            public a j(UUID uuid) {
                this.f57414a = uuid;
                return this;
            }

            public DrmConfiguration build() {
                return new DrmConfiguration(this);
            }

            @Deprecated
            public a forceSessionsForAudioAndVideoTracks(boolean z10) {
                return setForceSessionsForAudioAndVideoTracks(z10);
            }

            public a setForceDefaultLicenseUri(boolean z10) {
                this.f57419f = z10;
                return this;
            }

            public a setForceSessionsForAudioAndVideoTracks(boolean z10) {
                setForcedSessionTrackTypes(z10 ? ImmutableList.of(2, 1) : ImmutableList.of());
                return this;
            }

            public a setForcedSessionTrackTypes(List<Integer> list) {
                this.f57420g = ImmutableList.copyOf((Collection) list);
                return this;
            }

            public a setKeySetId(@Nullable byte[] bArr) {
                this.f57421h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public a setLicenseRequestHeaders(Map<String, String> map) {
                this.f57416c = ImmutableMap.copyOf((Map) map);
                return this;
            }

            public a setLicenseUri(@Nullable Uri uri) {
                this.f57415b = uri;
                return this;
            }

            public a setMultiSession(boolean z10) {
                this.f57417d = z10;
                return this;
            }

            public a setPlayClearContentWithoutKey(boolean z10) {
                this.f57418e = z10;
                return this;
            }

            public a setScheme(UUID uuid) {
                this.f57414a = uuid;
                return this;
            }

            public a setLicenseUri(@Nullable String str) {
                this.f57415b = str == null ? null : Uri.parse(str);
                return this;
            }

            public a(UUID uuid) {
                this();
                this.f57414a = uuid;
            }

            private a() {
                this.f57416c = ImmutableMap.of();
                this.f57418e = true;
                this.f57420g = ImmutableList.of();
            }

            private a(DrmConfiguration drmConfiguration) {
                this.f57414a = drmConfiguration.f57403a;
                this.f57415b = drmConfiguration.f57405c;
                this.f57416c = drmConfiguration.f57407e;
                this.f57417d = drmConfiguration.f57408f;
                this.f57418e = drmConfiguration.f57409g;
                this.f57419f = drmConfiguration.f57410h;
                this.f57420g = drmConfiguration.f57412j;
                this.f57421h = drmConfiguration.f57413k;
            }
        }

        public static DrmConfiguration fromBundle(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) Assertions.checkNotNull(bundle.getString(f57395l)));
            Uri uri = (Uri) bundle.getParcelable(f57396m);
            ImmutableMap<String, String> immutableMapBundleToStringImmutableMap = BundleCollectionUtil.bundleToStringImmutableMap(BundleCollectionUtil.getBundleWithDefault(bundle, f57397n, Bundle.EMPTY));
            boolean z10 = bundle.getBoolean(f57398o, false);
            boolean z11 = bundle.getBoolean(f57399p, false);
            boolean z12 = bundle.getBoolean(f57400q, false);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) BundleCollectionUtil.getIntegerArrayListWithDefault(bundle, f57401r, new ArrayList()));
            return new a(uuidFromString).setLicenseUri(uri).setLicenseRequestHeaders(immutableMapBundleToStringImmutableMap).setMultiSession(z10).setForceDefaultLicenseUri(z12).setPlayClearContentWithoutKey(z11).setForcedSessionTrackTypes(immutableListCopyOf).setKeySetId(bundle.getByteArray(f57402s)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.f57403a.equals(drmConfiguration.f57403a) && Objects.equals(this.f57405c, drmConfiguration.f57405c) && Objects.equals(this.f57407e, drmConfiguration.f57407e) && this.f57408f == drmConfiguration.f57408f && this.f57410h == drmConfiguration.f57410h && this.f57409g == drmConfiguration.f57409g && this.f57412j.equals(drmConfiguration.f57412j) && Arrays.equals(this.f57413k, drmConfiguration.f57413k);
        }

        @Nullable
        public byte[] getKeySetId() {
            byte[] bArr = this.f57413k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public int hashCode() {
            int iHashCode = this.f57403a.hashCode() * 31;
            Uri uri = this.f57405c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f57407e.hashCode()) * 31) + (this.f57408f ? 1 : 0)) * 31) + (this.f57410h ? 1 : 0)) * 31) + (this.f57409g ? 1 : 0)) * 31) + this.f57412j.hashCode()) * 31) + Arrays.hashCode(this.f57413k);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(f57395l, this.f57403a.toString());
            Uri uri = this.f57405c;
            if (uri != null) {
                bundle.putParcelable(f57396m, uri);
            }
            if (!this.f57407e.isEmpty()) {
                bundle.putBundle(f57397n, BundleCollectionUtil.stringMapToBundle(this.f57407e));
            }
            boolean z10 = this.f57408f;
            if (z10) {
                bundle.putBoolean(f57398o, z10);
            }
            boolean z11 = this.f57409g;
            if (z11) {
                bundle.putBoolean(f57399p, z11);
            }
            boolean z12 = this.f57410h;
            if (z12) {
                bundle.putBoolean(f57400q, z12);
            }
            if (!this.f57412j.isEmpty()) {
                bundle.putIntegerArrayList(f57401r, new ArrayList<>(this.f57412j));
            }
            byte[] bArr = this.f57413k;
            if (bArr != null) {
                bundle.putByteArray(f57402s, bArr);
            }
            return bundle;
        }

        private DrmConfiguration(a aVar) {
            Assertions.checkState((aVar.f57419f && aVar.f57415b == null) ? false : true);
            UUID uuid = (UUID) Assertions.checkNotNull(aVar.f57414a);
            this.f57403a = uuid;
            this.f57404b = uuid;
            this.f57405c = aVar.f57415b;
            this.f57406d = aVar.f57416c;
            this.f57407e = aVar.f57416c;
            this.f57408f = aVar.f57417d;
            this.f57410h = aVar.f57419f;
            this.f57409g = aVar.f57418e;
            this.f57411i = aVar.f57420g;
            this.f57412j = aVar.f57420g;
            this.f57413k = aVar.f57421h != null ? Arrays.copyOf(aVar.f57421h, aVar.f57421h.length) : null;
        }
    }

    public static final class LiveConfiguration {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final LiveConfiguration f57422f = new a().build();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f57423g = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f57424h = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f57425i = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f57426j = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f57427k = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f57428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f57429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f57430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f57431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f57432e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f57433a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f57434b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f57435c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f57436d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f57437e;

            public LiveConfiguration build() {
                return new LiveConfiguration(this);
            }

            public a setMaxOffsetMs(long j10) {
                this.f57435c = j10;
                return this;
            }

            public a setMaxPlaybackSpeed(float f10) {
                this.f57437e = f10;
                return this;
            }

            public a setMinOffsetMs(long j10) {
                this.f57434b = j10;
                return this;
            }

            public a setMinPlaybackSpeed(float f10) {
                this.f57436d = f10;
                return this;
            }

            public a setTargetOffsetMs(long j10) {
                this.f57433a = j10;
                return this;
            }

            public a() {
                this.f57433a = -9223372036854775807L;
                this.f57434b = -9223372036854775807L;
                this.f57435c = -9223372036854775807L;
                this.f57436d = -3.4028235E38f;
                this.f57437e = -3.4028235E38f;
            }

            private a(LiveConfiguration liveConfiguration) {
                this.f57433a = liveConfiguration.f57428a;
                this.f57434b = liveConfiguration.f57429b;
                this.f57435c = liveConfiguration.f57430c;
                this.f57436d = liveConfiguration.f57431d;
                this.f57437e = liveConfiguration.f57432e;
            }
        }

        public static LiveConfiguration fromBundle(Bundle bundle) {
            a aVar = new a();
            String str = f57423g;
            LiveConfiguration liveConfiguration = f57422f;
            return aVar.setTargetOffsetMs(bundle.getLong(str, liveConfiguration.f57428a)).setMinOffsetMs(bundle.getLong(f57424h, liveConfiguration.f57429b)).setMaxOffsetMs(bundle.getLong(f57425i, liveConfiguration.f57430c)).setMinPlaybackSpeed(bundle.getFloat(f57426j, liveConfiguration.f57431d)).setMaxPlaybackSpeed(bundle.getFloat(f57427k, liveConfiguration.f57432e)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.f57428a == liveConfiguration.f57428a && this.f57429b == liveConfiguration.f57429b && this.f57430c == liveConfiguration.f57430c && this.f57431d == liveConfiguration.f57431d && this.f57432e == liveConfiguration.f57432e;
        }

        public int hashCode() {
            long j10 = this.f57428a;
            long j11 = this.f57429b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f57430c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f57431d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f57432e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j10 = this.f57428a;
            LiveConfiguration liveConfiguration = f57422f;
            if (j10 != liveConfiguration.f57428a) {
                bundle.putLong(f57423g, j10);
            }
            long j11 = this.f57429b;
            if (j11 != liveConfiguration.f57429b) {
                bundle.putLong(f57424h, j11);
            }
            long j12 = this.f57430c;
            if (j12 != liveConfiguration.f57430c) {
                bundle.putLong(f57425i, j12);
            }
            float f10 = this.f57431d;
            if (f10 != liveConfiguration.f57431d) {
                bundle.putFloat(f57426j, f10);
            }
            float f11 = this.f57432e;
            if (f11 != liveConfiguration.f57432e) {
                bundle.putFloat(f57427k, f11);
            }
            return bundle;
        }

        private LiveConfiguration(a aVar) {
            this(aVar.f57433a, aVar.f57434b, aVar.f57435c, aVar.f57436d, aVar.f57437e);
        }

        @Deprecated
        public LiveConfiguration(long j10, long j11, long j12, float f10, float f11) {
            this.f57428a = j10;
            this.f57429b = j11;
            this.f57430c = j12;
            this.f57431d = f10;
            this.f57432e = f11;
        }
    }

    public static final class LocalConfiguration {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f57438k = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57439l = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f57440m = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f57441n = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f57442o = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f57443p = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f57444q = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f57445r = Util.intToStringMaxRadix(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f57446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f57447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final DrmConfiguration f57448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AdsConfiguration f57449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f57450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f57451f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ImmutableList f57452g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f57453h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f57454i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f57455j;

        public static LocalConfiguration fromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f57440m);
            DrmConfiguration drmConfigurationFromBundle = bundle2 == null ? null : DrmConfiguration.fromBundle(bundle2);
            Bundle bundle3 = bundle.getBundle(f57441n);
            AdsConfiguration adsConfigurationFromBundle = bundle3 != null ? AdsConfiguration.fromBundle(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f57442o);
            ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.n
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return StreamKey.fromBundle((Bundle) obj);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f57444q);
            return new LocalConfiguration((Uri) Assertions.checkNotNull((Uri) bundle.getParcelable(f57438k)), bundle.getString(f57439l), drmConfigurationFromBundle, adsConfigurationFromBundle, immutableListOf, bundle.getString(f57443p), parcelableArrayList2 == null ? ImmutableList.of() : BundleCollectionUtil.fromBundleList(new com.google.common.base.d() { // from class: io.bidmachine.media3.common.o
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return MediaItem.SubtitleConfiguration.fromBundle((Bundle) obj);
                }
            }, parcelableArrayList2), null, bundle.getLong(f57445r, -9223372036854775807L));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.f57446a.equals(localConfiguration.f57446a) && Objects.equals(this.f57447b, localConfiguration.f57447b) && Objects.equals(this.f57448c, localConfiguration.f57448c) && Objects.equals(this.f57449d, localConfiguration.f57449d) && this.f57450e.equals(localConfiguration.f57450e) && Objects.equals(this.f57451f, localConfiguration.f57451f) && this.f57452g.equals(localConfiguration.f57452g) && Objects.equals(this.f57454i, localConfiguration.f57454i) && this.f57455j == localConfiguration.f57455j;
        }

        public int hashCode() {
            int iHashCode = this.f57446a.hashCode() * 31;
            String str = this.f57447b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.f57448c;
            int iHashCode3 = (iHashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.f57449d;
            int iHashCode4 = (((iHashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31) + this.f57450e.hashCode()) * 31;
            String str2 = this.f57451f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f57452g.hashCode()) * 31;
            Object obj = this.f57454i;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f57455j);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f57438k, this.f57446a);
            String str = this.f57447b;
            if (str != null) {
                bundle.putString(f57439l, str);
            }
            DrmConfiguration drmConfiguration = this.f57448c;
            if (drmConfiguration != null) {
                bundle.putBundle(f57440m, drmConfiguration.toBundle());
            }
            AdsConfiguration adsConfiguration = this.f57449d;
            if (adsConfiguration != null) {
                bundle.putBundle(f57441n, adsConfiguration.toBundle());
            }
            if (!this.f57450e.isEmpty()) {
                bundle.putParcelableArrayList(f57442o, BundleCollectionUtil.toBundleArrayList(this.f57450e, new com.google.common.base.d() { // from class: io.bidmachine.media3.common.p
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return ((StreamKey) obj).toBundle();
                    }
                }));
            }
            String str2 = this.f57451f;
            if (str2 != null) {
                bundle.putString(f57443p, str2);
            }
            if (!this.f57452g.isEmpty()) {
                bundle.putParcelableArrayList(f57444q, BundleCollectionUtil.toBundleArrayList(this.f57452g, new com.google.common.base.d() { // from class: io.bidmachine.media3.common.q
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return ((MediaItem.SubtitleConfiguration) obj).toBundle();
                    }
                }));
            }
            long j10 = this.f57455j;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f57445r, j10);
            }
            return bundle;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, Object obj, long j10) {
            this.f57446a = uri;
            this.f57447b = MimeTypes.normalizeMimeType(str);
            this.f57448c = drmConfiguration;
            this.f57449d = adsConfiguration;
            this.f57450e = list;
            this.f57451f = str2;
            this.f57452g = immutableList;
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                aVarBuilder.add((Object) ((SubtitleConfiguration) immutableList.get(i10)).buildUpon().i());
            }
            this.f57453h = aVarBuilder.build();
            this.f57454i = obj;
            this.f57455j = j10;
        }
    }

    public static final class RequestMetadata {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final RequestMetadata f57456d = new a().build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f57457e = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f57458f = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f57459g = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f57460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f57461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f57462c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f57463a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f57464b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f57465c;

            public RequestMetadata build() {
                return new RequestMetadata(this);
            }

            public a setExtras(@Nullable Bundle bundle) {
                this.f57465c = bundle;
                return this;
            }

            public a setMediaUri(@Nullable Uri uri) {
                this.f57463a = uri;
                return this;
            }

            public a setSearchQuery(@Nullable String str) {
                this.f57464b = str;
                return this;
            }

            public a() {
            }

            private a(RequestMetadata requestMetadata) {
                this.f57463a = requestMetadata.f57460a;
                this.f57464b = requestMetadata.f57461b;
                this.f57465c = requestMetadata.f57462c;
            }
        }

        public static RequestMetadata fromBundle(Bundle bundle) {
            return new a().setMediaUri((Uri) bundle.getParcelable(f57457e)).setSearchQuery(bundle.getString(f57458f)).setExtras(bundle.getBundle(f57459g)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            if (Objects.equals(this.f57460a, requestMetadata.f57460a) && Objects.equals(this.f57461b, requestMetadata.f57461b)) {
                if ((this.f57462c == null) == (requestMetadata.f57462c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f57460a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f57461b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f57462c != null ? 1 : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            Uri uri = this.f57460a;
            if (uri != null) {
                bundle.putParcelable(f57457e, uri);
            }
            String str = this.f57461b;
            if (str != null) {
                bundle.putString(f57458f, str);
            }
            Bundle bundle2 = this.f57462c;
            if (bundle2 != null) {
                bundle.putBundle(f57459g, bundle2);
            }
            return bundle;
        }

        private RequestMetadata(a aVar) {
            this.f57460a = aVar.f57463a;
            this.f57461b = aVar.f57464b;
            this.f57462c = aVar.f57465c;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f57487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f57488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f57489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ClippingConfiguration.a f57490d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DrmConfiguration.a f57491e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f57492f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f57493g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ImmutableList f57494h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private AdsConfiguration f57495i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f57496j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f57497k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private MediaMetadata f57498l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LiveConfiguration.a f57499m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private RequestMetadata f57500n;

        public MediaItem build() {
            LocalConfiguration localConfiguration;
            Assertions.checkState(this.f57491e.f57415b == null || this.f57491e.f57414a != null);
            Uri uri = this.f57488b;
            if (uri != null) {
                localConfiguration = new LocalConfiguration(uri, this.f57489c, this.f57491e.f57414a != null ? this.f57491e.build() : null, this.f57495i, this.f57492f, this.f57493g, this.f57494h, this.f57496j, this.f57497k);
            } else {
                localConfiguration = null;
            }
            String str = this.f57487a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            c cVarBuildClippingProperties = this.f57490d.buildClippingProperties();
            LiveConfiguration liveConfigurationBuild = this.f57499m.build();
            MediaMetadata mediaMetadata = this.f57498l;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.K;
            }
            return new MediaItem(str2, cVarBuildClippingProperties, localConfiguration, liveConfigurationBuild, mediaMetadata, this.f57500n);
        }

        @Deprecated
        public b setAdTagUri(@Nullable String str) {
            return setAdTagUri(str != null ? Uri.parse(str) : null);
        }

        public b setAdsConfiguration(@Nullable AdsConfiguration adsConfiguration) {
            this.f57495i = adsConfiguration;
            return this;
        }

        @Deprecated
        public b setClipEndPositionMs(long j10) {
            this.f57490d.setEndPositionMs(j10);
            return this;
        }

        @Deprecated
        public b setClipRelativeToDefaultPosition(boolean z10) {
            this.f57490d.setRelativeToDefaultPosition(z10);
            return this;
        }

        @Deprecated
        public b setClipRelativeToLiveWindow(boolean z10) {
            this.f57490d.setRelativeToLiveWindow(z10);
            return this;
        }

        @Deprecated
        public b setClipStartPositionMs(@IntRange(from = 0) long j10) {
            this.f57490d.setStartPositionMs(j10);
            return this;
        }

        @Deprecated
        public b setClipStartsAtKeyFrame(boolean z10) {
            this.f57490d.setStartsAtKeyFrame(z10);
            return this;
        }

        public b setClippingConfiguration(ClippingConfiguration clippingConfiguration) {
            this.f57490d = clippingConfiguration.buildUpon();
            return this;
        }

        public b setCustomCacheKey(@Nullable String str) {
            this.f57493g = str;
            return this;
        }

        public b setDrmConfiguration(@Nullable DrmConfiguration drmConfiguration) {
            this.f57491e = drmConfiguration != null ? drmConfiguration.buildUpon() : new DrmConfiguration.a();
            return this;
        }

        @Deprecated
        public b setDrmForceDefaultLicenseUri(boolean z10) {
            this.f57491e.setForceDefaultLicenseUri(z10);
            return this;
        }

        @Deprecated
        public b setDrmKeySetId(@Nullable byte[] bArr) {
            this.f57491e.setKeySetId(bArr);
            return this;
        }

        @Deprecated
        public b setDrmLicenseRequestHeaders(@Nullable Map<String, String> map) {
            DrmConfiguration.a aVar = this.f57491e;
            if (map == null) {
                map = ImmutableMap.of();
            }
            aVar.setLicenseRequestHeaders(map);
            return this;
        }

        @Deprecated
        public b setDrmLicenseUri(@Nullable Uri uri) {
            this.f57491e.setLicenseUri(uri);
            return this;
        }

        @Deprecated
        public b setDrmMultiSession(boolean z10) {
            this.f57491e.setMultiSession(z10);
            return this;
        }

        @Deprecated
        public b setDrmPlayClearContentWithoutKey(boolean z10) {
            this.f57491e.setPlayClearContentWithoutKey(z10);
            return this;
        }

        @Deprecated
        public b setDrmSessionForClearPeriods(boolean z10) {
            this.f57491e.setForceSessionsForAudioAndVideoTracks(z10);
            return this;
        }

        @Deprecated
        public b setDrmSessionForClearTypes(@Nullable List<Integer> list) {
            DrmConfiguration.a aVar = this.f57491e;
            if (list == null) {
                list = ImmutableList.of();
            }
            aVar.setForcedSessionTrackTypes(list);
            return this;
        }

        @Deprecated
        public b setDrmUuid(@Nullable UUID uuid) {
            this.f57491e.j(uuid);
            return this;
        }

        public b setImageDurationMs(long j10) {
            Assertions.checkArgument(j10 > 0 || j10 == -9223372036854775807L);
            this.f57497k = j10;
            return this;
        }

        public b setLiveConfiguration(LiveConfiguration liveConfiguration) {
            this.f57499m = liveConfiguration.buildUpon();
            return this;
        }

        @Deprecated
        public b setLiveMaxOffsetMs(long j10) {
            this.f57499m.setMaxOffsetMs(j10);
            return this;
        }

        @Deprecated
        public b setLiveMaxPlaybackSpeed(float f10) {
            this.f57499m.setMaxPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public b setLiveMinOffsetMs(long j10) {
            this.f57499m.setMinOffsetMs(j10);
            return this;
        }

        @Deprecated
        public b setLiveMinPlaybackSpeed(float f10) {
            this.f57499m.setMinPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public b setLiveTargetOffsetMs(long j10) {
            this.f57499m.setTargetOffsetMs(j10);
            return this;
        }

        public b setMediaId(String str) {
            this.f57487a = (String) Assertions.checkNotNull(str);
            return this;
        }

        public b setMediaMetadata(MediaMetadata mediaMetadata) {
            this.f57498l = mediaMetadata;
            return this;
        }

        public b setMimeType(@Nullable String str) {
            this.f57489c = str;
            return this;
        }

        public b setRequestMetadata(RequestMetadata requestMetadata) {
            this.f57500n = requestMetadata;
            return this;
        }

        public b setStreamKeys(@Nullable List<StreamKey> list) {
            this.f57492f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public b setSubtitleConfigurations(List<SubtitleConfiguration> list) {
            this.f57494h = ImmutableList.copyOf((Collection) list);
            return this;
        }

        @Deprecated
        public b setSubtitles(@Nullable List<d> list) {
            this.f57494h = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.of();
            return this;
        }

        public b setTag(@Nullable Object obj) {
            this.f57496j = obj;
            return this;
        }

        public b setUri(@Nullable String str) {
            return setUri(str == null ? null : Uri.parse(str));
        }

        public b() {
            this.f57490d = new ClippingConfiguration.a();
            this.f57491e = new DrmConfiguration.a();
            this.f57492f = Collections.emptyList();
            this.f57494h = ImmutableList.of();
            this.f57499m = new LiveConfiguration.a();
            this.f57500n = RequestMetadata.f57456d;
            this.f57497k = -9223372036854775807L;
        }

        @Deprecated
        public b setAdTagUri(@Nullable Uri uri) {
            return setAdTagUri(uri, null);
        }

        @Deprecated
        public b setDrmLicenseUri(@Nullable String str) {
            this.f57491e.setLicenseUri(str);
            return this;
        }

        public b setUri(@Nullable Uri uri) {
            this.f57488b = uri;
            return this;
        }

        @Deprecated
        public b setAdTagUri(@Nullable Uri uri, @Nullable Object obj) {
            this.f57495i = uri != null ? new AdsConfiguration.a(uri).setAdsId(obj).build() : null;
            return this;
        }

        private b(MediaItem mediaItem) {
            DrmConfiguration.a aVar;
            this();
            this.f57490d = mediaItem.f57367f.buildUpon();
            this.f57487a = mediaItem.f57362a;
            this.f57498l = mediaItem.f57366e;
            this.f57499m = mediaItem.f57365d.buildUpon();
            this.f57500n = mediaItem.f57369h;
            LocalConfiguration localConfiguration = mediaItem.f57363b;
            if (localConfiguration != null) {
                this.f57493g = localConfiguration.f57451f;
                this.f57489c = localConfiguration.f57447b;
                this.f57488b = localConfiguration.f57446a;
                this.f57492f = localConfiguration.f57450e;
                this.f57494h = localConfiguration.f57452g;
                this.f57496j = localConfiguration.f57454i;
                DrmConfiguration drmConfiguration = localConfiguration.f57448c;
                if (drmConfiguration != null) {
                    aVar = drmConfiguration.buildUpon();
                } else {
                    aVar = new DrmConfiguration.a();
                }
                this.f57491e = aVar;
                this.f57495i = localConfiguration.f57449d;
                this.f57497k = localConfiguration.f57455j;
            }
        }
    }

    public static final class c extends ClippingConfiguration {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final c f57501p = new ClippingConfiguration.a().buildClippingProperties();

        private c(ClippingConfiguration.a aVar) {
            super(aVar);
        }
    }

    public static final class d extends SubtitleConfiguration {
        @Deprecated
        public d(Uri uri, String str, @Nullable String str2) {
            this(uri, str, str2, 0);
        }

        @Deprecated
        public d(Uri uri, String str, @Nullable String str2, int i10) {
            this(uri, str, str2, i10, 0, null);
        }

        @Deprecated
        public d(Uri uri, String str, @Nullable String str2, int i10, int i11, @Nullable String str3) {
            super(uri, str, str2, i10, i11, str3, null);
        }

        private d(SubtitleConfiguration.a aVar) {
            super(aVar);
        }
    }

    private Bundle a(boolean z10) {
        LocalConfiguration localConfiguration;
        Bundle bundle = new Bundle();
        if (!this.f57362a.equals("")) {
            bundle.putString(f57356j, this.f57362a);
        }
        if (!this.f57365d.equals(LiveConfiguration.f57422f)) {
            bundle.putBundle(f57357k, this.f57365d.toBundle());
        }
        if (!this.f57366e.equals(MediaMetadata.K)) {
            bundle.putBundle(f57358l, this.f57366e.toBundle());
        }
        if (!this.f57367f.equals(ClippingConfiguration.f57375h)) {
            bundle.putBundle(f57359m, this.f57367f.toBundle());
        }
        if (!this.f57369h.equals(RequestMetadata.f57456d)) {
            bundle.putBundle(f57360n, this.f57369h.toBundle());
        }
        if (z10 && (localConfiguration = this.f57363b) != null) {
            bundle.putBundle(f57361o, localConfiguration.toBundle());
        }
        return bundle;
    }

    public static MediaItem fromBundle(Bundle bundle) {
        String str = (String) Assertions.checkNotNull(bundle.getString(f57356j, ""));
        Bundle bundle2 = bundle.getBundle(f57357k);
        LiveConfiguration liveConfigurationFromBundle = bundle2 == null ? LiveConfiguration.f57422f : LiveConfiguration.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(f57358l);
        MediaMetadata mediaMetadataFromBundle = bundle3 == null ? MediaMetadata.K : MediaMetadata.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(f57359m);
        c cVarFromBundle = bundle4 == null ? c.f57501p : ClippingConfiguration.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(f57360n);
        RequestMetadata requestMetadataFromBundle = bundle5 == null ? RequestMetadata.f57456d : RequestMetadata.fromBundle(bundle5);
        Bundle bundle6 = bundle.getBundle(f57361o);
        return new MediaItem(str, cVarFromBundle, bundle6 == null ? null : LocalConfiguration.fromBundle(bundle6), liveConfigurationFromBundle, mediaMetadataFromBundle, requestMetadataFromBundle);
    }

    public static MediaItem fromUri(String str) {
        return new b().setUri(str).build();
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Objects.equals(this.f57362a, mediaItem.f57362a) && this.f57367f.equals(mediaItem.f57367f) && Objects.equals(this.f57363b, mediaItem.f57363b) && Objects.equals(this.f57365d, mediaItem.f57365d) && Objects.equals(this.f57366e, mediaItem.f57366e) && Objects.equals(this.f57369h, mediaItem.f57369h);
    }

    public int hashCode() {
        int iHashCode = this.f57362a.hashCode() * 31;
        LocalConfiguration localConfiguration = this.f57363b;
        return ((((((((iHashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31) + this.f57365d.hashCode()) * 31) + this.f57367f.hashCode()) * 31) + this.f57366e.hashCode()) * 31) + this.f57369h.hashCode();
    }

    public Bundle toBundle() {
        return a(false);
    }

    public Bundle toBundleIncludeLocalConfiguration() {
        return a(true);
    }

    public static class SubtitleConfiguration {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f57466h = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f57467i = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f57468j = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f57469k = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57470l = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f57471m = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f57472n = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f57473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f57474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f57475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f57476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f57477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f57478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f57479g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f57480a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f57481b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f57482c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f57483d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f57484e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f57485f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f57486g;

            /* JADX INFO: Access modifiers changed from: private */
            public d i() {
                return new d(this);
            }

            public SubtitleConfiguration build() {
                return new SubtitleConfiguration(this);
            }

            public a setId(@Nullable String str) {
                this.f57486g = str;
                return this;
            }

            public a setLabel(@Nullable String str) {
                this.f57485f = str;
                return this;
            }

            public a setLanguage(@Nullable String str) {
                this.f57482c = str;
                return this;
            }

            public a setMimeType(@Nullable String str) {
                this.f57481b = MimeTypes.normalizeMimeType(str);
                return this;
            }

            public a setRoleFlags(int i10) {
                this.f57484e = i10;
                return this;
            }

            public a setSelectionFlags(int i10) {
                this.f57483d = i10;
                return this;
            }

            public a setUri(Uri uri) {
                this.f57480a = uri;
                return this;
            }

            public a(Uri uri) {
                this.f57480a = uri;
            }

            private a(SubtitleConfiguration subtitleConfiguration) {
                this.f57480a = subtitleConfiguration.f57473a;
                this.f57481b = subtitleConfiguration.f57474b;
                this.f57482c = subtitleConfiguration.f57475c;
                this.f57483d = subtitleConfiguration.f57476d;
                this.f57484e = subtitleConfiguration.f57477e;
                this.f57485f = subtitleConfiguration.f57478f;
                this.f57486g = subtitleConfiguration.f57479g;
            }
        }

        public static SubtitleConfiguration fromBundle(Bundle bundle) {
            Uri uri = (Uri) Assertions.checkNotNull((Uri) bundle.getParcelable(f57466h));
            String string = bundle.getString(f57467i);
            String string2 = bundle.getString(f57468j);
            int i10 = bundle.getInt(f57469k, 0);
            int i11 = bundle.getInt(f57470l, 0);
            String string3 = bundle.getString(f57471m);
            return new a(uri).setMimeType(string).setLanguage(string2).setSelectionFlags(i10).setRoleFlags(i11).setLabel(string3).setId(bundle.getString(f57472n)).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            return this.f57473a.equals(subtitleConfiguration.f57473a) && Objects.equals(this.f57474b, subtitleConfiguration.f57474b) && Objects.equals(this.f57475c, subtitleConfiguration.f57475c) && this.f57476d == subtitleConfiguration.f57476d && this.f57477e == subtitleConfiguration.f57477e && Objects.equals(this.f57478f, subtitleConfiguration.f57478f) && Objects.equals(this.f57479g, subtitleConfiguration.f57479g);
        }

        public int hashCode() {
            int iHashCode = this.f57473a.hashCode() * 31;
            String str = this.f57474b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f57475c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f57476d) * 31) + this.f57477e) * 31;
            String str3 = this.f57478f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f57479g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f57466h, this.f57473a);
            String str = this.f57474b;
            if (str != null) {
                bundle.putString(f57467i, str);
            }
            String str2 = this.f57475c;
            if (str2 != null) {
                bundle.putString(f57468j, str2);
            }
            int i10 = this.f57476d;
            if (i10 != 0) {
                bundle.putInt(f57469k, i10);
            }
            int i11 = this.f57477e;
            if (i11 != 0) {
                bundle.putInt(f57470l, i11);
            }
            String str3 = this.f57478f;
            if (str3 != null) {
                bundle.putString(f57471m, str3);
            }
            String str4 = this.f57479g;
            if (str4 != null) {
                bundle.putString(f57472n, str4);
            }
            return bundle;
        }

        private SubtitleConfiguration(Uri uri, String str, String str2, int i10, int i11, String str3, String str4) {
            this.f57473a = uri;
            this.f57474b = MimeTypes.normalizeMimeType(str);
            this.f57475c = str2;
            this.f57476d = i10;
            this.f57477e = i11;
            this.f57478f = str3;
            this.f57479g = str4;
        }

        private SubtitleConfiguration(a aVar) {
            this.f57473a = aVar.f57480a;
            this.f57474b = aVar.f57481b;
            this.f57475c = aVar.f57482c;
            this.f57476d = aVar.f57483d;
            this.f57477e = aVar.f57484e;
            this.f57478f = aVar.f57485f;
            this.f57479g = aVar.f57486g;
        }
    }

    private MediaItem(String str, c cVar, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.f57362a = str;
        this.f57363b = localConfiguration;
        this.f57364c = localConfiguration;
        this.f57365d = liveConfiguration;
        this.f57366e = mediaMetadata;
        this.f57367f = cVar;
        this.f57368g = cVar;
        this.f57369h = requestMetadata;
    }

    public static MediaItem fromUri(Uri uri) {
        return new b().setUri(uri).build();
    }
}

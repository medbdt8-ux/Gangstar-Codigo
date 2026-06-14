package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaItem implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final MediaItem f21138j = new c().build();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g.a f21139k = new g.a() { // from class: com.google.android.exoplayer2.i2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return MediaItem.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f21141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f21142c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f21143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n2 f21144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f21145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f21146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f21147i;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f21148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f21149b;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f21150a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f21151b;

            public a(Uri uri) {
                this.f21150a = uri;
            }

            public b build() {
                return new b(this);
            }

            public a setAdTagUri(Uri uri) {
                this.f21150a = uri;
                return this;
            }

            public a setAdsId(@Nullable Object obj) {
                this.f21151b = obj;
                return this;
            }
        }

        public a buildUpon() {
            return new a(this.f21148a).setAdsId(this.f21149b);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f21148a.equals(bVar.f21148a) && Util.areEqual(this.f21149b, bVar.f21149b);
        }

        public int hashCode() {
            int iHashCode = this.f21148a.hashCode() * 31;
            Object obj = this.f21149b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        private b(a aVar) {
            this.f21148a = aVar.f21150a;
            this.f21149b = aVar.f21151b;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f21153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f21154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f21155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f21156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f21157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f21158g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ImmutableList f21159h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f21160i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f21161j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private n2 f21162k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g.a f21163l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private j f21164m;

        public MediaItem build() {
            i iVar;
            Assertions.checkState(this.f21156e.f21190b == null || this.f21156e.f21189a != null);
            Uri uri = this.f21153b;
            if (uri != null) {
                iVar = new i(uri, this.f21154c, this.f21156e.f21189a != null ? this.f21156e.build() : null, this.f21160i, this.f21157f, this.f21158g, this.f21159h, this.f21161j);
            } else {
                iVar = null;
            }
            String str = this.f21152a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarBuildClippingProperties = this.f21155d.buildClippingProperties();
            g gVarBuild = this.f21163l.build();
            n2 n2Var = this.f21162k;
            if (n2Var == null) {
                n2Var = n2.H;
            }
            return new MediaItem(str2, eVarBuildClippingProperties, iVar, gVarBuild, n2Var, this.f21164m);
        }

        @Deprecated
        public c setAdTagUri(@Nullable String str) {
            return setAdTagUri(str != null ? Uri.parse(str) : null);
        }

        public c setAdsConfiguration(@Nullable b bVar) {
            this.f21160i = bVar;
            return this;
        }

        @Deprecated
        public c setClipEndPositionMs(long j10) {
            this.f21155d.setEndPositionMs(j10);
            return this;
        }

        @Deprecated
        public c setClipRelativeToDefaultPosition(boolean z10) {
            this.f21155d.setRelativeToDefaultPosition(z10);
            return this;
        }

        @Deprecated
        public c setClipRelativeToLiveWindow(boolean z10) {
            this.f21155d.setRelativeToLiveWindow(z10);
            return this;
        }

        @Deprecated
        public c setClipStartPositionMs(@IntRange(from = 0) long j10) {
            this.f21155d.setStartPositionMs(j10);
            return this;
        }

        @Deprecated
        public c setClipStartsAtKeyFrame(boolean z10) {
            this.f21155d.setStartsAtKeyFrame(z10);
            return this;
        }

        public c setClippingConfiguration(d dVar) {
            this.f21155d = dVar.buildUpon();
            return this;
        }

        public c setCustomCacheKey(@Nullable String str) {
            this.f21158g = str;
            return this;
        }

        public c setDrmConfiguration(@Nullable f fVar) {
            this.f21156e = fVar != null ? fVar.buildUpon() : new f.a();
            return this;
        }

        @Deprecated
        public c setDrmForceDefaultLicenseUri(boolean z10) {
            this.f21156e.setForceDefaultLicenseUri(z10);
            return this;
        }

        @Deprecated
        public c setDrmKeySetId(@Nullable byte[] bArr) {
            this.f21156e.setKeySetId(bArr);
            return this;
        }

        @Deprecated
        public c setDrmLicenseRequestHeaders(@Nullable Map<String, String> map) {
            f.a aVar = this.f21156e;
            if (map == null) {
                map = ImmutableMap.of();
            }
            aVar.setLicenseRequestHeaders(map);
            return this;
        }

        @Deprecated
        public c setDrmLicenseUri(@Nullable Uri uri) {
            this.f21156e.setLicenseUri(uri);
            return this;
        }

        @Deprecated
        public c setDrmMultiSession(boolean z10) {
            this.f21156e.setMultiSession(z10);
            return this;
        }

        @Deprecated
        public c setDrmPlayClearContentWithoutKey(boolean z10) {
            this.f21156e.setPlayClearContentWithoutKey(z10);
            return this;
        }

        @Deprecated
        public c setDrmSessionForClearPeriods(boolean z10) {
            this.f21156e.setForceSessionsForAudioAndVideoTracks(z10);
            return this;
        }

        @Deprecated
        public c setDrmSessionForClearTypes(@Nullable List<Integer> list) {
            f.a aVar = this.f21156e;
            if (list == null) {
                list = ImmutableList.of();
            }
            aVar.setForcedSessionTrackTypes(list);
            return this;
        }

        @Deprecated
        public c setDrmUuid(@Nullable UUID uuid) {
            this.f21156e.j(uuid);
            return this;
        }

        public c setLiveConfiguration(g gVar) {
            this.f21163l = gVar.buildUpon();
            return this;
        }

        @Deprecated
        public c setLiveMaxOffsetMs(long j10) {
            this.f21163l.setMaxOffsetMs(j10);
            return this;
        }

        @Deprecated
        public c setLiveMaxPlaybackSpeed(float f10) {
            this.f21163l.setMaxPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public c setLiveMinOffsetMs(long j10) {
            this.f21163l.setMinOffsetMs(j10);
            return this;
        }

        @Deprecated
        public c setLiveMinPlaybackSpeed(float f10) {
            this.f21163l.setMinPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public c setLiveTargetOffsetMs(long j10) {
            this.f21163l.setTargetOffsetMs(j10);
            return this;
        }

        public c setMediaId(String str) {
            this.f21152a = (String) Assertions.checkNotNull(str);
            return this;
        }

        public c setMediaMetadata(n2 n2Var) {
            this.f21162k = n2Var;
            return this;
        }

        public c setMimeType(@Nullable String str) {
            this.f21154c = str;
            return this;
        }

        public c setRequestMetadata(j jVar) {
            this.f21164m = jVar;
            return this;
        }

        public c setStreamKeys(@Nullable List<StreamKey> list) {
            this.f21157f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public c setSubtitleConfigurations(List<l> list) {
            this.f21159h = ImmutableList.copyOf((Collection) list);
            return this;
        }

        @Deprecated
        public c setSubtitles(@Nullable List<k> list) {
            this.f21159h = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.of();
            return this;
        }

        public c setTag(@Nullable Object obj) {
            this.f21161j = obj;
            return this;
        }

        public c setUri(@Nullable String str) {
            return setUri(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f21155d = new d.a();
            this.f21156e = new f.a();
            this.f21157f = Collections.emptyList();
            this.f21159h = ImmutableList.of();
            this.f21163l = new g.a();
            this.f21164m = j.f21218e;
        }

        @Deprecated
        public c setAdTagUri(@Nullable Uri uri) {
            return setAdTagUri(uri, null);
        }

        @Deprecated
        public c setDrmLicenseUri(@Nullable String str) {
            this.f21156e.setLicenseUri(str);
            return this;
        }

        public c setUri(@Nullable Uri uri) {
            this.f21153b = uri;
            return this;
        }

        @Deprecated
        public c setAdTagUri(@Nullable Uri uri, @Nullable Object obj) {
            this.f21160i = uri != null ? new b.a(uri).setAdsId(obj).build() : null;
            return this;
        }

        private c(MediaItem mediaItem) {
            f.a aVar;
            this();
            this.f21155d = mediaItem.f21145g.buildUpon();
            this.f21152a = mediaItem.f21140a;
            this.f21162k = mediaItem.f21144f;
            this.f21163l = mediaItem.f21143e.buildUpon();
            this.f21164m = mediaItem.f21147i;
            h hVar = mediaItem.f21141b;
            if (hVar != null) {
                this.f21158g = hVar.f21214f;
                this.f21154c = hVar.f21210b;
                this.f21153b = hVar.f21209a;
                this.f21157f = hVar.f21213e;
                this.f21159h = hVar.f21215g;
                this.f21161j = hVar.f21217i;
                f fVar = hVar.f21211c;
                if (fVar != null) {
                    aVar = fVar.buildUpon();
                } else {
                    aVar = new f.a();
                }
                this.f21156e = aVar;
                this.f21160i = hVar.f21212d;
            }
        }
    }

    public static class d implements com.google.android.exoplayer2.g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final d f21165g = new a().build();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g.a f21166h = new g.a() { // from class: com.google.android.exoplayer2.j2
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return MediaItem.d.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f21169c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21171f;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f21172a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f21173b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f21174c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f21175d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f21176e;

            public d build() {
                return buildClippingProperties();
            }

            @Deprecated
            public e buildClippingProperties() {
                return new e(this);
            }

            public a setEndPositionMs(long j10) {
                Assertions.checkArgument(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f21173b = j10;
                return this;
            }

            public a setRelativeToDefaultPosition(boolean z10) {
                this.f21175d = z10;
                return this;
            }

            public a setRelativeToLiveWindow(boolean z10) {
                this.f21174c = z10;
                return this;
            }

            public a setStartPositionMs(@IntRange(from = 0) long j10) {
                Assertions.checkArgument(j10 >= 0);
                this.f21172a = j10;
                return this;
            }

            public a setStartsAtKeyFrame(boolean z10) {
                this.f21176e = z10;
                return this;
            }

            public a() {
                this.f21173b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f21172a = dVar.f21167a;
                this.f21173b = dVar.f21168b;
                this.f21174c = dVar.f21169c;
                this.f21175d = dVar.f21170e;
                this.f21176e = dVar.f21171f;
            }
        }

        private static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e c(Bundle bundle) {
            return new a().setStartPositionMs(bundle.getLong(b(0), 0L)).setEndPositionMs(bundle.getLong(b(1), Long.MIN_VALUE)).setRelativeToLiveWindow(bundle.getBoolean(b(2), false)).setRelativeToDefaultPosition(bundle.getBoolean(b(3), false)).setStartsAtKeyFrame(bundle.getBoolean(b(4), false)).buildClippingProperties();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f21167a == dVar.f21167a && this.f21168b == dVar.f21168b && this.f21169c == dVar.f21169c && this.f21170e == dVar.f21170e && this.f21171f == dVar.f21171f;
        }

        public int hashCode() {
            long j10 = this.f21167a;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f21168b;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f21169c ? 1 : 0)) * 31) + (this.f21170e ? 1 : 0)) * 31) + (this.f21171f ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(b(0), this.f21167a);
            bundle.putLong(b(1), this.f21168b);
            bundle.putBoolean(b(2), this.f21169c);
            bundle.putBoolean(b(3), this.f21170e);
            bundle.putBoolean(b(4), this.f21171f);
            return bundle;
        }

        private d(a aVar) {
            this.f21167a = aVar.f21172a;
            this.f21168b = aVar.f21173b;
            this.f21169c = aVar.f21174c;
            this.f21170e = aVar.f21175d;
            this.f21171f = aVar.f21176e;
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final e f21177i = new d.a().buildClippingProperties();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f21178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f21179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f21180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImmutableMap f21181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImmutableMap f21182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f21184g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f21185h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ImmutableList f21186i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ImmutableList f21187j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f21188k;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f21189a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f21190b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ImmutableMap f21191c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f21192d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f21193e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f21194f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private ImmutableList f21195g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f21196h;

            /* JADX INFO: Access modifiers changed from: private */
            public a j(UUID uuid) {
                this.f21189a = uuid;
                return this;
            }

            public f build() {
                return new f(this);
            }

            @Deprecated
            public a forceSessionsForAudioAndVideoTracks(boolean z10) {
                return setForceSessionsForAudioAndVideoTracks(z10);
            }

            public a setForceDefaultLicenseUri(boolean z10) {
                this.f21194f = z10;
                return this;
            }

            public a setForceSessionsForAudioAndVideoTracks(boolean z10) {
                setForcedSessionTrackTypes(z10 ? ImmutableList.of(2, 1) : ImmutableList.of());
                return this;
            }

            public a setForcedSessionTrackTypes(List<Integer> list) {
                this.f21195g = ImmutableList.copyOf((Collection) list);
                return this;
            }

            public a setKeySetId(@Nullable byte[] bArr) {
                this.f21196h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public a setLicenseRequestHeaders(Map<String, String> map) {
                this.f21191c = ImmutableMap.copyOf((Map) map);
                return this;
            }

            public a setLicenseUri(@Nullable Uri uri) {
                this.f21190b = uri;
                return this;
            }

            public a setMultiSession(boolean z10) {
                this.f21192d = z10;
                return this;
            }

            public a setPlayClearContentWithoutKey(boolean z10) {
                this.f21193e = z10;
                return this;
            }

            public a setScheme(UUID uuid) {
                this.f21189a = uuid;
                return this;
            }

            public a setLicenseUri(@Nullable String str) {
                this.f21190b = str == null ? null : Uri.parse(str);
                return this;
            }

            public a(UUID uuid) {
                this.f21189a = uuid;
                this.f21191c = ImmutableMap.of();
                this.f21195g = ImmutableList.of();
            }

            private a() {
                this.f21191c = ImmutableMap.of();
                this.f21195g = ImmutableList.of();
            }

            private a(f fVar) {
                this.f21189a = fVar.f21178a;
                this.f21190b = fVar.f21180c;
                this.f21191c = fVar.f21182e;
                this.f21192d = fVar.f21183f;
                this.f21193e = fVar.f21184g;
                this.f21194f = fVar.f21185h;
                this.f21195g = fVar.f21187j;
                this.f21196h = fVar.f21188k;
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f21178a.equals(fVar.f21178a) && Util.areEqual(this.f21180c, fVar.f21180c) && Util.areEqual(this.f21182e, fVar.f21182e) && this.f21183f == fVar.f21183f && this.f21185h == fVar.f21185h && this.f21184g == fVar.f21184g && this.f21187j.equals(fVar.f21187j) && Arrays.equals(this.f21188k, fVar.f21188k);
        }

        @Nullable
        public byte[] getKeySetId() {
            byte[] bArr = this.f21188k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public int hashCode() {
            int iHashCode = this.f21178a.hashCode() * 31;
            Uri uri = this.f21180c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f21182e.hashCode()) * 31) + (this.f21183f ? 1 : 0)) * 31) + (this.f21185h ? 1 : 0)) * 31) + (this.f21184g ? 1 : 0)) * 31) + this.f21187j.hashCode()) * 31) + Arrays.hashCode(this.f21188k);
        }

        private f(a aVar) {
            Assertions.checkState((aVar.f21194f && aVar.f21190b == null) ? false : true);
            UUID uuid = (UUID) Assertions.checkNotNull(aVar.f21189a);
            this.f21178a = uuid;
            this.f21179b = uuid;
            this.f21180c = aVar.f21190b;
            this.f21181d = aVar.f21191c;
            this.f21182e = aVar.f21191c;
            this.f21183f = aVar.f21192d;
            this.f21185h = aVar.f21194f;
            this.f21184g = aVar.f21193e;
            this.f21186i = aVar.f21195g;
            this.f21187j = aVar.f21195g;
            this.f21188k = aVar.f21196h != null ? Arrays.copyOf(aVar.f21196h, aVar.f21196h.length) : null;
        }
    }

    public static final class g implements com.google.android.exoplayer2.g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final g f21197g = new a().build();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g.a f21198h = new g.a() { // from class: com.google.android.exoplayer2.k2
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return MediaItem.g.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21201c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f21202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f21203f;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f21204a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f21205b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f21206c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f21207d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f21208e;

            public g build() {
                return new g(this);
            }

            public a setMaxOffsetMs(long j10) {
                this.f21206c = j10;
                return this;
            }

            public a setMaxPlaybackSpeed(float f10) {
                this.f21208e = f10;
                return this;
            }

            public a setMinOffsetMs(long j10) {
                this.f21205b = j10;
                return this;
            }

            public a setMinPlaybackSpeed(float f10) {
                this.f21207d = f10;
                return this;
            }

            public a setTargetOffsetMs(long j10) {
                this.f21204a = j10;
                return this;
            }

            public a() {
                this.f21204a = -9223372036854775807L;
                this.f21205b = -9223372036854775807L;
                this.f21206c = -9223372036854775807L;
                this.f21207d = -3.4028235E38f;
                this.f21208e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f21204a = gVar.f21199a;
                this.f21205b = gVar.f21200b;
                this.f21206c = gVar.f21201c;
                this.f21207d = gVar.f21202e;
                this.f21208e = gVar.f21203f;
            }
        }

        private static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ g c(Bundle bundle) {
            return new g(bundle.getLong(b(0), -9223372036854775807L), bundle.getLong(b(1), -9223372036854775807L), bundle.getLong(b(2), -9223372036854775807L), bundle.getFloat(b(3), -3.4028235E38f), bundle.getFloat(b(4), -3.4028235E38f));
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f21199a == gVar.f21199a && this.f21200b == gVar.f21200b && this.f21201c == gVar.f21201c && this.f21202e == gVar.f21202e && this.f21203f == gVar.f21203f;
        }

        public int hashCode() {
            long j10 = this.f21199a;
            long j11 = this.f21200b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f21201c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f21202e;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f21203f;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(b(0), this.f21199a);
            bundle.putLong(b(1), this.f21200b);
            bundle.putLong(b(2), this.f21201c);
            bundle.putFloat(b(3), this.f21202e);
            bundle.putFloat(b(4), this.f21203f);
            return bundle;
        }

        private g(a aVar) {
            this(aVar.f21204a, aVar.f21205b, aVar.f21206c, aVar.f21207d, aVar.f21208e);
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f21199a = j10;
            this.f21200b = j11;
            this.f21201c = j12;
            this.f21202e = f10;
            this.f21203f = f11;
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f21209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f21211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f21212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f21213e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f21214f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ImmutableList f21215g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f21216h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f21217i;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f21209a.equals(hVar.f21209a) && Util.areEqual(this.f21210b, hVar.f21210b) && Util.areEqual(this.f21211c, hVar.f21211c) && Util.areEqual(this.f21212d, hVar.f21212d) && this.f21213e.equals(hVar.f21213e) && Util.areEqual(this.f21214f, hVar.f21214f) && this.f21215g.equals(hVar.f21215g) && Util.areEqual(this.f21217i, hVar.f21217i);
        }

        public int hashCode() {
            int iHashCode = this.f21209a.hashCode() * 31;
            String str = this.f21210b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f21211c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.f21212d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f21213e.hashCode()) * 31;
            String str2 = this.f21214f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f21215g.hashCode()) * 31;
            Object obj = this.f21217i;
            return iHashCode5 + (obj != null ? obj.hashCode() : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private h(Uri uri, String str, f fVar, b bVar, List list, String str2, ImmutableList immutableList, Object obj) {
            this.f21209a = uri;
            this.f21210b = str;
            this.f21211c = fVar;
            this.f21212d = bVar;
            this.f21213e = list;
            this.f21214f = str2;
            this.f21215g = immutableList;
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                aVarBuilder.add((Object) ((l) immutableList.get(i10)).buildUpon().i());
            }
            this.f21216h = aVarBuilder.build();
            this.f21217i = obj;
        }
    }

    public static final class i extends h {
        private i(Uri uri, String str, f fVar, b bVar, List list, String str2, ImmutableList immutableList, Object obj) {
            super(uri, str, fVar, bVar, list, str2, immutableList, obj);
        }
    }

    public static final class j implements com.google.android.exoplayer2.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final j f21218e = new a().build();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g.a f21219f = new g.a() { // from class: com.google.android.exoplayer2.l2
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return MediaItem.j.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f21220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f21222c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f21223a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f21224b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f21225c;

            public j build() {
                return new j(this);
            }

            public a setExtras(@Nullable Bundle bundle) {
                this.f21225c = bundle;
                return this;
            }

            public a setMediaUri(@Nullable Uri uri) {
                this.f21223a = uri;
                return this;
            }

            public a setSearchQuery(@Nullable String str) {
                this.f21224b = str;
                return this;
            }

            public a() {
            }

            private a(j jVar) {
                this.f21223a = jVar.f21220a;
                this.f21224b = jVar.f21221b;
                this.f21225c = jVar.f21222c;
            }
        }

        private static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j c(Bundle bundle) {
            return new a().setMediaUri((Uri) bundle.getParcelable(b(0))).setSearchQuery(bundle.getString(b(1))).setExtras(bundle.getBundle(b(2))).build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Util.areEqual(this.f21220a, jVar.f21220a) && Util.areEqual(this.f21221b, jVar.f21221b);
        }

        public int hashCode() {
            Uri uri = this.f21220a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f21221b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (this.f21220a != null) {
                bundle.putParcelable(b(0), this.f21220a);
            }
            if (this.f21221b != null) {
                bundle.putString(b(1), this.f21221b);
            }
            if (this.f21222c != null) {
                bundle.putBundle(b(2), this.f21222c);
            }
            return bundle;
        }

        private j(a aVar) {
            this.f21220a = aVar.f21223a;
            this.f21221b = aVar.f21224b;
            this.f21222c = aVar.f21225c;
        }
    }

    public static final class k extends l {
        @Deprecated
        public k(Uri uri, String str, @Nullable String str2) {
            this(uri, str, str2, 0);
        }

        @Deprecated
        public k(Uri uri, String str, @Nullable String str2, int i10) {
            this(uri, str, str2, i10, 0, null);
        }

        @Deprecated
        public k(Uri uri, String str, @Nullable String str2, int i10, int i11, @Nullable String str3) {
            super(uri, str, str2, i10, i11, str3, null);
        }

        private k(l.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaItem b(Bundle bundle) {
        String str = (String) Assertions.checkNotNull(bundle.getString(c(0), ""));
        Bundle bundle2 = bundle.getBundle(c(1));
        g gVar = bundle2 == null ? g.f21197g : (g) g.f21198h.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(c(2));
        n2 n2Var = bundle3 == null ? n2.H : (n2) n2.I.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(c(3));
        e eVar = bundle4 == null ? e.f21177i : (e) d.f21166h.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(c(4));
        return new MediaItem(str, eVar, null, gVar, n2Var, bundle5 == null ? j.f21218e : (j) j.f21219f.fromBundle(bundle5));
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    public static MediaItem fromUri(String str) {
        return new c().setUri(str).build();
    }

    public c buildUpon() {
        return new c();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Util.areEqual(this.f21140a, mediaItem.f21140a) && this.f21145g.equals(mediaItem.f21145g) && Util.areEqual(this.f21141b, mediaItem.f21141b) && Util.areEqual(this.f21143e, mediaItem.f21143e) && Util.areEqual(this.f21144f, mediaItem.f21144f) && Util.areEqual(this.f21147i, mediaItem.f21147i);
    }

    public int hashCode() {
        int iHashCode = this.f21140a.hashCode() * 31;
        h hVar = this.f21141b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f21143e.hashCode()) * 31) + this.f21145g.hashCode()) * 31) + this.f21144f.hashCode()) * 31) + this.f21147i.hashCode();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(c(0), this.f21140a);
        bundle.putBundle(c(1), this.f21143e.toBundle());
        bundle.putBundle(c(2), this.f21144f.toBundle());
        bundle.putBundle(c(3), this.f21145g.toBundle());
        bundle.putBundle(c(4), this.f21147i.toBundle());
        return bundle;
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f21226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f21231f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f21232g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f21233a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f21234b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f21235c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f21236d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f21237e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f21238f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f21239g;

            /* JADX INFO: Access modifiers changed from: private */
            public k i() {
                return new k(this);
            }

            public l build() {
                return new l(this);
            }

            public a setId(@Nullable String str) {
                this.f21239g = str;
                return this;
            }

            public a setLabel(@Nullable String str) {
                this.f21238f = str;
                return this;
            }

            public a setLanguage(@Nullable String str) {
                this.f21235c = str;
                return this;
            }

            public a setMimeType(@Nullable String str) {
                this.f21234b = str;
                return this;
            }

            public a setRoleFlags(int i10) {
                this.f21237e = i10;
                return this;
            }

            public a setSelectionFlags(int i10) {
                this.f21236d = i10;
                return this;
            }

            public a setUri(Uri uri) {
                this.f21233a = uri;
                return this;
            }

            public a(Uri uri) {
                this.f21233a = uri;
            }

            private a(l lVar) {
                this.f21233a = lVar.f21226a;
                this.f21234b = lVar.f21227b;
                this.f21235c = lVar.f21228c;
                this.f21236d = lVar.f21229d;
                this.f21237e = lVar.f21230e;
                this.f21238f = lVar.f21231f;
                this.f21239g = lVar.f21232g;
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.f21226a.equals(lVar.f21226a) && Util.areEqual(this.f21227b, lVar.f21227b) && Util.areEqual(this.f21228c, lVar.f21228c) && this.f21229d == lVar.f21229d && this.f21230e == lVar.f21230e && Util.areEqual(this.f21231f, lVar.f21231f) && Util.areEqual(this.f21232g, lVar.f21232g);
        }

        public int hashCode() {
            int iHashCode = this.f21226a.hashCode() * 31;
            String str = this.f21227b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f21228c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f21229d) * 31) + this.f21230e) * 31;
            String str3 = this.f21231f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f21232g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private l(Uri uri, String str, String str2, int i10, int i11, String str3, String str4) {
            this.f21226a = uri;
            this.f21227b = str;
            this.f21228c = str2;
            this.f21229d = i10;
            this.f21230e = i11;
            this.f21231f = str3;
            this.f21232g = str4;
        }

        private l(a aVar) {
            this.f21226a = aVar.f21233a;
            this.f21227b = aVar.f21234b;
            this.f21228c = aVar.f21235c;
            this.f21229d = aVar.f21236d;
            this.f21230e = aVar.f21237e;
            this.f21231f = aVar.f21238f;
            this.f21232g = aVar.f21239g;
        }
    }

    private MediaItem(String str, e eVar, i iVar, g gVar, n2 n2Var, j jVar) {
        this.f21140a = str;
        this.f21141b = iVar;
        this.f21142c = iVar;
        this.f21143e = gVar;
        this.f21144f = n2Var;
        this.f21145g = eVar;
        this.f21146h = eVar;
        this.f21147i = jVar;
    }

    public static MediaItem fromUri(Uri uri) {
        return new c().setUri(uri).build();
    }
}

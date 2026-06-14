package io.odeeo.internal.d;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;
import io.odeeo.internal.d.z;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.j1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class z implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z f71384h = new c().build();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g.a<z> f71385i = new g.a() { // from class: za.v1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.z.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final h f71387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @Deprecated
    public final i f71388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f71389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f71390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f71391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final e f71392g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f71393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Object f71394b;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Uri f71395a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public Object f71396b;

            public a(Uri uri) {
                this.f71395a = uri;
            }

            public b build() {
                return new b(this);
            }

            public a setAdTagUri(Uri uri) {
                this.f71395a = uri;
                return this;
            }

            public a setAdsId(@Nullable Object obj) {
                this.f71396b = obj;
                return this;
            }
        }

        public a buildUpon() {
            return new a(this.f71393a).setAdsId(this.f71394b);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f71393a.equals(bVar.f71393a) && io.odeeo.internal.s0.g0.areEqual(this.f71394b, bVar.f71394b);
        }

        public int hashCode() {
            int iHashCode = this.f71393a.hashCode() * 31;
            Object obj = this.f71394b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        public b(a aVar) {
            this.f71393a = aVar.f71395a;
            this.f71394b = aVar.f71396b;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f71397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Uri f71398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f71399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d.a f71400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f.a f71401e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<Object> f71402f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public String f71403g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public h1<k> f71404h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public b f71405i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public Object f71406j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public a0 f71407k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public g.a f71408l;

        public z build() {
            i iVar;
            io.odeeo.internal.s0.a.checkState(this.f71401e.f71434b == null || this.f71401e.f71433a != null);
            Uri uri = this.f71398b;
            if (uri != null) {
                iVar = new i(uri, this.f71399c, this.f71401e.f71433a != null ? this.f71401e.build() : null, this.f71405i, this.f71402f, this.f71403g, this.f71404h, this.f71406j);
            } else {
                iVar = null;
            }
            String str = this.f71397a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarBuildClippingProperties = this.f71400d.buildClippingProperties();
            g gVarBuild = this.f71408l.build();
            a0 a0Var = this.f71407k;
            if (a0Var == null) {
                a0Var = a0.H;
            }
            return new z(str2, eVarBuildClippingProperties, iVar, gVarBuild, a0Var);
        }

        @Deprecated
        public c setAdTagUri(@Nullable String str) {
            return setAdTagUri(str != null ? Uri.parse(str) : null);
        }

        public c setAdsConfiguration(@Nullable b bVar) {
            this.f71405i = bVar;
            return this;
        }

        @Deprecated
        public c setClipEndPositionMs(long j10) {
            this.f71400d.setEndPositionMs(j10);
            return this;
        }

        @Deprecated
        public c setClipRelativeToDefaultPosition(boolean z10) {
            this.f71400d.setRelativeToDefaultPosition(z10);
            return this;
        }

        @Deprecated
        public c setClipRelativeToLiveWindow(boolean z10) {
            this.f71400d.setRelativeToLiveWindow(z10);
            return this;
        }

        @Deprecated
        public c setClipStartPositionMs(@IntRange(from = 0) long j10) {
            this.f71400d.setStartPositionMs(j10);
            return this;
        }

        @Deprecated
        public c setClipStartsAtKeyFrame(boolean z10) {
            this.f71400d.setStartsAtKeyFrame(z10);
            return this;
        }

        public c setClippingConfiguration(d dVar) {
            this.f71400d = dVar.buildUpon();
            return this;
        }

        public c setCustomCacheKey(@Nullable String str) {
            this.f71403g = str;
            return this;
        }

        public c setDrmConfiguration(@Nullable f fVar) {
            this.f71401e = fVar != null ? fVar.buildUpon() : new f.a();
            return this;
        }

        @Deprecated
        public c setDrmForceDefaultLicenseUri(boolean z10) {
            this.f71401e.setForceDefaultLicenseUri(z10);
            return this;
        }

        @Deprecated
        public c setDrmKeySetId(@Nullable byte[] bArr) {
            this.f71401e.setKeySetId(bArr);
            return this;
        }

        @Deprecated
        public c setDrmLicenseRequestHeaders(@Nullable Map<String, String> map) {
            f.a aVar = this.f71401e;
            if (map == null) {
                map = j1.of();
            }
            aVar.setLicenseRequestHeaders(map);
            return this;
        }

        @Deprecated
        public c setDrmLicenseUri(@Nullable Uri uri) {
            this.f71401e.setLicenseUri(uri);
            return this;
        }

        @Deprecated
        public c setDrmMultiSession(boolean z10) {
            this.f71401e.setMultiSession(z10);
            return this;
        }

        @Deprecated
        public c setDrmPlayClearContentWithoutKey(boolean z10) {
            this.f71401e.setPlayClearContentWithoutKey(z10);
            return this;
        }

        @Deprecated
        public c setDrmSessionForClearPeriods(boolean z10) {
            this.f71401e.forceSessionsForAudioAndVideoTracks(z10);
            return this;
        }

        @Deprecated
        public c setDrmSessionForClearTypes(@Nullable List<Integer> list) {
            f.a aVar = this.f71401e;
            if (list == null) {
                list = h1.of();
            }
            aVar.setForcedSessionTrackTypes(list);
            return this;
        }

        @Deprecated
        public c setDrmUuid(@Nullable UUID uuid) {
            this.f71401e.a(uuid);
            return this;
        }

        public c setLiveConfiguration(g gVar) {
            this.f71408l = gVar.buildUpon();
            return this;
        }

        @Deprecated
        public c setLiveMaxOffsetMs(long j10) {
            this.f71408l.setMaxOffsetMs(j10);
            return this;
        }

        @Deprecated
        public c setLiveMaxPlaybackSpeed(float f10) {
            this.f71408l.setMaxPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public c setLiveMinOffsetMs(long j10) {
            this.f71408l.setMinOffsetMs(j10);
            return this;
        }

        @Deprecated
        public c setLiveMinPlaybackSpeed(float f10) {
            this.f71408l.setMinPlaybackSpeed(f10);
            return this;
        }

        @Deprecated
        public c setLiveTargetOffsetMs(long j10) {
            this.f71408l.setTargetOffsetMs(j10);
            return this;
        }

        public c setMediaId(String str) {
            this.f71397a = (String) io.odeeo.internal.s0.a.checkNotNull(str);
            return this;
        }

        public c setMediaMetadata(a0 a0Var) {
            this.f71407k = a0Var;
            return this;
        }

        public c setMimeType(@Nullable String str) {
            this.f71399c = str;
            return this;
        }

        public c setStreamKeys(@Nullable List<Object> list) {
            this.f71402f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public c setSubtitleConfigurations(List<k> list) {
            this.f71404h = h1.copyOf((Collection) list);
            return this;
        }

        @Deprecated
        public c setSubtitles(@Nullable List<j> list) {
            this.f71404h = list != null ? h1.copyOf((Collection) list) : h1.of();
            return this;
        }

        public c setTag(@Nullable Object obj) {
            this.f71406j = obj;
            return this;
        }

        public c setUri(@Nullable String str) {
            return setUri(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f71400d = new d.a();
            this.f71401e = new f.a();
            this.f71402f = Collections.emptyList();
            this.f71404h = h1.of();
            this.f71408l = new g.a();
        }

        @Deprecated
        public c setAdTagUri(@Nullable Uri uri) {
            return setAdTagUri(uri, null);
        }

        @Deprecated
        public c setDrmLicenseUri(@Nullable String str) {
            this.f71401e.setLicenseUri(str);
            return this;
        }

        public c setUri(@Nullable Uri uri) {
            this.f71398b = uri;
            return this;
        }

        @Deprecated
        public c setAdTagUri(@Nullable Uri uri, @Nullable Object obj) {
            this.f71405i = uri != null ? new b.a(uri).setAdsId(obj).build() : null;
            return this;
        }

        public c(z zVar) {
            f.a aVar;
            this();
            this.f71400d = zVar.f71391f.buildUpon();
            this.f71397a = zVar.f71386a;
            this.f71407k = zVar.f71390e;
            this.f71408l = zVar.f71389d.buildUpon();
            h hVar = zVar.f71387b;
            if (hVar != null) {
                this.f71403g = hVar.f71458f;
                this.f71399c = hVar.f71454b;
                this.f71398b = hVar.f71453a;
                this.f71402f = hVar.f71457e;
                this.f71404h = hVar.f71459g;
                this.f71406j = hVar.f71461i;
                f fVar = hVar.f71455c;
                if (fVar != null) {
                    aVar = fVar.buildUpon();
                } else {
                    aVar = new f.a();
                }
                this.f71401e = aVar;
                this.f71405i = hVar.f71456d;
            }
        }
    }

    public static class d implements io.odeeo.internal.d.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f71409f = new a().build();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final g.a<e> f71410g = new g.a() { // from class: za.w1
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return new z.d.a().setStartPositionMs(bundle.getLong(z.d.a(0), 0L)).setEndPositionMs(bundle.getLong(z.d.a(1), Long.MIN_VALUE)).setRelativeToLiveWindow(bundle.getBoolean(z.d.a(2), false)).setRelativeToDefaultPosition(bundle.getBoolean(z.d.a(3), false)).setStartsAtKeyFrame(bundle.getBoolean(z.d.a(4), false)).buildClippingProperties();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @IntRange(from = 0)
        public final long f71411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f71412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f71413c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f71414d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f71415e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f71416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f71417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f71418c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f71419d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f71420e;

            public d build() {
                return buildClippingProperties();
            }

            @Deprecated
            public e buildClippingProperties() {
                return new e(this);
            }

            public a setEndPositionMs(long j10) {
                io.odeeo.internal.s0.a.checkArgument(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f71417b = j10;
                return this;
            }

            public a setRelativeToDefaultPosition(boolean z10) {
                this.f71419d = z10;
                return this;
            }

            public a setRelativeToLiveWindow(boolean z10) {
                this.f71418c = z10;
                return this;
            }

            public a setStartPositionMs(@IntRange(from = 0) long j10) {
                io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
                this.f71416a = j10;
                return this;
            }

            public a setStartsAtKeyFrame(boolean z10) {
                this.f71420e = z10;
                return this;
            }

            public a() {
                this.f71417b = Long.MIN_VALUE;
            }

            public a(d dVar) {
                this.f71416a = dVar.f71411a;
                this.f71417b = dVar.f71412b;
                this.f71418c = dVar.f71413c;
                this.f71419d = dVar.f71414d;
                this.f71420e = dVar.f71415e;
            }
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
            return this.f71411a == dVar.f71411a && this.f71412b == dVar.f71412b && this.f71413c == dVar.f71413c && this.f71414d == dVar.f71414d && this.f71415e == dVar.f71415e;
        }

        public int hashCode() {
            long j10 = this.f71411a;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f71412b;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f71413c ? 1 : 0)) * 31) + (this.f71414d ? 1 : 0)) * 31) + (this.f71415e ? 1 : 0);
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(a(0), this.f71411a);
            bundle.putLong(a(1), this.f71412b);
            bundle.putBoolean(a(2), this.f71413c);
            bundle.putBoolean(a(3), this.f71414d);
            bundle.putBoolean(a(4), this.f71415e);
            return bundle;
        }

        public d(a aVar) {
            this.f71411a = aVar.f71416a;
            this.f71412b = aVar.f71417b;
            this.f71413c = aVar.f71418c;
            this.f71414d = aVar.f71419d;
            this.f71415e = aVar.f71420e;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final e f71421h = new d.a().buildClippingProperties();

        public e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f71422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f71423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Uri f71424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final j1<String, String> f71425d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final j1<String, String> f71426e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f71427f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f71428g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f71429h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public final h1<Integer> f71430i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final h1<Integer> f71431j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final byte[] f71432k;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            public UUID f71433a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public Uri f71434b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public j1<String, String> f71435c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f71436d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f71437e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f71438f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public h1<Integer> f71439g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @Nullable
            public byte[] f71440h;

            public f build() {
                return new f(this);
            }

            public a forceSessionsForAudioAndVideoTracks(boolean z10) {
                setForcedSessionTrackTypes(z10 ? h1.of(2, 1) : h1.of());
                return this;
            }

            public a setForceDefaultLicenseUri(boolean z10) {
                this.f71438f = z10;
                return this;
            }

            public a setForcedSessionTrackTypes(List<Integer> list) {
                this.f71439g = h1.copyOf((Collection) list);
                return this;
            }

            public a setKeySetId(@Nullable byte[] bArr) {
                this.f71440h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            public a setLicenseRequestHeaders(Map<String, String> map) {
                this.f71435c = j1.copyOf((Map) map);
                return this;
            }

            public a setLicenseUri(@Nullable Uri uri) {
                this.f71434b = uri;
                return this;
            }

            public a setMultiSession(boolean z10) {
                this.f71436d = z10;
                return this;
            }

            public a setPlayClearContentWithoutKey(boolean z10) {
                this.f71437e = z10;
                return this;
            }

            public a setScheme(UUID uuid) {
                this.f71433a = uuid;
                return this;
            }

            public a setLicenseUri(@Nullable String str) {
                this.f71434b = str == null ? null : Uri.parse(str);
                return this;
            }

            public a(UUID uuid) {
                this.f71433a = uuid;
                this.f71435c = j1.of();
                this.f71439g = h1.of();
            }

            @Deprecated
            public final a a(@Nullable UUID uuid) {
                this.f71433a = uuid;
                return this;
            }

            @Deprecated
            public a() {
                this.f71435c = j1.of();
                this.f71439g = h1.of();
            }

            public a(f fVar) {
                this.f71433a = fVar.f71422a;
                this.f71434b = fVar.f71424c;
                this.f71435c = fVar.f71426e;
                this.f71436d = fVar.f71427f;
                this.f71437e = fVar.f71428g;
                this.f71438f = fVar.f71429h;
                this.f71439g = fVar.f71431j;
                this.f71440h = fVar.f71432k;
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
            return this.f71422a.equals(fVar.f71422a) && io.odeeo.internal.s0.g0.areEqual(this.f71424c, fVar.f71424c) && io.odeeo.internal.s0.g0.areEqual(this.f71426e, fVar.f71426e) && this.f71427f == fVar.f71427f && this.f71429h == fVar.f71429h && this.f71428g == fVar.f71428g && this.f71431j.equals(fVar.f71431j) && Arrays.equals(this.f71432k, fVar.f71432k);
        }

        @Nullable
        public byte[] getKeySetId() {
            byte[] bArr = this.f71432k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public int hashCode() {
            int iHashCode = this.f71422a.hashCode() * 31;
            Uri uri = this.f71424c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f71426e.hashCode()) * 31) + (this.f71427f ? 1 : 0)) * 31) + (this.f71429h ? 1 : 0)) * 31) + (this.f71428g ? 1 : 0)) * 31) + this.f71431j.hashCode()) * 31) + Arrays.hashCode(this.f71432k);
        }

        public f(a aVar) {
            io.odeeo.internal.s0.a.checkState((aVar.f71438f && aVar.f71434b == null) ? false : true);
            UUID uuid = (UUID) io.odeeo.internal.s0.a.checkNotNull(aVar.f71433a);
            this.f71422a = uuid;
            this.f71423b = uuid;
            this.f71424c = aVar.f71434b;
            this.f71425d = aVar.f71435c;
            this.f71426e = aVar.f71435c;
            this.f71427f = aVar.f71436d;
            this.f71429h = aVar.f71438f;
            this.f71428g = aVar.f71437e;
            this.f71430i = aVar.f71439g;
            this.f71431j = aVar.f71439g;
            this.f71432k = aVar.f71440h != null ? Arrays.copyOf(aVar.f71440h, aVar.f71440h.length) : null;
        }
    }

    public static final class g implements io.odeeo.internal.d.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f71441f = new a().build();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final g.a<g> f71442g = new g.a() { // from class: za.x1
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return z.g.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f71444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f71445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f71446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f71447e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f71448a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f71449b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f71450c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f71451d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f71452e;

            public g build() {
                return new g(this);
            }

            public a setMaxOffsetMs(long j10) {
                this.f71450c = j10;
                return this;
            }

            public a setMaxPlaybackSpeed(float f10) {
                this.f71452e = f10;
                return this;
            }

            public a setMinOffsetMs(long j10) {
                this.f71449b = j10;
                return this;
            }

            public a setMinPlaybackSpeed(float f10) {
                this.f71451d = f10;
                return this;
            }

            public a setTargetOffsetMs(long j10) {
                this.f71448a = j10;
                return this;
            }

            public a() {
                this.f71448a = -9223372036854775807L;
                this.f71449b = -9223372036854775807L;
                this.f71450c = -9223372036854775807L;
                this.f71451d = -3.4028235E38f;
                this.f71452e = -3.4028235E38f;
            }

            public a(g gVar) {
                this.f71448a = gVar.f71443a;
                this.f71449b = gVar.f71444b;
                this.f71450c = gVar.f71445c;
                this.f71451d = gVar.f71446d;
                this.f71452e = gVar.f71447e;
            }
        }

        public static /* synthetic */ g a(Bundle bundle) {
            return new g(bundle.getLong(a(0), -9223372036854775807L), bundle.getLong(a(1), -9223372036854775807L), bundle.getLong(a(2), -9223372036854775807L), bundle.getFloat(a(3), -3.4028235E38f), bundle.getFloat(a(4), -3.4028235E38f));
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
            return this.f71443a == gVar.f71443a && this.f71444b == gVar.f71444b && this.f71445c == gVar.f71445c && this.f71446d == gVar.f71446d && this.f71447e == gVar.f71447e;
        }

        public int hashCode() {
            long j10 = this.f71443a;
            long j11 = this.f71444b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f71445c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f71446d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f71447e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(a(0), this.f71443a);
            bundle.putLong(a(1), this.f71444b);
            bundle.putLong(a(2), this.f71445c);
            bundle.putFloat(a(3), this.f71446d);
            bundle.putFloat(a(4), this.f71447e);
            return bundle;
        }

        public g(a aVar) {
            this(aVar.f71448a, aVar.f71449b, aVar.f71450c, aVar.f71451d, aVar.f71452e);
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f71443a = j10;
            this.f71444b = j11;
            this.f71445c = j12;
            this.f71446d = f10;
            this.f71447e = f11;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f71453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f71454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final f f71455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final b f71456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<Object> f71457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f71458f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final h1<k> f71459g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Deprecated
        public final List<j> f71460h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final Object f71461i;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f71453a.equals(hVar.f71453a) && io.odeeo.internal.s0.g0.areEqual(this.f71454b, hVar.f71454b) && io.odeeo.internal.s0.g0.areEqual(this.f71455c, hVar.f71455c) && io.odeeo.internal.s0.g0.areEqual(this.f71456d, hVar.f71456d) && this.f71457e.equals(hVar.f71457e) && io.odeeo.internal.s0.g0.areEqual(this.f71458f, hVar.f71458f) && this.f71459g.equals(hVar.f71459g) && io.odeeo.internal.s0.g0.areEqual(this.f71461i, hVar.f71461i);
        }

        public int hashCode() {
            int iHashCode = this.f71453a.hashCode() * 31;
            String str = this.f71454b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f71455c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.f71456d;
            int iHashCode4 = (((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f71457e.hashCode()) * 31;
            String str2 = this.f71458f;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f71459g.hashCode()) * 31;
            Object obj = this.f71461i;
            return iHashCode5 + (obj != null ? obj.hashCode() : 0);
        }

        public h(Uri uri, @Nullable String str, @Nullable f fVar, @Nullable b bVar, List<Object> list, @Nullable String str2, h1<k> h1Var, @Nullable Object obj) {
            this.f71453a = uri;
            this.f71454b = str;
            this.f71455c = fVar;
            this.f71456d = bVar;
            this.f71457e = list;
            this.f71458f = str2;
            this.f71459g = h1Var;
            h1.a aVarBuilder = h1.builder();
            for (int i10 = 0; i10 < h1Var.size(); i10++) {
                aVarBuilder.add(h1Var.get(i10).buildUpon().a());
            }
            this.f71460h = aVarBuilder.build();
            this.f71461i = obj;
        }
    }

    @Deprecated
    public static final class i extends h {
        public i(Uri uri, @Nullable String str, @Nullable f fVar, @Nullable b bVar, List<Object> list, @Nullable String str2, h1<k> h1Var, @Nullable Object obj) {
            super(uri, str, fVar, bVar, list, str2, h1Var, obj);
        }
    }

    @Deprecated
    public static final class j extends k {
        @Deprecated
        public j(Uri uri, String str, @Nullable String str2) {
            this(uri, str, str2, 0);
        }

        @Deprecated
        public j(Uri uri, String str, @Nullable String str2, int i10) {
            this(uri, str, str2, i10, 0, null);
        }

        @Deprecated
        public j(Uri uri, String str, @Nullable String str2, int i10, int i11, @Nullable String str3) {
            super(uri, str, str2, i10, i11, str3);
        }

        public j(k.a aVar) {
            super(aVar);
        }
    }

    public static z a(Bundle bundle) {
        String str = (String) io.odeeo.internal.s0.a.checkNotNull(bundle.getString(a(0), ""));
        Bundle bundle2 = bundle.getBundle(a(1));
        g gVar = bundle2 == null ? g.f71441f : (g) g.f71442g.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(a(2));
        a0 a0Var = bundle3 == null ? a0.H : (a0) a0.I.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(a(3));
        return new z(str, bundle4 == null ? e.f71421h : (e) d.f71410g.fromBundle(bundle4), null, gVar, a0Var);
    }

    public static z fromUri(String str) {
        return new c().setUri(str).build();
    }

    public c buildUpon() {
        return new c();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return io.odeeo.internal.s0.g0.areEqual(this.f71386a, zVar.f71386a) && this.f71391f.equals(zVar.f71391f) && io.odeeo.internal.s0.g0.areEqual(this.f71387b, zVar.f71387b) && io.odeeo.internal.s0.g0.areEqual(this.f71389d, zVar.f71389d) && io.odeeo.internal.s0.g0.areEqual(this.f71390e, zVar.f71390e);
    }

    public int hashCode() {
        int iHashCode = this.f71386a.hashCode() * 31;
        h hVar = this.f71387b;
        return ((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f71389d.hashCode()) * 31) + this.f71391f.hashCode()) * 31) + this.f71390e.hashCode();
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(a(0), this.f71386a);
        bundle.putBundle(a(1), this.f71389d.toBundle());
        bundle.putBundle(a(2), this.f71390e.toBundle());
        bundle.putBundle(a(3), this.f71391f.toBundle());
        return bundle;
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f71462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f71463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f71464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f71465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f71467f;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Uri f71468a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public String f71469b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            public String f71470c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f71471d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f71472e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Nullable
            public String f71473f;

            public k build() {
                return new k(this);
            }

            public a setLabel(@Nullable String str) {
                this.f71473f = str;
                return this;
            }

            public a setLanguage(@Nullable String str) {
                this.f71470c = str;
                return this;
            }

            public a setMimeType(String str) {
                this.f71469b = str;
                return this;
            }

            public a setRoleFlags(int i10) {
                this.f71472e = i10;
                return this;
            }

            public a setSelectionFlags(int i10) {
                this.f71471d = i10;
                return this;
            }

            public a setUri(Uri uri) {
                this.f71468a = uri;
                return this;
            }

            public a(Uri uri) {
                this.f71468a = uri;
            }

            public final j a() {
                return new j(this);
            }

            public a(k kVar) {
                this.f71468a = kVar.f71462a;
                this.f71469b = kVar.f71463b;
                this.f71470c = kVar.f71464c;
                this.f71471d = kVar.f71465d;
                this.f71472e = kVar.f71466e;
                this.f71473f = kVar.f71467f;
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f71462a.equals(kVar.f71462a) && io.odeeo.internal.s0.g0.areEqual(this.f71463b, kVar.f71463b) && io.odeeo.internal.s0.g0.areEqual(this.f71464c, kVar.f71464c) && this.f71465d == kVar.f71465d && this.f71466e == kVar.f71466e && io.odeeo.internal.s0.g0.areEqual(this.f71467f, kVar.f71467f);
        }

        public int hashCode() {
            int iHashCode = this.f71462a.hashCode() * 31;
            String str = this.f71463b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f71464c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f71465d) * 31) + this.f71466e) * 31;
            String str3 = this.f71467f;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public k(Uri uri, String str, @Nullable String str2, int i10, int i11, @Nullable String str3) {
            this.f71462a = uri;
            this.f71463b = str;
            this.f71464c = str2;
            this.f71465d = i10;
            this.f71466e = i11;
            this.f71467f = str3;
        }

        public k(a aVar) {
            this.f71462a = aVar.f71468a;
            this.f71463b = aVar.f71469b;
            this.f71464c = aVar.f71470c;
            this.f71465d = aVar.f71471d;
            this.f71466e = aVar.f71472e;
            this.f71467f = aVar.f71473f;
        }
    }

    public z(String str, e eVar, @Nullable i iVar, g gVar, a0 a0Var) {
        this.f71386a = str;
        this.f71387b = iVar;
        this.f71388c = iVar;
        this.f71389d = gVar;
        this.f71390e = a0Var;
        this.f71391f = eVar;
        this.f71392g = eVar;
    }

    public static z fromUri(Uri uri) {
        return new c().setUri(uri).build();
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}

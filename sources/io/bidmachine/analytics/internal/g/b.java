package io.bidmachine.analytics.internal.g;

import java.util.Map;
import java.util.UUID;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f55919g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f55922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f55923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f55924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f55925f;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public b(String str, String str2, String str3, long j10, Map map, e eVar) {
        this.f55920a = str;
        this.f55921b = str2;
        this.f55922c = str3;
        this.f55923d = j10;
        this.f55924e = map;
        this.f55925f = eVar;
    }

    public final b a(String str, String str2, String str3, long j10, Map map, e eVar) {
        return new b(str, str2, str3, j10, map, eVar);
    }

    public final e b() {
        return this.f55925f;
    }

    public final String c() {
        return this.f55920a;
    }

    public final String d() {
        return this.f55921b;
    }

    public final String e() {
        return this.f55922c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f55920a, bVar.f55920a) && Intrinsics.areEqual(this.f55921b, bVar.f55921b) && Intrinsics.areEqual(this.f55922c, bVar.f55922c) && this.f55923d == bVar.f55923d && Intrinsics.areEqual(this.f55924e, bVar.f55924e) && Intrinsics.areEqual(this.f55925f, bVar.f55925f);
    }

    public final long f() {
        return this.f55923d;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f55920a.hashCode() * 31) + this.f55921b.hashCode()) * 31) + this.f55922c.hashCode()) * 31) + Long.hashCode(this.f55923d)) * 31) + this.f55924e.hashCode()) * 31;
        e eVar = this.f55925f;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "MonitorRecord(id=" + this.f55920a + ", name=" + this.f55921b + ", sessionId=" + this.f55922c + ", timestamp=" + this.f55923d + ", data=" + this.f55924e + ", error=" + this.f55925f + ')';
    }

    public static /* synthetic */ b a(b bVar, String str, String str2, String str3, long j10, Map map, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f55920a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f55921b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = bVar.f55922c;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            j10 = bVar.f55923d;
        }
        long j11 = j10;
        if ((i10 & 16) != 0) {
            map = bVar.f55924e;
        }
        Map map2 = map;
        if ((i10 & 32) != 0) {
            eVar = bVar.f55925f;
        }
        return bVar.a(str, str4, str5, j11, map2, eVar);
    }

    public final Map a() {
        return this.f55924e;
    }

    public /* synthetic */ b(String str, String str2, String str3, long j10, Map map, e eVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i10 & 8) != 0 ? System.currentTimeMillis() : j10, (i10 & 16) != 0 ? o0.emptyMap() : map, (i10 & 32) != 0 ? null : eVar);
    }
}

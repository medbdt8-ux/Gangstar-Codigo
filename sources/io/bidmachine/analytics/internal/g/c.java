package io.bidmachine.analytics.internal.g;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f55928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f55929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f55930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f55931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f55932g;

    public interface a {

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.g.c$a$a, reason: collision with other inner class name */
        public static final class C0798a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f55933a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f55934b;

            public C0798a(String str, String str2) {
                this.f55933a = str;
                this.f55934b = str2;
            }

            public final String a() {
                return this.f55934b;
            }

            public final String b() {
                return this.f55933a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0798a)) {
                    return false;
                }
                C0798a c0798a = (C0798a) obj;
                return Intrinsics.areEqual(this.f55933a, c0798a.f55933a) && Intrinsics.areEqual(this.f55934b, c0798a.f55934b);
            }

            public int hashCode() {
                return (this.f55933a.hashCode() * 31) + this.f55934b.hashCode();
            }

            public String toString() {
                return super.toString();
            }
        }

        public static final class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f55935a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f55936b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f55937c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final boolean f55938d;

            public b(String str, String str2, String str3, boolean z10) {
                this.f55935a = str;
                this.f55936b = str2;
                this.f55937c = str3;
                this.f55938d = z10;
            }

            public final String a() {
                return this.f55936b;
            }

            public final String b() {
                return this.f55937c;
            }

            public final boolean c() {
                return this.f55938d;
            }

            public final String d() {
                return this.f55935a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f55935a, bVar.f55935a) && Intrinsics.areEqual(this.f55936b, bVar.f55936b) && Intrinsics.areEqual(this.f55937c, bVar.f55937c) && this.f55938d == bVar.f55938d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v6, types: [int] */
            /* JADX WARN: Type inference failed for: r1v7 */
            /* JADX WARN: Type inference failed for: r1v9 */
            public int hashCode() {
                int iHashCode = ((this.f55935a.hashCode() * 31) + this.f55936b.hashCode()) * 31;
                String str = this.f55937c;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                boolean z10 = this.f55938d;
                ?? r12 = z10;
                if (z10) {
                    r12 = 1;
                }
                return iHashCode2 + r12;
            }

            public String toString() {
                return super.toString();
            }
        }
    }

    public c(String str, String str2, long j10, String str3, a aVar, e eVar, boolean z10) {
        this.f55926a = str;
        this.f55927b = str2;
        this.f55928c = j10;
        this.f55929d = str3;
        this.f55930e = aVar;
        this.f55931f = eVar;
        this.f55932g = z10;
    }

    public final c a(String str, String str2, long j10, String str3, a aVar, e eVar, boolean z10) {
        return new c(str, str2, j10, str3, aVar, eVar, z10);
    }

    public final e b() {
        return this.f55931f;
    }

    public final String c() {
        return this.f55926a;
    }

    public final String d() {
        return this.f55927b;
    }

    public final a e() {
        return this.f55930e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f55926a, cVar.f55926a) && Intrinsics.areEqual(this.f55927b, cVar.f55927b) && this.f55928c == cVar.f55928c && Intrinsics.areEqual(this.f55929d, cVar.f55929d) && Intrinsics.areEqual(this.f55930e, cVar.f55930e) && Intrinsics.areEqual(this.f55931f, cVar.f55931f) && this.f55932g == cVar.f55932g;
    }

    public final long f() {
        return this.f55928c;
    }

    public final boolean g() {
        return this.f55932g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iHashCode = ((((((((this.f55926a.hashCode() * 31) + this.f55927b.hashCode()) * 31) + Long.hashCode(this.f55928c)) * 31) + this.f55929d.hashCode()) * 31) + this.f55930e.hashCode()) * 31;
        e eVar = this.f55931f;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        boolean z10 = this.f55932g;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode2 + r12;
    }

    public String toString() {
        return "ReaderRecord(id=" + this.f55926a + ", name=" + this.f55927b + ", timestamp=" + this.f55928c + ", dataHash=" + this.f55929d + ", rule=" + this.f55930e + ", error=" + this.f55931f + ", isDirty=" + this.f55932g + ')';
    }

    public final String a() {
        return this.f55929d;
    }

    public /* synthetic */ c(String str, String str2, long j10, String str3, a aVar, e eVar, boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i10 & 4) != 0 ? System.currentTimeMillis() : j10, str3, aVar, (i10 & 32) != 0 ? null : eVar, (i10 & 64) != 0 ? true : z10);
    }
}

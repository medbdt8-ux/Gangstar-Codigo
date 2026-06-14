package io.bidmachine.analytics.internal.j;

import android.content.Context;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.i.a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends io.bidmachine.analytics.internal.i.a implements io.bidmachine.analytics.internal.h.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.bidmachine.analytics.internal.h.b f55978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f55979e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f55980f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f55981g;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$a, reason: collision with other inner class name */
    public enum EnumC0800a {
        UNSPECIFIED,
        BANNER,
        INTERSTITIAL,
        REWARDED,
        NATIVE
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f55988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f55989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Float f55990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f55991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f55992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f55993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Float f55994g;

        public b(String str, int i10, Float f10, String str2, String str3, boolean z10) {
            this.f55988a = str;
            this.f55989b = i10;
            this.f55990c = f10;
            this.f55991d = str2;
            this.f55992e = str3;
            this.f55993f = z10;
            this.f55994g = f10 != null ? Float.valueOf(f10.floatValue() * 1000) : null;
        }

        public final b a(String str, int i10, Float f10, String str2, String str3, boolean z10) {
            return new b(str, i10, f10, str2, str3, z10);
        }

        public final int b() {
            return this.f55989b;
        }

        public final Float c() {
            return this.f55994g;
        }

        public final String d() {
            return this.f55988a;
        }

        public final String e() {
            return this.f55991d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f55988a, bVar.f55988a) && this.f55989b == bVar.f55989b && Intrinsics.areEqual((Object) this.f55990c, (Object) bVar.f55990c) && Intrinsics.areEqual(this.f55991d, bVar.f55991d) && Intrinsics.areEqual(this.f55992e, bVar.f55992e) && this.f55993f == bVar.f55993f;
        }

        public final boolean f() {
            return this.f55993f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v14 */
        public int hashCode() {
            int iHashCode = ((this.f55988a.hashCode() * 31) + Integer.hashCode(this.f55989b)) * 31;
            Float f10 = this.f55990c;
            int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
            String str = this.f55991d;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f55992e;
            int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z10 = this.f55993f;
            ?? r12 = z10;
            if (z10) {
                r12 = 1;
            }
            return iHashCode4 + r12;
        }

        public String toString() {
            return super.toString();
        }

        public static /* synthetic */ b a(b bVar, String str, int i10, Float f10, String str2, String str3, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = bVar.f55988a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f55989b;
            }
            int i12 = i10;
            if ((i11 & 4) != 0) {
                f10 = bVar.f55990c;
            }
            Float f11 = f10;
            if ((i11 & 8) != 0) {
                str2 = bVar.f55991d;
            }
            String str4 = str2;
            if ((i11 & 16) != 0) {
                str3 = bVar.f55992e;
            }
            String str5 = str3;
            if ((i11 & 32) != 0) {
                z10 = bVar.f55993f;
            }
            return bVar.a(str, i12, f11, str4, str5, z10);
        }

        public final String a() {
            return this.f55992e;
        }

        public /* synthetic */ b(String str, int i10, Float f10, String str2, String str3, boolean z10, int i11, l lVar) {
            this((i11 & 1) != 0 ? UUID.randomUUID().toString() : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : f10, (i11 & 8) != 0 ? null : str2, (i11 & 16) == 0 ? str3 : null, (i11 & 32) == 0 ? z10 : false);
        }
    }

    public void a(a.C0799a c0799a) {
        this.f55978d = c0799a.a();
    }

    public final b b() {
        b bVar;
        synchronized (this.f55979e) {
            bVar = this.f55981g;
        }
        return bVar;
    }

    public abstract b b(Map map);

    public abstract EnumC0800a c(Map map);

    @Override // io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        synchronized (this.f55979e) {
            this.f55980f.clear();
            this.f55981g = null;
            m mVar = m.f77947a;
        }
    }

    @Override // io.bidmachine.analytics.internal.h.b
    public void a(Map map) {
        b bVarB;
        b bVarA;
        io.bidmachine.analytics.internal.h.b bVar = this.f55978d;
        if (bVar != null) {
            bVar.a(map);
        }
        EnumC0800a enumC0800aC = c(map);
        if (enumC0800aC == null || (bVarB = b(map)) == null) {
            return;
        }
        synchronized (this.f55979e) {
            try {
                b bVar2 = this.f55981g;
                if (Intrinsics.areEqual(bVar2 != null ? bVar2.d() : null, bVarB.d())) {
                    b bVar3 = this.f55981g;
                    bVarA = b.a(bVarB, null, bVar3 != null ? bVar3.b() : 0, null, null, null, false, 61, null);
                } else {
                    b bVar4 = this.f55981g;
                    bVarA = b.a(bVarB, null, (bVar4 != null ? bVar4.b() : 0) + 1, null, null, null, false, 61, null);
                }
                this.f55981g = bVarA;
                b bVar5 = (b) this.f55980f.get(enumC0800aC);
                this.f55980f.put(enumC0800aC, bVar5 == null ? b.a(bVarB, null, 1, null, null, null, false, 61, null) : Intrinsics.areEqual(bVarB.d(), bVar5.d()) ? b.a(bVarB, null, bVar5.b(), null, null, null, false, 61, null) : b.a(bVarB, null, bVar5.b() + 1, null, null, null, false, 61, null));
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.analytics.internal.h.b
    public void a(e eVar) {
        io.bidmachine.analytics.internal.h.b bVar = this.f55978d;
        if (bVar != null) {
            bVar.a(eVar);
        }
    }

    public final b a(EnumC0800a enumC0800a) {
        b bVar;
        synchronized (this.f55979e) {
            bVar = (b) this.f55980f.get(enumC0800a);
        }
        return bVar;
    }
}

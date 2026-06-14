package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ironsourceads.AdSize;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3577l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3577l1 f37545a = new C3577l1();

    /* JADX INFO: renamed from: com.ironsource.l1$a */
    public static final class a implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final IronSource.a f37546a;

        public a(@NotNull IronSource.a value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37546a = value;
        }

        private final IronSource.a a() {
            return this.f37546a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f37546a == ((a) obj).f37546a;
        }

        public int hashCode() {
            return this.f37546a.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdFormatEntity(value=" + this.f37546a + ")";
        }

        @NotNull
        public final a a(@NotNull IronSource.a value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new a(value);
        }

        public static /* synthetic */ a a(a aVar, IronSource.a aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar2 = aVar.f37546a;
            }
            return aVar.a(aVar2);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("adUnit", Integer.valueOf(C3627nf.c(this.f37546a)));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$b */
    public static final class b implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37547a;

        public b(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37547a = value;
        }

        private final String a() {
            return this.f37547a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f37547a, ((b) obj).f37547a);
        }

        public int hashCode() {
            return this.f37547a.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdIdentifier(value=" + this.f37547a + ")";
        }

        @NotNull
        public final b a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new b(value);
        }

        public static /* synthetic */ b a(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f37547a;
            }
            return bVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_IRONSOURCE_AD_OBJECT_ID, this.f37547a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$c */
    public static final class c implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final AdSize f37548a;

        public c(@NotNull AdSize size) {
            Intrinsics.checkNotNullParameter(size, "size");
            this.f37548a = size;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
        @Override // com.ironsource.InterfaceC3594m1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r4) {
            /*
                r3 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.unity3d.ironsourceads.AdSize r0 = r3.f37548a
                java.lang.String r0 = r0.getSizeDescription()
                int r1 = r0.hashCode()
                r2 = -96588539(0xfffffffffa3e2d05, float:-2.4686238E35)
                if (r1 == r2) goto L45
                r2 = 72205083(0x44dc31b, float:2.4187222E-36)
                if (r1 == r2) goto L3a
                r2 = 446888797(0x1aa2fb5d, float:6.740773E-23)
                if (r1 == r2) goto L2f
                r2 = 1951953708(0x7458732c, float:6.859571E31)
                if (r1 == r2) goto L24
                goto L4d
            L24:
                java.lang.String r1 = "BANNER"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2d
                goto L4d
            L2d:
                r0 = 1
                goto L50
            L2f:
                java.lang.String r1 = "LEADERBOARD"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L38
                goto L4d
            L38:
                r0 = 4
                goto L50
            L3a:
                java.lang.String r1 = "LARGE"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L43
                goto L4d
            L43:
                r0 = 2
                goto L50
            L45:
                java.lang.String r1 = "MEDIUM_RECTANGLE"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4f
            L4d:
                r0 = 0
                goto L50
            L4f:
                r0 = 3
            L50:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r1 = "bannerAdSize"
                r4.put(r1, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3577l1.c.a(java.util.Map):void");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$d */
    public static final class d implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37549a;

        public d(@NotNull String auctionId) {
            Intrinsics.checkNotNullParameter(auctionId, "auctionId");
            this.f37549a = auctionId;
        }

        private final String a() {
            return this.f37549a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f37549a, ((d) obj).f37549a);
        }

        public int hashCode() {
            return this.f37549a.hashCode();
        }

        @NotNull
        public String toString() {
            return "AuctionId(auctionId=" + this.f37549a + ")";
        }

        @NotNull
        public final d a(@NotNull String auctionId) {
            Intrinsics.checkNotNullParameter(auctionId, "auctionId");
            return new d(auctionId);
        }

        public static /* synthetic */ d a(d dVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.f37549a;
            }
            return dVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("auctionId", this.f37549a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$e */
    public static final class e implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37550a;

        public e(int i10) {
            this.f37550a = i10;
        }

        private final int a() {
            return this.f37550a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f37550a == ((e) obj).f37550a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37550a);
        }

        @NotNull
        public String toString() {
            return "DemandOnly(value=" + this.f37550a + ")";
        }

        @NotNull
        public final e a(int i10) {
            return new e(i10);
        }

        public static /* synthetic */ e a(e eVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = eVar.f37550a;
            }
            return eVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_DEMAND_ONLY, Integer.valueOf(this.f37550a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$f */
    public static final class f implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37551a;

        public f(long j10) {
            this.f37551a = j10;
        }

        private final long a() {
            return this.f37551a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f37551a == ((f) obj).f37551a;
        }

        public int hashCode() {
            return Long.hashCode(this.f37551a);
        }

        @NotNull
        public String toString() {
            return "Duration(duration=" + this.f37551a + ")";
        }

        @NotNull
        public final f a(long j10) {
            return new f(j10);
        }

        public static /* synthetic */ f a(f fVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = fVar.f37551a;
            }
            return fVar.a(j10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("duration", Long.valueOf(this.f37551a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$g */
    public static final class g implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37552a;

        public g(@NotNull String dynamicSourceId) {
            Intrinsics.checkNotNullParameter(dynamicSourceId, "dynamicSourceId");
            this.f37552a = dynamicSourceId;
        }

        private final String a() {
            return this.f37552a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.areEqual(this.f37552a, ((g) obj).f37552a);
        }

        public int hashCode() {
            return this.f37552a.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicDemandSourceId(dynamicSourceId=" + this.f37552a + ")";
        }

        @NotNull
        public final g a(@NotNull String dynamicSourceId) {
            Intrinsics.checkNotNullParameter(dynamicSourceId, "dynamicSourceId");
            return new g(dynamicSourceId);
        }

        public static /* synthetic */ g a(g gVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.f37552a;
            }
            return gVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.f37552a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$h */
    public static final class h implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37553a;

        public h(@NotNull String sourceId) {
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            this.f37553a = sourceId;
        }

        private final String a() {
            return this.f37553a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.areEqual(this.f37553a, ((h) obj).f37553a);
        }

        public int hashCode() {
            return this.f37553a.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicSourceId(sourceId=" + this.f37553a + ")";
        }

        @NotNull
        public final h a(@NotNull String sourceId) {
            Intrinsics.checkNotNullParameter(sourceId, "sourceId");
            return new h(sourceId);
        }

        public static /* synthetic */ h a(h hVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = hVar.f37553a;
            }
            return hVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.f37553a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$i */
    public static final class i implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final i f37554a = new i();

        private i() {
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$j */
    public static final class j implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37555a;

        public j(int i10) {
            this.f37555a = i10;
        }

        private final int a() {
            return this.f37555a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f37555a == ((j) obj).f37555a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37555a);
        }

        @NotNull
        public String toString() {
            return "ErrorCode(code=" + this.f37555a + ")";
        }

        @NotNull
        public final j a(int i10) {
            return new j(i10);
        }

        public static /* synthetic */ j a(j jVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = jVar.f37555a;
            }
            return jVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(this.f37555a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$k */
    public static final class k implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f37556a;

        public k(@Nullable String str) {
            this.f37556a = str;
        }

        private final String a() {
            return this.f37556a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && Intrinsics.areEqual(this.f37556a, ((k) obj).f37556a);
        }

        public int hashCode() {
            String str = this.f37556a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorReason(reason=" + this.f37556a + ")";
        }

        @NotNull
        public final k a(@Nullable String str) {
            return new k(str);
        }

        public static /* synthetic */ k a(k kVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = kVar.f37556a;
            }
            return kVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String str = this.f37556a;
            if (str == null || str.length() == 0) {
                return;
            }
            bundle.put("reason", this.f37556a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$l */
    public static final class l implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37557a;

        public l(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37557a = value;
        }

        private final String a() {
            return this.f37557a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Intrinsics.areEqual(this.f37557a, ((l) obj).f37557a);
        }

        public int hashCode() {
            return this.f37557a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ext1(value=" + this.f37557a + ")";
        }

        @NotNull
        public final l a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new l(value);
        }

        public static /* synthetic */ l a(l lVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lVar.f37557a;
            }
            return lVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_EXT1, this.f37557a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$m */
    public static final class m implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final JSONObject f37558a;

        public m(@Nullable JSONObject jSONObject) {
            this.f37558a = jSONObject;
        }

        private final JSONObject a() {
            return this.f37558a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && Intrinsics.areEqual(this.f37558a, ((m) obj).f37558a);
        }

        public int hashCode() {
            JSONObject jSONObject = this.f37558a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenericParams(genericParams=" + this.f37558a + ")";
        }

        @NotNull
        public final m a(@Nullable JSONObject jSONObject) {
            return new m(jSONObject);
        }

        public static /* synthetic */ m a(m mVar, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jSONObject = mVar.f37558a;
            }
            return mVar.a(jSONObject);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            JSONObject jSONObject = this.f37558a;
            if (jSONObject == null) {
                return;
            }
            bundle.put("genericParams", jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$n */
    public static final class n implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37559a;

        public n(int i10) {
            this.f37559a = i10;
        }

        private final int a() {
            return this.f37559a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.f37559a == ((n) obj).f37559a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37559a);
        }

        @NotNull
        public String toString() {
            return "InstanceType(instanceType=" + this.f37559a + ")";
        }

        @NotNull
        public final n a(int i10) {
            return new n(i10);
        }

        public static /* synthetic */ n a(n nVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = nVar.f37559a;
            }
            return nVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("instanceType", Integer.valueOf(this.f37559a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$o */
    public static final class o implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37560a;

        public o(int i10) {
            this.f37560a = i10;
        }

        private final int a() {
            return this.f37560a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && this.f37560a == ((o) obj).f37560a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37560a);
        }

        @NotNull
        public String toString() {
            return "MultipleAdObjects(value=" + this.f37560a + ")";
        }

        @NotNull
        public final o a(int i10) {
            return new o(i10);
        }

        public static /* synthetic */ o a(o oVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = oVar.f37560a;
            }
            return oVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("isMultipleAdObjects", Integer.valueOf(this.f37560a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$p */
    public static final class p implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37561a;

        public p(int i10) {
            this.f37561a = i10;
        }

        private final int a() {
            return this.f37561a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.f37561a == ((p) obj).f37561a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37561a);
        }

        @NotNull
        public String toString() {
            return "OneFlow(value=" + this.f37561a + ")";
        }

        @NotNull
        public final p a(int i10) {
            return new p(i10);
        }

        public static /* synthetic */ p a(p pVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = pVar.f37561a;
            }
            return pVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("isOneFlow", Integer.valueOf(this.f37561a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$q */
    public static final class q implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37562a;

        public q(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37562a = value;
        }

        private final String a() {
            return this.f37562a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && Intrinsics.areEqual(this.f37562a, ((q) obj).f37562a);
        }

        public int hashCode() {
            return this.f37562a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Placement(value=" + this.f37562a + ")";
        }

        @NotNull
        public final q a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new q(value);
        }

        public static /* synthetic */ q a(q qVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = qVar.f37562a;
            }
            return qVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("placement", this.f37562a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$r */
    public static final class r implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37563a;

        public r(int i10) {
            this.f37563a = i10;
        }

        private final int a() {
            return this.f37563a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.f37563a == ((r) obj).f37563a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37563a);
        }

        @NotNull
        public String toString() {
            return "Programmatic(programmatic=" + this.f37563a + ")";
        }

        @NotNull
        public final r a(int i10) {
            return new r(i10);
        }

        public static /* synthetic */ r a(r rVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = rVar.f37563a;
            }
            return rVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.f37563a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$s */
    public static final class s implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37564a;

        public s(@NotNull String sourceName) {
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            this.f37564a = sourceName;
        }

        private final String a() {
            return this.f37564a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Intrinsics.areEqual(this.f37564a, ((s) obj).f37564a);
        }

        public int hashCode() {
            return this.f37564a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Provider(sourceName=" + this.f37564a + ")";
        }

        @NotNull
        public final s a(@NotNull String sourceName) {
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            return new s(sourceName);
        }

        public static /* synthetic */ s a(s sVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = sVar.f37564a;
            }
            return sVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER, this.f37564a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$t */
    public static final class t implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37565a;

        public t(int i10) {
            this.f37565a = i10;
        }

        private final int a() {
            return this.f37565a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof t) && this.f37565a == ((t) obj).f37565a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37565a);
        }

        @NotNull
        public String toString() {
            return "RewardAmount(value=" + this.f37565a + ")";
        }

        @NotNull
        public final t a(int i10) {
            return new t(i10);
        }

        public static /* synthetic */ t a(t tVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = tVar.f37565a;
            }
            return tVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f37565a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$u */
    public static final class u implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37566a;

        public u(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37566a = value;
        }

        private final String a() {
            return this.f37566a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof u) && Intrinsics.areEqual(this.f37566a, ((u) obj).f37566a);
        }

        public int hashCode() {
            return this.f37566a.hashCode();
        }

        @NotNull
        public String toString() {
            return "RewardName(value=" + this.f37566a + ")";
        }

        @NotNull
        public final u a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new u(value);
        }

        public static /* synthetic */ u a(u uVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uVar.f37566a;
            }
            return uVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f37566a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$v */
    public static final class v implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37567a;

        public v(@NotNull String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            this.f37567a = version;
        }

        private final String a() {
            return this.f37567a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof v) && Intrinsics.areEqual(this.f37567a, ((v) obj).f37567a);
        }

        public int hashCode() {
            return this.f37567a.hashCode();
        }

        @NotNull
        public String toString() {
            return "SdkVersion(version=" + this.f37567a + ")";
        }

        @NotNull
        public final v a(@NotNull String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            return new v(version);
        }

        public static /* synthetic */ v a(v vVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = vVar.f37567a;
            }
            return vVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, this.f37567a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$w */
    public static final class w implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37568a;

        public w(int i10) {
            this.f37568a = i10;
        }

        private final int a() {
            return this.f37568a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof w) && this.f37568a == ((w) obj).f37568a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f37568a);
        }

        @NotNull
        public String toString() {
            return "SessionDepth(sessionDepth=" + this.f37568a + ")";
        }

        @NotNull
        public final w a(int i10) {
            return new w(i10);
        }

        public static /* synthetic */ w a(w wVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = wVar.f37568a;
            }
            return wVar.a(i10);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("sessionDepth", Integer.valueOf(this.f37568a));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$x */
    public static final class x implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37569a;

        public x(@NotNull String subProviderId) {
            Intrinsics.checkNotNullParameter(subProviderId, "subProviderId");
            this.f37569a = subProviderId;
        }

        private final String a() {
            return this.f37569a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && Intrinsics.areEqual(this.f37569a, ((x) obj).f37569a);
        }

        public int hashCode() {
            return this.f37569a.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubProviderId(subProviderId=" + this.f37569a + ")";
        }

        @NotNull
        public final x a(@NotNull String subProviderId) {
            Intrinsics.checkNotNullParameter(subProviderId, "subProviderId");
            return new x(subProviderId);
        }

        public static /* synthetic */ x a(x xVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = xVar.f37569a;
            }
            return xVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put("spId", this.f37569a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$y */
    public static final class y implements InterfaceC3594m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f37570a;

        public y(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f37570a = value;
        }

        private final String a() {
            return this.f37570a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof y) && Intrinsics.areEqual(this.f37570a, ((y) obj).f37570a);
        }

        public int hashCode() {
            return this.f37570a.hashCode();
        }

        @NotNull
        public String toString() {
            return "TransId(value=" + this.f37570a + ")";
        }

        @NotNull
        public final y a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new y(value);
        }

        public static /* synthetic */ y a(y yVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = yVar.f37570a;
            }
            return yVar.a(str);
        }

        @Override // com.ironsource.InterfaceC3594m1
        public void a(@NotNull Map<String, Object> bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_TRANS_ID, this.f37570a);
        }
    }

    private C3577l1() {
    }
}

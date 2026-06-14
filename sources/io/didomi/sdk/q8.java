package io.didomi.sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final b f67351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("gpp")
    @Nullable
    private final a f67352b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("version")
        private final int f67353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("sections")
        @Nullable
        private final JsonArray f67354b;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f67353a == aVar.f67353a && Intrinsics.areEqual(this.f67354b, aVar.f67354b);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f67353a) * 31;
            JsonArray jsonArray = this.f67354b;
            return iHashCode + (jsonArray == null ? 0 : jsonArray.hashCode());
        }

        @NotNull
        public String toString() {
            return "Gpp(version=" + this.f67353a + ", sections=" + this.f67354b + ")";
        }

        public a(int i10, @Nullable JsonArray jsonArray) {
            this.f67353a = i10;
            this.f67354b = jsonArray;
        }

        public /* synthetic */ a(int i10, JsonArray jsonArray, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 1 : i10, (i11 & 2) != 0 ? null : jsonArray);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("gcm")
        @NotNull
        private final a f67355a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName(com.ironsource.mediationsdk.metadata.a.f38148j)
            private final boolean f67356a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("enableTCFAdvertiserConsentMode")
            private final boolean f67357b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("defaultStatus")
            @NotNull
            private final ua f67358c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @SerializedName("thirdPartySdks")
            @NotNull
            private final C0923a f67359d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @SerializedName("consentTypes")
            @Nullable
            private final JsonObject f67360e;

            /* JADX INFO: renamed from: io.didomi.sdk.q8$b$a$a, reason: collision with other inner class name */
            public static final class C0923a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @SerializedName("airbridge")
                @NotNull
                private final C0924a f67361a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @SerializedName("appsflyer")
                @NotNull
                private final C0924a f67362b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                @SerializedName("branch")
                @NotNull
                private final C0924a f67363c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                @SerializedName("firebase")
                @NotNull
                private final C0924a f67364d;

                /* JADX INFO: renamed from: io.didomi.sdk.q8$b$a$a$a, reason: collision with other inner class name */
                public static final class C0924a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    @SerializedName("enabled")
                    private final boolean f67365a;

                    public C0924a() {
                        this(false, 1, null);
                    }

                    public final boolean a() {
                        return this.f67365a;
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0924a) && this.f67365a == ((C0924a) obj).f67365a;
                    }

                    public int hashCode() {
                        return Boolean.hashCode(this.f67365a);
                    }

                    @NotNull
                    public String toString() {
                        return "IntegrationSdkStatus(enabled=" + this.f67365a + ")";
                    }

                    public C0924a(boolean z10) {
                        this.f67365a = z10;
                    }

                    public /* synthetic */ C0924a(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                        this((i10 & 1) != 0 ? false : z10);
                    }
                }

                public C0923a() {
                    this(null, null, null, null, 15, null);
                }

                @NotNull
                public final C0924a a() {
                    return this.f67361a;
                }

                @NotNull
                public final C0924a b() {
                    return this.f67362b;
                }

                @NotNull
                public final C0924a c() {
                    return this.f67363c;
                }

                @NotNull
                public final C0924a d() {
                    return this.f67364d;
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0923a)) {
                        return false;
                    }
                    C0923a c0923a = (C0923a) obj;
                    return Intrinsics.areEqual(this.f67361a, c0923a.f67361a) && Intrinsics.areEqual(this.f67362b, c0923a.f67362b) && Intrinsics.areEqual(this.f67363c, c0923a.f67363c) && Intrinsics.areEqual(this.f67364d, c0923a.f67364d);
                }

                public int hashCode() {
                    return (((((this.f67361a.hashCode() * 31) + this.f67362b.hashCode()) * 31) + this.f67363c.hashCode()) * 31) + this.f67364d.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ThirdPartySdks(airbridge=" + this.f67361a + ", appsFlyer=" + this.f67362b + ", branch=" + this.f67363c + ", firebase=" + this.f67364d + ")";
                }

                public C0923a(@NotNull C0924a airbridge, @NotNull C0924a appsFlyer, @NotNull C0924a branch, @NotNull C0924a firebase) {
                    Intrinsics.checkNotNullParameter(airbridge, "airbridge");
                    Intrinsics.checkNotNullParameter(appsFlyer, "appsFlyer");
                    Intrinsics.checkNotNullParameter(branch, "branch");
                    Intrinsics.checkNotNullParameter(firebase, "firebase");
                    this.f67361a = airbridge;
                    this.f67362b = appsFlyer;
                    this.f67363c = branch;
                    this.f67364d = firebase;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                public /* synthetic */ C0923a(C0924a c0924a, C0924a c0924a2, C0924a c0924a3, C0924a c0924a4, int i10, kotlin.jvm.internal.l lVar) {
                    kotlin.jvm.internal.l lVar2 = null;
                    boolean z10 = false;
                    int i11 = 1;
                    this((i10 & 1) != 0 ? new C0924a(z10, i11, lVar2) : c0924a, (i10 & 2) != 0 ? new C0924a(z10, i11, lVar2) : c0924a2, (i10 & 4) != 0 ? new C0924a(z10, i11, lVar2) : c0924a3, (i10 & 8) != 0 ? new C0924a(z10, i11, lVar2) : c0924a4);
                }
            }

            public a() {
                this(false, false, null, null, null, 31, null);
            }

            @Nullable
            public final JsonObject a() {
                return this.f67360e;
            }

            @NotNull
            public final ua b() {
                return this.f67358c;
            }

            public final boolean c() {
                return this.f67356a;
            }

            public final boolean d() {
                return this.f67357b;
            }

            @NotNull
            public final C0923a e() {
                return this.f67359d;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f67356a == aVar.f67356a && this.f67357b == aVar.f67357b && Intrinsics.areEqual(this.f67358c, aVar.f67358c) && Intrinsics.areEqual(this.f67359d, aVar.f67359d) && Intrinsics.areEqual(this.f67360e, aVar.f67360e);
            }

            public int hashCode() {
                int iHashCode = ((((((Boolean.hashCode(this.f67356a) * 31) + Boolean.hashCode(this.f67357b)) * 31) + this.f67358c.hashCode()) * 31) + this.f67359d.hashCode()) * 31;
                JsonObject jsonObject = this.f67360e;
                return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
            }

            @NotNull
            public String toString() {
                return "Gcm(enable=" + this.f67356a + ", enableTcfAdvertiserConsentMode=" + this.f67357b + ", defaultStatus=" + this.f67358c + ", thirdPartySdks=" + this.f67359d + ", consentTypes=" + this.f67360e + ")";
            }

            public a(boolean z10, boolean z11, @NotNull ua defaultStatus, @NotNull C0923a thirdPartySdks, @Nullable JsonObject jsonObject) {
                Intrinsics.checkNotNullParameter(defaultStatus, "defaultStatus");
                Intrinsics.checkNotNullParameter(thirdPartySdks, "thirdPartySdks");
                this.f67356a = z10;
                this.f67357b = z11;
                this.f67358c = defaultStatus;
                this.f67359d = thirdPartySdks;
                this.f67360e = jsonObject;
            }

            public /* synthetic */ a(boolean z10, boolean z11, ua uaVar, C0923a c0923a, JsonObject jsonObject, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? false : z10, (i10 & 2) == 0 ? z11 : false, (i10 & 4) != 0 ? new ua(false, false, false, false, 15, null) : uaVar, (i10 & 8) != 0 ? new C0923a(null, null, null, null, 15, null) : c0923a, (i10 & 16) != 0 ? null : jsonObject);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final a a() {
            return this.f67355a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f67355a, ((b) obj).f67355a);
        }

        public int hashCode() {
            return this.f67355a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vendors(gcm=" + this.f67355a + ")";
        }

        public b(@NotNull a gcm) {
            Intrinsics.checkNotNullParameter(gcm, "gcm");
            this.f67355a = gcm;
        }

        public /* synthetic */ b(a aVar, int i10, kotlin.jvm.internal.l lVar) {
            if ((i10 & 1) != 0) {
                aVar = new a(false, false, null, null, null, 31, null);
            }
            this(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q8() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final a a() {
        return this.f67352b;
    }

    @NotNull
    public final b b() {
        return this.f67351a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8)) {
            return false;
        }
        q8 q8Var = (q8) obj;
        return Intrinsics.areEqual(this.f67351a, q8Var.f67351a) && Intrinsics.areEqual(this.f67352b, q8Var.f67352b);
    }

    public int hashCode() {
        int iHashCode = this.f67351a.hashCode() * 31;
        a aVar = this.f67352b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "IntegrationsConfiguration(vendors=" + this.f67351a + ", gpp=" + this.f67352b + ")";
    }

    public q8(@NotNull b vendors, @Nullable a aVar) {
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        this.f67351a = vendors;
        this.f67352b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q8(b bVar, a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new b(null, 1, 0 == true ? 1 : 0) : bVar, (i10 & 2) != 0 ? null : aVar);
    }
}

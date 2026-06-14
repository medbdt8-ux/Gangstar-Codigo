package com.ironsource;

import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3714t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f39461a = b.f39477a;

    /* JADX INFO: renamed from: com.ironsource.t1$a */
    public interface a extends InterfaceC3714t1 {

        /* JADX INFO: renamed from: com.ironsource.t1$a$a, reason: collision with other inner class name */
        public static final class C0464a implements a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            private final String f39462b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            private final String f39463c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @NotNull
            private final C3671q8.e f39464d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @NotNull
            private final String f39465e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @NotNull
            private final String f39466f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @NotNull
            private final C0465a f39467g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final int f39468h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private final int f39469i;

            /* JADX INFO: renamed from: com.ironsource.t1$a$a$a, reason: collision with other inner class name */
            public static final class C0465a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f39470a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final int f39471b;

                public C0465a(int i10, int i11) {
                    this.f39470a = i10;
                    this.f39471b = i11;
                }

                public final int a() {
                    return this.f39470a;
                }

                public final int b() {
                    return this.f39471b;
                }

                public final int c() {
                    return this.f39470a;
                }

                public final int d() {
                    return this.f39471b;
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0465a)) {
                        return false;
                    }
                    C0465a c0465a = (C0465a) obj;
                    return this.f39470a == c0465a.f39470a && this.f39471b == c0465a.f39471b;
                }

                public int hashCode() {
                    return (Integer.hashCode(this.f39470a) * 31) + Integer.hashCode(this.f39471b);
                }

                @NotNull
                public String toString() {
                    return "Coordinates(x=" + this.f39470a + ", y=" + this.f39471b + ")";
                }

                @NotNull
                public final C0465a a(int i10, int i11) {
                    return new C0465a(i10, i11);
                }

                public static /* synthetic */ C0465a a(C0465a c0465a, int i10, int i11, int i12, Object obj) {
                    if ((i12 & 1) != 0) {
                        i10 = c0465a.f39470a;
                    }
                    if ((i12 & 2) != 0) {
                        i11 = c0465a.f39471b;
                    }
                    return c0465a.a(i10, i11);
                }
            }

            public C0464a(@NotNull String successCallback, @NotNull String failCallback, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull String url, @NotNull C0465a coordinates, int i10, int i11) {
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                Intrinsics.checkNotNullParameter(failCallback, "failCallback");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                this.f39462b = successCallback;
                this.f39463c = failCallback;
                this.f39464d = productType;
                this.f39465e = demandSourceName;
                this.f39466f = url;
                this.f39467g = coordinates;
                this.f39468h = i10;
                this.f39469i = i11;
            }

            @NotNull
            public final C0464a a(@NotNull String successCallback, @NotNull String failCallback, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull String url, @NotNull C0465a coordinates, int i10, int i11) {
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                Intrinsics.checkNotNullParameter(failCallback, "failCallback");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(coordinates, "coordinates");
                return new C0464a(successCallback, failCallback, productType, demandSourceName, url, coordinates, i10, i11);
            }

            @Override // com.ironsource.InterfaceC3714t1.a
            @NotNull
            public String b() {
                return this.f39466f;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String c() {
                return this.f39463c;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public C3671q8.e d() {
                return this.f39464d;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String e() {
                return this.f39465e;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0464a)) {
                    return false;
                }
                C0464a c0464a = (C0464a) obj;
                return Intrinsics.areEqual(this.f39462b, c0464a.f39462b) && Intrinsics.areEqual(this.f39463c, c0464a.f39463c) && this.f39464d == c0464a.f39464d && Intrinsics.areEqual(this.f39465e, c0464a.f39465e) && Intrinsics.areEqual(this.f39466f, c0464a.f39466f) && Intrinsics.areEqual(this.f39467g, c0464a.f39467g) && this.f39468h == c0464a.f39468h && this.f39469i == c0464a.f39469i;
            }

            @NotNull
            public final String f() {
                return this.f39462b;
            }

            @NotNull
            public final String g() {
                return this.f39463c;
            }

            @NotNull
            public final C3671q8.e h() {
                return this.f39464d;
            }

            public int hashCode() {
                return (((((((((((((this.f39462b.hashCode() * 31) + this.f39463c.hashCode()) * 31) + this.f39464d.hashCode()) * 31) + this.f39465e.hashCode()) * 31) + this.f39466f.hashCode()) * 31) + this.f39467g.hashCode()) * 31) + Integer.hashCode(this.f39468h)) * 31) + Integer.hashCode(this.f39469i);
            }

            @NotNull
            public final String i() {
                return this.f39465e;
            }

            @NotNull
            public final String j() {
                return this.f39466f;
            }

            @NotNull
            public final C0465a k() {
                return this.f39467g;
            }

            public final int l() {
                return this.f39468h;
            }

            public final int m() {
                return this.f39469i;
            }

            public final int n() {
                return this.f39468h;
            }

            @NotNull
            public final C0465a o() {
                return this.f39467g;
            }

            public final int p() {
                return this.f39469i;
            }

            @NotNull
            public String toString() {
                return "Click(successCallback=" + this.f39462b + ", failCallback=" + this.f39463c + ", productType=" + this.f39464d + ", demandSourceName=" + this.f39465e + ", url=" + this.f39466f + ", coordinates=" + this.f39467g + ", action=" + this.f39468h + ", metaState=" + this.f39469i + ")";
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String a() {
                return this.f39462b;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.t1$a$b */
        public static final class b implements a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            private final String f39472b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            private final String f39473c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @NotNull
            private final C3671q8.e f39474d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @NotNull
            private final String f39475e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @NotNull
            private final String f39476f;

            public b(@NotNull String successCallback, @NotNull String failCallback, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull String url) {
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                Intrinsics.checkNotNullParameter(failCallback, "failCallback");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullParameter(url, "url");
                this.f39472b = successCallback;
                this.f39473c = failCallback;
                this.f39474d = productType;
                this.f39475e = demandSourceName;
                this.f39476f = url;
            }

            @NotNull
            public final b a(@NotNull String successCallback, @NotNull String failCallback, @NotNull C3671q8.e productType, @NotNull String demandSourceName, @NotNull String url) {
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                Intrinsics.checkNotNullParameter(failCallback, "failCallback");
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullParameter(url, "url");
                return new b(successCallback, failCallback, productType, demandSourceName, url);
            }

            @Override // com.ironsource.InterfaceC3714t1.a
            @NotNull
            public String b() {
                return this.f39476f;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String c() {
                return this.f39473c;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public C3671q8.e d() {
                return this.f39474d;
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String e() {
                return this.f39475e;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f39472b, bVar.f39472b) && Intrinsics.areEqual(this.f39473c, bVar.f39473c) && this.f39474d == bVar.f39474d && Intrinsics.areEqual(this.f39475e, bVar.f39475e) && Intrinsics.areEqual(this.f39476f, bVar.f39476f);
            }

            @NotNull
            public final String f() {
                return this.f39472b;
            }

            @NotNull
            public final String g() {
                return this.f39473c;
            }

            @NotNull
            public final C3671q8.e h() {
                return this.f39474d;
            }

            public int hashCode() {
                return (((((((this.f39472b.hashCode() * 31) + this.f39473c.hashCode()) * 31) + this.f39474d.hashCode()) * 31) + this.f39475e.hashCode()) * 31) + this.f39476f.hashCode();
            }

            @NotNull
            public final String i() {
                return this.f39475e;
            }

            @NotNull
            public final String j() {
                return this.f39476f;
            }

            @NotNull
            public String toString() {
                return "Impression(successCallback=" + this.f39472b + ", failCallback=" + this.f39473c + ", productType=" + this.f39474d + ", demandSourceName=" + this.f39475e + ", url=" + this.f39476f + ")";
            }

            public static /* synthetic */ b a(b bVar, String str, String str2, C3671q8.e eVar, String str3, String str4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f39472b;
                }
                if ((i10 & 2) != 0) {
                    str2 = bVar.f39473c;
                }
                String str5 = str2;
                if ((i10 & 4) != 0) {
                    eVar = bVar.f39474d;
                }
                C3671q8.e eVar2 = eVar;
                if ((i10 & 8) != 0) {
                    str3 = bVar.f39475e;
                }
                String str6 = str3;
                if ((i10 & 16) != 0) {
                    str4 = bVar.f39476f;
                }
                return bVar.a(str, str5, eVar2, str6, str4);
            }

            @Override // com.ironsource.InterfaceC3714t1
            @NotNull
            public String a() {
                return this.f39472b;
            }
        }

        @NotNull
        String b();
    }

    @NotNull
    static InterfaceC3714t1 a(@NotNull String str) {
        return f39461a.a(str);
    }

    @NotNull
    String a();

    @NotNull
    String c();

    @NotNull
    C3671q8.e d();

    @NotNull
    String e();

    /* JADX INFO: renamed from: com.ironsource.t1$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f39477a = new b();

        private b() {
        }

        @NotNull
        public final InterfaceC3714t1 a(@NotNull String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            JSONObject jSONObject = new JSONObject(jsonString);
            String strOptString = jSONObject.optString("type", "none");
            if (Intrinsics.areEqual(strOptString, C3428c4.f36843c)) {
                return a(jSONObject);
            }
            throw new IllegalArgumentException("unsupported message type: " + strOptString);
        }

        private final a a(JSONObject jSONObject) throws JSONException {
            String successCallback = jSONObject.getString("success");
            String failCallback = jSONObject.getString(C3411b4.g.f36610e);
            String demandSourceName = jSONObject.getString("demandSourceName");
            String string = jSONObject.getString(C3411b4.i.f36666m);
            Intrinsics.checkNotNullExpressionValue(string, "json.getString(ParametersKeys.PRODUCT_TYPE)");
            C3671q8.e eVarValueOf = C3671q8.e.valueOf(string);
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            String url = jSONObject2.getString("url");
            String strOptString = jSONObject2.optString("type");
            if (Intrinsics.areEqual(strOptString, "click")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(C3428c4.f36846f);
                int i10 = jSONObject3.getInt(C3428c4.f36847g);
                int i11 = jSONObject3.getInt(C3428c4.f36848h);
                int iOptInt = jSONObject2.optInt("action", 0);
                int iOptInt2 = jSONObject2.optInt(C3428c4.f36850j, 0);
                Intrinsics.checkNotNullExpressionValue(successCallback, "successCallback");
                Intrinsics.checkNotNullExpressionValue(failCallback, "failCallback");
                Intrinsics.checkNotNullExpressionValue(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullExpressionValue(url, "url");
                return new a.C0464a(successCallback, failCallback, eVarValueOf, demandSourceName, url, new a.C0464a.C0465a(i10, i11), iOptInt, iOptInt2);
            }
            if (Intrinsics.areEqual(strOptString, "impression")) {
                Intrinsics.checkNotNullExpressionValue(successCallback, "successCallback");
                Intrinsics.checkNotNullExpressionValue(failCallback, "failCallback");
                Intrinsics.checkNotNullExpressionValue(demandSourceName, "demandSourceName");
                Intrinsics.checkNotNullExpressionValue(url, "url");
                return new a.b(successCallback, failCallback, eVarValueOf, demandSourceName, url);
            }
            throw new IllegalArgumentException("JSON does not contain valid type: " + jSONObject2.optString("type"));
        }
    }
}

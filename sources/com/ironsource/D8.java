package com.ironsource;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.C3411b4;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class D8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f34601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f34602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f34603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f34604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Drawable f34605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final WebView f34606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final View f34607g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final a f34610a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            private final String f34611a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private final String f34612b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private final String f34613c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @Nullable
            private final String f34614d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @Nullable
            private final Result<Drawable> f34615e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @Nullable
            private final Result<WebView> f34616f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @NotNull
            private final View f34617g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Result<? extends Drawable> result, @Nullable Result<? extends WebView> result2, @NotNull View privacyIcon) {
                Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
                this.f34611a = str;
                this.f34612b = str2;
                this.f34613c = str3;
                this.f34614d = str4;
                this.f34615e = result;
                this.f34616f = result2;
                this.f34617g = privacyIcon;
            }

            @Nullable
            public final String a() {
                return this.f34611a;
            }

            @Nullable
            public final String b() {
                return this.f34612b;
            }

            @Nullable
            public final String c() {
                return this.f34613c;
            }

            @Nullable
            public final String d() {
                return this.f34614d;
            }

            @Nullable
            public final Result<Drawable> e() {
                return this.f34615e;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f34611a, aVar.f34611a) && Intrinsics.areEqual(this.f34612b, aVar.f34612b) && Intrinsics.areEqual(this.f34613c, aVar.f34613c) && Intrinsics.areEqual(this.f34614d, aVar.f34614d) && Intrinsics.areEqual(this.f34615e, aVar.f34615e) && Intrinsics.areEqual(this.f34616f, aVar.f34616f) && Intrinsics.areEqual(this.f34617g, aVar.f34617g);
            }

            @Nullable
            public final Result<WebView> f() {
                return this.f34616f;
            }

            @NotNull
            public final View g() {
                return this.f34617g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [android.webkit.WebView] */
            @NotNull
            public final D8 h() {
                Drawable drawable;
                String str = this.f34611a;
                String str2 = this.f34612b;
                String str3 = this.f34613c;
                String str4 = this.f34614d;
                Result<Drawable> result = this.f34615e;
                if (result != null) {
                    Object objM8239unboximpl = result.m8239unboximpl();
                    if (Result.m8236isFailureimpl(objM8239unboximpl)) {
                        objM8239unboximpl = null;
                    }
                    drawable = (Drawable) objM8239unboximpl;
                } else {
                    drawable = null;
                }
                Result<WebView> result2 = this.f34616f;
                if (result2 != null) {
                    Object objM8239unboximpl2 = result2.m8239unboximpl();
                    obj = (WebView) (Result.m8236isFailureimpl(objM8239unboximpl2) ? null : objM8239unboximpl2);
                }
                return new D8(str, str2, str3, str4, drawable, obj, this.f34617g);
            }

            public int hashCode() {
                String str = this.f34611a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f34612b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f34613c;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f34614d;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Result<Drawable> result = this.f34615e;
                int iM8235hashCodeimpl = (iHashCode4 + (result == null ? 0 : Result.m8235hashCodeimpl(result.m8239unboximpl()))) * 31;
                Result<WebView> result2 = this.f34616f;
                return ((iM8235hashCodeimpl + (result2 != null ? Result.m8235hashCodeimpl(result2.m8239unboximpl()) : 0)) * 31) + this.f34617g.hashCode();
            }

            @Nullable
            public final String i() {
                return this.f34612b;
            }

            @Nullable
            public final String j() {
                return this.f34613c;
            }

            @Nullable
            public final String k() {
                return this.f34614d;
            }

            @Nullable
            public final Result<Drawable> l() {
                return this.f34615e;
            }

            @Nullable
            public final Result<WebView> m() {
                return this.f34616f;
            }

            @NotNull
            public final View n() {
                return this.f34617g;
            }

            @Nullable
            public final String o() {
                return this.f34611a;
            }

            @NotNull
            public String toString() {
                return "Data(title=" + this.f34611a + ", advertiser=" + this.f34612b + ", body=" + this.f34613c + ", cta=" + this.f34614d + ", icon=" + this.f34615e + ", media=" + this.f34616f + ", privacyIcon=" + this.f34617g + ")";
            }

            @NotNull
            public final a a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Result<? extends Drawable> result, @Nullable Result<? extends WebView> result2, @NotNull View privacyIcon) {
                Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
                return new a(str, str2, str3, str4, result, result2, privacyIcon);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ a a(a aVar, String str, String str2, String str3, String str4, Result result, Result result2, View view, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f34611a;
                }
                if ((i10 & 2) != 0) {
                    str2 = aVar.f34612b;
                }
                String str5 = str2;
                if ((i10 & 4) != 0) {
                    str3 = aVar.f34613c;
                }
                String str6 = str3;
                if ((i10 & 8) != 0) {
                    str4 = aVar.f34614d;
                }
                String str7 = str4;
                if ((i10 & 16) != 0) {
                    result = aVar.f34615e;
                }
                Result result3 = result;
                if ((i10 & 32) != 0) {
                    result2 = aVar.f34616f;
                }
                Result result4 = result2;
                if ((i10 & 64) != 0) {
                    view = aVar.f34617g;
                }
                return aVar.a(str, str5, str6, str7, result3, result4, view);
            }
        }

        public b(@NotNull a data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f34610a = data;
        }

        @NotNull
        public final a a() {
            return this.f34610a;
        }

        @NotNull
        public final JSONObject b() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (this.f34610a.o() != null) {
                a(jSONObject, "title");
            }
            if (this.f34610a.i() != null) {
                a(jSONObject, C3411b4.i.F0);
            }
            if (this.f34610a.j() != null) {
                a(jSONObject, "body");
            }
            if (this.f34610a.k() != null) {
                a(jSONObject, "cta");
            }
            Result<Drawable> resultL = this.f34610a.l();
            if (resultL != null) {
                a(jSONObject, "icon", resultL.m8239unboximpl());
            }
            Result<WebView> resultM = this.f34610a.m();
            if (resultM != null) {
                a(jSONObject, "media", resultM.m8239unboximpl());
            }
            return jSONObject;
        }

        private static final void a(JSONObject jSONObject, String str) throws JSONException {
            jSONObject.put(str, new JSONObject().put("success", true));
        }

        private static final <T> void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", Result.m8237isSuccessimpl(obj));
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
            if (thM8234exceptionOrNullimpl != null) {
                String message = thM8234exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jSONObject2.put("reason", message);
            }
            kotlin.m mVar = kotlin.m.f77947a;
            jSONObject.put(str, jSONObject2);
        }
    }

    public D8(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable WebView webView, @NotNull View privacyIcon) {
        Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
        this.f34601a = str;
        this.f34602b = str2;
        this.f34603c = str3;
        this.f34604d = str4;
        this.f34605e = drawable;
        this.f34606f = webView;
        this.f34607g = privacyIcon;
    }

    @Nullable
    public final String a() {
        return this.f34601a;
    }

    @Nullable
    public final String b() {
        return this.f34602b;
    }

    @Nullable
    public final String c() {
        return this.f34603c;
    }

    @Nullable
    public final String d() {
        return this.f34604d;
    }

    @Nullable
    public final Drawable e() {
        return this.f34605e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D8)) {
            return false;
        }
        D8 d82 = (D8) obj;
        return Intrinsics.areEqual(this.f34601a, d82.f34601a) && Intrinsics.areEqual(this.f34602b, d82.f34602b) && Intrinsics.areEqual(this.f34603c, d82.f34603c) && Intrinsics.areEqual(this.f34604d, d82.f34604d) && Intrinsics.areEqual(this.f34605e, d82.f34605e) && Intrinsics.areEqual(this.f34606f, d82.f34606f) && Intrinsics.areEqual(this.f34607g, d82.f34607g);
    }

    @Nullable
    public final WebView f() {
        return this.f34606f;
    }

    @NotNull
    public final View g() {
        return this.f34607g;
    }

    @Nullable
    public final String h() {
        return this.f34602b;
    }

    public int hashCode() {
        String str = this.f34601a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34602b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34603c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34604d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.f34605e;
        int iHashCode5 = (iHashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.f34606f;
        return ((iHashCode5 + (webView != null ? webView.hashCode() : 0)) * 31) + this.f34607g.hashCode();
    }

    @Nullable
    public final String i() {
        return this.f34603c;
    }

    @Nullable
    public final String j() {
        return this.f34604d;
    }

    @Nullable
    public final Drawable k() {
        return this.f34605e;
    }

    @Nullable
    public final WebView l() {
        return this.f34606f;
    }

    @NotNull
    public final View m() {
        return this.f34607g;
    }

    @Nullable
    public final String n() {
        return this.f34601a;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdData(title=" + this.f34601a + ", advertiser=" + this.f34602b + ", body=" + this.f34603c + ", cta=" + this.f34604d + ", icon=" + this.f34605e + ", mediaView=" + this.f34606f + ", privacyIcon=" + this.f34607g + ")";
    }

    @NotNull
    public final D8 a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Drawable drawable, @Nullable WebView webView, @NotNull View privacyIcon) {
        Intrinsics.checkNotNullParameter(privacyIcon, "privacyIcon");
        return new D8(str, str2, str3, str4, drawable, webView, privacyIcon);
    }

    public static /* synthetic */ D8 a(D8 d82, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = d82.f34601a;
        }
        if ((i10 & 2) != 0) {
            str2 = d82.f34602b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = d82.f34603c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = d82.f34604d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            drawable = d82.f34605e;
        }
        Drawable drawable2 = drawable;
        if ((i10 & 32) != 0) {
            webView = d82.f34606f;
        }
        WebView webView2 = webView;
        if ((i10 & 64) != 0) {
            view = d82.f34607g;
        }
        return d82.a(str, str5, str6, str7, drawable2, webView2, view);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final U8 f34608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final InterfaceC3390a1 f34609b;

        public a(@NotNull U8 imageLoader, @NotNull InterfaceC3390a1 adViewManagement) {
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            Intrinsics.checkNotNullParameter(adViewManagement, "adViewManagement");
            this.f34608a = imageLoader;
            this.f34609b = adViewManagement;
        }

        private final Result<Drawable> b(String str) {
            if (str == null) {
                return null;
            }
            return Result.m8230boximpl(this.f34608a.a(str));
        }

        @NotNull
        public final b a(@NotNull Context activityContext, @NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(activityContext, "activityContext");
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("title");
            String strB = jSONObjectOptJSONObject != null ? E8.b(jSONObjectOptJSONObject, "text") : null;
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject(C3411b4.i.F0);
            String strB2 = jSONObjectOptJSONObject2 != null ? E8.b(jSONObjectOptJSONObject2, "text") : null;
            JSONObject jSONObjectOptJSONObject3 = json.optJSONObject("body");
            String strB3 = jSONObjectOptJSONObject3 != null ? E8.b(jSONObjectOptJSONObject3, "text") : null;
            JSONObject jSONObjectOptJSONObject4 = json.optJSONObject("cta");
            String strB4 = jSONObjectOptJSONObject4 != null ? E8.b(jSONObjectOptJSONObject4, "text") : null;
            JSONObject jSONObjectOptJSONObject5 = json.optJSONObject("icon");
            String strB5 = jSONObjectOptJSONObject5 != null ? E8.b(jSONObjectOptJSONObject5, "url") : null;
            JSONObject jSONObjectOptJSONObject6 = json.optJSONObject("media");
            String strB6 = jSONObjectOptJSONObject6 != null ? E8.b(jSONObjectOptJSONObject6, "adViewId") : null;
            JSONObject jSONObjectOptJSONObject7 = json.optJSONObject(C3411b4.i.J0);
            return new b(new b.a(strB, strB2, strB3, strB4, b(strB5), a(strB6), C3625nd.f38495a.a(activityContext, jSONObjectOptJSONObject7 != null ? E8.b(jSONObjectOptJSONObject7, "url") : null, this.f34608a)));
        }

        private final Result<WebView> a(String str) {
            if (str == null) {
                return null;
            }
            H8 h8A = this.f34609b.a(str);
            WebView presentingView = h8A != null ? h8A.getPresentingView() : null;
            if (presentingView == null) {
                Result.a aVar = Result.f77513a;
                return Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(new Exception("missing adview for id: '" + str + "'"))));
            }
            return Result.m8230boximpl(Result.m8231constructorimpl(presentingView));
        }
    }
}

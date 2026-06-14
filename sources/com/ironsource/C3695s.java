package com.ironsource;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3695s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f38885d = new c(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f38886e = "capping";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f38887f = "pacing";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f38888g = "delivery";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f38889h = "progressiveLoadingConfig";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f38890i = "expiredDurationInMinutes";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f38891j = "reward";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f38892k = "name";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f38893l = "amount";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f38894m = "virtualItemName";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String f38895n = "virtualItemCount";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f38896o = 60;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, d> f38897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d f38898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Map<String, d> f38899c;

    /* JADX INFO: renamed from: com.ironsource.s$a */
    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38900a = new a();

        a() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke(@NotNull JSONObject it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new d(it);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.s$b */
    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f38901a = new b();

        b() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke(@NotNull JSONObject it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new d(it);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.s$c */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.l lVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.s$d */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final H3 f38902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final Xc f38903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final O4 f38904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private final Long f38905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private final C3828zd f38906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private final C3828zd f38907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private final C3659pd f38908g;

        public d(@NotNull JSONObject features) throws JSONException {
            H3 h32;
            Xc xc2;
            Intrinsics.checkNotNullParameter(features, "features");
            C3659pd c3659pd = null;
            if (features.has(C3695s.f38886e)) {
                JSONObject jSONObject = features.getJSONObject(C3695s.f38886e);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "features.getJSONObject(key)");
                h32 = new H3(jSONObject);
            } else {
                h32 = null;
            }
            this.f38902a = h32;
            if (features.has(C3695s.f38887f)) {
                JSONObject jSONObject2 = features.getJSONObject(C3695s.f38887f);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "features.getJSONObject(key)");
                xc2 = new Xc(jSONObject2);
            } else {
                xc2 = null;
            }
            this.f38903b = xc2;
            this.f38904c = features.has(C3695s.f38888g) ? new O4(features.getBoolean(C3695s.f38888g)) : null;
            this.f38905d = features.has(C3695s.f38890i) ? Long.valueOf(features.getLong(C3695s.f38890i)) : null;
            JSONObject jSONObjectOptJSONObject = features.optJSONObject(C3695s.f38891j);
            this.f38906e = jSONObjectOptJSONObject != null ? new C3828zd(jSONObjectOptJSONObject, "name", "amount") : null;
            C3828zd c3828zd = new C3828zd(features, C3695s.f38894m, C3695s.f38895n);
            String strB = c3828zd.b();
            this.f38907f = (strB == null || strB.length() == 0 || c3828zd.a() == null) ? null : c3828zd;
            if (features.has(C3695s.f38889h)) {
                JSONObject jSONObject3 = features.getJSONObject(C3695s.f38889h);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "features.getJSONObject(key)");
                c3659pd = new C3659pd(jSONObject3);
            }
            this.f38908g = c3659pd;
        }

        @Nullable
        public final C3828zd a() {
            return this.f38906e;
        }

        @Nullable
        public final H3 b() {
            return this.f38902a;
        }

        @Nullable
        public final O4 c() {
            return this.f38904c;
        }

        @Nullable
        public final Long d() {
            return this.f38905d;
        }

        @Nullable
        public final Xc e() {
            return this.f38903b;
        }

        @Nullable
        public final C3828zd f() {
            return this.f38907f;
        }

        @Nullable
        public final C3659pd g() {
            return this.f38908g;
        }
    }

    public C3695s(@NotNull JSONObject configurations) {
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        this.f38897a = new C3589ld(configurations).a(b.f38901a);
        this.f38898b = new d(configurations);
        this.f38899c = new X0(configurations).a(a.f38900a);
    }

    @NotNull
    public final Map<String, d> a() {
        return this.f38899c;
    }

    @NotNull
    public final d b() {
        return this.f38898b;
    }

    @NotNull
    public final Map<String, d> c() {
        return this.f38897a;
    }
}

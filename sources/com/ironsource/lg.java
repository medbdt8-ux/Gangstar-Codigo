package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class lg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f37609c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Double f37610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Double f37611b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final lg b() {
            return a().a();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Double f37612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Double f37613b;

        public final void a(@Nullable Double d10) {
            this.f37613b = d10;
        }

        public final void b(@Nullable Double d10) {
            this.f37612a = d10;
        }

        @Nullable
        public final Double c() {
            return this.f37612a;
        }

        @NotNull
        public final b a(double d10) {
            this.f37613b = Double.valueOf(d10);
            return this;
        }

        @Nullable
        public final Double b() {
            return this.f37613b;
        }

        @NotNull
        public final lg a() {
            return new lg(this, null);
        }

        @NotNull
        public final b b(double d10) {
            this.f37612a = Double.valueOf(d10);
            return this;
        }
    }

    public /* synthetic */ lg(b bVar, kotlin.jvm.internal.l lVar) {
        this(bVar);
    }

    @NotNull
    public static final b a() {
        return f37609c.a();
    }

    @NotNull
    public static final lg b() {
        return f37609c.b();
    }

    @Nullable
    public final Double c() {
        return this.f37611b;
    }

    @Nullable
    public final Double d() {
        return this.f37610a;
    }

    @NotNull
    public final String e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ceiling", this.f37611b);
            jSONObject.put("floor", this.f37610a);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.getMessage());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "json.toString()");
        return string;
    }

    @NotNull
    public String toString() {
        return "WaterfallConfiguration" + e();
    }

    private lg(b bVar) {
        this.f37610a = bVar.c();
        this.f37611b = bVar.b();
    }
}

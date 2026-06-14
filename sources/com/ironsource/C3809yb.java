package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3809yb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f39899c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f39900d = "revenue";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f39901e = "precision";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f39902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f39903b;

    /* JADX INFO: renamed from: com.ironsource.yb$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public final C3809yb a(@NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                double d10 = json.getDouble("revenue");
                String precision = json.getString("precision");
                Intrinsics.checkNotNullExpressionValue(precision, "precision");
                return new C3809yb(d10, precision);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                C3627nf.a(e10);
                return null;
            }
        }

        private a() {
        }
    }

    public C3809yb(double d10, @NotNull String precision) {
        Intrinsics.checkNotNullParameter(precision, "precision");
        this.f39902a = d10;
        this.f39903b = precision;
    }

    public final double a() {
        return this.f39902a;
    }

    @NotNull
    public final String b() {
        return this.f39903b;
    }

    @NotNull
    public final String c() {
        return this.f39903b;
    }

    public final double d() {
        return this.f39902a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3809yb)) {
            return false;
        }
        C3809yb c3809yb = (C3809yb) obj;
        return Double.compare(this.f39902a, c3809yb.f39902a) == 0 && Intrinsics.areEqual(this.f39903b, c3809yb.f39903b);
    }

    public int hashCode() {
        return (Double.hashCode(this.f39902a) * 31) + this.f39903b.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoadArmData(revenue=" + this.f39902a + ", precision=" + this.f39903b + ")";
    }

    @NotNull
    public final C3809yb a(double d10, @NotNull String precision) {
        Intrinsics.checkNotNullParameter(precision, "precision");
        return new C3809yb(d10, precision);
    }

    public static /* synthetic */ C3809yb a(C3809yb c3809yb, double d10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = c3809yb.f39902a;
        }
        if ((i10 & 2) != 0) {
            str = c3809yb.f39903b;
        }
        return c3809yb.a(d10, str);
    }

    @Nullable
    public static final C3809yb a(@NotNull JSONObject jSONObject) {
        return f39899c.a(jSONObject);
    }
}

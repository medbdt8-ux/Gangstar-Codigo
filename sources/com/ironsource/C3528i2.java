package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3528i2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final b f37375h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f37376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final com.ironsource.mediationsdk.demandOnly.a f37377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3595m2 f37378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final JSONObject f37379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final JSONObject f37380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final C3426c2 f37381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final C3614n2 f37382g;

    /* JADX INFO: renamed from: com.ironsource.i2$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final JSONObject f37383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f37384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f37385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final com.ironsource.mediationsdk.demandOnly.a f37386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        private final C3595m2 f37387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private final JSONObject f37388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private final JSONObject f37389g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        private final C3426c2 f37390h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        private final C3614n2 f37391i;

        public a(@NotNull JSONObject auctionData, @NotNull String instanceId) {
            Intrinsics.checkNotNullParameter(auctionData, "auctionData");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            this.f37383a = auctionData;
            this.f37384b = instanceId;
            JSONObject jSONObjectA = a(auctionData);
            this.f37385c = auctionData.optString("auctionId");
            com.ironsource.mediationsdk.demandOnly.a aVarA = a(auctionData, jSONObjectA);
            this.f37386d = aVarA;
            this.f37387e = c(jSONObjectA);
            this.f37388f = d(jSONObjectA);
            this.f37389g = b(jSONObjectA);
            this.f37390h = a(aVarA, instanceId);
            this.f37391i = b(aVarA, instanceId);
        }

        private final JSONObject d(JSONObject jSONObject) {
            return jSONObject.optJSONObject("genericParams");
        }

        @NotNull
        public final C3528i2 a() {
            return new C3528i2(this.f37385c, this.f37386d, this.f37387e, this.f37388f, this.f37389g, this.f37390h, this.f37391i);
        }

        @NotNull
        public final JSONObject b() {
            return this.f37383a;
        }

        @NotNull
        public final String c() {
            return this.f37384b;
        }

        private final JSONObject b(JSONObject jSONObject) {
            return jSONObject.optJSONObject("configurations");
        }

        private final C3595m2 c(JSONObject jSONObject) {
            return new C3595m2(jSONObject);
        }

        private final C3614n2 b(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            C3595m2 c3595m2A = aVar.a(str);
            if (c3595m2A == null) {
                return null;
            }
            String strK = c3595m2A.k();
            Intrinsics.checkNotNullExpressionValue(strK, "it.serverData");
            return new C3614n2(strK);
        }

        private final JSONObject a(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
            return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        }

        private final com.ironsource.mediationsdk.demandOnly.a a(JSONObject jSONObject, JSONObject jSONObject2) {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(com.ironsource.mediationsdk.d.f37852d);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ironsource.mediationsdk.d.f37856h);
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeUntil = kotlin.ranges.m.until(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((kotlin.collections.k0) it).nextInt();
                    C3595m2 c3595m2 = new C3595m2(jSONArrayOptJSONArray.getJSONObject(iNextInt), iNextInt, jSONObjectOptJSONObject);
                    if (!c3595m2.n()) {
                        c3595m2 = null;
                    }
                    if (c3595m2 != null) {
                        arrayList2.add(c3595m2);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new a.C0453a(arrayList);
        }

        private final C3426c2 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            C3595m2 c3595m2A = aVar.a(str);
            if (c3595m2A == null) {
                return null;
            }
            C3426c2 c3426c2 = new C3426c2();
            c3426c2.a(c3595m2A.b());
            c3426c2.c(c3595m2A.h());
            c3426c2.b(c3595m2A.g());
            return c3426c2;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i2$b */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Object a(@NotNull JSONObject auctionData, @NotNull String instanceId) {
            Intrinsics.checkNotNullParameter(auctionData, "auctionData");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            return a(new a(auctionData, instanceId).a(), instanceId);
        }

        private b() {
        }

        private final Object a(C3528i2 c3528i2, String str) {
            String strB = c3528i2.b();
            if (strB != null && strB.length() != 0) {
                if (c3528i2.i()) {
                    Result.a aVar = Result.f77513a;
                    return Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.f())));
                }
                C3595m2 c3595m2A = c3528i2.a(str);
                if (c3595m2A == null) {
                    Result.a aVar2 = Result.f77513a;
                    return Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.j())));
                }
                String strK = c3595m2A.k();
                if (strK != null && strK.length() != 0) {
                    return Result.m8231constructorimpl(c3528i2);
                }
                Result.a aVar3 = Result.f77513a;
                return Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.e())));
            }
            Result.a aVar4 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.i())));
        }
    }

    public C3528i2(@Nullable String str, @NotNull com.ironsource.mediationsdk.demandOnly.a waterfall, @NotNull C3595m2 genericNotifications, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable C3426c2 c3426c2, @Nullable C3614n2 c3614n2) {
        Intrinsics.checkNotNullParameter(waterfall, "waterfall");
        Intrinsics.checkNotNullParameter(genericNotifications, "genericNotifications");
        this.f37376a = str;
        this.f37377b = waterfall;
        this.f37378c = genericNotifications;
        this.f37379d = jSONObject;
        this.f37380e = jSONObject2;
        this.f37381f = c3426c2;
        this.f37382g = c3614n2;
    }

    @Nullable
    public final String a() {
        C3614n2 c3614n2 = this.f37382g;
        if (c3614n2 != null) {
            return c3614n2.d();
        }
        return null;
    }

    @Nullable
    public final String b() {
        return this.f37376a;
    }

    @Nullable
    public final C3426c2 c() {
        return this.f37381f;
    }

    @Nullable
    public final JSONObject d() {
        return this.f37380e;
    }

    @NotNull
    public final C3595m2 e() {
        return this.f37378c;
    }

    @Nullable
    public final JSONObject f() {
        return this.f37379d;
    }

    @Nullable
    public final C3614n2 g() {
        return this.f37382g;
    }

    @NotNull
    public final com.ironsource.mediationsdk.demandOnly.a h() {
        return this.f37377b;
    }

    public final boolean i() {
        return this.f37377b.isEmpty();
    }

    @Nullable
    public final C3595m2 a(@NotNull String providerName) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return a(this.f37377b, providerName);
    }

    private final C3595m2 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
        return aVar.a(str);
    }
}

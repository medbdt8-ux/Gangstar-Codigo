package com.ironsource;

import com.ironsource.AbstractC3747v0;
import com.ironsource.N0;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3436cc extends AbstractC3747v0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public static final a f36859y = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final C3475f0 f36860t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final C3730u0 f36861u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final Nb f36862v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final String f36863w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f36864x;

    /* JADX INFO: renamed from: com.ironsource.cc$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final C3436cc a(@NotNull C3475f0 adProperties, @Nullable Xa xa2) {
            List<C3759vc> listEmptyList;
            Ee eeD;
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            AbstractC3747v0.a aVar = AbstractC3747v0.f39619r;
            S3 s3C = (xa2 == null || (eeD = xa2.d()) == null) ? null : eeD.c();
            Nb nbE = s3C != null ? s3C.e() : null;
            if (nbE == null) {
                throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
            }
            if (xa2 == null || (listEmptyList = xa2.d(adProperties.e(), adProperties.c())) == null) {
                listEmptyList = kotlin.collections.b0.emptyList();
            }
            String strF = IronSourceUtils.f();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3759vc) it.next()).f());
            }
            C3603ma c3603maB = C3603ma.b();
            Intrinsics.checkNotNullExpressionValue(c3603maB, "getInstance()");
            return new C3436cc(adProperties, new C3730u0(strF, arrayList, c3603maB), nbE);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3436cc(@NotNull C3475f0 adProperties, @NotNull C3730u0 adUnitCommonData, @NotNull Nb configs) {
        super(adProperties, true, adUnitCommonData.f(), adUnitCommonData.d(), adUnitCommonData.e(), configs.d(), configs.b(), (int) (configs.c() / ((long) 1000)), configs.a(), configs.f(), -1, new N0(N0.a.MANUAL, configs.d().j(), configs.d().b(), -1L), configs.h(), configs.i(), configs.k(), configs.j(), false, 65536, null);
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.f36860t = adProperties;
        this.f36861u = adUnitCommonData;
        this.f36862v = configs;
        this.f36863w = "NA";
        this.f36864x = Ya.f36173e;
    }

    @NotNull
    public final Nb A() {
        return this.f36862v;
    }

    @NotNull
    public final C3436cc a(@NotNull C3475f0 adProperties, @NotNull C3730u0 adUnitCommonData, @NotNull Nb configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new C3436cc(adProperties, adUnitCommonData, configs);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public C3475f0 b() {
        return this.f36860t;
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String c() {
        return this.f36863w;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3436cc)) {
            return false;
        }
        C3436cc c3436cc = (C3436cc) obj;
        return Intrinsics.areEqual(this.f36860t, c3436cc.f36860t) && Intrinsics.areEqual(this.f36861u, c3436cc.f36861u) && Intrinsics.areEqual(this.f36862v, c3436cc.f36862v);
    }

    public int hashCode() {
        return (((this.f36860t.hashCode() * 31) + this.f36861u.hashCode()) * 31) + this.f36862v.hashCode();
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String j() {
        return this.f36864x;
    }

    @NotNull
    public String toString() {
        return "NativeAdUnitData(adProperties=" + this.f36860t + ", adUnitCommonData=" + this.f36861u + ", configs=" + this.f36862v + ")";
    }

    @NotNull
    public final C3475f0 w() {
        return this.f36860t;
    }

    @NotNull
    public final C3730u0 x() {
        return this.f36861u;
    }

    @NotNull
    public final Nb y() {
        return this.f36862v;
    }

    @NotNull
    public final C3730u0 z() {
        return this.f36861u;
    }

    public static /* synthetic */ C3436cc a(C3436cc c3436cc, C3475f0 c3475f0, C3730u0 c3730u0, Nb nb2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3475f0 = c3436cc.f36860t;
        }
        if ((i10 & 2) != 0) {
            c3730u0 = c3436cc.f36861u;
        }
        if ((i10 & 4) != 0) {
            nb2 = c3436cc.f36862v;
        }
        return c3436cc.a(c3475f0, c3730u0, nb2);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public JSONObject b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        Intrinsics.checkNotNullExpressionValue(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }
}

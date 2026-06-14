package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3747v0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final a f39619r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f39620s = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3475f0 f39621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f39623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<NetworkSettings> f39624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3603ma f39625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final C3631o2 f39626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f39628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f39630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f39631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final N0 f39632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f39633m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f39634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f39635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f39636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39637q;

    /* JADX INFO: renamed from: com.ironsource.v0$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final <AdFormatConfig, AdUnitData> AdUnitData a(@NotNull C3475f0 adProperties, @Nullable Xa xa2, @NotNull oc.l getAdFormatConfig, @NotNull oc.p createAdUnitData) {
            List<C3759vc> listEmptyList;
            Ee eeD;
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            Intrinsics.checkNotNullParameter(getAdFormatConfig, "getAdFormatConfig");
            Intrinsics.checkNotNullParameter(createAdUnitData, "createAdUnitData");
            Object objInvoke = getAdFormatConfig.invoke((xa2 == null || (eeD = xa2.d()) == null) ? null : eeD.c());
            if (objInvoke == null) {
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
            return (AdUnitData) createAdUnitData.invoke(new C3730u0(strF, arrayList, c3603maB), objInvoke);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3747v0(@NotNull C3475f0 adProperties, boolean z10, @Nullable String str, @NotNull List<? extends NetworkSettings> providerList, @NotNull C3603ma publisherDataHolder, @NotNull C3631o2 auctionSettings, int i10, int i11, boolean z11, int i12, int i13, @NotNull N0 loadingData, long j10, boolean z12, boolean z13, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
        Intrinsics.checkNotNullParameter(auctionSettings, "auctionSettings");
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        this.f39621a = adProperties;
        this.f39622b = z10;
        this.f39623c = str;
        this.f39624d = providerList;
        this.f39625e = publisherDataHolder;
        this.f39626f = auctionSettings;
        this.f39627g = i10;
        this.f39628h = i11;
        this.f39629i = z11;
        this.f39630j = i12;
        this.f39631k = i13;
        this.f39632l = loadingData;
        this.f39633m = j10;
        this.f39634n = z12;
        this.f39635o = z13;
        this.f39636p = z14;
        this.f39637q = z15;
    }

    public final void a(int i10) {
        this.f39627g = i10;
    }

    @NotNull
    public C3475f0 b() {
        return this.f39621a;
    }

    @NotNull
    public abstract JSONObject b(@NotNull NetworkSettings networkSettings);

    @NotNull
    public abstract String c();

    public final boolean d() {
        return this.f39629i;
    }

    @NotNull
    public final C3631o2 e() {
        return this.f39626f;
    }

    public final long f() {
        return this.f39633m;
    }

    public final int g() {
        return this.f39630j;
    }

    public final int h() {
        return this.f39628h;
    }

    @NotNull
    public final N0 i() {
        return this.f39632l;
    }

    @NotNull
    public abstract String j();

    public final int k() {
        return this.f39627g;
    }

    @NotNull
    public final String l() {
        String strC;
        C3454dd c3454ddF = b().f();
        return (c3454ddF == null || (strC = c3454ddF.c()) == null) ? "" : strC;
    }

    @NotNull
    public final List<NetworkSettings> m() {
        return this.f39624d;
    }

    public final boolean n() {
        return this.f39634n;
    }

    @NotNull
    public final C3603ma o() {
        return this.f39625e;
    }

    public final boolean p() {
        return this.f39636p;
    }

    public final boolean q() {
        return this.f39637q;
    }

    @Nullable
    public final String r() {
        return this.f39623c;
    }

    public final boolean s() {
        return this.f39635o;
    }

    public final boolean t() {
        return this.f39626f.g() > 0;
    }

    public boolean u() {
        return this.f39622b;
    }

    @NotNull
    public final String v() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", com.ironsource.mediationsdk.d.f37872x, Integer.valueOf(this.f39627g), com.ironsource.mediationsdk.d.f37873y, Boolean.valueOf(this.f39629i), com.ironsource.mediationsdk.d.f37874z, Boolean.valueOf(this.f39637q));
        Intrinsics.checkNotNullExpressionValue(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }

    public final void a(boolean z10) {
        this.f39629i = z10;
    }

    public final void b(boolean z10) {
        this.f39637q = z10;
    }

    public final int a() {
        return this.f39631k;
    }

    @Nullable
    public final NetworkSettings a(@NotNull String instanceName) {
        Object next;
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Iterator<T> it = this.f39624d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(instanceName)) {
                break;
            }
        }
        return (NetworkSettings) next;
    }

    @NotNull
    public AdData a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(providerSettings), b().a(), this.f39623c);
        Intrinsics.checkNotNullExpressionValue(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…perties.adFormat, userId)");
        return adDataCreateAdDataForNetworkAdapter;
    }

    public /* synthetic */ AbstractC3747v0(C3475f0 c3475f0, boolean z10, String str, List list, C3603ma c3603ma, C3631o2 c3631o2, int i10, int i11, boolean z11, int i12, int i13, N0 n02, long j10, boolean z12, boolean z13, boolean z14, boolean z15, int i14, kotlin.jvm.internal.l lVar) {
        this(c3475f0, z10, str, list, c3603ma, c3631o2, i10, i11, z11, i12, i13, n02, j10, z12, z13, z14, (i14 & 65536) != 0 ? false : z15);
    }
}

package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class U {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a f35824q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f35825r = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSource.a f35826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f35827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final List<NetworkSettings> f35828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final C3631o2 f35829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f35833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f35834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final N0 f35835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final H0 f35836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f35837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f35838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f35839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f35840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f35841p;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public U(@NotNull IronSource.a adUnit, @Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull C3631o2 auctionSettings, int i10, int i11, boolean z10, int i12, int i13, @NotNull N0 loadingData, @NotNull H0 interactionData, long j10, boolean z11, boolean z12, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(auctionSettings, "auctionSettings");
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        this.f35826a = adUnit;
        this.f35827b = str;
        this.f35828c = list;
        this.f35829d = auctionSettings;
        this.f35830e = i10;
        this.f35831f = i11;
        this.f35832g = z10;
        this.f35833h = i12;
        this.f35834i = i13;
        this.f35835j = loadingData;
        this.f35836k = interactionData;
        this.f35837l = j10;
        this.f35838m = z11;
        this.f35839n = z12;
        this.f35840o = z13;
        this.f35841p = z14;
    }

    public final void a(int i10) {
        this.f35830e = i10;
    }

    @NotNull
    public final IronSource.a b() {
        return this.f35826a;
    }

    public final boolean c() {
        return this.f35832g;
    }

    @NotNull
    public final C3631o2 d() {
        return this.f35829d;
    }

    public final long e() {
        return this.f35837l;
    }

    public final int f() {
        return this.f35833h;
    }

    @NotNull
    public final H0 g() {
        return this.f35836k;
    }

    @NotNull
    public final N0 h() {
        return this.f35835j;
    }

    public final int i() {
        return this.f35830e;
    }

    @Nullable
    public List<NetworkSettings> j() {
        return this.f35828c;
    }

    public final boolean k() {
        return this.f35838m;
    }

    public final boolean l() {
        return this.f35840o;
    }

    public final boolean m() {
        return this.f35841p;
    }

    public final int n() {
        return this.f35831f;
    }

    @Nullable
    public String o() {
        return this.f35827b;
    }

    public final boolean p() {
        return this.f35839n;
    }

    public final boolean q() {
        return this.f35829d.g() > 0;
    }

    @NotNull
    public final String r() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", com.ironsource.mediationsdk.d.f37872x, Integer.valueOf(this.f35830e), com.ironsource.mediationsdk.d.f37873y, Boolean.valueOf(this.f35832g), com.ironsource.mediationsdk.d.f37874z, Boolean.valueOf(this.f35841p));
        Intrinsics.checkNotNullExpressionValue(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }

    public final void a(boolean z10) {
        this.f35832g = z10;
    }

    public final void b(boolean z10) {
        this.f35841p = z10;
    }

    public final int a() {
        return this.f35834i;
    }

    @Nullable
    public final NetworkSettings a(@NotNull String instanceName) {
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        List<NetworkSettings> listJ = j();
        Object obj = null;
        if (listJ == null) {
            return null;
        }
        Iterator<T> it = listJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(instanceName)) {
                obj = next;
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    public /* synthetic */ U(IronSource.a aVar, String str, List list, C3631o2 c3631o2, int i10, int i11, boolean z10, int i12, int i13, N0 n02, H0 h02, long j10, boolean z11, boolean z12, boolean z13, boolean z14, int i14, kotlin.jvm.internal.l lVar) {
        this(aVar, str, list, c3631o2, i10, i11, z10, i12, i13, n02, h02, j10, z11, z12, z13, (i14 & 32768) != 0 ? false : z14);
    }
}

package com.ironsource;

import com.ironsource.C3577l1;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3543j1 implements InterfaceC3560k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f37425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final IronSource.a f37426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f37429f;

    /* JADX INFO: renamed from: com.ironsource.j1$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f37430a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f37431b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f37432c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f37433d = 1;

        private a() {
        }
    }

    public C3543j1(@NotNull String version, @NotNull String instanceId, @NotNull IronSource.a adFormat, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.f37424a = version;
        this.f37425b = instanceId;
        this.f37426c = adFormat;
        this.f37427d = z10;
        this.f37428e = z11;
        this.f37429f = z12;
    }

    @Override // com.ironsource.InterfaceC3560k1
    @NotNull
    public ArrayList<InterfaceC3594m1> a() {
        ArrayList<InterfaceC3594m1> arrayList = new ArrayList<>();
        arrayList.add(new C3577l1.v(this.f37424a));
        arrayList.add(new C3577l1.x(this.f37425b));
        arrayList.add(new C3577l1.a(this.f37426c));
        if (this.f37427d) {
            arrayList.add(new C3577l1.p(1));
        }
        if (this.f37428e) {
            arrayList.add(new C3577l1.e(1));
        }
        if (this.f37429f) {
            arrayList.add(new C3577l1.o(1));
        }
        return arrayList;
    }

    public /* synthetic */ C3543j1(String str, String str2, IronSource.a aVar, boolean z10, boolean z11, boolean z12, int i10, kotlin.jvm.internal.l lVar) {
        this(str, str2, aVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? true : z11, (i10 & 32) != 0 ? true : z12);
    }
}

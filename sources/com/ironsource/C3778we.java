package com.ironsource;

import android.content.Context;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.J8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.we, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3778we implements J8, J8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3795xe f39806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3643oe f39807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f39808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f39810e;

    /* JADX INFO: renamed from: com.ironsource.we$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f39811a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f39812b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f39813c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f39814d = -1;

        private a() {
        }
    }

    public C3778we(@NotNull InterfaceC3795xe storage, @NotNull InterfaceC3643oe initResponseStorage, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initResponseStorage, "initResponseStorage");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f39806a = storage;
        this.f39807b = initResponseStorage;
        this.f39808c = currentTimeProvider;
        this.f39809d = -1;
        this.f39810e = -1L;
    }

    private final int b(Context context, InterfaceC3795xe interfaceC3795xe) {
        int iB = interfaceC3795xe.b(context, 0) + 1;
        interfaceC3795xe.a(context, iB);
        return iB;
    }

    @Override // com.ironsource.J8.a
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f39809d = b(context, this.f39806a);
        this.f39810e = a(context, this.f39806a);
    }

    @Override // com.ironsource.J8
    public int c() {
        return this.f39809d;
    }

    private final long a(Context context, InterfaceC3795xe interfaceC3795xe) {
        long jA = interfaceC3795xe.a(context, -1L);
        if (this.f39807b.a(context) || jA != -1) {
            return jA;
        }
        long jA2 = this.f39808c.a();
        IronLog.INTERNAL.verbose("set first session timestamp = " + jA2);
        interfaceC3795xe.b(context, jA2);
        return jA2;
    }

    @Override // com.ironsource.J8
    @NotNull
    public String b() {
        String strD = IronSourceUtils.d();
        Intrinsics.checkNotNullExpressionValue(strD, "getSessionId()");
        return strD;
    }

    public /* synthetic */ C3778we(InterfaceC3795xe interfaceC3795xe, InterfaceC3643oe interfaceC3643oe, InterfaceC3667q4 interfaceC3667q4, int i10, kotlin.jvm.internal.l lVar) {
        this(interfaceC3795xe, (i10 & 2) != 0 ? new C3660pe() : interfaceC3643oe, (i10 & 4) != 0 ? new InterfaceC3667q4.a() : interfaceC3667q4);
    }

    @Override // com.ironsource.J8
    public long a() {
        return this.f39810e;
    }
}

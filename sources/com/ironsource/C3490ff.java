package com.ironsource;

import com.ironsource.InterfaceC3670q7;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3490ff implements InterfaceC3670q7, InterfaceC3670q7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f37161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Q8 f37162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Map<String, C3439cf> f37163c;

    /* JADX INFO: renamed from: com.ironsource.ff$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f37164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f37165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Long f37166c;

        public a(int i10, long j10, @Nullable Long l10) {
            this.f37164a = i10;
            this.f37165b = j10;
            this.f37166c = l10;
        }

        public final int a() {
            return this.f37164a;
        }

        public final long b() {
            return this.f37165b;
        }

        @Nullable
        public final Long c() {
            return this.f37166c;
        }

        public final int d() {
            return this.f37164a;
        }

        public final long e() {
            return this.f37165b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f37164a == aVar.f37164a && this.f37165b == aVar.f37165b && Intrinsics.areEqual(this.f37166c, aVar.f37166c);
        }

        @Nullable
        public final Long f() {
            return this.f37166c;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.f37164a) * 31) + Long.hashCode(this.f37165b)) * 31;
            Long l10 = this.f37166c;
            return iHashCode + (l10 == null ? 0 : l10.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.f37164a + ", currentTime=" + this.f37165b + ", currentTimeThreshold=" + this.f37166c + ")";
        }

        @NotNull
        public final a a(int i10, long j10, @Nullable Long l10) {
            return new a(i10, j10, l10);
        }

        public static /* synthetic */ a a(a aVar, int i10, long j10, Long l10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.f37164a;
            }
            if ((i11 & 2) != 0) {
                j10 = aVar.f37165b;
            }
            if ((i11 & 4) != 0) {
                l10 = aVar.f37166c;
            }
            return aVar.a(i10, j10, l10);
        }

        public final void a(int i10) {
            this.f37164a = i10;
        }

        public final void a(long j10) {
            this.f37165b = j10;
        }

        public final void a(@Nullable Long l10) {
            this.f37166c = l10;
        }
    }

    public C3490ff(@NotNull InterfaceC3667q4 currentTimeProvider, @NotNull Q8 serviceDataRepository) {
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(serviceDataRepository, "serviceDataRepository");
        this.f37161a = currentTimeProvider;
        this.f37162b = serviceDataRepository;
        this.f37163c = new LinkedHashMap();
    }

    private final a c(String str) {
        return new a(this.f37162b.a(str), this.f37161a.a(), this.f37162b.b(str));
    }

    @NotNull
    public final Map<String, C3439cf> a() {
        return this.f37163c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // com.ironsource.InterfaceC3670q7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(@org.jetbrains.annotations.NotNull java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.Map<java.lang.String, com.ironsource.cf> r0 = r8.f37163c
            java.lang.Object r0 = r0.get(r9)
            com.ironsource.cf r0 = (com.ironsource.C3439cf) r0
            if (r0 != 0) goto L10
            return
        L10:
            com.ironsource.ff$a r1 = r8.c(r9)
            int r2 = r1.d()
            r3 = 1
            if (r2 == 0) goto L30
            long r4 = r1.e()
            java.lang.Long r2 = r1.f()
            if (r2 == 0) goto L2a
            long r6 = r2.longValue()
            goto L2c
        L2a:
            r6 = 0
        L2c:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L47
        L30:
            long r4 = r1.e()
            com.ironsource.M3 r0 = r0.b()
            r2 = 0
            long r6 = com.ironsource.M3.a(r0, r2, r3, r2)
            long r4 = r4 + r6
            com.ironsource.Q8 r0 = r8.f37162b
            r0.a(r4, r9)
            r0 = 0
            r1.a(r0)
        L47:
            int r0 = r1.d()
            int r0 = r0 + r3
            r1.a(r0)
            com.ironsource.Q8 r0 = r8.f37162b
            int r1 = r1.d()
            r0.a(r1, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3490ff.b(java.lang.String):void");
    }

    @Override // com.ironsource.InterfaceC3670q7
    @NotNull
    public L3 a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        C3439cf c3439cf = this.f37163c.get(identifier);
        return c3439cf == null ? new L3(false, null, 2, null) : a(c3439cf, identifier) ? new L3(true, N3.ShowCount) : new L3(false, null, 2, null);
    }

    private final boolean a(C3439cf c3439cf, String str) {
        a aVarC = c(str);
        Long lF = aVarC.f();
        if (lF != null) {
            return aVarC.d() >= c3439cf.a() && this.f37161a.a() < lF.longValue();
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    @NotNull
    public Object a(@NotNull String identifier, @NotNull N3 cappingType, @NotNull InterfaceC3636o7 cappingConfig) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(cappingType, "cappingType");
        Intrinsics.checkNotNullParameter(cappingConfig, "cappingConfig");
        Object objC = cappingConfig.c();
        if (Result.m8237isSuccessimpl(objC)) {
            C3439cf c3439cf = (C3439cf) objC;
            if (c3439cf != null) {
                this.f37163c.put(identifier, c3439cf);
            }
            return Result.m8231constructorimpl(kotlin.m.f77947a);
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objC);
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        return Result.m8231constructorimpl(kotlin.m.f77947a);
    }
}

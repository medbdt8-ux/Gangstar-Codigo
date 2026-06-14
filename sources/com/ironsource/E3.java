package com.ironsource;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class E3 implements InterfaceC3636o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f34681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Integer f34682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final M3 f34683c;

    public E3(@Nullable Boolean bool, @Nullable Integer num, @Nullable M3 m32) {
        this.f34681a = bool;
        this.f34682b = num;
        this.f34683c = m32;
    }

    private final Object a(M3 m32) {
        return new F3(this.f34681a, this.f34682b, m32).a();
    }

    @Override // com.ironsource.InterfaceC3636o7
    @NotNull
    public Object b() {
        Integer num;
        M3 m32 = M3.Second;
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(a(m32));
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        return Result.m8231constructorimpl((!Intrinsics.areEqual(this.f34681a, Boolean.TRUE) || (num = this.f34682b) == null) ? null : new Tc(m32.a(num), null, 2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // com.ironsource.InterfaceC3636o7
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c() {
        /*
            r3 = this;
            com.ironsource.M3 r0 = r3.f34683c
            java.lang.Object r0 = r3.a(r0)
            java.lang.Throwable r0 = kotlin.Result.m8234exceptionOrNullimpl(r0)
            if (r0 == 0) goto L15
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m8231constructorimpl(r0)
            return r0
        L15:
            java.lang.Boolean r0 = r3.f34681a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L31
            java.lang.Integer r0 = r3.f34682b
            if (r0 == 0) goto L31
            int r0 = r0.intValue()
            com.ironsource.M3 r1 = r3.f34683c
            if (r1 == 0) goto L31
            com.ironsource.cf r2 = new com.ironsource.cf
            r2.<init>(r0, r1)
            goto L32
        L31:
            r2 = 0
        L32:
            java.lang.Object r0 = kotlin.Result.m8231constructorimpl(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.E3.c():java.lang.Object");
    }

    @Nullable
    public final Boolean d() {
        return this.f34681a;
    }

    @Nullable
    public final Integer e() {
        return this.f34682b;
    }

    @Nullable
    public final M3 f() {
        return this.f34683c;
    }

    @Override // com.ironsource.InterfaceC3636o7
    @NotNull
    public Object a() {
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(new N4(this.f34681a).a());
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        Boolean bool = this.f34681a;
        return Result.m8231constructorimpl(bool != null ? new M4(bool.booleanValue()) : null);
    }

    public /* synthetic */ E3(Boolean bool, Integer num, M3 m32, int i10, kotlin.jvm.internal.l lVar) {
        this(bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : m32);
    }
}

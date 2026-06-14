package io.bidmachine.analytics.internal.p;

import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f56104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f56107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f56108e;

    public f() {
        Result.a aVar = Result.f77513a;
        this.f56104a = Result.m8231constructorimpl(ResultKt.createFailure(new NullPointerException()));
        this.f56105b = "amF2YS5sYW5nLlByb2Nlc3NCdWlsZGVy";
        this.f56106c = "c3RhcnQ=";
        this.f56107d = "Z2V0SW5wdXRTdHJlYW0=";
        this.f56108e = "ZGVzdHJveQ==";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.InputStream a(java.util.List r4) {
        /*
            r3 = this;
            r0 = 0
            kotlin.Result$a r1 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = r3.f56105b     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = io.bidmachine.analytics.internal.a.e.a(r1)     // Catch: java.lang.Throwable -> L36
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L36
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L36
            java.lang.reflect.Constructor r2 = r1.getConstructor(r2)     // Catch: java.lang.Throwable -> L36
            java.util.List r4 = kotlin.collections.b0.toList(r4)     // Catch: java.lang.Throwable -> L36
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L36
            java.lang.Object r4 = r2.newInstance(r4)     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = r3.f56106c     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = io.bidmachine.analytics.internal.a.e.a(r2)     // Catch: java.lang.Throwable -> L36
            java.lang.reflect.Method r1 = r1.getMethod(r2, r0)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r4 = r1.invoke(r4, r0)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r4 = kotlin.Result.m8231constructorimpl(r4)     // Catch: java.lang.Throwable -> L36
            goto L41
        L36:
            r4 = move-exception
            kotlin.Result$a r1 = kotlin.Result.f77513a
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m8231constructorimpl(r4)
        L41:
            r3.f56104a = r4
            boolean r1 = kotlin.Result.m8237isSuccessimpl(r4)
            if (r1 == 0) goto L70
            if (r4 == 0) goto L62
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = r3.f56107d     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = io.bidmachine.analytics.internal.a.e.a(r2)     // Catch: java.lang.Throwable -> L60
            java.lang.reflect.Method r1 = r1.getMethod(r2, r0)     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L62
            java.lang.Object r4 = r1.invoke(r4, r0)     // Catch: java.lang.Throwable -> L60
            goto L63
        L60:
            r4 = move-exception
            goto L6a
        L62:
            r4 = r0
        L63:
            java.io.InputStream r4 = (java.io.InputStream) r4     // Catch: java.lang.Throwable -> L60
            java.lang.Object r4 = kotlin.Result.m8231constructorimpl(r4)     // Catch: java.lang.Throwable -> L60
            goto L74
        L6a:
            kotlin.Result$a r1 = kotlin.Result.f77513a
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
        L70:
            java.lang.Object r4 = kotlin.Result.m8231constructorimpl(r4)
        L74:
            boolean r1 = kotlin.Result.m8236isFailureimpl(r4)
            if (r1 == 0) goto L7b
            goto L7c
        L7b:
            r0 = r4
        L7c:
            java.io.InputStream r0 = (java.io.InputStream) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.p.f.a(java.util.List):java.io.InputStream");
    }

    public final void a() {
        Object objCreateFailure = this.f56104a;
        if (Result.m8237isSuccessimpl(objCreateFailure)) {
            Object objInvoke = null;
            if (objCreateFailure != null) {
                try {
                    Method method = objCreateFailure.getClass().getMethod(io.bidmachine.analytics.internal.a.e.a(this.f56108e), null);
                    if (method != null) {
                        objInvoke = method.invoke(objCreateFailure, null);
                    }
                } catch (Throwable th) {
                    Result.a aVar = Result.f77513a;
                    objCreateFailure = ResultKt.createFailure(th);
                }
            }
            Result.m8231constructorimpl(objInvoke);
            return;
        }
        Result.m8231constructorimpl(objCreateFailure);
    }
}

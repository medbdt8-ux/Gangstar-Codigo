package io.bidmachine.analytics.internal.w;

import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.analytics.internal.a.d;
import io.bidmachine.analytics.internal.b.AbstractC4012b;
import io.bidmachine.analytics.internal.b.C4011a;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0821a f56351e = new C0821a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.w.c f56352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f56354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C4011a f56355d;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.w.a$a, reason: collision with other inner class name */
    public static final class C0821a {
        public /* synthetic */ C0821a(l lVar) {
            this();
        }

        private C0821a() {
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f56356a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f56358c;

        b(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56356a = obj;
            this.f56358c |= Integer.MIN_VALUE;
            Object objA = a.this.a(this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56359a;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.w.a$c$a, reason: collision with other inner class name */
        static final class C0822a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f56361a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f56362b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0822a(a aVar, jc.c cVar) {
                super(2, cVar);
                this.f56362b = aVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c cVar) {
                return ((C0822a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new C0822a(this.f56362b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f56361a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                a aVar = this.f56362b;
                return aVar.a(aVar.f56355d, this.f56362b.b());
            }
        }

        c(jc.c cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new c(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8231constructorimpl;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56359a;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (a.this.f56355d == null) {
                            Result.a aVar = Result.f77513a;
                            return Result.m8230boximpl(Result.m8231constructorimpl(a.this.a()));
                        }
                        CoroutineDispatcher coroutineDispatcherB = a.this.f56354c.b();
                        C0822a c0822a = new C0822a(a.this, null);
                        this.f56359a = 1;
                        obj = BuildersKt.withContext(coroutineDispatcherB, c0822a, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    byte[] bArr = (byte[]) obj;
                    a aVar2 = a.this;
                    aVar2.a(aVar2.f56353b, bArr);
                    Result.a aVar3 = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(a.this.a());
                } catch (Throwable unused) {
                    Result.a aVar4 = Result.f77513a;
                    return Result.m8230boximpl(Result.m8231constructorimpl(a.this.a()));
                }
            } catch (Throwable th) {
                Result.a aVar5 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m8230boximpl(objM8231constructorimpl);
        }
    }

    public a(io.bidmachine.analytics.internal.w.c cVar, String str, d dVar, C4011a c4011a) {
        this.f56352a = cVar;
        this.f56353b = str;
        this.f56354c = dVar;
        this.f56355d = c4011a;
    }

    public abstract a a();

    public abstract byte[] b();

    private final int b(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.bidmachine.analytics.internal.w.a.b
            if (r0 == 0) goto L13
            r0 = r6
            io.bidmachine.analytics.internal.w.a$b r0 = (io.bidmachine.analytics.internal.w.a.b) r0
            int r1 = r0.f56358c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56358c = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.w.a$b r0 = new io.bidmachine.analytics.internal.w.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f56356a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56358c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            io.bidmachine.analytics.internal.a.d r6 = r5.f56354c
            kotlinx.coroutines.CoroutineDispatcher r6 = r6.c()
            io.bidmachine.analytics.internal.w.a$c r2 = new io.bidmachine.analytics.internal.w.a$c
            r4 = 0
            r2.<init>(r4)
            r0.f56358c = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.w.a.a(jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] a(C4011a c4011a, byte[] bArr) {
        if (bArr != null) {
            return AbstractC4012b.a(bArr, c4011a);
        }
        return null;
    }

    public /* synthetic */ a(io.bidmachine.analytics.internal.w.c cVar, String str, d dVar, C4011a c4011a, int i10, l lVar) {
        this(cVar, str, dVar, (i10 & 8) != 0 ? BidMachineAnalytics.INSTANCE.getEncryptionManager$bidmachine_android_sdk_bg_3_5_0() : c4011a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:4:0x0011, B:6:0x0027, B:10:0x0040, B:13:0x0044, B:16:0x0054, B:21:0x0061, B:23:0x006a, B:24:0x0071, B:25:0x0072, B:35:0x008a, B:44:0x00a3, B:45:0x00bd, B:37:0x008e, B:39:0x0096, B:41:0x009c), top: B:53:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r5, byte[] r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.w.a.a(java.lang.String, byte[]):void");
    }

    private final Object a(URLConnection uRLConnection) {
        try {
            Result.a aVar = Result.f77513a;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
            return Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }
}

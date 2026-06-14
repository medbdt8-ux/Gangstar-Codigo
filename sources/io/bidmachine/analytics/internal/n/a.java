package io.bidmachine.analytics.internal.n;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends io.bidmachine.analytics.internal.h.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f56052d = g.lazy(d.f56070a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Job f56053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0805a f56054f;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.n.a$a, reason: collision with other inner class name */
    public static final class C0805a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f56056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.analytics.internal.h.c f56057c;

        public C0805a(long j10, List list, io.bidmachine.analytics.internal.h.c cVar) {
            this.f56055a = j10;
            this.f56056b = list;
            this.f56057c = cVar;
        }

        public final io.bidmachine.analytics.internal.h.c a() {
            return this.f56057c;
        }

        public final long b() {
            return this.f56055a;
        }

        public final List c() {
            return this.f56056b;
        }
    }

    static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f56060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f56062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C0805a f56063f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ a f56064g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C0805a c0805a, a aVar, jc.c cVar) {
            super(2, cVar);
            this.f56063f = c0805a;
            this.f56064g = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            b bVar = new b(this.f56063f, this.f56064g, cVar);
            bVar.f56062e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
        
            r12 = r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b8 -> B:11:0x0041). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r11.f56061d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L39
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.f56062e
                kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L41
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                java.lang.Object r1 = r11.f56060c
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r5 = r11.f56059b
                java.util.Collection r5 = (java.util.Collection) r5
                java.lang.Object r6 = r11.f56058a
                io.bidmachine.analytics.internal.n.a r6 = (io.bidmachine.analytics.internal.n.a) r6
                java.lang.Object r7 = r11.f56062e
                kotlinx.coroutines.s r7 = (kotlinx.coroutines.s) r7
                kotlin.ResultKt.throwOnFailure(r12)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r12 = r12.m8239unboximpl()
                goto L7e
            L39:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.f56062e
                r1 = r12
                kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
            L41:
                boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r12 == 0) goto Lba
                io.bidmachine.analytics.internal.n.a$a r12 = r11.f56063f
                java.util.List r12 = r12.c()
                io.bidmachine.analytics.internal.n.a r5 = r11.f56064g
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r12 = r12.iterator()
                r9 = r1
                r1 = r12
                r12 = r9
                r10 = r6
                r6 = r5
                r5 = r10
            L5e:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L8e
                java.lang.Object r7 = r1.next()
                io.bidmachine.analytics.ReaderConfig$Rule r7 = (io.bidmachine.analytics.ReaderConfig.Rule) r7
                r11.f56062e = r12
                r11.f56058a = r6
                r11.f56059b = r5
                r11.f56060c = r1
                r11.f56061d = r3
                java.lang.Object r7 = io.bidmachine.analytics.internal.n.a.a(r6, r7, r11)
                if (r7 != r0) goto L7b
                return r0
            L7b:
                r9 = r7
                r7 = r12
                r12 = r9
            L7e:
                boolean r8 = kotlin.Result.m8236isFailureimpl(r12)
                if (r8 == 0) goto L85
                r12 = r4
            L85:
                io.bidmachine.analytics.internal.h.c$a r12 = (io.bidmachine.analytics.internal.h.c.a) r12
                if (r12 == 0) goto L8c
                r5.add(r12)
            L8c:
                r12 = r7
                goto L5e
            L8e:
                java.util.List r5 = (java.util.List) r5
                io.bidmachine.analytics.internal.n.a r1 = r11.f56064g
                boolean r1 = r1.c()
                if (r1 == 0) goto La1
                io.bidmachine.analytics.internal.n.a$a r1 = r11.f56063f
                io.bidmachine.analytics.internal.h.c r1 = r1.a()
                r1.a(r5)
            La1:
                io.bidmachine.analytics.internal.n.a$a r1 = r11.f56063f
                long r5 = r1.b()
                r11.f56062e = r12
                r11.f56058a = r4
                r11.f56059b = r4
                r11.f56060c = r4
                r11.f56061d = r2
                java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r5, r11)
                if (r1 != r0) goto Lb8
                return r0
            Lb8:
                r1 = r12
                goto L41
            Lba:
                kotlin.m r12 = kotlin.m.f77947a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.n.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f56067c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56069e;

        c(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f56067c = obj;
            this.f56069e |= Integer.MIN_VALUE;
            Object objB = a.this.b(null, this);
            return objB == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objB : Result.m8230boximpl(objB);
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f56070a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(io.bidmachine.analytics.internal.a.d.f55887g.a().c()));
        }
    }

    public abstract Object a(ReaderConfig.Rule rule, jc.c cVar);

    public boolean c() {
        return true;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        Job job = this.f56053e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        Job job = this.f56053e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        C0805a c0805a = this.f56054f;
        if (c0805a == null) {
            return;
        }
        this.f56053e = BuildersKt__Builders_commonKt.launch$default(b(), null, null, new b(c0805a, this, null), 3, null);
    }

    @Override // io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(C0805a c0805a) {
        this.f56054f = c0805a;
    }

    public final s b() {
        return (s) this.f56052d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(io.bidmachine.analytics.ReaderConfig.Rule r9, jc.c r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.bidmachine.analytics.internal.n.a.c
            if (r0 == 0) goto L13
            r0 = r10
            io.bidmachine.analytics.internal.n.a$c r0 = (io.bidmachine.analytics.internal.n.a.c) r0
            int r1 = r0.f56069e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56069e = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.n.a$c r0 = new io.bidmachine.analytics.internal.n.a$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f56067c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56069e
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r9 = r0.f56066b
            io.bidmachine.analytics.ReaderConfig$Rule r9 = (io.bidmachine.analytics.ReaderConfig.Rule) r9
            java.lang.Object r0 = r0.f56065a
            io.bidmachine.analytics.internal.n.a r0 = (io.bidmachine.analytics.internal.n.a) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L31
            goto L4e
        L31:
            r10 = move-exception
            goto L58
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$a r10 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L56
            r0.f56065a = r8     // Catch: java.lang.Throwable -> L56
            r0.f56066b = r9     // Catch: java.lang.Throwable -> L56
            r0.f56069e = r3     // Catch: java.lang.Throwable -> L56
            java.lang.Object r10 = r8.a(r9, r0)     // Catch: java.lang.Throwable -> L56
            if (r10 != r1) goto L4d
            return r1
        L4d:
            r0 = r8
        L4e:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L31
            java.lang.Object r10 = kotlin.Result.m8231constructorimpl(r10)     // Catch: java.lang.Throwable -> L31
        L54:
            r2 = r9
            goto L63
        L56:
            r10 = move-exception
            r0 = r8
        L58:
            kotlin.Result$a r1 = kotlin.Result.f77513a
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m8231constructorimpl(r10)
            goto L54
        L63:
            boolean r9 = kotlin.Result.m8236isFailureimpl(r10)
            if (r9 == 0) goto L6b
            r9 = 0
            goto L6c
        L6b:
            r9 = r10
        L6c:
            r3 = r9
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L7f
            io.bidmachine.analytics.internal.h.c$a r9 = new io.bidmachine.analytics.internal.h.c$a
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.Result.m8231constructorimpl(r9)
            goto Lbe
        L7f:
            java.lang.Throwable r9 = kotlin.Result.m8234exceptionOrNullimpl(r10)
            boolean r10 = r9 instanceof java.util.concurrent.CancellationException
            if (r10 != 0) goto Lbf
            boolean r10 = r9 instanceof java.io.FileNotFoundException
            if (r10 == 0) goto L8e
            io.bidmachine.analytics.internal.g.e$a r10 = io.bidmachine.analytics.internal.g.e.a.READER_NO_CONTENT
            goto L9e
        L8e:
            boolean r10 = r9 instanceof java.lang.SecurityException
            if (r10 == 0) goto L95
            io.bidmachine.analytics.internal.g.e$a r10 = io.bidmachine.analytics.internal.g.e.a.READER_NO_ACCESS
            goto L9e
        L95:
            boolean r10 = r9 instanceof java.lang.IllegalStateException
            if (r10 == 0) goto L9c
            io.bidmachine.analytics.internal.g.e$a r10 = io.bidmachine.analytics.internal.g.e.a.READER_BAD_CONTENT
            goto L9e
        L9c:
            io.bidmachine.analytics.internal.g.e$a r10 = io.bidmachine.analytics.internal.g.e.a.READER_INVALID
        L9e:
            if (r9 == 0) goto La6
            java.lang.String r9 = io.bidmachine.analytics.internal.a.e.a(r9)
            if (r9 != 0) goto La8
        La6:
            java.lang.String r9 = ""
        La8:
            io.bidmachine.analytics.internal.h.c$a r7 = new io.bidmachine.analytics.internal.h.c$a
            io.bidmachine.analytics.internal.g.e r4 = new io.bidmachine.analytics.internal.g.e
            java.lang.String r0 = r0.a()
            r4.<init>(r0, r10, r9)
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.Result.m8231constructorimpl(r7)
        Lbe:
            return r9
        Lbf:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.n.a.b(io.bidmachine.analytics.ReaderConfig$Rule, jc.c):java.lang.Object");
    }
}

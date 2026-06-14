package io.bidmachine.analytics.internal.v;

import com.explorestack.protobuf.Struct;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.y.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f56327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.D.c f56328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f56330d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReaderConfig f56331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f56332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Struct f56333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a.InterfaceC0823a f56334d;

        public a(ReaderConfig readerConfig, String str, Struct struct, a.InterfaceC0823a interfaceC0823a) {
            this.f56331a = readerConfig;
            this.f56332b = str;
            this.f56333c = struct;
            this.f56334d = interfaceC0823a;
        }

        public final a.InterfaceC0823a a() {
            return this.f56334d;
        }

        public final Struct b() {
            return this.f56333c;
        }

        public final ReaderConfig c() {
            return this.f56331a;
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f56336b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56338d;

        b(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56336b = obj;
            this.f56338d |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.v.c$c, reason: collision with other inner class name */
    static final class C0820c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f56340b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56342d;

        C0820c(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56340b = obj;
            this.f56342d |= Integer.MIN_VALUE;
            return c.this.a((List) null, this);
        }
    }

    static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56343a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f56345c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, jc.c cVar) {
            super(2, cVar);
            this.f56345c = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return c.this.new d(this.f56345c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56343a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.analytics.internal.y.a aVar = new io.bidmachine.analytics.internal.y.a(c.this.f56327a.c().getUrl(), c.this.f56327a.c().getName(), c.this.f56327a.b(), this.f56345c, c.this.f56327a.a(), null, 32, null);
                this.f56343a = 1;
                objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).m8239unboximpl();
            }
            c cVar = c.this;
            List list = this.f56345c;
            if (Result.m8237isSuccessimpl(objA)) {
                io.bidmachine.analytics.internal.D.c cVar2 = cVar.f56328b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((io.bidmachine.analytics.internal.g.c) obj2).b() != null) {
                        arrayList.add(obj2);
                    }
                }
                cVar2.b(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((io.bidmachine.analytics.internal.g.c) obj3).b() == null) {
                        arrayList2.add(obj3);
                    }
                }
                cVar.f56328b.c(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    cVar.a((io.bidmachine.analytics.internal.g.c) it.next());
                }
            }
            c cVar3 = c.this;
            List list2 = this.f56345c;
            if (Result.m8234exceptionOrNullimpl(objA) != null) {
                cVar3.f56328b.c(list2);
            }
            return Result.m8230boximpl(objA);
        }
    }

    static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f56347b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f56349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f56350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, List list, jc.c cVar) {
            super(2, cVar);
            this.f56349d = str;
            this.f56350e = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return c.this.new e(this.f56349d, this.f56350e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f56347b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                c cVar = c.this;
                String str = this.f56349d;
                List list = this.f56350e;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((io.bidmachine.analytics.internal.g.c) obj2).b() != null) {
                        arrayList2.add(obj2);
                    }
                }
                cVar.a(str, arrayList2);
                List<io.bidmachine.analytics.internal.g.c> list2 = this.f56350e;
                c cVar2 = c.this;
                for (io.bidmachine.analytics.internal.g.c cVar3 : list2) {
                    if (Result.m8236isFailureimpl(cVar2.a(cVar3))) {
                        arrayList.add(cVar3);
                    }
                }
                c cVar4 = c.this;
                String str2 = this.f56349d;
                this.f56346a = arrayList;
                this.f56347b = 1;
                if (cVar4.a(str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                arrayList = (List) this.f56346a;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m8239unboximpl();
            }
            if (!arrayList.isEmpty()) {
                c cVar5 = c.this;
                this.f56346a = null;
                this.f56347b = 2;
                if (cVar5.a(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return m.f77947a;
        }
    }

    public c(io.bidmachine.analytics.internal.a.d dVar, a aVar, io.bidmachine.analytics.internal.D.c cVar) {
        this.f56327a = aVar;
        this.f56328b = cVar;
        this.f56329c = aVar.c().getName();
        this.f56330d = CoroutineScopeKt.CoroutineScope(new CoroutineName("AnalyticsMonitor: " + aVar.c().getName()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(dVar.c()));
    }

    public final void b(String str, List list) {
        BuildersKt__Builders_commonKt.launch$default(this.f56330d, null, null, new e(str, list, null), 3, null);
    }

    public final String a() {
        return this.f56329c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, List list) {
        try {
            Result.a aVar = Result.f77513a;
            io.bidmachine.analytics.internal.D.c cVar = this.f56328b;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((io.bidmachine.analytics.internal.g.c) it.next()).e());
            }
            return Result.m8231constructorimpl(Result.m8230boximpl(cVar.a(str, arrayList)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, jc.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.bidmachine.analytics.internal.v.c.b
            if (r0 == 0) goto L13
            r0 = r6
            io.bidmachine.analytics.internal.v.c$b r0 = (io.bidmachine.analytics.internal.v.c.b) r0
            int r1 = r0.f56338d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56338d = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.v.c$b r0 = new io.bidmachine.analytics.internal.v.c$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f56336b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56338d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f56335a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2b
            goto L5a
        L2b:
            r5 = move-exception
            goto L63
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$a r6 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L2b
            io.bidmachine.analytics.internal.D.c r6 = r4.f56328b     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r5 = r6.a(r5)     // Catch: java.lang.Throwable -> L2b
            boolean r6 = kotlin.Result.m8237isSuccessimpl(r5)     // Catch: java.lang.Throwable -> L2b
            if (r6 == 0) goto L5a
            r6 = r5
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L5a
            r0.f56335a = r5     // Catch: java.lang.Throwable -> L2b
            r0.f56338d = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = r4.a(r6, r0)     // Catch: java.lang.Throwable -> L2b
            if (r6 != r1) goto L5a
            return r1
        L5a:
            kotlin.Result r5 = kotlin.Result.m8230boximpl(r5)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r5 = kotlin.Result.m8231constructorimpl(r5)     // Catch: java.lang.Throwable -> L2b
            goto L6d
        L63:
            kotlin.Result$a r6 = kotlin.Result.f77513a
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m8231constructorimpl(r5)
        L6d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.v.c.a(java.lang.String, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.analytics.internal.g.c cVar) {
        try {
            Result.a aVar = Result.f77513a;
            if (cVar.b() != null) {
                return this.f56328b.a(cVar);
            }
            Object objA = this.f56328b.a(cVar.d(), cVar.e());
            if (Result.m8236isFailureimpl(objA)) {
                objA = null;
            }
            io.bidmachine.analytics.internal.g.c cVar2 = (io.bidmachine.analytics.internal.g.c) objA;
            if (cVar2 == null) {
                return this.f56328b.a(cVar);
            }
            return this.f56328b.b(cVar.a((62 & 1) != 0 ? cVar.f55926a : cVar2.c(), (62 & 2) != 0 ? cVar.f55927b : null, (62 & 4) != 0 ? cVar.f55928c : 0L, (62 & 8) != 0 ? cVar.f55929d : null, (62 & 16) != 0 ? cVar.f55930e : null, (62 & 32) != 0 ? cVar.f55931f : null, (62 & 64) != 0 ? cVar.f55932g : (this.f56327a.c().getUniqueOnly() && Intrinsics.areEqual(cVar.a(), cVar2.a())) ? false : true));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r11, jc.c r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof io.bidmachine.analytics.internal.v.c.C0820c
            if (r0 == 0) goto L13
            r0 = r12
            io.bidmachine.analytics.internal.v.c$c r0 = (io.bidmachine.analytics.internal.v.c.C0820c) r0
            int r1 = r0.f56342d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56342d = r1
            goto L18
        L13:
            io.bidmachine.analytics.internal.v.c$c r0 = new io.bidmachine.analytics.internal.v.c$c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f56340b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56342d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5e
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
            io.bidmachine.analytics.internal.D.c r12 = r10.f56328b
            java.lang.Object r12 = r12.a(r11)
            boolean r2 = kotlin.Result.m8237isSuccessimpl(r12)
            if (r2 == 0) goto L5e
            r2 = r12
            kotlin.m r2 = (kotlin.m) r2
            kotlinx.coroutines.s r4 = r10.f56330d
            io.bidmachine.analytics.internal.v.c$d r7 = new io.bidmachine.analytics.internal.v.c$d
            r2 = 0
            r7.<init>(r11, r2)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.Deferred r11 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
            r0.f56339a = r12
            r0.f56342d = r3
            java.lang.Object r11 = r11.await(r0)
            if (r11 != r1) goto L5e
            return r1
        L5e:
            kotlin.m r11 = kotlin.m.f77947a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.v.c.a(java.util.List, jc.c):java.lang.Object");
    }
}

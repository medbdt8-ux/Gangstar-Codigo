package io.bidmachine.analytics.internal.q;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.f;
import io.bidmachine.analytics.internal.n.a;
import java.util.List;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.j;
import oc.l;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends io.bidmachine.analytics.internal.n.a implements io.bidmachine.analytics.internal.h.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f56239n = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f56240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f56241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f56242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.analytics.internal.q.b f56243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f56244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f56245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f56246m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f56247a = new a();

        a() {
            super(1);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.b invoke(Context context) {
            return new io.bidmachine.analytics.internal.q.b(context);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f56249b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56251d;

        c(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f56249b = obj;
            this.f56251d |= Integer.MIN_VALUE;
            return f.this.a(null, this);
        }
    }

    public /* synthetic */ f(g gVar, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(gVar, (i10 & 2) != 0 ? a.f56247a : lVar);
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public String a() {
        return this.f56246m;
    }

    @Override // io.bidmachine.analytics.internal.n.a
    public boolean c() {
        return this.f56245l;
    }

    @Override // io.bidmachine.analytics.internal.h.d
    public void d(Context context) {
        this.f56242i = context;
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    public void e(Context context) {
        super.e(context);
        io.bidmachine.analytics.internal.q.b bVar = this.f56243j;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    public void f(Context context) {
        io.bidmachine.analytics.internal.q.b bVar = this.f56243j;
        if (bVar != null) {
            bVar.i();
        }
        super.f(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.analytics.internal.n.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(io.bidmachine.analytics.ReaderConfig.Rule r6, jc.c r7) throws java.io.FileNotFoundException {
        /*
            r5 = this;
            boolean r6 = r7 instanceof io.bidmachine.analytics.internal.q.f.c
            if (r6 == 0) goto L13
            r6 = r7
            io.bidmachine.analytics.internal.q.f$c r6 = (io.bidmachine.analytics.internal.q.f.c) r6
            int r0 = r6.f56251d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r6.f56251d = r0
            goto L18
        L13:
            io.bidmachine.analytics.internal.q.f$c r6 = new io.bidmachine.analytics.internal.q.f$c
            r6.<init>(r7)
        L18:
            java.lang.Object r7 = r6.f56249b
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.f56251d
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r6 = r6.f56248a
            io.bidmachine.analytics.internal.q.f r6 = (io.bidmachine.analytics.internal.q.f) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            io.bidmachine.analytics.internal.q.b r7 = r5.f56243j
            if (r7 == 0) goto L8c
            kotlin.time.Duration$Companion r1 = kotlin.time.Duration.f78311b
            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.f78321e
            r3 = 10
            long r3 = kotlin.time.DurationKt.toDuration(r3, r1)
            long r3 = kotlin.time.Duration.m8709getInWholeMillisecondsimpl(r3)
            r6.f56248a = r5
            r6.f56251d = r2
            java.lang.Object r7 = r7.a(r3, r6)
            if (r7 != r0) goto L55
            return r0
        L55:
            r6 = r5
        L56:
            io.bidmachine.analytics.internal.q.a r7 = (io.bidmachine.analytics.internal.q.a) r7
            io.bidmachine.analytics.internal.q.g r0 = r6.f56240g
            r0.a(r7)
            io.bidmachine.analytics.internal.q.e r6 = r6.f56244k
            if (r7 == 0) goto L6f
            if (r6 == 0) goto L6f
            r6.a()
            io.bidmachine.analytics.internal.r.b r0 = io.bidmachine.analytics.internal.r.b.f56263a
            java.util.List r0 = r0.a(r7)
            r6.a(r0)
        L6f:
            if (r7 == 0) goto L84
            boolean r6 = r7.f()
            if (r6 != 0) goto L7c
            java.lang.String r6 = r7.b()
            return r6
        L7c:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r7 = "Data is empty"
            r6.<init>(r7)
            throw r6
        L84:
            java.io.FileNotFoundException r6 = new java.io.FileNotFoundException
            java.lang.String r7 = "Data not received yet"
            r6.<init>(r7)
            throw r6
        L8c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Not configured"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.q.f.a(io.bidmachine.analytics.ReaderConfig$Rule, jc.c):java.lang.Object");
    }

    public f(g gVar, l lVar) {
        this.f56240g = gVar;
        this.f56241h = lVar;
        this.f56245l = true;
        this.f56246m = "apur";
    }

    @Override // io.bidmachine.analytics.internal.n.a, io.bidmachine.analytics.internal.h.d
    /* JADX INFO: renamed from: a */
    public void b(a.C0805a c0805a) {
        super.b(c0805a);
        Context context = this.f56242i;
        if (context != null) {
            if (c0805a.c().size() == 1) {
                ReaderConfig.Rule rule = (ReaderConfig.Rule) b0.first(c0805a.c());
                if (rule instanceof ReaderConfig.Rule.PurRule) {
                    ReaderConfig.Rule.PurRule purRule = (ReaderConfig.Rule.PurRule) rule;
                    List listSplit$default = j.split$default((CharSequence) io.bidmachine.analytics.internal.a.e.b(purRule.getPath()), new String[]{"-"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        f.a aVar = io.bidmachine.analytics.internal.a.f.f55901d;
                        io.bidmachine.analytics.internal.a.f fVarA = aVar.a(j.trim((String) listSplit$default.get(0)).toString());
                        if (fVarA != null) {
                            io.bidmachine.analytics.internal.a.f fVarA2 = aVar.a(j.trim((String) listSplit$default.get(1)).toString());
                            if (fVarA2 != null) {
                                io.bidmachine.analytics.internal.q.b bVar = this.f56243j;
                                if (bVar == null) {
                                    bVar = (io.bidmachine.analytics.internal.q.b) this.f56241h.invoke(context);
                                }
                                this.f56243j = bVar;
                                io.bidmachine.analytics.internal.a.f fVarL = bVar.l();
                                if (fVarL != null) {
                                    if (fVarL.compareTo(fVarA) >= 0 && fVarL.compareTo(fVarA2) <= 0) {
                                        if (bVar.u()) {
                                            if (bVar.t()) {
                                                this.f56245l = purRule.getShouldReport();
                                                e eVar = this.f56244k;
                                                if (eVar != null) {
                                                    Result.m8230boximpl(eVar.b());
                                                }
                                                String query = purRule.getQuery();
                                                this.f56244k = query != null ? e.f56235c.a(query) : null;
                                                return;
                                            }
                                            throw new IllegalStateException("No permission");
                                        }
                                        throw new IllegalStateException("No host found");
                                    }
                                    throw new IllegalStateException(("Version " + fVarL + " not supported by config").toString());
                                }
                                throw new IllegalStateException("Version not found");
                            }
                            throw new IllegalStateException("Max version not found");
                        }
                        throw new IllegalStateException("Min version not found");
                    }
                    throw new IllegalStateException("Path should contains min and max value");
                }
                throw new IllegalStateException(("Reader " + a() + " accept only PurRule").toString());
            }
            throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + c0805a.c().size()).toString());
        }
        throw new IllegalArgumentException("Context is null");
    }

    @Override // io.bidmachine.analytics.internal.h.a
    public Object a(String str) {
        e eVar;
        if (!Intrinsics.areEqual(str, "iap") || (eVar = this.f56244k) == null) {
            return null;
        }
        Object objC = eVar.c();
        return (Boolean) (Result.m8236isFailureimpl(objC) ? null : objC);
    }
}

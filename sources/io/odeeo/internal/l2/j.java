package io.odeeo.internal.l2;

import android.view.View;
import android.widget.PopupWindow;
import io.odeeo.internal.k2.b0;
import io.odeeo.sdk.v;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final PopupWindow f73250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.c<?> f73251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f73252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f73253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f73254e;

    public static abstract class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0987a f73255c = new C0987a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f73256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f73257b;

        /* JADX INFO: renamed from: io.odeeo.internal.l2.j$a$a, reason: collision with other inner class name */
        public static final class C0987a {
            public C0987a() {
            }

            @NotNull
            public final a getCoverageStatus(float f10) {
                kotlin.jvm.internal.l lVar = null;
                boolean z10 = false;
                return f10 > 50.0f ? new b(f10, z10, 2, lVar) : new c(z10, 1, lVar);
            }

            public /* synthetic */ C0987a(kotlin.jvm.internal.l lVar) {
                this();
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final float f73258d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f73259e;

            public b() {
                this(0.0f, false, 3, null);
            }

            public static /* synthetic */ b copy$default(b bVar, float f10, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    f10 = bVar.f73258d;
                }
                if ((i10 & 2) != 0) {
                    z10 = bVar.f73259e;
                }
                return bVar.copy(f10, z10);
            }

            public final float component1() {
                return this.f73258d;
            }

            public final boolean component2() {
                return this.f73259e;
            }

            @NotNull
            public final b copy(float f10, boolean z10) {
                return new b(f10, z10);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual((Object) Float.valueOf(this.f73258d), (Object) Float.valueOf(bVar.f73258d)) && this.f73259e == bVar.f73259e;
            }

            public final float getPercentage() {
                return this.f73258d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3 */
            public int hashCode() {
                int iHashCode = Float.hashCode(this.f73258d) * 31;
                boolean z10 = this.f73259e;
                ?? r12 = z10;
                if (z10) {
                    r12 = 1;
                }
                return iHashCode + r12;
            }

            public final boolean isForcedValue() {
                return this.f73259e;
            }

            @NotNull
            public String toString() {
                return "Covered(percentage=" + this.f73258d + ", isForcedValue=" + this.f73259e + ')';
            }

            public /* synthetic */ b(float f10, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? 100.0f : f10, (i10 & 2) != 0 ? false : z10);
            }

            public b(float f10, boolean z10) {
                super(f10, z10, null);
                this.f73258d = f10;
                this.f73259e = z10;
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f73260d;

            public c() {
                this(false, 1, null);
            }

            public static /* synthetic */ c copy$default(c cVar, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    z10 = cVar.f73260d;
                }
                return cVar.copy(z10);
            }

            public final boolean component1() {
                return this.f73260d;
            }

            @NotNull
            public final c copy(boolean z10) {
                return new c(z10);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.f73260d == ((c) obj).f73260d;
            }

            public int hashCode() {
                boolean z10 = this.f73260d;
                if (z10) {
                    return 1;
                }
                return z10 ? 1 : 0;
            }

            public final boolean isForcedValue() {
                return this.f73260d;
            }

            @NotNull
            public String toString() {
                return "Uncovered(isForcedValue=" + this.f73260d + ')';
            }

            public /* synthetic */ c(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? false : z10);
            }

            public c(boolean z10) {
                super(0.0f, z10, null);
                this.f73260d = z10;
            }
        }

        public /* synthetic */ a(float f10, boolean z10, kotlin.jvm.internal.l lVar) {
            this(f10, z10);
        }

        public final float getCoveragePercentage() {
            return this.f73256a;
        }

        public final boolean isForced() {
            return this.f73257b;
        }

        public a(float f10, boolean z10) {
            this.f73256a = f10;
            this.f73257b = z10;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.RootViewChecker$observeAdViewCoverageStatus$1", f = "RootViewChecker.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73261a;

        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.RootViewChecker$observeAdViewCoverageStatus$1$1", f = "RootViewChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f73263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f73264b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ j f73265c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f73265c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                a aVar = new a(this.f73265c, cVar);
                aVar.f73264b = obj;
                return aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Float fBoxFloat;
                View rootView;
                Object[] objArr;
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f73263a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String[] strArr = (String[]) this.f73264b;
                boolean z10 = false;
                int i10 = 1;
                if ((strArr.length == 0) == false) {
                    ArrayList<String> arrayList = new ArrayList();
                    int length = strArr.length;
                    int i11 = 0;
                    while (true) {
                        fBoxFloat = null;
                        objArr = 0;
                        if (i11 >= length) {
                            break;
                        }
                        String str = strArr[i11];
                        if (!kotlin.text.j.contains$default((CharSequence) str, (CharSequence) "PopupWindow", false, 2, (Object) null)) {
                            arrayList.add(str);
                        }
                        i11++;
                    }
                    if (arrayList.size() == 1) {
                        this.f73265c.get_coverageStatusStateFlow$odeeoSdk_release().setValue(new a.c(z10, i10, objArr == true ? 1 : 0));
                        return kotlin.m.f77947a;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : arrayList) {
                        try {
                            rootView = p.f73298a.getRootView(str2);
                        } catch (Exception e10) {
                            io.odeeo.internal.w1.b.f76269a.e(Intrinsics.stringPlus("Failed to get root view for ", str2), e10);
                            rootView = null;
                        }
                        if (rootView != null) {
                            arrayList2.add(rootView);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (b0.f72863a.isLikelyDialogOrInterstitial((View) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    v webView$odeeoSdk_release = this.f73265c.getBaseAdView().getWebView$odeeoSdk_release();
                    Iterator it = arrayList3.iterator();
                    if (it.hasNext()) {
                        float coveragePercentage = b0.f72863a.getCoveragePercentage(webView$odeeoSdk_release, (View) it.next());
                        while (it.hasNext()) {
                            coveragePercentage = Math.max(coveragePercentage, b0.f72863a.getCoveragePercentage(webView$odeeoSdk_release, (View) it.next()));
                        }
                        fBoxFloat = Boxing.boxFloat(coveragePercentage);
                    }
                    this.f73265c.get_coverageStatusStateFlow$odeeoSdk_release().setValue(a.f73255c.getCoverageStatus(fBoxFloat == null ? 0.0f : fBoxFloat.floatValue()));
                }
                return kotlin.m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull String[] strArr, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((a) create(strArr, cVar)).invokeSuspend(kotlin.m.f77947a);
            }
        }

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return j.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73261a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.e eVarRootViewNamesFlow = j.this.rootViewNamesFlow();
                a aVar = new a(j.this, null);
                this.f73261a = 1;
                if (FlowKt.collectLatest(eVarRootViewNamesFlow, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.view.RootViewChecker$rootViewNamesFlow$1", f = "RootViewChecker.kt", i = {0, 1}, l = {31, 35}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f73267b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            c cVar2 = j.this.new c(cVar);
            cVar2.f73267b = obj;
            return cVar2;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0066 -> B:15:0x0030). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r6.f73266a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r1 = r6.f73267b
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L30
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1e:
                java.lang.Object r1 = r6.f73267b
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L26
                goto L5c
            L26:
                r7 = move-exception
                goto L55
            L28:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.f73267b
                r1 = r7
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
            L30:
                io.odeeo.internal.l2.j r7 = io.odeeo.internal.l2.j.this
                boolean r7 = io.odeeo.internal.l2.j.access$getListeningForNewRootViews$p(r7)
                if (r7 == 0) goto L69
                io.odeeo.internal.l2.j r7 = io.odeeo.internal.l2.j.this
                android.widget.PopupWindow r7 = r7.getCurrentAddPopupWindow()
                boolean r7 = r7.isShowing()
                if (r7 == 0) goto L69
                io.odeeo.internal.l2.p r7 = io.odeeo.internal.l2.p.f73298a     // Catch: java.lang.Exception -> L26
                java.lang.String[] r7 = r7.getRootViewNames()     // Catch: java.lang.Exception -> L26
                r6.f73267b = r1     // Catch: java.lang.Exception -> L26
                r6.f73266a = r3     // Catch: java.lang.Exception -> L26
                java.lang.Object r7 = r1.emit(r7, r6)     // Catch: java.lang.Exception -> L26
                if (r7 != r0) goto L5c
                return r0
            L55:
                io.odeeo.internal.w1.b r4 = io.odeeo.internal.w1.b.f76269a
                java.lang.String r5 = "Failed to fetch root view names"
                r4.e(r5, r7)
            L5c:
                r6.f73267b = r1
                r6.f73266a = r2
                r4 = 1250(0x4e2, double:6.176E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
                if (r7 != r0) goto L30
                return r0
            L69:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l2.j.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.flow.f fVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(fVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public j(@NotNull PopupWindow currentAddPopupWindow, @NotNull io.odeeo.internal.l2.c<?> baseAdView) {
        Intrinsics.checkNotNullParameter(currentAddPopupWindow, "currentAddPopupWindow");
        Intrinsics.checkNotNullParameter(baseAdView, "baseAdView");
        this.f73250a = currentAddPopupWindow;
        this.f73251b = baseAdView;
        this.f73252c = true;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(new a.c(false, 1, null));
        this.f73253d = mVarMutableStateFlow;
        this.f73254e = mVarMutableStateFlow;
    }

    public final void forceCoverageCheck() {
        Object objCopy;
        io.odeeo.internal.w1.b.f76269a.d("Forcing coverage check");
        a aVar = (a) this.f73253d.getValue();
        kotlinx.coroutines.flow.m mVar = this.f73253d;
        if (aVar instanceof a.b) {
            objCopy = a.b.copy$default((a.b) aVar, 0.0f, true, 1, null);
        } else {
            if (!(aVar instanceof a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            objCopy = ((a.c) aVar).copy(true);
        }
        mVar.setValue(objCopy);
    }

    @NotNull
    public final io.odeeo.internal.l2.c<?> getBaseAdView() {
        return this.f73251b;
    }

    @NotNull
    public final kotlinx.coroutines.flow.e getCoverageStatusStateFlow() {
        return this.f73254e;
    }

    @NotNull
    public final PopupWindow getCurrentAddPopupWindow() {
        return this.f73250a;
    }

    @NotNull
    public final kotlinx.coroutines.flow.m get_coverageStatusStateFlow$odeeoSdk_release() {
        return this.f73253d;
    }

    public final boolean isCurrentlyCovered() {
        return this.f73253d.getValue() instanceof a.b;
    }

    public final void observeAdViewCoverageStatus() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new b(null), 3, null);
    }

    @NotNull
    public final kotlinx.coroutines.flow.e rootViewNamesFlow() {
        return FlowKt.flowOn(FlowKt.flow(new c(null)), Dispatchers.getDefault());
    }

    public final void stopListeningForNewRootViews() {
        this.f73252c = false;
    }
}

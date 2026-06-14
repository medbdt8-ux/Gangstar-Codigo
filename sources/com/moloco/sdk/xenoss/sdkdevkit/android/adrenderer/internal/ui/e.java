package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    public static final class a implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BoxScope f50823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i f50824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.b f50825c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50826e;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0679a extends FunctionReferenceImpl implements oc.a {
            public C0679a(Object obj) {
                super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "goNextAdPartOrDismissAd", "goNextAdPartOrDismissAd()V", 0);
            }

            public final void a() {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).x();
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        public /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
            public b(Object obj) {
                super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
            }

            public final void a(a.AbstractC0733a.c p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) this.receiver).a(p02);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((a.AbstractC0733a.c) obj);
                return kotlin.m.f77947a;
            }
        }

        public a(BoxScope boxScope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, oc.b bVar, boolean z10) {
            this.f50823a = boxScope;
            this.f50824b = iVar;
            this.f50825c = bVar;
            this.f50826e = z10;
        }

        @Composable
        public final void a(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(504986716, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButton.<anonymous>.<anonymous> (AdGoNextButton.kt:47)");
            }
            BoxScope boxScope = this.f50823a;
            kotlinx.coroutines.flow.u uVarL = this.f50824b.l();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar = this.f50824b;
            composer.startReplaceableGroup(328179957);
            boolean zChanged = composer.changed(iVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new C0679a(iVar);
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            oc.a aVar = (oc.a) ((KFunction) objRememberedValue);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar2 = this.f50824b;
            composer.startReplaceableGroup(328181678);
            boolean zChanged2 = composer.changed(iVar2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new b(iVar2);
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            e.a(boxScope, uVarL, aVar, (oc.l) ((KFunction) objRememberedValue2), this.f50825c, this.f50826e, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButtonKt$GoNextButton$1$1", f = "AdGoNextButton.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ State<d.a> f50828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MutableState<Integer> f50829c;

        public static final class a implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MutableState f50830a;

            public a(MutableState<Integer> mutableState) {
                this.f50830a = mutableState;
            }

            public final Object a(int i10, jc.c<? super kotlin.m> cVar) {
                e.a(this.f50830a, i10);
                return kotlin.m.f77947a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return a(((Number) obj).intValue(), cVar);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b, reason: collision with other inner class name */
        public static final class C0680b implements kotlinx.coroutines.flow.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlinx.coroutines.flow.e f50831a;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b$a */
            public static final class a implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ kotlinx.coroutines.flow.f f50832a;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButtonKt$GoNextButton$1$1$invokeSuspend$$inlined$filter$1$2", f = "AdGoNextButton.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class C0681a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f50833a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f50834b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public Object f50835c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public Object f50836d;

                    public C0681a(jc.c cVar) {
                        super(cVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f50833a = obj;
                        this.f50834b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(kotlinx.coroutines.flow.f fVar) {
                    this.f50832a = fVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, jc.c r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.b.C0680b.a.C0681a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b$a$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.b.C0680b.a.C0681a) r0
                        int r1 = r0.f50834b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f50834b = r1
                        goto L18
                    L13:
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b$a$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f50833a
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                        int r2 = r0.f50834b
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.f r6 = r4.f50832a
                        r2 = r5
                        java.lang.Number r2 = (java.lang.Number) r2
                        int r2 = r2.intValue()
                        if (r2 <= 0) goto L48
                        r0.f50834b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L48
                        return r1
                    L48:
                        kotlin.m r5 = kotlin.m.f77947a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.b.C0680b.a.emit(java.lang.Object, jc.c):java.lang.Object");
                }
            }

            public C0680b(kotlinx.coroutines.flow.e eVar) {
                this.f50831a = eVar;
            }

            @Override // kotlinx.coroutines.flow.e
            public Object collect(kotlinx.coroutines.flow.f fVar, jc.c cVar) {
                Object objCollect = this.f50831a.collect(new a(fVar), cVar);
                return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(State<? extends d.a> state, MutableState<Integer> mutableState, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50828b = state;
            this.f50829c = mutableState;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f50828b, this.f50829c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50827a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final State<d.a> state = this.f50828b;
                kotlinx.coroutines.flow.e eVarTake = FlowKt.take(new C0680b(SnapshotStateKt.snapshotFlow(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.g0
                    @Override // oc.a
                    public final Object invoke() {
                        return Integer.valueOf(e.b.a(state));
                    }
                })), 1);
                a aVar = new a(this.f50829c);
                this.f50827a = 1;
                if (eVarTake.collect(aVar, this) == coroutine_suspended) {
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

        public static final int a(State state) {
            d.a aVarA = e.a((State<? extends d.a>) state);
            d.a.b bVar = aVarA instanceof d.a.b ? (d.a.b) aVarA : null;
            if (bVar != null) {
                return bVar.b();
            }
            return 0;
        }
    }

    public static final kotlin.m a(BoxScope boxScope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, i.a aVar, oc.b bVar, oc.b bVar2, int i10, Composer composer, int i11) {
        a(boxScope, iVar, aVar, bVar, bVar2, composer, i10 | 1);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(BoxScope boxScope, kotlinx.coroutines.flow.u uVar, oc.a aVar, oc.l lVar, oc.b bVar, boolean z10, int i10, Composer composer, int i11) {
        a(boxScope, uVar, aVar, lVar, bVar, z10, composer, i10 | 1);
        return kotlin.m.f77947a;
    }

    @Composable
    public static final void a(@NotNull final BoxScope boxScope, @NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i adViewModel, @Nullable final i.a aVar, @Nullable final oc.b bVar, @Nullable final oc.b bVar2, @Nullable Composer composer, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1217166503);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(adViewModel) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
            i11 |= composerStartRestartGroup.changed(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= composerStartRestartGroup.changed(bVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= composerStartRestartGroup.changed(bVar2) ? 16384 : 8192;
        }
        if ((i11 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1217166503, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButton (AdGoNextButton.kt:27)");
            }
            oc.b bVar3 = null;
            Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.a()) : null;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                bVar3 = bVar2;
            } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                bVar3 = bVar;
            } else if (boolValueOf != null) {
                throw new NoWhenBranchMatchedException();
            }
            boolean z10 = aVar instanceof i.a.C0702a;
            boolean z11 = (z10 || (aVar instanceof i.a.b) || !(aVar instanceof i.a.c)) ? false : true;
            if (bVar3 != null) {
                ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, 504986716, true, new a(boxScope, adViewModel, bVar3, z11));
                if (z10) {
                    composerStartRestartGroup.startReplaceableGroup(-1024214432);
                    composableLambda.invoke(composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (aVar instanceof i.a.b) {
                    composerStartRestartGroup.startReplaceableGroup(-1024212640);
                    composableLambda.invoke(composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (aVar instanceof i.a.c) {
                    composerStartRestartGroup.startReplaceableGroup(-1024210752);
                    composableLambda.invoke(composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-1685727487);
                    composerStartRestartGroup.endReplaceableGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e0
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.a(boxScope, adViewModel, aVar, bVar, bVar2, i10, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void a(final BoxScope boxScope, final kotlinx.coroutines.flow.u uVar, final oc.a aVar, final oc.l lVar, final oc.b bVar, final boolean z10, Composer composer, final int i10) {
        int i11;
        Composer composerStartRestartGroup = composer.startRestartGroup(12332512);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(uVar) ? 32 : 16;
        }
        if ((i10 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
            i11 |= composerStartRestartGroup.changed(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= composerStartRestartGroup.changed(lVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= composerStartRestartGroup.changed(bVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= composerStartRestartGroup.changed(z10) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(12332512, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.GoNextButton (AdGoNextButton.kt:76)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(uVar, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, (i11 >> 3) & 14, 7);
            composerStartRestartGroup.startReplaceableGroup(-2101091474);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            kotlin.m mVar = kotlin.m.f77947a;
            composerStartRestartGroup.startReplaceableGroup(-2101089382);
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new b(stateCollectAsStateWithLifecycle, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            EffectsKt.LaunchedEffect(mVar, (oc.p) objRememberedValue2, composerStartRestartGroup, 6);
            int iM8266constructorimpl = UInt.m8266constructorimpl(a((MutableState<Integer>) mutableState));
            d.a aVarA = a((State<? extends d.a>) stateCollectAsStateWithLifecycle);
            d.a.b bVar2 = aVarA instanceof d.a.b ? (d.a.b) aVarA : null;
            int iM8266constructorimpl2 = UInt.m8266constructorimpl(bVar2 != null ? bVar2.b() : 0);
            Object objValueOf = Boolean.valueOf(a((State<? extends d.a>) stateCollectAsStateWithLifecycle) instanceof d.a.C0720a);
            Object objValueOf2 = Boolean.valueOf(!(a((State<? extends d.a>) stateCollectAsStateWithLifecycle) instanceof d.a.c));
            Object objValueOf3 = Boolean.valueOf(z10);
            Object objM8265boximpl = UInt.m8265boximpl(iM8266constructorimpl);
            Object objM8265boximpl2 = UInt.m8265boximpl(iM8266constructorimpl2);
            int i12 = i11 << 3;
            bVar.invoke(boxScope, objValueOf, objValueOf2, aVar, lVar, objValueOf3, objM8265boximpl, objM8265boximpl2, composerStartRestartGroup, Integer.valueOf((i11 & 14) | (i12 & 7168) | (i12 & 57344) | (458752 & i11) | ((i11 << 12) & 234881024)));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.f0
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.a(boxScope, uVar, aVar, lVar, bVar, z10, i10, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void a(MutableState<Integer> mutableState, int i10) {
        mutableState.setValue(Integer.valueOf(i10));
    }

    public static final d.a a(State<? extends d.a> state) {
        return state.getValue();
    }

    public static final int a(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }
}

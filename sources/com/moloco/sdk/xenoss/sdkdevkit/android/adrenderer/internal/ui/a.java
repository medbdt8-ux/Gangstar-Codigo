package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.annotation.SuppressLint;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.moloco.sdk.R$drawable;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    public static final class b implements oc.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Modifier f50762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.l f50764c;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$b$a, reason: collision with other inner class name */
        public static final class C0676a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Modifier f50765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f50766b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.l f50767c;

            public C0676a(Modifier modifier, String str, oc.l lVar) {
                this.f50765a = modifier;
                this.f50766b = str;
                this.f50767c = lVar;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Modifier trackableModifier, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(trackableModifier, "trackableModifier");
                if ((i10 & 6) == 0) {
                    i10 |= composer.changed(trackableModifier) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(592042825, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultWebViewAdBadge.<anonymous>.<anonymous> (AdBadge.kt:136)");
                }
                a.a(this.f50765a.then(trackableModifier), this.f50766b, this.f50767c, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        public b(Modifier modifier, String str, oc.l lVar) {
            this.f50762a = modifier;
            this.f50763b = str;
            this.f50764c = lVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, oc.l onButtonRendered, Composer composer, int i10) {
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
            if ((i10 & 48) == 0) {
                i10 |= composer.changed(onButtonRendered) ? 32 : 16;
            }
            if ((i10 & 145) == 144 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-652534615, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultWebViewAdBadge.<anonymous> (AdBadge.kt:132)");
            }
            w.a(null, a.AbstractC0733a.c.EnumC0735a.f52723j, onButtonRendered, ComposableLambdaKt.composableLambda(composer, 592042825, true, new C0676a(this.f50762a, this.f50763b, this.f50764c)), composer, ((i10 << 3) & 896) | 3120, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.r
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((BoxScope) obj, (oc.l) obj2, (Composer) obj3, ((Number) obj4).intValue());
            return kotlin.m.f77947a;
        }
    }

    public static final kotlin.m a(Modifier modifier, String str, oc.l lVar, int i10, int i11, Composer composer, int i12) {
        a(modifier, str, lVar, composer, i10 | 1, i11);
        return kotlin.m.f77947a;
    }

    @Composable
    @SuppressLint({"ComposableNaming"})
    @NotNull
    public static final oc.s b(@Nullable Modifier modifier, @Nullable final String str, @Nullable final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @Nullable oc.l lVar, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-1665380566);
        if ((i11 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i11 & 2) != 0) {
            str = "https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html";
        }
        if ((i11 & 4) != 0) {
            l0Var = a.h.f49611a.f();
        }
        if ((i11 & 8) != 0) {
            composer.startReplaceableGroup(-819746537);
            boolean zChanged = composer.changed(l0Var) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return a.b(l0Var, str, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            lVar = (oc.l) objRememberedValue;
            composer.endReplaceableGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1665380566, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultVastAdBadge (AdBadge.kt:80)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, 781429248, true, new C0674a(modifier, str, lVar));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    @Composable
    @SuppressLint({"ComposableNaming"})
    @NotNull
    public static final oc.r c(@Nullable Modifier modifier, @Nullable final String str, @Nullable final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @Nullable oc.l lVar, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-1806921710);
        if ((i11 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i11 & 2) != 0) {
            str = "https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html";
        }
        if ((i11 & 4) != 0) {
            l0Var = a.h.f49611a.f();
        }
        if ((i11 & 8) != 0) {
            composer.startReplaceableGroup(-763782202);
            boolean zChanged = composer.changed(l0Var) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return a.c(l0Var, str, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            lVar = (oc.l) objRememberedValue;
            composer.endReplaceableGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1806921710, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultWebViewAdBadge (AdBadge.kt:131)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, -652534615, true, new b(modifier, str, lVar));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    public static final kotlin.m a(int i10, Composer composer, int i11) {
        a(composer, i10 | 1);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(Modifier modifier, String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, oc.l lVar, int i10, int i11, Composer composer, int i12) {
        a(modifier, str, l0Var, lVar, composer, i10 | 1, i11);
        return kotlin.m.f77947a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void a(@Nullable Modifier modifier, @NotNull final String clickUrl, @NotNull final oc.l onClick, @Nullable Composer composer, final int i10, final int i11) {
        Modifier modifier2;
        int i12;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(clickUrl, "clickUrl");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1037954372);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            modifier2 = modifier;
        } else if ((i10 & 6) == 0) {
            modifier2 = modifier;
            i12 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i10;
        } else {
            modifier2 = modifier;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= composerStartRestartGroup.changed(clickUrl) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= RendererCapabilities.MODE_SUPPORT_MASK;
        } else if ((i10 & RendererCapabilities.MODE_SUPPORT_MASK) == 0) {
            i12 |= composerStartRestartGroup.changed(onClick) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i13 != 0 ? Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1037954372, i12, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdBadge (AdBadge.kt:43)");
            }
            composerStartRestartGroup.startReplaceableGroup(-363689698);
            final String str = "Ad Badge";
            boolean zChanged = composerStartRestartGroup.changed("Ad Badge");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.y
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return a.a(str, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM491requiredSize3ABfNKs = SizeKt.m491requiredSize3ABfNKs(SemanticsModifierKt.semantics$default(modifier3, false, (oc.l) objRememberedValue, 1, null), Dp.m4065constructorimpl(12));
            composerStartRestartGroup.startReplaceableGroup(-363682862);
            boolean zChanged2 = composerStartRestartGroup.changed(onClick) | composerStartRestartGroup.changed(clickUrl);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.z
                    @Override // oc.a
                    public final Object invoke() {
                        return a.a(onClick, clickUrl);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            IconKt.m1132Iconww6aTOc(PainterResources_androidKt.painterResource(R$drawable.f47619e, composerStartRestartGroup, 0), "Ad Badge", ClickableKt.m221clickableXHw0xAI$default(modifierM491requiredSize3ABfNKs, false, null, null, (oc.a) objRememberedValue2, 7, null), Color.Companion.m1867getUnspecified0d7_KjU(), composerStartRestartGroup, 3120, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a0
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return a.a(modifier4, clickUrl, onClick, i10, i11, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final kotlin.m b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        l0Var.a(str);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        l0Var.a(str);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$a, reason: collision with other inner class name */
    public static final class C0674a implements oc.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Modifier f50753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.l f50755c;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$a$a, reason: collision with other inner class name */
        public static final class C0675a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Modifier f50756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f50757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.l f50758c;

            public C0675a(Modifier modifier, String str, oc.l lVar) {
                this.f50756a = modifier;
                this.f50757b = str;
                this.f50758c = lVar;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Modifier trackableModifier, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(trackableModifier, "trackableModifier");
                if ((i10 & 6) == 0) {
                    i10 |= composer.changed(trackableModifier) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1901554514, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultVastAdBadge.<anonymous>.<anonymous>.<anonymous> (AdBadge.kt:89)");
                }
                a.a(this.f50756a.then(trackableModifier), this.f50757b, this.f50758c, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a$a$b */
        public static final class b implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Modifier f50759a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f50760b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ oc.l f50761c;

            public b(Modifier modifier, String str, oc.l lVar) {
                this.f50759a = modifier;
                this.f50760b = str;
                this.f50761c = lVar;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(Modifier trackableModifier, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(trackableModifier, "trackableModifier");
                if ((i10 & 6) == 0) {
                    i10 |= composer.changed(trackableModifier) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1149096507, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultVastAdBadge.<anonymous>.<anonymous>.<anonymous> (AdBadge.kt:101)");
                }
                a.a(this.f50759a.then(trackableModifier), this.f50760b, this.f50761c, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        public C0674a(Modifier modifier, String str, oc.l lVar) {
            this.f50753a = modifier;
            this.f50754b = str;
            this.f50755c = lVar;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, oc.l onButtonRendered, kotlinx.coroutines.flow.u uVar, Composer composer, int i10) {
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(781429248, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.defaultVastAdBadge.<anonymous> (AdBadge.kt:81)");
            }
            if (uVar != null) {
                Modifier modifier = this.f50753a;
                String str = this.f50754b;
                oc.l lVar = this.f50755c;
                i.a aVarA = a(SnapshotStateKt.collectAsState(uVar, null, composer, 0, 1));
                if (aVarA instanceof i.a.c) {
                    composer.startReplaceableGroup(-784868645);
                    w.a(null, a.AbstractC0733a.c.EnumC0735a.f52723j, onButtonRendered, ComposableLambdaKt.composableLambda(composer, 1901554514, true, new C0675a(modifier, str, lVar)), composer, ((i10 << 3) & 896) | 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarA instanceof i.a.C0702a) {
                    composer.startReplaceableGroup(-784421253);
                    w.a(null, a.AbstractC0733a.c.EnumC0735a.f52723j, onButtonRendered, ComposableLambdaKt.composableLambda(composer, 1149096507, true, new b(modifier, str, lVar)), composer, ((i10 << 3) & 896) | 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarA instanceof i.a.b) {
                    composer.startReplaceableGroup(-783991872);
                    composer.endReplaceableGroup();
                } else if (aVarA instanceof i.a.d) {
                    composer.startReplaceableGroup(-783934336);
                    composer.endReplaceableGroup();
                } else {
                    if (aVarA != null) {
                        composer.startReplaceableGroup(-1687887796);
                        composer.endReplaceableGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceableGroup(-783899616);
                    composer.endReplaceableGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.s
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((BoxScope) obj, (oc.l) obj2, (kotlinx.coroutines.flow.u) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return kotlin.m.f77947a;
        }

        public static final i.a a(State<? extends i.a> state) {
            return state.getValue();
        }
    }

    public static final kotlin.m a(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setTestTag(semantics, str);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(oc.l lVar, String str) {
        lVar.invoke(str);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        l0Var.a(str);
        return kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    @android.annotation.SuppressLint({"ComposableNaming"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(@org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r8, @org.jetbrains.annotations.Nullable final java.lang.String r9, @org.jetbrains.annotations.Nullable final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 r10, @org.jetbrains.annotations.Nullable oc.l r11, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r12, final int r13, final int r14) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a.a(androidx.compose.ui.Modifier, java.lang.String, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0, oc.l, androidx.compose.runtime.Composer, int, int):void");
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void a(Composer composer, final int i10) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1309369895);
        if (i10 == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309369895, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdBadgePreview (AdBadge.kt:165)");
            }
            MaterialThemeKt.MaterialTheme(null, null, null, k.f50860a.a(), composerStartRestartGroup, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.g
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return a.a(i10, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

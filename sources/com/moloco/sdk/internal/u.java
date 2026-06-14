package com.moloco.sdk.internal;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.moloco.sdk.R$string;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f49499a = ColorKt.Color(4278354171L);

    public static final class a implements oc.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Alignment f49500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PaddingValues f49501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f49502c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f49503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f49504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f49505g;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.u$a$a, reason: collision with other inner class name */
        public static final class C0620a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ oc.l f49506a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ State f49507b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f49508c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String f49509e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f49510f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ long f49511g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ oc.a f49512h;

            /* JADX INFO: renamed from: com.moloco.sdk.internal.u$a$a$a, reason: collision with other inner class name */
            public static final class C0621a implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f49513a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f49514b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f49515c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f49516e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ oc.a f49517f;

                public C0621a(String str, String str2, long j10, long j11, oc.a aVar) {
                    this.f49513a = str;
                    this.f49514b = str2;
                    this.f49515c = j10;
                    this.f49516e = j11;
                    this.f49517f = aVar;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void a(Modifier it, Composer composer, int i10) {
                    int i11;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i10 & 6) == 0) {
                        i11 = i10 | (composer.changed(it) ? 4 : 2);
                    } else {
                        i11 = i10;
                    }
                    if ((i11 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1938502477, i11, -1, "com.moloco.sdk.internal.molocoCTAButton.<anonymous>.<anonymous>.<anonymous> (MolocoVastCTA.kt:72)");
                    }
                    u.a(it, this.f49513a, this.f49514b, this.f49515c, this.f49516e, this.f49517f, composer, i11 & 14, 0);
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

            /* JADX INFO: renamed from: com.moloco.sdk.internal.u$a$a$b */
            public static final class b implements oc.q {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f49518a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f49519b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f49520c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f49521e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ oc.a f49522f;

                public b(String str, String str2, long j10, long j11, oc.a aVar) {
                    this.f49518a = str;
                    this.f49519b = str2;
                    this.f49520c = j10;
                    this.f49521e = j11;
                    this.f49522f = aVar;
                }

                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                public final void a(Modifier it, Composer composer, int i10) {
                    int i11;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i10 & 6) == 0) {
                        i11 = i10 | (composer.changed(it) ? 4 : 2);
                    } else {
                        i11 = i10;
                    }
                    if ((i11 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-868048676, i11, -1, "com.moloco.sdk.internal.molocoCTAButton.<anonymous>.<anonymous>.<anonymous> (MolocoVastCTA.kt:87)");
                    }
                    u.a(it, this.f49518a, this.f49519b, this.f49520c, this.f49521e, this.f49522f, composer, i11 & 14, 0);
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

            public C0620a(oc.l lVar, State<? extends i.a> state, String str, String str2, long j10, long j11, oc.a aVar) {
                this.f49506a = lVar;
                this.f49507b = state;
                this.f49508c = str;
                this.f49509e = str2;
                this.f49510f = j10;
                this.f49511g = j11;
                this.f49512h = aVar;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-657845797, i10, -1, "com.moloco.sdk.internal.molocoCTAButton.<anonymous>.<anonymous> (MolocoVastCTA.kt:66)");
                }
                i.a aVarB = a.b(this.f49507b);
                if (aVarB instanceof i.a.C0702a) {
                    composer.startReplaceableGroup(-388830153);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w.a(null, a.AbstractC0733a.c.EnumC0735a.f52721h, this.f49506a, ComposableLambdaKt.composableLambda(composer, -1938502477, true, new C0621a(this.f49508c, this.f49509e, this.f49510f, this.f49511g, this.f49512h)), composer, 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.c) {
                    composer.startReplaceableGroup(-388268681);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w.a(null, a.AbstractC0733a.c.EnumC0735a.f52721h, this.f49506a, ComposableLambdaKt.composableLambda(composer, -868048676, true, new b(this.f49508c, this.f49509e, this.f49510f, this.f49511g, this.f49512h)), composer, 3120, 1);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.b) {
                    composer.startReplaceableGroup(-387725902);
                    composer.endReplaceableGroup();
                } else if (aVarB instanceof i.a.d) {
                    composer.startReplaceableGroup(-387668366);
                    composer.endReplaceableGroup();
                } else {
                    if (aVarB != null) {
                        composer.startReplaceableGroup(-843828347);
                        composer.endReplaceableGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceableGroup(-387633677);
                    composer.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        public a(Alignment alignment, PaddingValues paddingValues, String str, String str2, long j10, long j11) {
            this.f49500a = alignment;
            this.f49501b = paddingValues;
            this.f49502c = str;
            this.f49503e = str2;
            this.f49504f = j10;
            this.f49505g = j11;
        }

        public static final i.a b(State<? extends i.a> state) {
            return state.getValue();
        }

        @Override // oc.u
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
            a((BoxScope) obj, ((Boolean) obj2).booleanValue(), (kotlinx.coroutines.flow.u) obj3, (oc.l) obj4, (oc.a) obj5, (Composer) obj6, ((Number) obj7).intValue());
            return kotlin.m.f77947a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(BoxScope boxScope, boolean z10, kotlinx.coroutines.flow.u currentAdPartFlow, oc.l onButtonRendered, oc.a onCTA, Composer composer, int i10) {
            Intrinsics.checkNotNullParameter(boxScope, "<this>");
            Intrinsics.checkNotNullParameter(currentAdPartFlow, "currentAdPartFlow");
            Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
            Intrinsics.checkNotNullParameter(onCTA, "onCTA");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-927135997, i10, -1, "com.moloco.sdk.internal.molocoCTAButton.<anonymous> (MolocoVastCTA.kt:48)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(z10, PaddingKt.padding(WindowInsetsPadding_androidKt.displayCutoutPadding(boxScope.align(Modifier.Companion, this.f49500a)), this.f49501b), (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.composableLambda(composer, -657845797, true, new C0620a(onButtonRendered, SnapshotStateKt.collectAsState(currentAdPartFlow, null, composer, (i10 >> 6) & 14, 1), this.f49502c, this.f49503e, this.f49504f, this.f49505g, onCTA)), composer, ((i10 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final kotlin.m a(Modifier modifier, String str, String str2, long j10, long j11, oc.a aVar, int i10, int i11, Composer composer, int i12) {
        a(modifier, str, str2, j10, j11, aVar, composer, i10 | 1, i11);
        return kotlin.m.f77947a;
    }

    @Composable
    @NotNull
    public static final oc.u a(@Nullable Alignment alignment, @Nullable PaddingValues paddingValues, @Nullable String str, long j10, long j11, @Nullable String str2, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(959702933);
        Alignment bottomEnd = (i11 & 1) != 0 ? Alignment.Companion.getBottomEnd() : alignment;
        PaddingValues paddingValuesM451PaddingValues0680j_4 = (i11 & 2) != 0 ? PaddingKt.m451PaddingValues0680j_4(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a()) : paddingValues;
        String strStringResource = (i11 & 4) != 0 ? StringResources_androidKt.stringResource(R$string.f47629a, composer, 0) : str;
        long jM1868getWhite0d7_KjU = (i11 & 8) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : j10;
        long j12 = (i11 & 16) != 0 ? f49499a : j11;
        String str3 = (i11 & 32) != 0 ? null : str2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(959702933, i10, -1, "com.moloco.sdk.internal.molocoCTAButton (MolocoVastCTA.kt:47)");
        }
        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, -927135997, true, new a(bottomEnd, paddingValuesM451PaddingValues0680j_4, str3, strStringResource, jM1868getWhite0d7_KjU, j12));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return composableLambda;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0287  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(androidx.compose.ui.Modifier r34, java.lang.String r35, final java.lang.String r36, final long r37, final long r39, final oc.a r41, androidx.compose.runtime.Composer r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.u.a(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, long, long, oc.a, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final long a() {
        return f49499a;
    }
}

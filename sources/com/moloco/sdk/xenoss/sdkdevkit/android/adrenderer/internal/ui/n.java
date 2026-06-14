package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.o0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    public static final class a implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ oc.a f50871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f50872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f50873c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f50874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f50875f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.n$a$a, reason: collision with other inner class name */
        public static final class C0682a implements oc.q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ o0 f50876a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f50877b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TextStyle f50878c;

            public C0682a(o0 o0Var, long j10, TextStyle textStyle) {
                this.f50876a = o0Var;
                this.f50877b = j10;
                this.f50878c = textStyle;
            }

            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
            @Composable
            public final void a(RowScope TextButton, Composer composer, int i10) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                if ((i10 & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-291791758, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.CountdownButton.<anonymous>.<anonymous>.<anonymous> (CountdownButton.kt:84)");
                }
                TextKt.m1307TextfLXpl1I(((o0.c) this.f50876a).a(), null, 0L, this.f50877b, null, null, null, 0L, null, TextAlign.m3966boximpl(TextAlign.Companion.m3973getCentere0LSkKk()), 0L, 0, false, 1, null, this.f50878c, composer, 0, 3072, 24054);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return kotlin.m.f77947a;
            }
        }

        public a(oc.a aVar, boolean z10, long j10, long j11, long j12) {
            this.f50871a = aVar;
            this.f50872b = z10;
            this.f50873c = j10;
            this.f50874e = j11;
            this.f50875f = j12;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void a(o0 buttonPart, Composer composer, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(buttonPart, "buttonPart");
            if ((i10 & 6) == 0) {
                i11 = i10 | (composer.changed(buttonPart) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1264027403, i11, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.CountdownButton.<anonymous>.<anonymous> (CountdownButton.kt:56)");
            }
            TextStyle h62 = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getH6();
            if (buttonPart instanceof o0.a) {
                composer.startReplaceableGroup(1000154410);
                composer.endReplaceableGroup();
            } else if (buttonPart instanceof o0.b) {
                composer.startReplaceableGroup(1000496526);
                o0.b bVar = (o0.b) buttonPart;
                r.a(bVar.e(), this.f50871a, null, this.f50872b, bVar.c(), this.f50873c, this.f50874e, bVar.d(), bVar.b(), bVar.a(), composer, 0, 4);
                composer.endReplaceableGroup();
            } else {
                if (!(buttonPart instanceof o0.c)) {
                    composer.startReplaceableGroup(-1491758567);
                    composer.endReplaceableGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceableGroup(-1491726713);
                oc.a aVar = this.f50871a;
                boolean z10 = this.f50872b;
                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                long j10 = this.f50873c;
                ButtonKt.TextButton(aVar, null, z10, null, null, null, null, buttonDefaults.m987textButtonColorsRGew2ao(0L, j10, j10, composer, ButtonDefaults.$stable << 9, 1), null, ComposableLambdaKt.composableLambda(composer, -291791758, true, new C0682a(buttonPart, this.f50875f, h62)), composer, 805306368, 378);
                composer.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((o0) obj, (Composer) obj2, ((Number) obj3).intValue());
            return kotlin.m.f77947a;
        }
    }

    public static final kotlin.m a(o0 o0Var, Modifier modifier, oc.a aVar, boolean z10, long j10, long j11, long j12, com.moloco.sdk.internal.ortb.model.i iVar, int i10, int i11, Composer composer, int i12) {
        a(o0Var, modifier, aVar, z10, j10, j11, j12, iVar, composer, i10 | 1, i11);
        return kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0123  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(@org.jetbrains.annotations.NotNull final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.o0 r24, @org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r25, @org.jetbrains.annotations.NotNull final oc.a r26, final boolean r27, long r28, long r30, long r32, @org.jetbrains.annotations.Nullable final com.moloco.sdk.internal.ortb.model.i r34, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.n.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.o0, androidx.compose.ui.Modifier, oc.a, boolean, long, long, long, com.moloco.sdk.internal.ortb.model.i, androidx.compose.runtime.Composer, int, int):void");
    }
}

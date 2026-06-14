package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme;

import androidx.compose.material.Colors;
import androidx.compose.material.ColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.m;
import oc.p;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Colors f51047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Colors f51048b;

    static {
        long jF = a.f();
        long jF2 = a.f();
        Color.Companion companion = Color.Companion;
        f51047a = ColorsKt.m1049darkColors2qZNXz8$default(jF, jF2, companion.m1868getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4088, null);
        f51048b = ColorsKt.m1050lightColors2qZNXz8((4095 & 1) != 0 ? ColorKt.Color(4284612846L) : a.f(), (4095 & 2) != 0 ? ColorKt.Color(4281794739L) : a.f(), (4095 & 4) != 0 ? ColorKt.Color(4278442694L) : companion.m1868getWhite0d7_KjU(), (4095 & 8) != 0 ? ColorKt.Color(4278290310L) : 0L, (4095 & 16) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 32) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 64) != 0 ? ColorKt.Color(4289724448L) : 0L, (4095 & 128) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L, (4095 & 256) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 512) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 1024) != 0 ? Color.Companion.m1857getBlack0d7_KjU() : 0L, (4095 & 2048) != 0 ? Color.Companion.m1868getWhite0d7_KjU() : 0L);
    }

    public static final m a(boolean z10, p pVar, int i10, int i11, Composer composer, int i12) {
        a(z10, pVar, composer, i10 | 1, i11);
        return m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[0[0]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final boolean r8, @org.jetbrains.annotations.NotNull final oc.p r9, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r10, final int r11, final int r12) {
        /*
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 156854067(0x9596733, float:2.6168949E-33)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            r1 = r11 & 6
            if (r1 != 0) goto L1f
            r1 = r12 & 1
            if (r1 != 0) goto L1c
            boolean r1 = r10.changed(r8)
            if (r1 == 0) goto L1c
            r1 = 4
            goto L1d
        L1c:
            r1 = 2
        L1d:
            r1 = r1 | r11
            goto L20
        L1f:
            r1 = r11
        L20:
            r2 = r12 & 2
            if (r2 == 0) goto L27
            r1 = r1 | 48
            goto L37
        L27:
            r2 = r11 & 48
            if (r2 != 0) goto L37
            boolean r2 = r10.changed(r9)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L48
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L44
            goto L48
        L44:
            r10.skipToGroupEnd()
            goto L9e
        L48:
            r10.startDefaults()
            r2 = r11 & 1
            if (r2 == 0) goto L60
            boolean r2 = r10.getDefaultsInvalid()
            if (r2 == 0) goto L56
            goto L60
        L56:
            r10.skipToGroupEnd()
            r2 = r12 & 1
            if (r2 == 0) goto L6a
        L5d:
            r1 = r1 & (-15)
            goto L6a
        L60:
            r2 = r12 & 1
            if (r2 == 0) goto L6a
            r8 = 0
            boolean r8 = androidx.compose.foundation.DarkThemeKt.isSystemInDarkTheme(r10, r8)
            goto L5d
        L6a:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L79
            r2 = -1
            java.lang.String r3 = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.Theme (Theme.kt:31)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L79:
            if (r8 == 0) goto L7e
            androidx.compose.material.Colors r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c.f51047a
            goto L80
        L7e:
            androidx.compose.material.Colors r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c.f51048b
        L80:
            androidx.compose.material.Typography r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a()
            androidx.compose.material.Shapes r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.b.a()
            int r1 = r1 << 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r1 | 432(0x1b0, float:6.05E-43)
            r7 = 0
            r1 = r0
            r4 = r9
            r5 = r10
            androidx.compose.material.MaterialThemeKt.MaterialTheme(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9e:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lac
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.e r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.e
            r0.<init>()
            r10.updateScope(r0)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c.a(boolean, oc.p, androidx.compose.runtime.Composer, int, int):void");
    }
}

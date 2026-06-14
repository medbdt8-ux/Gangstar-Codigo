package androidx.compose.animation;

/* JADX INFO: loaded from: classes.dex */
public final class CrossfadeKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void Crossfade(final T r14, @org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r15, @org.jetbrains.annotations.Nullable androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r16, @org.jetbrains.annotations.NotNull final oc.q r17, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r18, final int r19, final int r20) {
        /*
            r1 = r14
            r10 = r17
            r11 = r19
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 523603005(0x1f358c3d, float:3.8444243E-20)
            r2 = r18
            androidx.compose.runtime.Composer r0 = r2.startRestartGroup(r0)
            r2 = r20 & 1
            r3 = 2
            r4 = 4
            if (r2 == 0) goto L1c
            r2 = r11 | 6
            goto L2c
        L1c:
            r2 = r11 & 14
            if (r2 != 0) goto L2b
            boolean r2 = r0.changed(r14)
            if (r2 == 0) goto L28
            r2 = r4
            goto L29
        L28:
            r2 = r3
        L29:
            r2 = r2 | r11
            goto L2c
        L2b:
            r2 = r11
        L2c:
            r5 = r20 & 2
            if (r5 == 0) goto L34
            r2 = r2 | 48
        L32:
            r6 = r15
            goto L45
        L34:
            r6 = r11 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto L32
            r6 = r15
            boolean r7 = r0.changed(r15)
            if (r7 == 0) goto L42
            r7 = 32
            goto L44
        L42:
            r7 = 16
        L44:
            r2 = r2 | r7
        L45:
            r7 = r20 & 4
            if (r7 == 0) goto L4b
            r2 = r2 | 128(0x80, float:1.8E-43)
        L4b:
            r8 = r20 & 8
            if (r8 == 0) goto L52
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L62
        L52:
            r8 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r8 != 0) goto L62
            boolean r8 = r0.changed(r10)
            if (r8 == 0) goto L5f
            r8 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r8 = 1024(0x400, float:1.435E-42)
        L61:
            r2 = r2 | r8
        L62:
            if (r7 != r4) goto L78
            r4 = r2 & 5851(0x16db, float:8.199E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r4 != r8) goto L78
            boolean r4 = r0.getSkipping()
            if (r4 != 0) goto L71
            goto L78
        L71:
            r0.skipToGroupEnd()
            r3 = r16
            r2 = r6
            goto Lab
        L78:
            if (r5 == 0) goto L7e
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            r12 = r4
            goto L7f
        L7e:
            r12 = r6
        L7f:
            r4 = 0
            if (r7 == 0) goto L8a
            r5 = 7
            r6 = 0
            androidx.compose.animation.core.TweenSpec r5 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r6, r6, r4, r5, r4)
            r13 = r5
            goto L8c
        L8a:
            r13 = r16
        L8c:
            r5 = r2 & 14
            androidx.compose.animation.core.Transition r3 = androidx.compose.animation.core.TransitionKt.updateTransition(r14, r4, r0, r5, r3)
            r4 = r2 & 112(0x70, float:1.57E-43)
            r4 = r4 | 512(0x200, float:7.17E-43)
            int r2 = r2 << 3
            r5 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r5
            r8 = r4 | r2
            r9 = 4
            r5 = 0
            r2 = r3
            r3 = r12
            r4 = r13
            r6 = r17
            r7 = r0
            Crossfade(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r12
            r3 = r13
        Lab:
            androidx.compose.runtime.ScopeUpdateScope r7 = r0.endRestartGroup()
            if (r7 != 0) goto Lb2
            goto Lc2
        Lb2:
            androidx.compose.animation.CrossfadeKt$Crossfade$1 r8 = new androidx.compose.animation.CrossfadeKt$Crossfade$1
            r0 = r8
            r1 = r14
            r4 = r17
            r5 = r19
            r6 = r20
            r0.<init>()
            r7.updateScope(r8)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Object, androidx.compose.ui.Modifier, androidx.compose.animation.core.FiniteAnimationSpec, oc.q, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0160  */
    @androidx.compose.runtime.Composable
    @androidx.compose.animation.ExperimentalAnimationApi
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[0[0]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void Crossfade(@org.jetbrains.annotations.NotNull final androidx.compose.animation.core.Transition<T> r18, @org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r19, @org.jetbrains.annotations.Nullable androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r20, @org.jetbrains.annotations.Nullable oc.l r21, @org.jetbrains.annotations.NotNull final oc.q r22, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.CrossfadeKt.Crossfade(androidx.compose.animation.core.Transition, androidx.compose.ui.Modifier, androidx.compose.animation.core.FiniteAnimationSpec, oc.l, oc.q, androidx.compose.runtime.Composer, int, int):void");
    }
}

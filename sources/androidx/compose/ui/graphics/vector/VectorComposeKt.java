package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.a;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class VectorComposeKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    @androidx.compose.ui.graphics.vector.VectorComposable
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Group(@org.jetbrains.annotations.Nullable java.lang.String r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r27, @org.jetbrains.annotations.NotNull final oc.p r28, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.VectorComposeKt.Group(java.lang.String, float, float, float, float, float, float, float, java.util.List, oc.p, androidx.compose.runtime.Composer, int, int):void");
    }

    @VectorComposable
    @Composable
    /* JADX INFO: renamed from: Path-9cdaXJ4, reason: not valid java name */
    public static final void m2430Path9cdaXJ4(@NotNull final List<? extends PathNode> pathData, int i10, @Nullable String str, @Nullable Brush brush, float f10, @Nullable Brush brush2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, @Nullable Composer composer, final int i13, final int i14, final int i15) {
        Intrinsics.checkNotNullParameter(pathData, "pathData");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1478270750);
        final int defaultFillType = (i15 & 2) != 0 ? VectorKt.getDefaultFillType() : i10;
        final String str2 = (i15 & 4) != 0 ? "" : str;
        final Brush brush3 = (i15 & 8) != 0 ? null : brush;
        float f17 = (i15 & 16) != 0 ? 1.0f : f10;
        Brush brush4 = (i15 & 32) != 0 ? null : brush2;
        float f18 = (i15 & 64) != 0 ? 1.0f : f11;
        float f19 = (i15 & 128) != 0 ? 0.0f : f12;
        int defaultStrokeLineCap = (i15 & 256) != 0 ? VectorKt.getDefaultStrokeLineCap() : i11;
        int defaultStrokeLineJoin = (i15 & 512) != 0 ? VectorKt.getDefaultStrokeLineJoin() : i12;
        float f20 = (i15 & 1024) != 0 ? 4.0f : f13;
        float f21 = (i15 & 2048) != 0 ? 0.0f : f14;
        float f22 = (i15 & 4096) != 0 ? 1.0f : f15;
        float f23 = (i15 & 8192) != 0 ? 0.0f : f16;
        final VectorComposeKt$Path$1 vectorComposeKt$Path$1 = new a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1
            @Override // oc.a
            @NotNull
            public final PathComponent invoke() {
                return new PathComponent();
            }
        };
        composerStartRestartGroup.startReplaceableGroup(1886828752);
        if (!(composerStartRestartGroup.getApplier() instanceof VectorApplier)) {
            ComposablesKt.invalidApplier();
        }
        composerStartRestartGroup.startNode();
        if (composerStartRestartGroup.getInserting()) {
            composerStartRestartGroup.createNode(new a() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path-9cdaXJ4$$inlined$ComposeNode$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.graphics.vector.PathComponent, java.lang.Object] */
                @Override // oc.a
                @NotNull
                public final PathComponent invoke() {
                    return vectorComposeKt$Path$1.invoke();
                }
            });
        } else {
            composerStartRestartGroup.useNode();
        }
        Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composerStartRestartGroup);
        Updater.m1387setimpl(composerM1380constructorimpl, str2, new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, (String) obj2);
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, @NotNull String it) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                Intrinsics.checkNotNullParameter(it, "it");
                set.setName(it);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, pathData, new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, (List<? extends PathNode>) obj2);
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, @NotNull List<? extends PathNode> it) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                Intrinsics.checkNotNullParameter(it, "it");
                set.setPathData(it);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, PathFillType.m2067boximpl(defaultFillType), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m2432invokepweu1eQ((PathComponent) obj, ((PathFillType) obj2).m2073unboximpl());
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke-pweu1eQ, reason: not valid java name */
            public final void m2432invokepweu1eQ(@NotNull PathComponent set, int i16) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.m2413setPathFillTypeoQ8Xj4U(i16);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, brush3, new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, (Brush) obj2);
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, @Nullable Brush brush5) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setFill(brush5);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f17), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setFillAlpha(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, brush4, new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, (Brush) obj2);
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, @Nullable Brush brush5) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setStroke(brush5);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f18), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setStrokeAlpha(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f19), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setStrokeLineWidth(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, StrokeJoin.m2138boximpl(defaultStrokeLineJoin), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m2433invokekLtJ_vA((PathComponent) obj, ((StrokeJoin) obj2).m2144unboximpl());
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke-kLtJ_vA, reason: not valid java name */
            public final void m2433invokekLtJ_vA(@NotNull PathComponent set, int i16) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.m2415setStrokeLineJoinWw9F2mQ(i16);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, StrokeCap.m2128boximpl(defaultStrokeLineCap), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m2431invokeCSYIeUk((PathComponent) obj, ((StrokeCap) obj2).m2134unboximpl());
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke-CSYIeUk, reason: not valid java name */
            public final void m2431invokeCSYIeUk(@NotNull PathComponent set, int i16) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.m2414setStrokeLineCapBeK7IIE(i16);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f20), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setStrokeLineMiter(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f21), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setTrimPathStart(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f22), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setTrimPathEnd(f24);
            }
        });
        Updater.m1387setimpl(composerM1380constructorimpl, Float.valueOf(f23), new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14
            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((PathComponent) obj, ((Number) obj2).floatValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull PathComponent set, float f24) {
                Intrinsics.checkNotNullParameter(set, "$this$set");
                set.setTrimPathOffset(f24);
            }
        });
        composerStartRestartGroup.endNode();
        composerStartRestartGroup.endReplaceableGroup();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final float f24 = f17;
        final Brush brush5 = brush4;
        final float f25 = f18;
        final float f26 = f19;
        final int i16 = defaultStrokeLineCap;
        final int i17 = defaultStrokeLineJoin;
        final float f27 = f20;
        final float f28 = f21;
        final float f29 = f22;
        final float f30 = f23;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i18) {
                VectorComposeKt.m2430Path9cdaXJ4(pathData, defaultFillType, str2, brush3, f24, brush5, f25, f26, i16, i17, f27, f28, f29, f30, composer2, i13 | 1, i14, i15);
            }
        });
    }
}

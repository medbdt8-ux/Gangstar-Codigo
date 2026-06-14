package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface PressGestureScope extends Density {

    public static final class DefaultImpls {
        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m334roundToPxR2X_6o(@NotNull PressGestureScope pressGestureScope, long j10) {
            return PressGestureScope.super.mo346roundToPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m335roundToPx0680j_4(@NotNull PressGestureScope pressGestureScope, float f10) {
            return PressGestureScope.super.mo347roundToPx0680j_4(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m336toDpGaN1DYA(@NotNull PressGestureScope pressGestureScope, long j10) {
            return PressGestureScope.super.mo348toDpGaN1DYA(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m337toDpu2uoSUM(@NotNull PressGestureScope pressGestureScope, float f10) {
            return PressGestureScope.super.mo349toDpu2uoSUM(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m339toDpSizekrfVVM(@NotNull PressGestureScope pressGestureScope, long j10) {
            return PressGestureScope.super.mo351toDpSizekrfVVM(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m340toPxR2X_6o(@NotNull PressGestureScope pressGestureScope, long j10) {
            return PressGestureScope.super.mo352toPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m341toPx0680j_4(@NotNull PressGestureScope pressGestureScope, float f10) {
            return PressGestureScope.super.mo353toPx0680j_4(f10);
        }

        @Stable
        @Deprecated
        @NotNull
        public static Rect toRect(@NotNull PressGestureScope pressGestureScope, @NotNull DpRect receiver) {
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            return PressGestureScope.super.toRect(receiver);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m342toSizeXkaWNTQ(@NotNull PressGestureScope pressGestureScope, long j10) {
            return PressGestureScope.super.mo354toSizeXkaWNTQ(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m343toSp0xMU5do(@NotNull PressGestureScope pressGestureScope, float f10) {
            return PressGestureScope.super.mo355toSp0xMU5do(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m344toSpkPz2Gy4(@NotNull PressGestureScope pressGestureScope, float f10) {
            return PressGestureScope.super.mo356toSpkPz2Gy4(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m338toDpu2uoSUM(@NotNull PressGestureScope pressGestureScope, int i10) {
            return PressGestureScope.super.mo350toDpu2uoSUM(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m345toSpkPz2Gy4(@NotNull PressGestureScope pressGestureScope, int i10) {
            return PressGestureScope.super.mo357toSpkPz2Gy4(i10);
        }
    }

    @Nullable
    Object awaitRelease(@NotNull c<? super m> cVar);

    @Nullable
    Object tryAwaitRelease(@NotNull c<? super Boolean> cVar);
}

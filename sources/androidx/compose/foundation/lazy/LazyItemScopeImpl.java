package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyItemScopeImpl implements LazyItemScope {

    @NotNull
    private final MutableState maxHeight$delegate;

    @NotNull
    private final MutableState maxWidth$delegate;

    public LazyItemScopeImpl() {
        Dp.Companion companion = Dp.Companion;
        this.maxWidth$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m4063boximpl(companion.m4085getUnspecifiedD9Ej5fM()), null, 2, null);
        this.maxHeight$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m4063boximpl(companion.m4085getUnspecifiedD9Ej5fM()), null, 2, null);
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    @ExperimentalFoundationApi
    @NotNull
    public Modifier animateItemPlacement(@NotNull Modifier modifier, @NotNull final FiniteAnimationSpec<IntOffset> animationSpec) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        return modifier.then(new AnimateItemPlacementModifier(animationSpec, InspectableValueKt.isDebugInspectorInfoEnabled() ? new l() { // from class: androidx.compose.foundation.lazy.LazyItemScopeImpl$animateItemPlacement$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InspectorInfo) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull InspectorInfo inspectorInfo) {
                Intrinsics.checkNotNullParameter(inspectorInfo, "$this$null");
                inspectorInfo.setName("animateItemPlacement");
                inspectorInfo.setValue(animationSpec);
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    @NotNull
    public Modifier fillParentMaxHeight(@NotNull Modifier modifier, float f10) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return SizeKt.m485height3ABfNKs(modifier, Dp.m4065constructorimpl(m561getMaxHeightD9Ej5fM() * f10));
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    @NotNull
    public Modifier fillParentMaxSize(@NotNull Modifier modifier, float f10) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return SizeKt.m501sizeVpY3zN4(modifier, Dp.m4065constructorimpl(m562getMaxWidthD9Ej5fM() * f10), Dp.m4065constructorimpl(m561getMaxHeightD9Ej5fM() * f10));
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    @NotNull
    public Modifier fillParentMaxWidth(@NotNull Modifier modifier, float f10) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return SizeKt.m504width3ABfNKs(modifier, Dp.m4065constructorimpl(m562getMaxWidthD9Ej5fM() * f10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    public final float m561getMaxHeightD9Ej5fM() {
        return ((Dp) this.maxHeight$delegate.getValue()).m4079unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m562getMaxWidthD9Ej5fM() {
        return ((Dp) this.maxWidth$delegate.getValue()).m4079unboximpl();
    }

    /* JADX INFO: renamed from: setMaxHeight-0680j_4, reason: not valid java name */
    public final void m563setMaxHeight0680j_4(float f10) {
        this.maxHeight$delegate.setValue(Dp.m4063boximpl(f10));
    }

    /* JADX INFO: renamed from: setMaxWidth-0680j_4, reason: not valid java name */
    public final void m564setMaxWidth0680j_4(float f10) {
        this.maxWidth$delegate.setValue(Dp.m4063boximpl(f10));
    }
}

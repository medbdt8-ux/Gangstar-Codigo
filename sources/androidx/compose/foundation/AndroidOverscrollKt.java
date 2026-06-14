package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidOverscrollKt {

    @NotNull
    private static final AndroidOverscrollKt$NoOpOverscrollEffect$1 NoOpOverscrollEffect = new OverscrollEffect() { // from class: androidx.compose.foundation.AndroidOverscrollKt$NoOpOverscrollEffect$1
        private boolean isEnabled;

        @Override // androidx.compose.foundation.OverscrollEffect
        @Nullable
        /* JADX INFO: renamed from: consumePostFling-sF-c-tU */
        public Object mo194consumePostFlingsFctU(long j10, @NotNull c<? super m> cVar) {
            return m.f77947a;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        /* JADX INFO: renamed from: consumePostScroll-l7mfB5k */
        public void mo195consumePostScrolll7mfB5k(long j10, long j11, @Nullable Offset offset, int i10) {
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        @Nullable
        /* JADX INFO: renamed from: consumePreFling-QWom1Mo */
        public Object mo196consumePreFlingQWom1Mo(long j10, @NotNull c<? super Velocity> cVar) {
            return Velocity.m4281boximpl(Velocity.Companion.m4301getZero9UxMQ8M());
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        /* JADX INFO: renamed from: consumePreScroll-A0NYTsA */
        public long mo197consumePreScrollA0NYTsA(long j10, @Nullable Offset offset, int i10) {
            return Offset.Companion.m1611getZeroF1C5BW0();
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        @NotNull
        public Modifier getEffectModifier() {
            return Modifier.Companion;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public boolean isEnabled() {
            return this.isEnabled;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public boolean isInProgress() {
            return false;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public void setEnabled(boolean z10) {
            this.isEnabled = z10;
        }
    };

    @NotNull
    private static final Modifier StretchOverscrollNonClippingLayer;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.foundation.AndroidOverscrollKt$NoOpOverscrollEffect$1] */
    static {
        StretchOverscrollNonClippingLayer = Build.VERSION.SDK_INT >= 31 ? LayoutModifierKt.layout(LayoutModifierKt.layout(Modifier.Companion, new q() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$1
            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m199invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m4027unboximpl());
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final MeasureResult m199invoke3p2s80s(@NotNull MeasureScope layout, @NotNull Measurable measurable, long j10) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Intrinsics.checkNotNullParameter(measurable, "measurable");
                final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(j10);
                final int iMo347roundToPx0680j_4 = layout.mo347roundToPx0680j_4(Dp.m4065constructorimpl(ClipScrollableContainerKt.getMaxSupportedElevation() * 2));
                return MeasureScope.layout$default(layout, placeableMo3327measureBRTryo0.getMeasuredWidth() - iMo347roundToPx0680j_4, placeableMo3327measureBRTryo0.getMeasuredHeight() - iMo347roundToPx0680j_4, null, new l() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Placeable.PlacementScope) obj);
                        return m.f77947a;
                    }

                    public final void invoke(@NotNull Placeable.PlacementScope layout2) {
                        Intrinsics.checkNotNullParameter(layout2, "$this$layout");
                        Placeable placeable = placeableMo3327measureBRTryo0;
                        Placeable.PlacementScope.placeWithLayer$default(layout2, placeable, ((-iMo347roundToPx0680j_4) / 2) - ((placeable.getWidth() - placeableMo3327measureBRTryo0.getMeasuredWidth()) / 2), ((-iMo347roundToPx0680j_4) / 2) - ((placeableMo3327measureBRTryo0.getHeight() - placeableMo3327measureBRTryo0.getMeasuredHeight()) / 2), 0.0f, null, 12, null);
                    }
                }, 4, null);
            }
        }), new q() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2
            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m200invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m4027unboximpl());
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final MeasureResult m200invoke3p2s80s(@NotNull MeasureScope layout, @NotNull Measurable measurable, long j10) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Intrinsics.checkNotNullParameter(measurable, "measurable");
                final Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(j10);
                final int iMo347roundToPx0680j_4 = layout.mo347roundToPx0680j_4(Dp.m4065constructorimpl(ClipScrollableContainerKt.getMaxSupportedElevation() * 2));
                return MeasureScope.layout$default(layout, placeableMo3327measureBRTryo0.getWidth() + iMo347roundToPx0680j_4, placeableMo3327measureBRTryo0.getHeight() + iMo347roundToPx0680j_4, null, new l() { // from class: androidx.compose.foundation.AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Placeable.PlacementScope) obj);
                        return m.f77947a;
                    }

                    public final void invoke(@NotNull Placeable.PlacementScope layout2) {
                        Intrinsics.checkNotNullParameter(layout2, "$this$layout");
                        Placeable placeable = placeableMo3327measureBRTryo0;
                        int i10 = iMo347roundToPx0680j_4;
                        Placeable.PlacementScope.place$default(layout2, placeable, i10 / 2, i10 / 2, 0.0f, 4, null);
                    }
                }, 4, null);
            }
        }) : Modifier.Companion;
    }

    private static /* synthetic */ void getNoOpOverscrollEffect$annotations() {
    }

    @Composable
    @NotNull
    public static final OverscrollEffect rememberOverscrollEffect(@Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-81138291);
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) composer.consume(OverscrollConfigurationKt.getLocalOverscrollConfiguration());
        composer.startReplaceableGroup(511388516);
        boolean zChanged = composer.changed(context) | composer.changed(overscrollConfiguration);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = overscrollConfiguration != null ? new AndroidEdgeEffectOverscrollEffect(context, overscrollConfiguration) : NoOpOverscrollEffect;
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        OverscrollEffect overscrollEffect = (OverscrollEffect) objRememberedValue;
        composer.endReplaceableGroup();
        return overscrollEffect;
    }
}

package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import jc.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
public final class DrawerState {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final SwipeableState<DrawerValue> swipeableState;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final Saver<DrawerState, DrawerValue> Saver(@NotNull final oc.l confirmStateChange) {
            Intrinsics.checkNotNullParameter(confirmStateChange, "confirmStateChange");
            return SaverKt.Saver(new p() { // from class: androidx.compose.material.DrawerState$Companion$Saver$1
                @Override // oc.p
                @Nullable
                public final DrawerValue invoke(@NotNull SaverScope Saver, @NotNull DrawerState it) {
                    Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getCurrentValue();
                }
            }, new oc.l() { // from class: androidx.compose.material.DrawerState$Companion$Saver$2
                {
                    super(1);
                }

                @Override // oc.l
                @Nullable
                public final DrawerState invoke(@NotNull DrawerValue it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new DrawerState(it, confirmStateChange);
                }
            });
        }

        private Companion() {
        }
    }

    public DrawerState(@NotNull DrawerValue initialValue, @NotNull oc.l confirmStateChange) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(confirmStateChange, "confirmStateChange");
        this.swipeableState = new SwipeableState<>(initialValue, DrawerKt.AnimationSpec, confirmStateChange);
    }

    @ExperimentalMaterialApi
    public static /* synthetic */ void getOffset$annotations() {
    }

    @ExperimentalMaterialApi
    public static /* synthetic */ void getTargetValue$annotations() {
    }

    @ExperimentalMaterialApi
    @Nullable
    public final Object animateTo(@NotNull DrawerValue drawerValue, @NotNull AnimationSpec<Float> animationSpec, @NotNull c<? super m> cVar) {
        Object objAnimateTo = this.swipeableState.animateTo(drawerValue, animationSpec, cVar);
        return objAnimateTo == a.getCOROUTINE_SUSPENDED() ? objAnimateTo : m.f77947a;
    }

    @Nullable
    public final Object close(@NotNull c<? super m> cVar) {
        Object objAnimateTo = animateTo(DrawerValue.Closed, DrawerKt.AnimationSpec, cVar);
        return objAnimateTo == a.getCOROUTINE_SUSPENDED() ? objAnimateTo : m.f77947a;
    }

    @NotNull
    public final DrawerValue getCurrentValue() {
        return this.swipeableState.getCurrentValue();
    }

    @ExperimentalMaterialApi
    @NotNull
    public final State<Float> getOffset() {
        return this.swipeableState.getOffset();
    }

    @NotNull
    public final SwipeableState<DrawerValue> getSwipeableState$material_release() {
        return this.swipeableState;
    }

    @ExperimentalMaterialApi
    @NotNull
    public final DrawerValue getTargetValue() {
        return this.swipeableState.getTargetValue();
    }

    public final boolean isAnimationRunning() {
        return this.swipeableState.isAnimationRunning();
    }

    public final boolean isClosed() {
        return getCurrentValue() == DrawerValue.Closed;
    }

    public final boolean isOpen() {
        return getCurrentValue() == DrawerValue.Open;
    }

    @Nullable
    public final Object open(@NotNull c<? super m> cVar) {
        Object objAnimateTo = animateTo(DrawerValue.Open, DrawerKt.AnimationSpec, cVar);
        return objAnimateTo == a.getCOROUTINE_SUSPENDED() ? objAnimateTo : m.f77947a;
    }

    @ExperimentalMaterialApi
    @Nullable
    public final Object snapTo(@NotNull DrawerValue drawerValue, @NotNull c<? super m> cVar) {
        Object objSnapTo = this.swipeableState.snapTo(drawerValue, cVar);
        return objSnapTo == a.getCOROUTINE_SUSPENDED() ? objSnapTo : m.f77947a;
    }

    public /* synthetic */ DrawerState(DrawerValue drawerValue, oc.l lVar, int i10, l lVar2) {
        this(drawerValue, (i10 & 2) != 0 ? new oc.l() { // from class: androidx.compose.material.DrawerState.1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull DrawerValue it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.TRUE;
            }
        } : lVar);
    }
}

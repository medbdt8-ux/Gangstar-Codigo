package androidx.compose.foundation.gestures;

import androidx.compose.foundation.FocusedBoundsKt;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.foundation.relocation.BringIntoViewResponderKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import jc.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class ContentInViewModifier implements BringIntoViewResponder, OnRemeasuredModifier, OnPlacedModifier {

    @Nullable
    private LayoutCoordinates coordinates;

    @Nullable
    private LayoutCoordinates focusedChild;

    @NotNull
    private final Modifier modifier;

    @Nullable
    private IntSize oldSize;

    @NotNull
    private final Orientation orientation;
    private final boolean reverseDirection;

    @NotNull
    private final s scope;

    @NotNull
    private final ScrollableState scrollableState;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            iArr[Orientation.Vertical.ordinal()] = 1;
            iArr[Orientation.Horizontal.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ContentInViewModifier(@NotNull s scope, @NotNull Orientation orientation, @NotNull ScrollableState scrollableState, boolean z10) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(scrollableState, "scrollableState");
        this.scope = scope;
        this.orientation = orientation;
        this.scrollableState = scrollableState;
        this.reverseDirection = z10;
        this.modifier = BringIntoViewResponderKt.bringIntoViewResponder(FocusedBoundsKt.onFocusedBoundsChanged(this, new l() { // from class: androidx.compose.foundation.gestures.ContentInViewModifier$modifier$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LayoutCoordinates) obj);
                return m.f77947a;
            }

            public final void invoke(@Nullable LayoutCoordinates layoutCoordinates) {
                this.this$0.focusedChild = layoutCoordinates;
            }
        }), this);
    }

    /* JADX INFO: renamed from: computeDestination-O0kMr_c, reason: not valid java name */
    private final Rect m276computeDestinationO0kMr_c(Rect rect, long j10) {
        long jM4235toSizeozmzZPI = IntSizeKt.m4235toSizeozmzZPI(j10);
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            return rect.translate(0.0f, relocationDistance(rect.getTop(), rect.getBottom(), Size.m1661getHeightimpl(jM4235toSizeozmzZPI)));
        }
        if (i10 == 2) {
            return rect.translate(relocationDistance(rect.getLeft(), rect.getRight(), Size.m1664getWidthimpl(jM4235toSizeozmzZPI)), 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: onSizeChanged-O0kMr_c, reason: not valid java name */
    private final void m277onSizeChangedO0kMr_c(LayoutCoordinates layoutCoordinates, long j10) {
        Rect rectLocalBoundingBoxOf;
        if (this.orientation == Orientation.Horizontal) {
            if (IntSize.m4225getWidthimpl(layoutCoordinates.mo3329getSizeYbymL2g()) >= IntSize.m4225getWidthimpl(j10)) {
                return;
            }
        } else if (IntSize.m4224getHeightimpl(layoutCoordinates.mo3329getSizeYbymL2g()) >= IntSize.m4224getHeightimpl(j10)) {
            return;
        }
        LayoutCoordinates layoutCoordinates2 = this.focusedChild;
        if (layoutCoordinates2 == null || (rectLocalBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false)) == null) {
            return;
        }
        Rect rectM1635Recttz77jQw = RectKt.m1635Recttz77jQw(Offset.Companion.m1611getZeroF1C5BW0(), IntSizeKt.m4235toSizeozmzZPI(j10));
        Rect rectM276computeDestinationO0kMr_c = m276computeDestinationO0kMr_c(rectLocalBoundingBoxOf, layoutCoordinates.mo3329getSizeYbymL2g());
        boolean zOverlaps = rectM1635Recttz77jQw.overlaps(rectLocalBoundingBoxOf);
        boolean zAreEqual = Intrinsics.areEqual(rectM276computeDestinationO0kMr_c, rectLocalBoundingBoxOf);
        if (!zOverlaps || zAreEqual) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ContentInViewModifier$onSizeChanged$1(this, rectLocalBoundingBoxOf, rectM276computeDestinationO0kMr_c, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object performBringIntoView(Rect rect, Rect rect2, c<? super m> cVar) {
        float top;
        float top2;
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            top = rect.getTop();
            top2 = rect2.getTop();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            top = rect.getLeft();
            top2 = rect2.getLeft();
        }
        float f10 = top - top2;
        if (this.reverseDirection) {
            f10 = -f10;
        }
        Object objAnimateScrollBy$default = ScrollExtensionsKt.animateScrollBy$default(this.scrollableState, f10, null, cVar, 2, null);
        return objAnimateScrollBy$default == a.getCOROUTINE_SUSPENDED() ? objAnimateScrollBy$default : m.f77947a;
    }

    private final float relocationDistance(float f10, float f11, float f12) {
        if ((f10 >= 0.0f && f11 <= f12) || (f10 < 0.0f && f11 > f12)) {
            return 0.0f;
        }
        float f13 = f11 - f12;
        return Math.abs(f10) < Math.abs(f13) ? f10 : f13;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    @Nullable
    public Object bringChildIntoView(@NotNull Rect rect, @NotNull c<? super m> cVar) {
        Object objPerformBringIntoView = performBringIntoView(rect, calculateRectForParent(rect), cVar);
        return objPerformBringIntoView == a.getCOROUTINE_SUSPENDED() ? objPerformBringIntoView : m.f77947a;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    @NotNull
    public Rect calculateRectForParent(@NotNull Rect localRect) {
        Intrinsics.checkNotNullParameter(localRect, "localRect");
        IntSize intSize = this.oldSize;
        if (intSize != null) {
            return m276computeDestinationO0kMr_c(localRect, intSize.m4229unboximpl());
        }
        throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
    }

    @NotNull
    public final Modifier getModifier() {
        return this.modifier;
    }

    @Override // androidx.compose.ui.layout.OnPlacedModifier
    public void onPlaced(@NotNull LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        this.coordinates = coordinates;
    }

    @Override // androidx.compose.ui.layout.OnRemeasuredModifier
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public void mo278onRemeasuredozmzZPI(long j10) {
        LayoutCoordinates layoutCoordinates = this.coordinates;
        IntSize intSize = this.oldSize;
        if (intSize != null && !IntSize.m4223equalsimpl0(intSize.m4229unboximpl(), j10) && layoutCoordinates != null && layoutCoordinates.isAttached()) {
            m277onSizeChangedO0kMr_c(layoutCoordinates, intSize.m4229unboximpl());
        }
        this.oldSize = IntSize.m4217boximpl(j10);
    }
}

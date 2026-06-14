package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class Placeable implements Measured {
    public static final int $stable = 8;
    private int height;
    private long measuredSize = IntSizeKt.IntSize(0, 0);
    private long measurementConstraints = PlaceableKt.DefaultConstraints;
    private int width;

    @StabilityInferred(parameters = 0)
    public static abstract class PlacementScope {
        public static final int $stable = 0;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static LayoutDirection parentLayoutDirection = LayoutDirection.Ltr;
        private static int parentWidth;

        public static final class Companion extends PlacementScope {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            public final void executeWithRtlMirroringValues(int i10, @NotNull LayoutDirection parentLayoutDirection, @NotNull oc.l block) {
                Intrinsics.checkNotNullParameter(parentLayoutDirection, "parentLayoutDirection");
                Intrinsics.checkNotNullParameter(block, "block");
                Companion companion = PlacementScope.Companion;
                int parentWidth = companion.getParentWidth();
                LayoutDirection parentLayoutDirection2 = companion.getParentLayoutDirection();
                PlacementScope.parentWidth = i10;
                PlacementScope.parentLayoutDirection = parentLayoutDirection;
                block.invoke(this);
                PlacementScope.parentWidth = parentWidth;
                PlacementScope.parentLayoutDirection = parentLayoutDirection2;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.compose.ui.layout.Placeable.PlacementScope
            @NotNull
            public LayoutDirection getParentLayoutDirection() {
                return PlacementScope.parentLayoutDirection;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.compose.ui.layout.Placeable.PlacementScope
            public int getParentWidth() {
                return PlacementScope.parentWidth;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void place$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            placementScope.place(placeable, i10, i11, f10);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m3369place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            placementScope.m3373place70tqf50(placeable, j10, f10);
        }

        public static /* synthetic */ void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            placementScope.placeRelative(placeable, i10, i11, f10);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m3370placeRelative70tqf50$default(PlacementScope placementScope, Placeable placeable, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            placementScope.m3376placeRelative70tqf50(placeable, j10, f10);
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f10, oc.l lVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                lVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeRelativeWithLayer(placeable, i10, i11, f11, lVar);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3371placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, float f10, oc.l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                lVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m3377placeRelativeWithLayeraW9wM(placeable, j10, f11, lVar);
        }

        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i10, int i11, float f10, oc.l lVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i12 & 8) != 0) {
                lVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeWithLayer(placeable, i10, i11, f11, lVar);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m3372placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j10, float f10, oc.l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            float f11 = f10;
            if ((i10 & 4) != 0) {
                lVar = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m3378placeWithLayeraW9wM(placeable, j10, f11, lVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        public abstract LayoutDirection getParentLayoutDirection();

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int getParentWidth();

        public final void place(@NotNull Placeable placeable, int i10, int i11, float f10) {
            Intrinsics.checkNotNullParameter(placeable, "<this>");
            long jIntOffset = IntOffsetKt.IntOffset(i10, i11);
            long jM3364getApparentToRealOffsetnOccac = placeable.m3364getApparentToRealOffsetnOccac();
            placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public final void m3373place70tqf50(@NotNull Placeable place, long j10, float f10) {
            Intrinsics.checkNotNullParameter(place, "$this$place");
            long jM3364getApparentToRealOffsetnOccac = place.m3364getApparentToRealOffsetnOccac();
            place.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, null);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui_release, reason: not valid java name */
        public final void m3374placeApparentToRealOffsetaW9wM$ui_release(@NotNull Placeable placeApparentToRealOffset, long j10, float f10, @Nullable oc.l lVar) {
            Intrinsics.checkNotNullParameter(placeApparentToRealOffset, "$this$placeApparentToRealOffset");
            long jM3364getApparentToRealOffsetnOccac = placeApparentToRealOffset.m3364getApparentToRealOffsetnOccac();
            placeApparentToRealOffset.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, lVar);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui_release, reason: not valid java name */
        public final void m3375placeAutoMirroredaW9wM$ui_release(@NotNull Placeable placeAutoMirrored, long j10, float f10, @Nullable oc.l lVar) {
            Intrinsics.checkNotNullParameter(placeAutoMirrored, "$this$placeAutoMirrored");
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long jM3364getApparentToRealOffsetnOccac = placeAutoMirrored.m3364getApparentToRealOffsetnOccac();
                placeAutoMirrored.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, lVar);
            } else {
                long jIntOffset = IntOffsetKt.IntOffset((getParentWidth() - IntSize.m4225getWidthimpl(placeAutoMirrored.measuredSize)) - IntOffset.m4183getXimpl(j10), IntOffset.m4184getYimpl(j10));
                long jM3364getApparentToRealOffsetnOccac2 = placeAutoMirrored.m3364getApparentToRealOffsetnOccac();
                placeAutoMirrored.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac2), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac2)), f10, lVar);
            }
        }

        public final void placeRelative(@NotNull Placeable placeable, int i10, int i11, float f10) {
            Intrinsics.checkNotNullParameter(placeable, "<this>");
            long jIntOffset = IntOffsetKt.IntOffset(i10, i11);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long jM3364getApparentToRealOffsetnOccac = placeable.m3364getApparentToRealOffsetnOccac();
                placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, null);
            } else {
                long jIntOffset2 = IntOffsetKt.IntOffset((getParentWidth() - IntSize.m4225getWidthimpl(placeable.measuredSize)) - IntOffset.m4183getXimpl(jIntOffset), IntOffset.m4184getYimpl(jIntOffset));
                long jM3364getApparentToRealOffsetnOccac2 = placeable.m3364getApparentToRealOffsetnOccac();
                placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset2) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac2), IntOffset.m4184getYimpl(jIntOffset2) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac2)), f10, null);
            }
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m3376placeRelative70tqf50(@NotNull Placeable placeRelative, long j10, float f10) {
            Intrinsics.checkNotNullParameter(placeRelative, "$this$placeRelative");
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long jM3364getApparentToRealOffsetnOccac = placeRelative.m3364getApparentToRealOffsetnOccac();
                placeRelative.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, null);
            } else {
                long jIntOffset = IntOffsetKt.IntOffset((getParentWidth() - IntSize.m4225getWidthimpl(placeRelative.measuredSize)) - IntOffset.m4183getXimpl(j10), IntOffset.m4184getYimpl(j10));
                long jM3364getApparentToRealOffsetnOccac2 = placeRelative.m3364getApparentToRealOffsetnOccac();
                placeRelative.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac2), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac2)), f10, null);
            }
        }

        public final void placeRelativeWithLayer(@NotNull Placeable placeable, int i10, int i11, float f10, @NotNull oc.l layerBlock) {
            Intrinsics.checkNotNullParameter(placeable, "<this>");
            Intrinsics.checkNotNullParameter(layerBlock, "layerBlock");
            long jIntOffset = IntOffsetKt.IntOffset(i10, i11);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long jM3364getApparentToRealOffsetnOccac = placeable.m3364getApparentToRealOffsetnOccac();
                placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, layerBlock);
            } else {
                long jIntOffset2 = IntOffsetKt.IntOffset((getParentWidth() - IntSize.m4225getWidthimpl(placeable.measuredSize)) - IntOffset.m4183getXimpl(jIntOffset), IntOffset.m4184getYimpl(jIntOffset));
                long jM3364getApparentToRealOffsetnOccac2 = placeable.m3364getApparentToRealOffsetnOccac();
                placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset2) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac2), IntOffset.m4184getYimpl(jIntOffset2) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac2)), f10, layerBlock);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3377placeRelativeWithLayeraW9wM(@NotNull Placeable placeRelativeWithLayer, long j10, float f10, @NotNull oc.l layerBlock) {
            Intrinsics.checkNotNullParameter(placeRelativeWithLayer, "$this$placeRelativeWithLayer");
            Intrinsics.checkNotNullParameter(layerBlock, "layerBlock");
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                long jM3364getApparentToRealOffsetnOccac = placeRelativeWithLayer.m3364getApparentToRealOffsetnOccac();
                placeRelativeWithLayer.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, layerBlock);
            } else {
                long jIntOffset = IntOffsetKt.IntOffset((getParentWidth() - IntSize.m4225getWidthimpl(placeRelativeWithLayer.measuredSize)) - IntOffset.m4183getXimpl(j10), IntOffset.m4184getYimpl(j10));
                long jM3364getApparentToRealOffsetnOccac2 = placeRelativeWithLayer.m3364getApparentToRealOffsetnOccac();
                placeRelativeWithLayer.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac2), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac2)), f10, layerBlock);
            }
        }

        public final void placeWithLayer(@NotNull Placeable placeable, int i10, int i11, float f10, @NotNull oc.l layerBlock) {
            Intrinsics.checkNotNullParameter(placeable, "<this>");
            Intrinsics.checkNotNullParameter(layerBlock, "layerBlock");
            long jIntOffset = IntOffsetKt.IntOffset(i10, i11);
            long jM3364getApparentToRealOffsetnOccac = placeable.m3364getApparentToRealOffsetnOccac();
            placeable.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jIntOffset) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(jIntOffset) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, layerBlock);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m3378placeWithLayeraW9wM(@NotNull Placeable placeWithLayer, long j10, float f10, @NotNull oc.l layerBlock) {
            Intrinsics.checkNotNullParameter(placeWithLayer, "$this$placeWithLayer");
            Intrinsics.checkNotNullParameter(layerBlock, "layerBlock");
            long jM3364getApparentToRealOffsetnOccac = placeWithLayer.m3364getApparentToRealOffsetnOccac();
            placeWithLayer.mo3328placeAtf8xVGno(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(j10) + IntOffset.m4183getXimpl(jM3364getApparentToRealOffsetnOccac), IntOffset.m4184getYimpl(j10) + IntOffset.m4184getYimpl(jM3364getApparentToRealOffsetnOccac)), f10, layerBlock);
        }
    }

    private final void recalculateWidthAndHeight() {
        this.width = m.coerceIn(IntSize.m4225getWidthimpl(this.measuredSize), Constraints.m4023getMinWidthimpl(this.measurementConstraints), Constraints.m4021getMaxWidthimpl(this.measurementConstraints));
        this.height = m.coerceIn(IntSize.m4224getHeightimpl(this.measuredSize), Constraints.m4022getMinHeightimpl(this.measurementConstraints), Constraints.m4020getMaxHeightimpl(this.measurementConstraints));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name */
    public final long m3364getApparentToRealOffsetnOccac() {
        return IntOffsetKt.IntOffset((this.width - IntSize.m4225getWidthimpl(this.measuredSize)) / 2, (this.height - IntSize.m4224getHeightimpl(this.measuredSize)) / 2);
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredHeight() {
        return IntSize.m4224getHeightimpl(this.measuredSize);
    }

    /* JADX INFO: renamed from: getMeasuredSize-YbymL2g, reason: not valid java name */
    protected final long m3365getMeasuredSizeYbymL2g() {
        return this.measuredSize;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredWidth() {
        return IntSize.m4225getWidthimpl(this.measuredSize);
    }

    /* JADX INFO: renamed from: getMeasurementConstraints-msEJaDk, reason: not valid java name */
    protected final long m3366getMeasurementConstraintsmsEJaDk() {
        return this.measurementConstraints;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo3328placeAtf8xVGno(long j10, float f10, @Nullable oc.l lVar);

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    protected final void m3367setMeasuredSizeozmzZPI(long j10) {
        if (IntSize.m4223equalsimpl0(this.measuredSize, j10)) {
            return;
        }
        this.measuredSize = j10;
        recalculateWidthAndHeight();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    protected final void m3368setMeasurementConstraintsBRTryo0(long j10) {
        if (Constraints.m4014equalsimpl0(this.measurementConstraints, j10)) {
            return;
        }
        this.measurementConstraints = j10;
        recalculateWidthAndHeight();
    }
}

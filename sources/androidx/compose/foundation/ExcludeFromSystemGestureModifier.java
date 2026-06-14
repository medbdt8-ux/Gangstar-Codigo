package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(30)
final class ExcludeFromSystemGestureModifier implements OnGloballyPositionedModifier {

    @Nullable
    private final l exclusion;

    @Nullable
    private Rect rect;

    @NotNull
    private final View view;

    public ExcludeFromSystemGestureModifier(@NotNull View view, @Nullable l lVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.exclusion = lVar;
    }

    private final Rect calcBounds(LayoutCoordinates layoutCoordinates, androidx.compose.ui.geometry.Rect rect) {
        LayoutCoordinates layoutCoordinatesFindRoot = findRoot(layoutCoordinates);
        long jMo3330localPositionOfR5De75A = layoutCoordinatesFindRoot.mo3330localPositionOfR5De75A(layoutCoordinates, rect.m1630getTopLeftF1C5BW0());
        long jMo3330localPositionOfR5De75A2 = layoutCoordinatesFindRoot.mo3330localPositionOfR5De75A(layoutCoordinates, rect.m1631getTopRightF1C5BW0());
        long jMo3330localPositionOfR5De75A3 = layoutCoordinatesFindRoot.mo3330localPositionOfR5De75A(layoutCoordinates, rect.m1623getBottomLeftF1C5BW0());
        long jMo3330localPositionOfR5De75A4 = layoutCoordinatesFindRoot.mo3330localPositionOfR5De75A(layoutCoordinates, rect.m1624getBottomRightF1C5BW0());
        return new Rect(kotlin.math.b.roundToInt(kotlin.comparisons.a.minOf(Offset.m1595getXimpl(jMo3330localPositionOfR5De75A), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A2), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A3), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A4))), kotlin.math.b.roundToInt(kotlin.comparisons.a.minOf(Offset.m1596getYimpl(jMo3330localPositionOfR5De75A), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A2), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A3), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A4))), kotlin.math.b.roundToInt(kotlin.comparisons.a.maxOf(Offset.m1595getXimpl(jMo3330localPositionOfR5De75A), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A2), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A3), Offset.m1595getXimpl(jMo3330localPositionOfR5De75A4))), kotlin.math.b.roundToInt(kotlin.comparisons.a.maxOf(Offset.m1596getYimpl(jMo3330localPositionOfR5De75A), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A2), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A3), Offset.m1596getYimpl(jMo3330localPositionOfR5De75A4))));
    }

    private final LayoutCoordinates findRoot(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        while (true) {
            LayoutCoordinates layoutCoordinates2 = parentLayoutCoordinates;
            LayoutCoordinates layoutCoordinates3 = layoutCoordinates;
            layoutCoordinates = layoutCoordinates2;
            if (layoutCoordinates == null) {
                return layoutCoordinates3;
            }
            parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
        }
    }

    @Nullable
    public final l getExclusion() {
        return this.exclusion;
    }

    @Nullable
    public final Rect getRect() {
        return this.rect;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    @Override // androidx.compose.ui.layout.OnGloballyPositionedModifier
    public void onGloballyPositioned(@NotNull LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        l lVar = this.exclusion;
        replaceRect(lVar == null ? RectHelper_androidKt.toAndroidRect(LayoutCoordinatesKt.boundsInRoot(coordinates)) : calcBounds(coordinates, (androidx.compose.ui.geometry.Rect) lVar.invoke(coordinates)));
    }

    public final void removeRect() {
        replaceRect(null);
    }

    public final void replaceRect(@Nullable Rect rect) {
        MutableVector mutableVector = new MutableVector(new Rect[16], 0);
        List systemGestureExclusionRects = this.view.getSystemGestureExclusionRects();
        Intrinsics.checkNotNullExpressionValue(systemGestureExclusionRects, "view.systemGestureExclusionRects");
        mutableVector.addAll(mutableVector.getSize(), systemGestureExclusionRects);
        Rect rect2 = this.rect;
        if (rect2 != null) {
            mutableVector.remove(rect2);
        }
        if (rect != null && !rect.isEmpty()) {
            mutableVector.add(rect);
        }
        this.view.setSystemGestureExclusionRects(mutableVector.asMutableList());
        this.rect = rect;
    }

    public final void setRect(@Nullable Rect rect) {
        this.rect = rect;
    }
}

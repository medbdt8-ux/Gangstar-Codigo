package androidx.compose.material;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.sequences.f;
import kotlin.sequences.i;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    private final long contentOffset;

    @NotNull
    private final Density density;

    @NotNull
    private final p onPositionCalculated;

    public /* synthetic */ DropdownMenuPositionProvider(long j10, Density density, p pVar, l lVar) {
        this(j10, density, pVar);
    }

    /* JADX INFO: renamed from: copy-rOJDEFc$default, reason: not valid java name */
    public static /* synthetic */ DropdownMenuPositionProvider m1092copyrOJDEFc$default(DropdownMenuPositionProvider dropdownMenuPositionProvider, long j10, Density density, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = dropdownMenuPositionProvider.contentOffset;
        }
        if ((i10 & 2) != 0) {
            density = dropdownMenuPositionProvider.density;
        }
        if ((i10 & 4) != 0) {
            pVar = dropdownMenuPositionProvider.onPositionCalculated;
        }
        return dropdownMenuPositionProvider.m1094copyrOJDEFc(j10, density, pVar);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo826calculatePositionllwVHH4(@NotNull IntRect anchorBounds, long j10, @NotNull LayoutDirection layoutDirection, long j11) {
        f fVarSequenceOf;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int iMo347roundToPx0680j_4 = this.density.mo347roundToPx0680j_4(MenuKt.getMenuVerticalMargin());
        int iMo347roundToPx0680j_42 = this.density.mo347roundToPx0680j_4(DpOffset.m4126getXD9Ej5fM(this.contentOffset));
        int iMo347roundToPx0680j_43 = this.density.mo347roundToPx0680j_4(DpOffset.m4128getYD9Ej5fM(this.contentOffset));
        int left = anchorBounds.getLeft() + iMo347roundToPx0680j_42;
        int right = (anchorBounds.getRight() - iMo347roundToPx0680j_42) - IntSize.m4225getWidthimpl(j11);
        int iM4225getWidthimpl = IntSize.m4225getWidthimpl(j10) - IntSize.m4225getWidthimpl(j11);
        if (layoutDirection == LayoutDirection.Ltr) {
            Integer numValueOf = Integer.valueOf(left);
            Integer numValueOf2 = Integer.valueOf(right);
            if (anchorBounds.getLeft() < 0) {
                iM4225getWidthimpl = 0;
            }
            fVarSequenceOf = i.sequenceOf((Object[]) new Integer[]{numValueOf, numValueOf2, Integer.valueOf(iM4225getWidthimpl)});
        } else {
            Integer numValueOf3 = Integer.valueOf(right);
            Integer numValueOf4 = Integer.valueOf(left);
            if (anchorBounds.getRight() <= IntSize.m4225getWidthimpl(j10)) {
                iM4225getWidthimpl = 0;
            }
            fVarSequenceOf = i.sequenceOf((Object[]) new Integer[]{numValueOf3, numValueOf4, Integer.valueOf(iM4225getWidthimpl)});
        }
        Iterator<Object> it = fVarSequenceOf.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue >= 0 && iIntValue + IntSize.m4225getWidthimpl(j11) <= IntSize.m4225getWidthimpl(j10)) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            right = num.intValue();
        }
        int iMax = Math.max(anchorBounds.getBottom() + iMo347roundToPx0680j_43, iMo347roundToPx0680j_4);
        int top = (anchorBounds.getTop() - iMo347roundToPx0680j_43) - IntSize.m4224getHeightimpl(j11);
        Iterator<Object> it2 = i.sequenceOf((Object[]) new Integer[]{Integer.valueOf(iMax), Integer.valueOf(top), Integer.valueOf(anchorBounds.getTop() - (IntSize.m4224getHeightimpl(j11) / 2)), Integer.valueOf((IntSize.m4224getHeightimpl(j10) - IntSize.m4224getHeightimpl(j11)) - iMo347roundToPx0680j_4)}).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int iIntValue2 = ((Number) next2).intValue();
            if (iIntValue2 >= iMo347roundToPx0680j_4 && iIntValue2 + IntSize.m4224getHeightimpl(j11) <= IntSize.m4224getHeightimpl(j10) - iMo347roundToPx0680j_4) {
                obj = next2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            top = num2.intValue();
        }
        this.onPositionCalculated.invoke(anchorBounds, new IntRect(right, top, IntSize.m4225getWidthimpl(j11) + right, IntSize.m4224getHeightimpl(j11) + top));
        return IntOffsetKt.IntOffset(right, top);
    }

    /* JADX INFO: renamed from: component1-RKDOV3M, reason: not valid java name */
    public final long m1093component1RKDOV3M() {
        return this.contentOffset;
    }

    @NotNull
    public final Density component2() {
        return this.density;
    }

    @NotNull
    public final p component3() {
        return this.onPositionCalculated;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-rOJDEFc, reason: not valid java name */
    public final DropdownMenuPositionProvider m1094copyrOJDEFc(long j10, @NotNull Density density, @NotNull p onPositionCalculated) {
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(onPositionCalculated, "onPositionCalculated");
        return new DropdownMenuPositionProvider(j10, density, onPositionCalculated, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
        return DpOffset.m4125equalsimpl0(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && Intrinsics.areEqual(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    /* JADX INFO: renamed from: getContentOffset-RKDOV3M, reason: not valid java name */
    public final long m1095getContentOffsetRKDOV3M() {
        return this.contentOffset;
    }

    @NotNull
    public final Density getDensity() {
        return this.density;
    }

    @NotNull
    public final p getOnPositionCalculated() {
        return this.onPositionCalculated;
    }

    public int hashCode() {
        return (((DpOffset.m4130hashCodeimpl(this.contentOffset) * 31) + this.density.hashCode()) * 31) + this.onPositionCalculated.hashCode();
    }

    @NotNull
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m4133toStringimpl(this.contentOffset)) + ", density=" + this.density + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    private DropdownMenuPositionProvider(long j10, Density density, p pVar) {
        this.contentOffset = j10;
        this.density = density;
        this.onPositionCalculated = pVar;
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j10, Density density, p pVar, int i10, l lVar) {
        this(j10, density, (i10 & 4) != 0 ? new p() { // from class: androidx.compose.material.DropdownMenuPositionProvider.1
            public final void invoke(@NotNull IntRect intRect, @NotNull IntRect intRect2) {
                Intrinsics.checkNotNullParameter(intRect, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(intRect2, "<anonymous parameter 1>");
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((IntRect) obj, (IntRect) obj2);
                return m.f77947a;
            }
        } : pVar, null);
    }
}

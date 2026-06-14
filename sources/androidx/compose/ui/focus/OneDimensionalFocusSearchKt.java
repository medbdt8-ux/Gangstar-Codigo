package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeWrapper;
import java.util.Comparator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.comparisons.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class OneDimensionalFocusSearchKt {

    @NotNull
    private static final String InvalidFocusDirection = "This function should only be used for 1-D focus search";

    @NotNull
    private static final String NoActiveChild = "ActiveParent must have a focusedChild";

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            iArr[FocusStateImpl.ActiveParent.ordinal()] = 1;
            iArr[FocusStateImpl.DeactivatedParent.ordinal()] = 2;
            iArr[FocusStateImpl.Active.ordinal()] = 3;
            iArr[FocusStateImpl.Captured.ordinal()] = 4;
            iArr[FocusStateImpl.Deactivated.ordinal()] = 5;
            iArr[FocusStateImpl.Inactive.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final boolean backwardFocusSearch(FocusModifier focusModifier, l lVar) {
        FocusStateImpl focusState = focusModifier.getFocusState();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        switch (iArr[focusState.ordinal()]) {
            case 1:
            case 2:
                FocusModifier focusedChild = focusModifier.getFocusedChild();
                if (focusedChild == null) {
                    throw new IllegalStateException(NoActiveChild);
                }
                switch (iArr[focusedChild.getFocusState().ordinal()]) {
                    case 1:
                        if (backwardFocusSearch(focusedChild, lVar) || ((Boolean) lVar.invoke(focusedChild)).booleanValue()) {
                            return true;
                        }
                        break;
                    case 2:
                        if (backwardFocusSearch(focusedChild, lVar) || m1550generateAndSearchChildren4C6V_qg(focusModifier, focusedChild, FocusDirection.Companion.m1538getPreviousdhqQ8s(), lVar)) {
                            return true;
                        }
                        break;
                    case 3:
                    case 4:
                        return m1550generateAndSearchChildren4C6V_qg(focusModifier, focusedChild, FocusDirection.Companion.m1538getPreviousdhqQ8s(), lVar);
                    case 5:
                    case 6:
                        throw new IllegalStateException(NoActiveChild);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 3:
            case 4:
            case 5:
                return pickChildForBackwardSearch(focusModifier, lVar);
            case 6:
                if (pickChildForBackwardSearch(focusModifier, lVar) || ((Boolean) lVar.invoke(focusModifier)).booleanValue()) {
                    return true;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    private static final <T> void forEachItemAfter(MutableVector<T> mutableVector, T t10, l lVar) {
        boolean z10 = false;
        IntRange intRange = new IntRange(0, mutableVector.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            if (z10) {
                lVar.invoke(mutableVector.getContent()[first]);
            }
            if (Intrinsics.areEqual(mutableVector.getContent()[first], t10)) {
                z10 = true;
            }
            if (first == last) {
                return;
            } else {
                first++;
            }
        }
    }

    private static final <T> void forEachItemBefore(MutableVector<T> mutableVector, T t10, l lVar) {
        boolean z10 = false;
        IntRange intRange = new IntRange(0, mutableVector.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            if (z10) {
                lVar.invoke(mutableVector.getContent()[last]);
            }
            if (Intrinsics.areEqual(mutableVector.getContent()[last], t10)) {
                z10 = true;
            }
            if (last == first) {
                return;
            } else {
                last--;
            }
        }
    }

    private static final boolean forwardFocusSearch(FocusModifier focusModifier, l lVar) {
        switch (WhenMappings.$EnumSwitchMapping$0[focusModifier.getFocusState().ordinal()]) {
            case 1:
            case 2:
                FocusModifier focusedChild = focusModifier.getFocusedChild();
                if (focusedChild != null) {
                    return forwardFocusSearch(focusedChild, lVar) || m1550generateAndSearchChildren4C6V_qg(focusModifier, focusedChild, FocusDirection.Companion.m1536getNextdhqQ8s(), lVar);
                }
                throw new IllegalStateException(NoActiveChild);
            case 3:
            case 4:
            case 5:
                return pickChildForForwardSearch(focusModifier, lVar);
            case 6:
                return ((Boolean) lVar.invoke(focusModifier)).booleanValue();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    private static final boolean m1550generateAndSearchChildren4C6V_qg(final FocusModifier focusModifier, final FocusModifier focusModifier2, final int i10, final l lVar) {
        if (m1552searchChildren4C6V_qg(focusModifier, focusModifier2, i10, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.m1523searchBeyondBoundsOMvw8(focusModifier, i10, new l() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            @Nullable
            public final Boolean invoke(@NotNull BeyondBoundsLayout.BeyondBoundsScope searchBeyondBounds) {
                Intrinsics.checkNotNullParameter(searchBeyondBounds, "$this$searchBeyondBounds");
                boolean zM1552searchChildren4C6V_qg = OneDimensionalFocusSearchKt.m1552searchChildren4C6V_qg(focusModifier, focusModifier2, i10, lVar);
                Boolean boolValueOf = Boolean.valueOf(zM1552searchChildren4C6V_qg);
                if (zM1552searchChildren4C6V_qg || !searchBeyondBounds.getHasMoreContent()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final boolean isRoot(FocusModifier focusModifier) {
        return focusModifier.getParent() == null;
    }

    /* JADX INFO: renamed from: oneDimensionalFocusSearch--OM-vw8, reason: not valid java name */
    public static final boolean m1551oneDimensionalFocusSearchOMvw8(@NotNull FocusModifier oneDimensionalFocusSearch, int i10, @NotNull l onFound) {
        Intrinsics.checkNotNullParameter(oneDimensionalFocusSearch, "$this$oneDimensionalFocusSearch");
        Intrinsics.checkNotNullParameter(onFound, "onFound");
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1536getNextdhqQ8s())) {
            return forwardFocusSearch(oneDimensionalFocusSearch, onFound);
        }
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1538getPreviousdhqQ8s())) {
            return backwardFocusSearch(oneDimensionalFocusSearch, onFound);
        }
        throw new IllegalStateException(InvalidFocusDirection);
    }

    private static final boolean pickChildForBackwardSearch(FocusModifier focusModifier, l lVar) {
        sort(focusModifier.getChildren());
        MutableVector<FocusModifier> children = focusModifier.getChildren();
        int size = children.getSize();
        if (size <= 0) {
            return false;
        }
        int i10 = size - 1;
        FocusModifier[] content = children.getContent();
        do {
            FocusModifier focusModifier2 = content[i10];
            if (FocusTraversalKt.isEligibleForFocusSearch(focusModifier2) && backwardFocusSearch(focusModifier2, lVar)) {
                return true;
            }
            i10--;
        } while (i10 >= 0);
        return false;
    }

    private static final boolean pickChildForForwardSearch(FocusModifier focusModifier, l lVar) {
        sort(focusModifier.getChildren());
        MutableVector<FocusModifier> children = focusModifier.getChildren();
        int size = children.getSize();
        if (size <= 0) {
            return false;
        }
        FocusModifier[] content = children.getContent();
        int i10 = 0;
        do {
            FocusModifier focusModifier2 = content[i10];
            if (FocusTraversalKt.isEligibleForFocusSearch(focusModifier2) && forwardFocusSearch(focusModifier2, lVar)) {
                return true;
            }
            i10++;
        } while (i10 < size);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m1552searchChildren4C6V_qg(FocusModifier focusModifier, FocusModifier focusModifier2, int i10, l lVar) {
        if (focusModifier.getFocusState() != FocusStateImpl.ActiveParent && focusModifier.getFocusState() != FocusStateImpl.DeactivatedParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        sort(focusModifier.getChildren());
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1536getNextdhqQ8s())) {
            MutableVector<FocusModifier> children = focusModifier.getChildren();
            IntRange intRange = new IntRange(0, children.getSize() - 1);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        FocusModifier focusModifier3 = children.getContent()[first];
                        if (FocusTraversalKt.isEligibleForFocusSearch(focusModifier3) && forwardFocusSearch(focusModifier3, lVar)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(children.getContent()[first], focusModifier2)) {
                        z10 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!FocusDirection.m1527equalsimpl0(i10, companion.m1538getPreviousdhqQ8s())) {
                throw new IllegalStateException(InvalidFocusDirection);
            }
            MutableVector<FocusModifier> children2 = focusModifier.getChildren();
            IntRange intRange2 = new IntRange(0, children2.getSize() - 1);
            int first2 = intRange2.getFirst();
            int last2 = intRange2.getLast();
            if (first2 <= last2) {
                boolean z11 = false;
                while (true) {
                    if (z11) {
                        FocusModifier focusModifier4 = children2.getContent()[last2];
                        if (FocusTraversalKt.isEligibleForFocusSearch(focusModifier4) && backwardFocusSearch(focusModifier4, lVar)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(children2.getContent()[last2], focusModifier2)) {
                        z11 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (FocusDirection.m1527equalsimpl0(i10, FocusDirection.Companion.m1536getNextdhqQ8s()) || focusModifier.getFocusState() == FocusStateImpl.DeactivatedParent || isRoot(focusModifier)) {
            return false;
        }
        return ((Boolean) lVar.invoke(focusModifier)).booleanValue();
    }

    private static final void sort(MutableVector<FocusModifier> mutableVector) {
        mutableVector.sortWith(new Comparator() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$sort$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                LayoutNode layoutNode$ui_release;
                LayoutNode layoutNode$ui_release2;
                LayoutNodeWrapper layoutNodeWrapper = ((FocusModifier) t10).getLayoutNodeWrapper();
                Integer numValueOf = null;
                Integer numValueOf2 = (layoutNodeWrapper == null || (layoutNode$ui_release2 = layoutNodeWrapper.getLayoutNode$ui_release()) == null) ? null : Integer.valueOf(layoutNode$ui_release2.getPlaceOrder$ui_release());
                LayoutNodeWrapper layoutNodeWrapper2 = ((FocusModifier) t11).getLayoutNodeWrapper();
                if (layoutNodeWrapper2 != null && (layoutNode$ui_release = layoutNodeWrapper2.getLayoutNode$ui_release()) != null) {
                    numValueOf = Integer.valueOf(layoutNode$ui_release.getPlaceOrder$ui_release());
                }
                return a.compareValues(numValueOf2, numValueOf);
            }
        });
    }
}

package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.KeyInputModifier;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeWrapper;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class FocusTraversalKt {

    @NotNull
    private static final String invalidFocusDirection = "Invalid FocusDirection";

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            iArr[LayoutDirection.Rtl.ordinal()] = 1;
            iArr[LayoutDirection.Ltr.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            iArr2[FocusStateImpl.Active.ordinal()] = 1;
            iArr2[FocusStateImpl.Captured.ordinal()] = 2;
            iArr2[FocusStateImpl.ActiveParent.ordinal()] = 3;
            iArr2[FocusStateImpl.DeactivatedParent.ordinal()] = 4;
            iArr2[FocusStateImpl.Inactive.ordinal()] = 5;
            iArr2[FocusStateImpl.Deactivated.ordinal()] = 6;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final MutableVector<FocusModifier> activatedChildren(@NotNull FocusModifier focusModifier) {
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        MutableVector<FocusModifier> children = focusModifier.getChildren();
        int size = children.getSize();
        if (size > 0) {
            FocusModifier[] content = children.getContent();
            int i10 = 0;
            int i11 = 0;
            while (!content[i11].getFocusState().isDeactivated()) {
                i11++;
                if (i11 >= size) {
                }
            }
            MutableVector<FocusModifier> mutableVector = new MutableVector<>(new FocusModifier[16], 0);
            MutableVector<FocusModifier> children2 = focusModifier.getChildren();
            int size2 = children2.getSize();
            if (size2 > 0) {
                FocusModifier[] content2 = children2.getContent();
                do {
                    FocusModifier focusModifier2 = content2[i10];
                    if (focusModifier2.getFocusState().isDeactivated()) {
                        mutableVector.addAll(mutableVector.getSize(), activatedChildren(focusModifier2));
                    } else {
                        mutableVector.add(focusModifier2);
                    }
                    i10++;
                } while (i10 < size2);
            }
            return mutableVector;
        }
        return focusModifier.getChildren();
    }

    @Nullable
    public static final FocusModifier findActiveFocusNode(@NotNull FocusModifier focusModifier) {
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[focusModifier.getFocusState().ordinal()]) {
            case 1:
            case 2:
                return focusModifier;
            case 3:
            case 4:
                FocusModifier focusedChild = focusModifier.getFocusedChild();
                if (focusedChild != null) {
                    return findActiveFocusNode(focusedChild);
                }
                break;
            case 5:
            case 6:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return null;
    }

    @Nullable
    public static final FocusModifier findActiveParent(@NotNull FocusModifier focusModifier) {
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        FocusModifier parent = focusModifier.getParent();
        if (parent == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$1[focusModifier.getFocusState().ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                return findActiveParent(parent);
            case 3:
                return focusModifier;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Nullable
    public static final KeyInputModifier findLastKeyInputModifier(@NotNull FocusModifier focusModifier) {
        LayoutNode layoutNode$ui_release;
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        LayoutNodeWrapper layoutNodeWrapper = focusModifier.getLayoutNodeWrapper();
        KeyInputModifier keyInputModifierLastOf = null;
        if (layoutNodeWrapper == null || (layoutNode$ui_release = layoutNodeWrapper.getLayoutNode$ui_release()) == null) {
            return null;
        }
        MutableVector<KeyInputModifier> keyInputChildren = focusModifier.getKeyInputChildren();
        int size = keyInputChildren.getSize();
        if (size > 0) {
            KeyInputModifier[] content = keyInputChildren.getContent();
            int i10 = 0;
            do {
                KeyInputModifier keyInputModifier = content[i10];
                if (Intrinsics.areEqual(keyInputModifier.getLayoutNode(), layoutNode$ui_release)) {
                    keyInputModifierLastOf = lastOf(keyInputModifier, keyInputModifierLastOf);
                }
                i10++;
            } while (i10 < size);
        }
        return keyInputModifierLastOf != null ? keyInputModifierLastOf : focusModifier.getKeyInputModifier();
    }

    @NotNull
    public static final Rect focusRect(@NotNull FocusModifier focusModifier) {
        Rect rectLocalBoundingBoxOf;
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        LayoutNodeWrapper layoutNodeWrapper = focusModifier.getLayoutNodeWrapper();
        return (layoutNodeWrapper == null || (rectLocalBoundingBoxOf = LayoutCoordinatesKt.findRoot(layoutNodeWrapper).localBoundingBoxOf(layoutNodeWrapper, false)) == null) ? Rect.Companion.getZero() : rectLocalBoundingBoxOf;
    }

    /* JADX INFO: renamed from: focusSearch-sMXa3k8, reason: not valid java name */
    public static final boolean m1548focusSearchsMXa3k8(@NotNull FocusModifier focusSearch, int i10, @NotNull LayoutDirection layoutDirection, @NotNull l onFound) {
        int iM1535getLeftdhqQ8s;
        Intrinsics.checkNotNullParameter(focusSearch, "$this$focusSearch");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(onFound, "onFound");
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1536getNextdhqQ8s()) ? true : FocusDirection.m1527equalsimpl0(i10, companion.m1538getPreviousdhqQ8s())) {
            return OneDimensionalFocusSearchKt.m1551oneDimensionalFocusSearchOMvw8(focusSearch, i10, onFound);
        }
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1535getLeftdhqQ8s()) ? true : FocusDirection.m1527equalsimpl0(i10, companion.m1539getRightdhqQ8s()) ? true : FocusDirection.m1527equalsimpl0(i10, companion.m1540getUpdhqQ8s()) ? true : FocusDirection.m1527equalsimpl0(i10, companion.m1533getDowndhqQ8s())) {
            return TwoDimensionalFocusSearchKt.m1560twoDimensionalFocusSearchOMvw8(focusSearch, i10, onFound);
        }
        if (FocusDirection.m1527equalsimpl0(i10, companion.m1534getIndhqQ8s())) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
            if (i11 == 1) {
                iM1535getLeftdhqQ8s = companion.m1535getLeftdhqQ8s();
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                iM1535getLeftdhqQ8s = companion.m1539getRightdhqQ8s();
            }
            FocusModifier focusModifierFindActiveFocusNode = findActiveFocusNode(focusSearch);
            if (focusModifierFindActiveFocusNode != null) {
                return TwoDimensionalFocusSearchKt.m1560twoDimensionalFocusSearchOMvw8(focusModifierFindActiveFocusNode, iM1535getLeftdhqQ8s, onFound);
            }
        } else {
            if (!FocusDirection.m1527equalsimpl0(i10, companion.m1537getOutdhqQ8s())) {
                throw new IllegalStateException(invalidFocusDirection);
            }
            FocusModifier focusModifierFindActiveFocusNode2 = findActiveFocusNode(focusSearch);
            FocusModifier focusModifierFindActiveParent = focusModifierFindActiveFocusNode2 != null ? findActiveParent(focusModifierFindActiveFocusNode2) : null;
            if (!Intrinsics.areEqual(focusModifierFindActiveParent, focusSearch) && focusModifierFindActiveParent != null) {
                return ((Boolean) onFound.invoke(focusModifierFindActiveParent)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean isEligibleForFocusSearch(@NotNull FocusModifier focusModifier) {
        LayoutNode layoutNode$ui_release;
        LayoutNodeWrapper layoutNodeWrapper;
        LayoutNode layoutNode$ui_release2;
        Intrinsics.checkNotNullParameter(focusModifier, "<this>");
        LayoutNodeWrapper layoutNodeWrapper2 = focusModifier.getLayoutNodeWrapper();
        return (layoutNodeWrapper2 == null || (layoutNode$ui_release = layoutNodeWrapper2.getLayoutNode$ui_release()) == null || !layoutNode$ui_release.isPlaced() || (layoutNodeWrapper = focusModifier.getLayoutNodeWrapper()) == null || (layoutNode$ui_release2 = layoutNodeWrapper.getLayoutNode$ui_release()) == null || !layoutNode$ui_release2.isAttached()) ? false : true;
    }

    private static final KeyInputModifier lastOf(KeyInputModifier keyInputModifier, KeyInputModifier keyInputModifier2) {
        if (keyInputModifier2 == null) {
            return keyInputModifier;
        }
        LayoutNode layoutNode = keyInputModifier.getLayoutNode();
        KeyInputModifier parent = keyInputModifier2;
        while (!Intrinsics.areEqual(parent, keyInputModifier)) {
            parent = parent.getParent();
            if (parent == null || !Intrinsics.areEqual(parent.getLayoutNode(), layoutNode)) {
                return keyInputModifier;
            }
        }
        return keyInputModifier2;
    }
}

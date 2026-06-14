package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.OffsetApplier;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import oc.a;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.TestOnly;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class Operation {
    public static final int $stable = 0;
    private final int ints;
    private final int objects;

    @StabilityInferred(parameters = 1)
    public static final class AdvanceSlotsBy extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final AdvanceSlotsBy INSTANCE = new AdvanceSlotsBy();

        private AdvanceSlotsBy() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.advanceBy(operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getDistance-jn0FJLE, reason: not valid java name */
        public final int m1394getDistancejn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "distance" : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class AppendValue extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final AppendValue INSTANCE = new AppendValue();

        private AppendValue() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            Object objMo1457getObject31yXWZQ = operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            if (objMo1457getObject31yXWZQ instanceof RememberObserverHolder) {
                rememberManager.remembering(((RememberObserverHolder) objMo1457getObject31yXWZQ).getWrapped());
            }
            slotWriter.appendSlot(anchor, objMo1457getObject31yXWZQ);
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1395getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m1396getValueHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "anchor" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "value" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class ApplyChangeList extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final ApplyChangeList INSTANCE = new ApplyChangeList();

        private ApplyChangeList() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            IntRef intRef = (IntRef) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            int element = intRef != null ? intRef.getElement() : 0;
            ChangeList changeList = (ChangeList) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            if (element > 0) {
                applier = new OffsetApplier(applier, element);
            }
            changeList.executeAndFlushAllPendingChanges(applier, slotWriter, rememberManager);
        }

        /* JADX INFO: renamed from: getChanges-HpuvwBQ, reason: not valid java name */
        public final int m1397getChangesHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndex-HpuvwBQ, reason: not valid java name */
        public final int m1398getEffectiveNodeIndexHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "changes" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "effectiveNodeIndex" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class CopyNodesToNewAnchorLocation extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final CopyNodesToNewAnchorLocation INSTANCE = new CopyNodesToNewAnchorLocation();

        private CopyNodesToNewAnchorLocation() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            int element = ((IntRef) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0))).getElement();
            List list = (List) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i11 = element + i10;
                applier.insertBottomUp(i11, obj);
                applier.insertTopDown(i11, obj);
            }
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndex-HpuvwBQ, reason: not valid java name */
        public final int m1399getEffectiveNodeIndexHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getNodes-HpuvwBQ, reason: not valid java name */
        public final int m1400getNodesHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "effectiveNodeIndex" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "nodes" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class CopySlotTableToAnchorLocation extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final CopySlotTableToAnchorLocation INSTANCE = new CopySlotTableToAnchorLocation();

        private CopySlotTableToAnchorLocation() {
            super(0, 4, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(2));
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(3));
            CompositionContext compositionContext = (CompositionContext) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            MovableContentState movableContentStateMovableContentStateResolve$runtime_release = (MovableContentState) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            if (movableContentStateMovableContentStateResolve$runtime_release == null && (movableContentStateMovableContentStateResolve$runtime_release = compositionContext.movableContentStateResolve$runtime_release(movableContentStateReference)) == null) {
                ComposerKt.composeRuntimeError("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
            List<Anchor> listMoveIntoGroupFrom = slotWriter.moveIntoGroupFrom(1, movableContentStateMovableContentStateResolve$runtime_release.getSlotTable$runtime_release(), 2);
            RecomposeScopeImpl.Companion companion = RecomposeScopeImpl.Companion;
            ControlledComposition composition$runtime_release = movableContentStateReference2.getComposition$runtime_release();
            Intrinsics.checkNotNull(composition$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
            companion.adoptAnchoredScopes$runtime_release(slotWriter, listMoveIntoGroupFrom, (RecomposeScopeOwner) composition$runtime_release);
        }

        /* JADX INFO: renamed from: getFrom-HpuvwBQ, reason: not valid java name */
        public final int m1401getFromHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(2);
        }

        /* JADX INFO: renamed from: getParentCompositionContext-HpuvwBQ, reason: not valid java name */
        public final int m1402getParentCompositionContextHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getResolvedState-HpuvwBQ, reason: not valid java name */
        public final int m1403getResolvedStateHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getTo-HpuvwBQ, reason: not valid java name */
        public final int m1404getToHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "resolvedState" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "resolvedCompositionContext" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(2)) ? TypedValues.TransitionType.S_FROM : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(3)) ? "to" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class DeactivateCurrentGroup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final DeactivateCurrentGroup INSTANCE = new DeactivateCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private DeactivateCurrentGroup() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            ComposerKt.deactivateCurrentGroup(slotWriter, rememberManager);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class DetermineMovableContentNodeIndex extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final DetermineMovableContentNodeIndex INSTANCE = new DetermineMovableContentNodeIndex();

        private DetermineMovableContentNodeIndex() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            IntRef intRef = (IntRef) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            intRef.setElement(OperationKt.positionToInsert(slotWriter, anchor, applier));
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1405getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getEffectiveNodeIndexOut-HpuvwBQ, reason: not valid java name */
        public final int m1406getEffectiveNodeIndexOutHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "effectiveNodeIndexOut" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "anchor" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class Downs extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final Downs INSTANCE = new Downs();

        /* JADX WARN: Illegal instructions before constructor call */
        private Downs() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0))) {
                applier.down(obj);
            }
        }

        /* JADX INFO: renamed from: getNodes-HpuvwBQ, reason: not valid java name */
        public final int m1407getNodesHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "nodes" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class EndCompositionScope extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final EndCompositionScope INSTANCE = new EndCompositionScope();

        private EndCompositionScope() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            ((l) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0))).invoke((Composition) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1)));
        }

        /* JADX INFO: renamed from: getAction-HpuvwBQ, reason: not valid java name */
        public final int m1408getActionHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getComposition-HpuvwBQ, reason: not valid java name */
        public final int m1409getCompositionHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "anchor" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "composition" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class EndCurrentGroup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final EndCurrentGroup INSTANCE = new EndCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private EndCurrentGroup() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.endGroup();
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class EndMovableContentPlacement extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final EndMovableContentPlacement INSTANCE = new EndMovableContentPlacement();

        /* JADX WARN: Illegal instructions before constructor call */
        private EndMovableContentPlacement() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            OperationKt.positionToParentOf(slotWriter, applier, 0);
            slotWriter.endGroup();
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class EnsureGroupStarted extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final EnsureGroupStarted INSTANCE = new EnsureGroupStarted();

        /* JADX WARN: Illegal instructions before constructor call */
        private EnsureGroupStarted() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.ensureStarted((Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1410getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "anchor" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class EnsureRootGroupStarted extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final EnsureRootGroupStarted INSTANCE = new EnsureRootGroupStarted();

        /* JADX WARN: Illegal instructions before constructor call */
        private EnsureRootGroupStarted() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.ensureStarted(0);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class InsertNodeFixup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final InsertNodeFixup INSTANCE = new InsertNodeFixup();

        private InsertNodeFixup() {
            super(1, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Object objInvoke = ((a) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0))).invoke();
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            slotWriter.updateNode(anchor, objInvoke);
            applier.insertTopDown(iMo1456getIntw8GmfQM, objInvoke);
            applier.down(objInvoke);
        }

        /* JADX INFO: renamed from: getFactory-HpuvwBQ, reason: not valid java name */
        public final int m1411getFactoryHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getGroupAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1412getGroupAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getInsertIndex-jn0FJLE, reason: not valid java name */
        public final int m1413getInsertIndexjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "insertIndex" : super.mo1392intParamNamew8GmfQM(i10);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "factory" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "groupAnchor" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class InsertSlots extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final InsertSlots INSTANCE = new InsertSlots();

        private InsertSlots() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            SlotTable slotTable = (SlotTable) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            slotWriter.beginInsert();
            slotWriter.moveFrom(slotTable, anchor.toIndexFor(slotTable), false);
            slotWriter.endInsert();
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1414getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getFromSlotTable-HpuvwBQ, reason: not valid java name */
        public final int m1415getFromSlotTableHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "anchor" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? TypedValues.TransitionType.S_FROM : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class InsertSlotsWithFixups extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final InsertSlotsWithFixups INSTANCE = new InsertSlotsWithFixups();

        private InsertSlotsWithFixups() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            SlotTable slotTable = (SlotTable) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            FixupList fixupList = (FixupList) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(2));
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            try {
                fixupList.executeAndFlushAllPendingFixups(applier, slotWriterOpenWriter, rememberManager);
                m mVar = m.f77947a;
                slotWriterOpenWriter.close(true);
                slotWriter.beginInsert();
                slotWriter.moveFrom(slotTable, anchor.toIndexFor(slotTable), false);
                slotWriter.endInsert();
            } catch (Throwable th) {
                slotWriterOpenWriter.close(false);
                throw th;
            }
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1416getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getFixups-HpuvwBQ, reason: not valid java name */
        public final int m1417getFixupsHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(2);
        }

        /* JADX INFO: renamed from: getFromSlotTable-HpuvwBQ, reason: not valid java name */
        public final int m1418getFromSlotTableHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "anchor" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? TypedValues.TransitionType.S_FROM : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(2)) ? "fixups" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    public static final class IntParameter {
        private final int offset;

        private /* synthetic */ IntParameter(int i10) {
            this.offset = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ IntParameter m1419boximpl(int i10) {
            return new IntParameter(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m1420constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m1421equalsimpl(int i10, Object obj) {
            return (obj instanceof IntParameter) && i10 == ((IntParameter) obj).m1425unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m1422equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m1423hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m1424toStringimpl(int i10) {
            return "IntParameter(offset=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return m1421equalsimpl(this.offset, obj);
        }

        public final int getOffset() {
            return this.offset;
        }

        public int hashCode() {
            return m1423hashCodeimpl(this.offset);
        }

        public String toString() {
            return m1424toStringimpl(this.offset);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m1425unboximpl() {
            return this.offset;
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class MoveCurrentGroup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final MoveCurrentGroup INSTANCE = new MoveCurrentGroup();

        private MoveCurrentGroup() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.moveGroup(operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getOffset-jn0FJLE, reason: not valid java name */
        public final int m1426getOffsetjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? TypedValues.CycleType.S_WAVE_OFFSET : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class MoveNode extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final MoveNode INSTANCE = new MoveNode();

        private MoveNode() {
            super(3, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            applier.move(operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0)), operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(1)), operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(2)));
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m1427getCountjn0FJLE() {
            return IntParameter.m1420constructorimpl(2);
        }

        /* JADX INFO: renamed from: getFrom-jn0FJLE, reason: not valid java name */
        public final int m1428getFromjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        /* JADX INFO: renamed from: getTo-jn0FJLE, reason: not valid java name */
        public final int m1429getTojn0FJLE() {
            return IntParameter.m1420constructorimpl(1);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? TypedValues.TransitionType.S_FROM : IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(1)) ? "to" : IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(2)) ? "count" : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    public static final class ObjectParameter<T> {
        private final int offset;

        private /* synthetic */ ObjectParameter(int i10) {
            this.offset = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ ObjectParameter m1430boximpl(int i10) {
            return new ObjectParameter(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T> int m1431constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m1432equalsimpl(int i10, Object obj) {
            return (obj instanceof ObjectParameter) && i10 == ((ObjectParameter) obj).m1436unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m1433equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m1434hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m1435toStringimpl(int i10) {
            return "ObjectParameter(offset=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return m1432equalsimpl(this.offset, obj);
        }

        public final int getOffset() {
            return this.offset;
        }

        public int hashCode() {
            return m1434hashCodeimpl(this.offset);
        }

        public String toString() {
            return m1435toStringimpl(this.offset);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m1436unboximpl() {
            return this.offset;
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class PostInsertNodeFixup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final PostInsertNodeFixup INSTANCE = new PostInsertNodeFixup();

        /* JADX WARN: Illegal instructions before constructor call */
        private PostInsertNodeFixup() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            applier.up();
            Intrinsics.checkNotNull(applier, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            applier.insertBottomUp(iMo1456getIntw8GmfQM, slotWriter.node(anchor));
        }

        /* JADX INFO: renamed from: getGroupAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1437getGroupAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getInsertIndex-jn0FJLE, reason: not valid java name */
        public final int m1438getInsertIndexjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "insertIndex" : super.mo1392intParamNamew8GmfQM(i10);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "groupAnchor" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class ReleaseMovableGroupAtCurrent extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final ReleaseMovableGroupAtCurrent INSTANCE = new ReleaseMovableGroupAtCurrent();

        private ReleaseMovableGroupAtCurrent() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            OperationKt.releaseMovableGroupAtCurrent((ControlledComposition) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)), (CompositionContext) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1)), (MovableContentStateReference) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(2)), slotWriter);
        }

        /* JADX INFO: renamed from: getComposition-HpuvwBQ, reason: not valid java name */
        public final int m1439getCompositionHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        /* JADX INFO: renamed from: getParentCompositionContext-HpuvwBQ, reason: not valid java name */
        public final int m1440getParentCompositionContextHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getReference-HpuvwBQ, reason: not valid java name */
        public final int m1441getReferenceHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(2);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "composition" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "parentCompositionContext" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(2)) ? TypedValues.Custom.S_REFERENCE : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class Remember extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final Remember INSTANCE = new Remember();

        /* JADX WARN: Illegal instructions before constructor call */
        private Remember() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            rememberManager.remembering((RememberObserver) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m1442getValueHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "value" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class RemoveCurrentGroup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final RemoveCurrentGroup INSTANCE = new RemoveCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private RemoveCurrentGroup() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            ComposerKt.removeCurrentGroup(slotWriter, rememberManager);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class RemoveNode extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final RemoveNode INSTANCE = new RemoveNode();

        /* JADX WARN: Illegal instructions before constructor call */
        private RemoveNode() {
            int i10 = 2;
            super(i10, 0, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            applier.remove(operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0)), operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(1)));
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m1443getCountjn0FJLE() {
            return IntParameter.m1420constructorimpl(1);
        }

        /* JADX INFO: renamed from: getRemoveIndex-jn0FJLE, reason: not valid java name */
        public final int m1444getRemoveIndexjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "removeIndex" : IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(1)) ? "count" : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class ResetSlots extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final ResetSlots INSTANCE = new ResetSlots();

        /* JADX WARN: Illegal instructions before constructor call */
        private ResetSlots() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.reset();
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class SideEffect extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final SideEffect INSTANCE = new SideEffect();

        /* JADX WARN: Illegal instructions before constructor call */
        private SideEffect() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            rememberManager.sideEffect((a) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getEffect-HpuvwBQ, reason: not valid java name */
        public final int m1445getEffectHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "effect" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class SkipToEndOfCurrentGroup extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final SkipToEndOfCurrentGroup INSTANCE = new SkipToEndOfCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private SkipToEndOfCurrentGroup() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.skipToGroupEnd();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class TestOperation extends Operation {
        public static final int $stable = 8;

        @NotNull
        private final q block;

        @NotNull
        private final List<IntParameter> intParams;

        @NotNull
        private final List<ObjectParameter<Object>> objParams;

        @TestOnly
        public TestOperation() {
            this(0, 0, null, 7, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            this.block.invoke(applier, slotWriter, rememberManager);
        }

        @NotNull
        public final q getBlock() {
            return this.block;
        }

        @NotNull
        public final List<IntParameter> getIntParams() {
            return this.intParams;
        }

        @NotNull
        public final List<ObjectParameter<Object>> getObjParams() {
            return this.objParams;
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        public String toString() {
            return "TestOperation(ints = " + getInts() + ", objects = " + getObjects() + ")@" + System.identityHashCode(this);
        }

        public /* synthetic */ TestOperation(int i10, int i11, q qVar, int i12, kotlin.jvm.internal.l lVar) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? new q() { // from class: androidx.compose.runtime.changelist.Operation.TestOperation.1
                public final void invoke(@NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((Applier<?>) obj, (SlotWriter) obj2, (RememberManager) obj3);
                    return m.f77947a;
                }
            } : qVar);
        }

        @TestOnly
        public TestOperation(int i10, int i11, @NotNull q qVar) {
            super(i10, i11, null);
            this.block = qVar;
            ArrayList arrayList = new ArrayList(i10);
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(IntParameter.m1419boximpl(IntParameter.m1420constructorimpl(i12)));
            }
            this.intParams = arrayList;
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList2.add(ObjectParameter.m1430boximpl(ObjectParameter.m1431constructorimpl(i13)));
            }
            this.objParams = arrayList2;
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class TrimParentValues extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final TrimParentValues INSTANCE = new TrimParentValues();

        private TrimParentValues() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            int slotsSize = slotWriter.getSlotsSize();
            int parent = slotWriter.getParent();
            int iSlotsStartIndex$runtime_release = slotWriter.slotsStartIndex$runtime_release(parent);
            int iSlotsEndIndex$runtime_release = slotWriter.slotsEndIndex$runtime_release(parent);
            for (int iMax = Math.max(iSlotsStartIndex$runtime_release, iSlotsEndIndex$runtime_release - iMo1456getIntw8GmfQM); iMax < iSlotsEndIndex$runtime_release; iMax++) {
                Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(iMax)];
                if (obj instanceof RememberObserverHolder) {
                    rememberManager.forgetting(((RememberObserverHolder) obj).getWrapped(), slotsSize - iMax, -1, -1);
                } else if (obj instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj).release();
                }
            }
            slotWriter.trimTailSlots(iMo1456getIntw8GmfQM);
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m1446getCountjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "count" : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class UpdateAnchoredValue extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final UpdateAnchoredValue INSTANCE = new UpdateAnchoredValue();

        private UpdateAnchoredValue() {
            super(1, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            int iAnchorIndex;
            int slotsSize;
            Object objMo1457getObject31yXWZQ = operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            Anchor anchor = (Anchor) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1));
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            if (objMo1457getObject31yXWZQ instanceof RememberObserverHolder) {
                rememberManager.remembering(((RememberObserverHolder) objMo1457getObject31yXWZQ).getWrapped());
            }
            int iAnchorIndex2 = slotWriter.anchorIndex(anchor);
            Object obj = slotWriter.set(iAnchorIndex2, iMo1456getIntw8GmfQM, objMo1457getObject31yXWZQ);
            if (!(obj instanceof RememberObserverHolder)) {
                if (obj instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj).release();
                    return;
                }
                return;
            }
            int slotsSize2 = slotWriter.getSlotsSize() - slotWriter.slotIndexOfGroupSlotIndex(iAnchorIndex2, iMo1456getIntw8GmfQM);
            RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj;
            Anchor after = rememberObserverHolder.getAfter();
            if (after == null || !after.getValid()) {
                iAnchorIndex = -1;
                slotsSize = -1;
            } else {
                iAnchorIndex = slotWriter.anchorIndex(after);
                slotsSize = slotWriter.getSlotsSize() - slotWriter.slotsEndAllIndex$runtime_release(iAnchorIndex);
            }
            rememberManager.forgetting(rememberObserverHolder.getWrapped(), slotsSize2, iAnchorIndex, slotsSize);
        }

        /* JADX INFO: renamed from: getAnchor-HpuvwBQ, reason: not valid java name */
        public final int m1447getAnchorHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getGroupSlotIndex-jn0FJLE, reason: not valid java name */
        public final int m1448getGroupSlotIndexjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m1449getValueHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "groupSlotIndex" : super.mo1392intParamNamew8GmfQM(i10);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "value" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "anchor" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class UpdateAuxData extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final UpdateAuxData INSTANCE = new UpdateAuxData();

        /* JADX WARN: Illegal instructions before constructor call */
        private UpdateAuxData() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            slotWriter.updateAux(operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getData-HpuvwBQ, reason: not valid java name */
        public final int m1450getDataHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "data" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class UpdateNode extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final UpdateNode INSTANCE = new UpdateNode();

        private UpdateNode() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            ((p) operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(1))).invoke(applier.getCurrent(), operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0)));
        }

        /* JADX INFO: renamed from: getBlock-HpuvwBQ, reason: not valid java name */
        public final int m1451getBlockHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(1);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m1452getValueHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "value" : ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(1)) ? "block" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class UpdateValue extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final UpdateValue INSTANCE = new UpdateValue();

        /* JADX WARN: Illegal instructions before constructor call */
        private UpdateValue() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Object objMo1457getObject31yXWZQ = operationArgContainer.mo1457getObject31yXWZQ(ObjectParameter.m1431constructorimpl(0));
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            if (objMo1457getObject31yXWZQ instanceof RememberObserverHolder) {
                rememberManager.remembering(((RememberObserverHolder) objMo1457getObject31yXWZQ).getWrapped());
            }
            Object obj = slotWriter.set(iMo1456getIntw8GmfQM, objMo1457getObject31yXWZQ);
            if (obj instanceof RememberObserverHolder) {
                rememberManager.forgetting(((RememberObserverHolder) obj).getWrapped(), slotWriter.getSlotsSize() - slotWriter.slotIndexOfGroupSlotIndex(slotWriter.getCurrentGroup(), iMo1456getIntw8GmfQM), -1, -1);
            } else if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).release();
            }
        }

        /* JADX INFO: renamed from: getGroupSlotIndex-jn0FJLE, reason: not valid java name */
        public final int m1453getGroupSlotIndexjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        /* JADX INFO: renamed from: getValue-HpuvwBQ, reason: not valid java name */
        public final int m1454getValueHpuvwBQ() {
            return ObjectParameter.m1431constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "groupSlotIndex" : super.mo1392intParamNamew8GmfQM(i10);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: objectParamName-31yXWZQ */
        public String mo1393objectParamName31yXWZQ(int i10) {
            return ObjectParameter.m1433equalsimpl0(i10, ObjectParameter.m1431constructorimpl(0)) ? "value" : super.mo1393objectParamName31yXWZQ(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class Ups extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final Ups INSTANCE = new Ups();

        private Ups() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            int iMo1456getIntw8GmfQM = operationArgContainer.mo1456getIntw8GmfQM(IntParameter.m1420constructorimpl(0));
            for (int i10 = 0; i10 < iMo1456getIntw8GmfQM; i10++) {
                applier.up();
            }
        }

        /* JADX INFO: renamed from: getCount-jn0FJLE, reason: not valid java name */
        public final int m1455getCountjn0FJLE() {
            return IntParameter.m1420constructorimpl(0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        @NotNull
        /* JADX INFO: renamed from: intParamName-w8GmfQM */
        public String mo1392intParamNamew8GmfQM(int i10) {
            return IntParameter.m1422equalsimpl0(i10, IntParameter.m1420constructorimpl(0)) ? "count" : super.mo1392intParamNamew8GmfQM(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class UseCurrentNode extends Operation {
        public static final int $stable = 0;

        @NotNull
        public static final UseCurrentNode INSTANCE = new UseCurrentNode();

        /* JADX WARN: Illegal instructions before constructor call */
        private UseCurrentNode() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
            Object current = applier.getCurrent();
            Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback");
            ((ComposeNodeLifecycleCallback) current).onReuse();
        }
    }

    public /* synthetic */ Operation(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(i10, i11);
    }

    public abstract void execute(@NotNull OperationArgContainer operationArgContainer, @NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager);

    public final int getInts() {
        return this.ints;
    }

    @NotNull
    public final String getName() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public final int getObjects() {
        return this.objects;
    }

    @NotNull
    /* JADX INFO: renamed from: intParamName-w8GmfQM, reason: not valid java name */
    public String mo1392intParamNamew8GmfQM(int i10) {
        return "IntParameter(" + i10 + ')';
    }

    @NotNull
    /* JADX INFO: renamed from: objectParamName-31yXWZQ, reason: not valid java name */
    public String mo1393objectParamName31yXWZQ(int i10) {
        return "ObjectParameter(" + i10 + ')';
    }

    @NotNull
    public String toString() {
        return getName();
    }

    private Operation(int i10, int i11) {
        this.ints = i10;
        this.objects = i11;
    }

    public /* synthetic */ Operation(int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, null);
    }
}

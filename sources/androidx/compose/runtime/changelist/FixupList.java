package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import oc.a;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class FixupList extends OperationsDebugStringFormattable {
    public static final int $stable = 8;

    @NotNull
    private final Operations operations = new Operations();

    @NotNull
    private final Operations pendingOperations = new Operations();

    public final void clear() {
        this.pendingOperations.clear();
        this.operations.clear();
    }

    public final void createAndInsertNode(@NotNull a aVar, int i10, @NotNull Anchor anchor) {
        Operations operations;
        Operations operations2;
        Operations operations3 = this.operations;
        Operation.InsertNodeFixup insertNodeFixup = Operation.InsertNodeFixup.INSTANCE;
        operations3.pushOp(insertNodeFixup);
        Operations operationsM1463constructorimpl = Operations.WriteScope.m1463constructorimpl(operations3);
        Operations.WriteScope.m1469setObjectDKhxnng(operationsM1463constructorimpl, Operation.ObjectParameter.m1431constructorimpl(0), aVar);
        Operations.WriteScope.m1468setIntA6tL2VI(operationsM1463constructorimpl, Operation.IntParameter.m1420constructorimpl(0), i10);
        int i11 = 1;
        Operations.WriteScope.m1469setObjectDKhxnng(operationsM1463constructorimpl, Operation.ObjectParameter.m1431constructorimpl(1), anchor);
        if (!(operations3.pushedIntMask == operations3.createExpectedArgMask(insertNodeFixup.getInts()) && operations3.pushedObjectMask == operations3.createExpectedArgMask(insertNodeFixup.getObjects()))) {
            StringBuilder sb2 = new StringBuilder();
            int ints = insertNodeFixup.getInts();
            int i12 = 0;
            int i13 = 0;
            while (i13 < ints) {
                if (((i11 << i13) & operations3.pushedIntMask) != 0) {
                    if (i12 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(insertNodeFixup.mo1392intParamNamew8GmfQM(Operation.IntParameter.m1420constructorimpl(i13)));
                    i12++;
                }
                i13++;
                i11 = 1;
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder();
            int objects = insertNodeFixup.getObjects();
            int i14 = 0;
            int i15 = 0;
            while (i15 < objects) {
                if (((1 << i15) & operations3.pushedObjectMask) != 0) {
                    if (i12 > 0) {
                        sb3.append(", ");
                    }
                    operations2 = operations3;
                    sb3.append(insertNodeFixup.mo1393objectParamName31yXWZQ(Operation.ObjectParameter.m1431constructorimpl(i15)));
                    i14++;
                } else {
                    operations2 = operations3;
                }
                i15++;
                operations3 = operations2;
            }
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            PreconditionsKt.throwIllegalStateException("Error while pushing " + insertNodeFixup + ". Not all arguments were provided. Missing " + i12 + " int arguments (" + string + ") and " + i14 + " object arguments (" + string2 + ").");
        }
        Operations operations4 = this.pendingOperations;
        Operation.PostInsertNodeFixup postInsertNodeFixup = Operation.PostInsertNodeFixup.INSTANCE;
        operations4.pushOp(postInsertNodeFixup);
        Operations operationsM1463constructorimpl2 = Operations.WriteScope.m1463constructorimpl(operations4);
        Operations.WriteScope.m1468setIntA6tL2VI(operationsM1463constructorimpl2, Operation.IntParameter.m1420constructorimpl(0), i10);
        Operations.WriteScope.m1469setObjectDKhxnng(operationsM1463constructorimpl2, Operation.ObjectParameter.m1431constructorimpl(0), anchor);
        if (operations4.pushedIntMask == operations4.createExpectedArgMask(postInsertNodeFixup.getInts()) && operations4.pushedObjectMask == operations4.createExpectedArgMask(postInsertNodeFixup.getObjects())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int ints2 = postInsertNodeFixup.getInts();
        int i16 = 0;
        for (int i17 = 0; i17 < ints2; i17++) {
            if (((1 << i17) & operations4.pushedIntMask) != 0) {
                if (i16 > 0) {
                    sb4.append(", ");
                }
                sb4.append(postInsertNodeFixup.mo1392intParamNamew8GmfQM(Operation.IntParameter.m1420constructorimpl(i17)));
                i16++;
            }
        }
        String string3 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int objects2 = postInsertNodeFixup.getObjects();
        int i18 = 0;
        int i19 = 0;
        while (i19 < objects2) {
            if (((1 << i19) & operations4.pushedObjectMask) != 0) {
                if (i16 > 0) {
                    sb5.append(", ");
                }
                operations = operations4;
                sb5.append(postInsertNodeFixup.mo1393objectParamName31yXWZQ(Operation.ObjectParameter.m1431constructorimpl(i19)));
                i18++;
            } else {
                operations = operations4;
            }
            i19++;
            operations4 = operations;
        }
        String string4 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.throwIllegalStateException("Error while pushing " + postInsertNodeFixup + ". Not all arguments were provided. Missing " + i16 + " int arguments (" + string3 + ") and " + i18 + " object arguments (" + string4 + ").");
    }

    public final void endNodeInsert() {
        if (!this.pendingOperations.isNotEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.pendingOperations.popInto(this.operations);
    }

    public final void executeAndFlushAllPendingFixups(@NotNull Applier<?> applier, @NotNull SlotWriter slotWriter, @NotNull RememberManager rememberManager) {
        if (!this.pendingOperations.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.operations.executeAndFlushAllPendingOperations(applier, slotWriter, rememberManager);
    }

    public final int getSize() {
        return this.operations.getSize();
    }

    public final boolean isEmpty() {
        return this.operations.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.operations.isNotEmpty();
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    @NotNull
    public String toDebugString(@NotNull String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FixupList instance containing " + getSize() + " operations");
        if (sb2.length() > 0) {
            sb2.append(":\n" + this.operations.toDebugString(str));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final <V, T> void updateNode(V v10, @NotNull p pVar) {
        Operations operations = this.operations;
        Operation.UpdateNode updateNode = Operation.UpdateNode.INSTANCE;
        operations.pushOp(updateNode);
        Operations operationsM1463constructorimpl = Operations.WriteScope.m1463constructorimpl(operations);
        Operations.WriteScope.m1469setObjectDKhxnng(operationsM1463constructorimpl, Operation.ObjectParameter.m1431constructorimpl(0), v10);
        int iM1431constructorimpl = Operation.ObjectParameter.m1431constructorimpl(1);
        Intrinsics.checkNotNull(pVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        Operations.WriteScope.m1469setObjectDKhxnng(operationsM1463constructorimpl, iM1431constructorimpl, (p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2));
        if (operations.pushedIntMask == operations.createExpectedArgMask(updateNode.getInts()) && operations.pushedObjectMask == operations.createExpectedArgMask(updateNode.getObjects())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int ints = updateNode.getInts();
        int i10 = 0;
        for (int i11 = 0; i11 < ints; i11++) {
            if (((1 << i11) & operations.pushedIntMask) != 0) {
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateNode.mo1392intParamNamew8GmfQM(Operation.IntParameter.m1420constructorimpl(i11)));
                i10++;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder();
        int objects = updateNode.getObjects();
        int i12 = 0;
        for (int i13 = 0; i13 < objects; i13++) {
            if (((1 << i13) & operations.pushedObjectMask) != 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(updateNode.mo1393objectParamName31yXWZQ(Operation.ObjectParameter.m1431constructorimpl(i13)));
                i12++;
            }
        }
        String string2 = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        PreconditionsKt.throwIllegalStateException("Error while pushing " + updateNode + ". Not all arguments were provided. Missing " + i10 + " int arguments (" + string + ") and " + i12 + " object arguments (" + string2 + ").");
    }
}

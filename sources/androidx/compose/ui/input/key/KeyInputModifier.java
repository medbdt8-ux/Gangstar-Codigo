package androidx.compose.ui.input.key;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusModifier;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeWrapper;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class KeyInputModifier implements ModifierLocalConsumer, ModifierLocalProvider<KeyInputModifier>, OnPlacedModifier {

    @Nullable
    private FocusModifier focusModifier;

    @Nullable
    private LayoutNode layoutNode;

    @Nullable
    private final l onKeyEvent;

    @Nullable
    private final l onPreviewKeyEvent;

    @Nullable
    private KeyInputModifier parent;

    public KeyInputModifier(@Nullable l lVar, @Nullable l lVar2) {
        this.onKeyEvent = lVar;
        this.onPreviewKeyEvent = lVar2;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    @NotNull
    public ProvidableModifierLocal<KeyInputModifier> getKey() {
        return KeyInputModifierKt.getModifierLocalKeyInput();
    }

    @Nullable
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    @Nullable
    public final l getOnKeyEvent() {
        return this.onKeyEvent;
    }

    @Nullable
    public final l getOnPreviewKeyEvent() {
        return this.onPreviewKeyEvent;
    }

    @Nullable
    public final KeyInputModifier getParent() {
        return this.parent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    @NotNull
    public KeyInputModifier getValue() {
        return this;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(@NotNull ModifierLocalReadScope scope) {
        MutableVector<KeyInputModifier> keyInputChildren;
        MutableVector<KeyInputModifier> keyInputChildren2;
        Intrinsics.checkNotNullParameter(scope, "scope");
        FocusModifier focusModifier = this.focusModifier;
        if (focusModifier != null && (keyInputChildren2 = focusModifier.getKeyInputChildren()) != null) {
            keyInputChildren2.remove(this);
        }
        FocusModifier focusModifier2 = (FocusModifier) scope.getCurrent(FocusModifierKt.getModifierLocalParentFocusModifier());
        this.focusModifier = focusModifier2;
        if (focusModifier2 != null && (keyInputChildren = focusModifier2.getKeyInputChildren()) != null) {
            keyInputChildren.add(this);
        }
        this.parent = (KeyInputModifier) scope.getCurrent(KeyInputModifierKt.getModifierLocalKeyInput());
    }

    @Override // androidx.compose.ui.layout.OnPlacedModifier
    public void onPlaced(@NotNull LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        this.layoutNode = ((LayoutNodeWrapper) coordinates).getLayoutNode$ui_release();
    }

    /* JADX INFO: renamed from: processKeyInput-ZmokQxo, reason: not valid java name */
    public final boolean m3075processKeyInputZmokQxo(@NotNull android.view.KeyEvent keyEvent) {
        FocusModifier focusModifierFindActiveFocusNode;
        KeyInputModifier keyInputModifierFindLastKeyInputModifier;
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        FocusModifier focusModifier = this.focusModifier;
        if (focusModifier == null || (focusModifierFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusModifier)) == null || (keyInputModifierFindLastKeyInputModifier = FocusTraversalKt.findLastKeyInputModifier(focusModifierFindActiveFocusNode)) == null) {
            throw new IllegalStateException("KeyEvent can't be processed because this key input node is not active.");
        }
        if (keyInputModifierFindLastKeyInputModifier.m3077propagatePreviewKeyEventZmokQxo(keyEvent)) {
            return true;
        }
        return keyInputModifierFindLastKeyInputModifier.m3076propagateKeyEventZmokQxo(keyEvent);
    }

    /* JADX INFO: renamed from: propagateKeyEvent-ZmokQxo, reason: not valid java name */
    public final boolean m3076propagateKeyEventZmokQxo(@NotNull android.view.KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        l lVar = this.onKeyEvent;
        Boolean bool = lVar != null ? (Boolean) lVar.invoke(KeyEvent.m3051boximpl(keyEvent)) : null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return bool.booleanValue();
        }
        KeyInputModifier keyInputModifier = this.parent;
        if (keyInputModifier != null) {
            return keyInputModifier.m3076propagateKeyEventZmokQxo(keyEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: propagatePreviewKeyEvent-ZmokQxo, reason: not valid java name */
    public final boolean m3077propagatePreviewKeyEventZmokQxo(@NotNull android.view.KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        KeyInputModifier keyInputModifier = this.parent;
        Boolean boolValueOf = keyInputModifier != null ? Boolean.valueOf(keyInputModifier.m3077propagatePreviewKeyEventZmokQxo(keyEvent)) : null;
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return boolValueOf.booleanValue();
        }
        l lVar = this.onPreviewKeyEvent;
        if (lVar != null) {
            return ((Boolean) lVar.invoke(KeyEvent.m3051boximpl(keyEvent))).booleanValue();
        }
        return false;
    }
}

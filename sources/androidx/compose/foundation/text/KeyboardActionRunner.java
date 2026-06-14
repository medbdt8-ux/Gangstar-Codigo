package androidx.compose.foundation.text;

import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboardActionRunner implements KeyboardActionScope {
    public FocusManager focusManager;
    public KeyboardActions keyboardActions;

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    /* JADX INFO: renamed from: defaultKeyboardAction-KlQnJC8, reason: not valid java name */
    public void mo737defaultKeyboardActionKlQnJC8(int i10) {
        ImeAction.Companion companion = ImeAction.Companion;
        if (ImeAction.m3839equalsimpl0(i10, companion.m3846getNexteUduSuo())) {
            getFocusManager().mo1542moveFocus3ESFkO8(FocusDirection.Companion.m1536getNextdhqQ8s());
        } else {
            if (ImeAction.m3839equalsimpl0(i10, companion.m3848getPreviouseUduSuo())) {
                getFocusManager().mo1542moveFocus3ESFkO8(FocusDirection.Companion.m1538getPreviousdhqQ8s());
                return;
            }
            if (ImeAction.m3839equalsimpl0(i10, companion.m3844getDoneeUduSuo()) ? true : ImeAction.m3839equalsimpl0(i10, companion.m3845getGoeUduSuo()) ? true : ImeAction.m3839equalsimpl0(i10, companion.m3849getSearcheUduSuo()) ? true : ImeAction.m3839equalsimpl0(i10, companion.m3850getSendeUduSuo()) ? true : ImeAction.m3839equalsimpl0(i10, companion.m3843getDefaulteUduSuo())) {
                return;
            }
            ImeAction.m3839equalsimpl0(i10, companion.m3847getNoneeUduSuo());
        }
    }

    @NotNull
    public final FocusManager getFocusManager() {
        FocusManager focusManager = this.focusManager;
        if (focusManager != null) {
            return focusManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    @NotNull
    public final KeyboardActions getKeyboardActions() {
        KeyboardActions keyboardActions = this.keyboardActions;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    /* JADX INFO: renamed from: runAction-KlQnJC8, reason: not valid java name */
    public final void m738runActionKlQnJC8(int i10) {
        l onSend;
        ImeAction.Companion companion = ImeAction.Companion;
        m mVar = null;
        if (ImeAction.m3839equalsimpl0(i10, companion.m3844getDoneeUduSuo())) {
            onSend = getKeyboardActions().getOnDone();
        } else if (ImeAction.m3839equalsimpl0(i10, companion.m3845getGoeUduSuo())) {
            onSend = getKeyboardActions().getOnGo();
        } else if (ImeAction.m3839equalsimpl0(i10, companion.m3846getNexteUduSuo())) {
            onSend = getKeyboardActions().getOnNext();
        } else if (ImeAction.m3839equalsimpl0(i10, companion.m3848getPreviouseUduSuo())) {
            onSend = getKeyboardActions().getOnPrevious();
        } else if (ImeAction.m3839equalsimpl0(i10, companion.m3849getSearcheUduSuo())) {
            onSend = getKeyboardActions().getOnSearch();
        } else if (ImeAction.m3839equalsimpl0(i10, companion.m3850getSendeUduSuo())) {
            onSend = getKeyboardActions().getOnSend();
        } else {
            if (!(ImeAction.m3839equalsimpl0(i10, companion.m3843getDefaulteUduSuo()) ? true : ImeAction.m3839equalsimpl0(i10, companion.m3847getNoneeUduSuo()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            mVar = m.f77947a;
        }
        if (mVar == null) {
            mo737defaultKeyboardActionKlQnJC8(i10);
        }
    }

    public final void setFocusManager(@NotNull FocusManager focusManager) {
        Intrinsics.checkNotNullParameter(focusManager, "<set-?>");
        this.focusManager = focusManager;
    }

    public final void setKeyboardActions(@NotNull KeyboardActions keyboardActions) {
        Intrinsics.checkNotNullParameter(keyboardActions, "<set-?>");
        this.keyboardActions = keyboardActions;
    }
}

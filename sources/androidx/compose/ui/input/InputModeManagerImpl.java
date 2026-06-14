package androidx.compose.ui.input;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.ExperimentalComposeUiApi;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class InputModeManagerImpl implements InputModeManager {

    @NotNull
    private final MutableState inputMode$delegate;

    @NotNull
    private final l onRequestInputModeChange;

    public /* synthetic */ InputModeManagerImpl(int i10, l lVar, kotlin.jvm.internal.l lVar2) {
        this(i10, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.input.InputModeManager
    /* JADX INFO: renamed from: getInputMode-aOaMEAU */
    public int mo2467getInputModeaOaMEAU() {
        return ((InputMode) this.inputMode$delegate.getValue()).m2464unboximpl();
    }

    @Override // androidx.compose.ui.input.InputModeManager
    @ExperimentalComposeUiApi
    /* JADX INFO: renamed from: requestInputMode-iuPiT84 */
    public boolean mo2468requestInputModeiuPiT84(int i10) {
        return ((Boolean) this.onRequestInputModeChange.invoke(InputMode.m2458boximpl(i10))).booleanValue();
    }

    /* JADX INFO: renamed from: setInputMode-iuPiT84, reason: not valid java name */
    public void m2469setInputModeiuPiT84(int i10) {
        this.inputMode$delegate.setValue(InputMode.m2458boximpl(i10));
    }

    private InputModeManagerImpl(int i10, l lVar) {
        this.onRequestInputModeChange = lVar;
        this.inputMode$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(InputMode.m2458boximpl(i10), null, 2, null);
    }
}

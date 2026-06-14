package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class t implements SharingStarted {
    @Override // kotlinx.coroutines.flow.SharingStarted
    @NotNull
    public e command(@NotNull u uVar) {
        return FlowKt.flowOf(SharingCommand.f78806a);
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Eagerly";
    }
}

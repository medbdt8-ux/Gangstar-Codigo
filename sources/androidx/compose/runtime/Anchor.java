package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class Anchor {
    public static final int $stable = 8;
    private int location;

    public Anchor(int i10) {
        this.location = i10;
    }

    public final int getLocation$runtime_release() {
        return this.location;
    }

    public final boolean getValid() {
        return this.location != Integer.MIN_VALUE;
    }

    public final void setLocation$runtime_release(int i10) {
        this.location = i10;
    }

    public final int toIndexFor(@NotNull SlotTable slotTable) {
        return slotTable.anchorIndex(this);
    }

    @NotNull
    public String toString() {
        return super.toString() + "{ location = " + this.location + " }";
    }

    public final int toIndexFor(@NotNull SlotWriter slotWriter) {
        return slotWriter.anchorIndex(this);
    }
}

package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.internal.l;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class VNode {
    public static final int $stable = 8;

    @Nullable
    private a invalidateListener;

    public /* synthetic */ VNode(l lVar) {
        this();
    }

    public abstract void draw(@NotNull DrawScope drawScope);

    @Nullable
    public a getInvalidateListener$ui_release() {
        return this.invalidateListener;
    }

    public final void invalidate() {
        a invalidateListener$ui_release = getInvalidateListener$ui_release();
        if (invalidateListener$ui_release != null) {
            invalidateListener$ui_release.invoke();
        }
    }

    public void setInvalidateListener$ui_release(@Nullable a aVar) {
        this.invalidateListener = aVar;
    }

    private VNode() {
    }
}

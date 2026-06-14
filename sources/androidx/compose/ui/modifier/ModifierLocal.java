package androidx.compose.ui.modifier;

import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.l;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Stable
public abstract class ModifierLocal<T> {

    @NotNull
    private final a defaultFactory;

    public /* synthetic */ ModifierLocal(a aVar, l lVar) {
        this(aVar);
    }

    @NotNull
    public final a getDefaultFactory$ui_release() {
        return this.defaultFactory;
    }

    private ModifierLocal(a aVar) {
        this.defaultFactory = aVar;
    }
}

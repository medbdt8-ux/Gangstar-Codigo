package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface TwoWayConverter<T, V extends AnimationVector> {
    @NotNull
    l getConvertFromVector();

    @NotNull
    l getConvertToVector();
}

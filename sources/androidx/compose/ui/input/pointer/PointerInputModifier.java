package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface PointerInputModifier extends Modifier.Element {

    public static final class DefaultImpls {
        @Deprecated
        public static boolean all(@NotNull PointerInputModifier pointerInputModifier, @NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return PointerInputModifier.super.all(predicate);
        }

        @Deprecated
        public static boolean any(@NotNull PointerInputModifier pointerInputModifier, @NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return PointerInputModifier.super.any(predicate);
        }

        @Deprecated
        public static <R> R foldIn(@NotNull PointerInputModifier pointerInputModifier, R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) PointerInputModifier.super.foldIn(r10, operation);
        }

        @Deprecated
        public static <R> R foldOut(@NotNull PointerInputModifier pointerInputModifier, R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) PointerInputModifier.super.foldOut(r10, operation);
        }

        @Deprecated
        @NotNull
        public static Modifier then(@NotNull PointerInputModifier pointerInputModifier, @NotNull Modifier other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return PointerInputModifier.super.then(other);
        }
    }

    @NotNull
    PointerInputFilter getPointerInputFilter();
}

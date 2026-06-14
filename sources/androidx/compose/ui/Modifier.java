package androidx.compose.ui;

import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Stable
public interface Modifier {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion implements Modifier {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Override // androidx.compose.ui.Modifier
        public boolean all(@NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return true;
        }

        @Override // androidx.compose.ui.Modifier
        public boolean any(@NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return false;
        }

        @Override // androidx.compose.ui.Modifier
        public <R> R foldIn(R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return r10;
        }

        @Override // androidx.compose.ui.Modifier
        public <R> R foldOut(R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return r10;
        }

        @Override // androidx.compose.ui.Modifier
        @NotNull
        public Modifier then(@NotNull Modifier other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other;
        }

        @NotNull
        public String toString() {
            return "Modifier";
        }
    }

    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static Modifier then(@NotNull Modifier modifier, @NotNull Modifier other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Modifier.super.then(other);
        }
    }

    public interface Element extends Modifier {

        public static final class DefaultImpls {
            @Deprecated
            public static boolean all(@NotNull Element element, @NotNull l predicate) {
                Intrinsics.checkNotNullParameter(predicate, "predicate");
                return Element.super.all(predicate);
            }

            @Deprecated
            public static boolean any(@NotNull Element element, @NotNull l predicate) {
                Intrinsics.checkNotNullParameter(predicate, "predicate");
                return Element.super.any(predicate);
            }

            @Deprecated
            public static <R> R foldIn(@NotNull Element element, R r10, @NotNull p operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                return (R) Element.super.foldIn(r10, operation);
            }

            @Deprecated
            public static <R> R foldOut(@NotNull Element element, R r10, @NotNull p operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                return (R) Element.super.foldOut(r10, operation);
            }

            @Deprecated
            @NotNull
            public static Modifier then(@NotNull Element element, @NotNull Modifier other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return Element.super.then(other);
            }
        }

        @Override // androidx.compose.ui.Modifier
        default boolean all(@NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return ((Boolean) predicate.invoke(this)).booleanValue();
        }

        @Override // androidx.compose.ui.Modifier
        default boolean any(@NotNull l predicate) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            return ((Boolean) predicate.invoke(this)).booleanValue();
        }

        @Override // androidx.compose.ui.Modifier
        default <R> R foldIn(R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) operation.invoke(r10, this);
        }

        @Override // androidx.compose.ui.Modifier
        default <R> R foldOut(R r10, @NotNull p operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return (R) operation.invoke(this, r10);
        }
    }

    boolean all(@NotNull l lVar);

    boolean any(@NotNull l lVar);

    <R> R foldIn(R r10, @NotNull p pVar);

    <R> R foldOut(R r10, @NotNull p pVar);

    @NotNull
    default Modifier then(@NotNull Modifier other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other == Companion ? this : new CombinedModifier(this, other);
    }
}

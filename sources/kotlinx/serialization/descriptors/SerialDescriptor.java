package kotlinx.serialization.descriptors;

import cd.g;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface SerialDescriptor {

    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static List<Annotation> getAnnotations(@NotNull SerialDescriptor serialDescriptor) {
            return SerialDescriptor.super.getAnnotations();
        }

        @Deprecated
        public static boolean isInline(@NotNull SerialDescriptor serialDescriptor) {
            return SerialDescriptor.super.isInline();
        }

        @Deprecated
        public static boolean isNullable(@NotNull SerialDescriptor serialDescriptor) {
            return SerialDescriptor.super.isNullable();
        }
    }

    @NotNull
    default List<Annotation> getAnnotations() {
        return b0.emptyList();
    }

    @NotNull
    List<Annotation> getElementAnnotations(int i10);

    @NotNull
    SerialDescriptor getElementDescriptor(int i10);

    int getElementIndex(@NotNull String str);

    @NotNull
    String getElementName(int i10);

    int getElementsCount();

    @NotNull
    g getKind();

    @NotNull
    String getSerialName();

    boolean isElementOptional(int i10);

    default boolean isInline() {
        return false;
    }

    default boolean isNullable() {
        return false;
    }
}

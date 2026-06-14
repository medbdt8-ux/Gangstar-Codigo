package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class EnumsKt {
    @NotNull
    public static final <T extends Enum<T>> KSerializer createAnnotatedEnumSerializer(@NotNull String serialName, @NotNull T[] values, @NotNull String[] names, @NotNull Annotation[][] entryAnnotations, @Nullable Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(entryAnnotations, "entryAnnotations");
        b0 b0Var = new b0(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                b0Var.pushClassAnnotation(annotation);
            }
        }
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            T t10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) kotlin.collections.n.getOrNull(names, i11);
            if (strName == null) {
                strName = t10.name();
            }
            PluginGeneratedSerialDescriptor.addElement$default(b0Var, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) kotlin.collections.n.getOrNull(entryAnnotations, i11);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    b0Var.pushAnnotation(annotation2);
                }
            }
            i10++;
            i11 = i12;
        }
        return new d0(serialName, values, b0Var);
    }

    @NotNull
    public static final <T extends Enum<T>> KSerializer createMarkedEnumSerializer(@NotNull String serialName, @NotNull T[] values, @NotNull String[] names, @NotNull Annotation[][] annotations) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        b0 b0Var = new b0(serialName, values.length);
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            T t10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) kotlin.collections.n.getOrNull(names, i11);
            if (strName == null) {
                strName = t10.name();
            }
            PluginGeneratedSerialDescriptor.addElement$default(b0Var, strName, false, 2, null);
            Annotation[] annotationArr = (Annotation[]) kotlin.collections.n.getOrNull(annotations, i11);
            if (annotationArr != null) {
                for (Annotation annotation : annotationArr) {
                    b0Var.pushAnnotation(annotation);
                }
            }
            i10++;
            i11 = i12;
        }
        return new d0(serialName, values, b0Var);
    }

    @NotNull
    public static final <T extends Enum<T>> KSerializer createSimpleEnumSerializer(@NotNull String serialName, @NotNull T[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new d0(serialName, values);
    }
}

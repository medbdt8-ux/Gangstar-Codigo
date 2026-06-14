package io.bidmachine.util.conversion;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface TypeConversion<T> {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object toOrDefault$default(TypeConversion typeConversion, Object obj, Object obj2, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toOrDefault");
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        return typeConversion.toOrDefault(obj, obj2);
    }

    @Nullable
    T toOrDefault(@Nullable Object obj, @Nullable T t10);

    @Nullable
    T toOrDefault(@Nullable String str, @Nullable T t10);

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object toOrDefault$default(TypeConversion typeConversion, String str, Object obj, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toOrDefault");
        }
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return typeConversion.toOrDefault(str, obj);
    }
}

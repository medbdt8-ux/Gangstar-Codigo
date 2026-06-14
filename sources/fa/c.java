package fa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Function;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    boolean contains(@NonNull Object obj);

    default boolean getBoolean(@NonNull Object obj) {
        return getBoolean(obj, false);
    }

    boolean getBoolean(@NonNull Object obj, boolean z10);

    @Nullable
    default Boolean getBooleanOrNull(@NonNull Object obj) {
        return getBooleanOrNull(obj, Boolean.FALSE);
    }

    @Nullable
    Boolean getBooleanOrNull(@NonNull Object obj, @Nullable Boolean bool);

    default double getDouble(@NonNull Object obj) {
        return getDouble(obj, 0.0d);
    }

    double getDouble(@NonNull Object obj, double d10);

    @Nullable
    default Double getDoubleOrNull(@NonNull Object obj) {
        return getDoubleOrNull(obj, null);
    }

    @Nullable
    Double getDoubleOrNull(@NonNull Object obj, @Nullable Double d10);

    default float getFloat(@NonNull Object obj) {
        return getFloat(obj, 0.0f);
    }

    float getFloat(@NonNull Object obj, float f10);

    @Nullable
    default Float getFloatOrNull(@NonNull Object obj) {
        return getFloatOrNull(obj, null);
    }

    @Nullable
    Float getFloatOrNull(@NonNull Object obj, @Nullable Float f10);

    default int getInteger(@NonNull Object obj) {
        return getInteger(obj, 0);
    }

    int getInteger(@NonNull Object obj, int i10);

    @Nullable
    default Integer getIntegerOrNull(@NonNull Object obj) {
        return getIntegerOrNull(obj, null);
    }

    @Nullable
    Integer getIntegerOrNull(@NonNull Object obj, @Nullable Integer num);

    @Nullable
    List<Object> getListOrNull(@NonNull Object obj);

    @Nullable
    Map<Object, Object> getMapOrNull(@NonNull Object obj);

    @Nullable
    default Object getObjectOrNull(@NonNull Object obj) {
        return getObjectOrNull(obj, null);
    }

    @Nullable
    Object getObjectOrNull(@NonNull Object obj, @Nullable Object obj2);

    @Nullable
    default <T> T getOrNull(@NonNull Object obj) throws Exception {
        return (T) getOrNull(obj, null);
    }

    @Nullable
    <T> T getOrNull(@NonNull Object obj, @Nullable T t10) throws Exception;

    @Nullable
    default <T> T getOrNullSafely(@NonNull Object obj, @NonNull Function<Object, T> function) {
        return (T) getOrNullSafely(obj, null, function);
    }

    @Nullable
    default String getStringOrNull(@NonNull Object obj) {
        return getStringOrNull(obj, null);
    }

    @Nullable
    String getStringOrNull(@NonNull Object obj, @Nullable String str);

    @Nullable
    default <T> T getOrNullSafely(@NonNull Object obj, @Nullable T t10, @NonNull Function<Object, T> function) {
        try {
            Object objectOrNull = getObjectOrNull(obj, t10);
            if (objectOrNull == null) {
                return null;
            }
            return function.apply(objectOrNull);
        } catch (Exception unused) {
            return t10;
        }
    }
}

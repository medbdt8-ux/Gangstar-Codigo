package aa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Function;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface k extends fa.c {
    @Override // fa.c
    /* synthetic */ boolean contains(@NonNull Object obj);

    /* bridge */ /* synthetic */ default boolean getBoolean(@NonNull Object obj) {
        return super.getBoolean(obj);
    }

    @Override // fa.c
    /* synthetic */ boolean getBoolean(@NonNull Object obj, boolean z10);

    @Nullable
    /* bridge */ /* synthetic */ default Boolean getBooleanOrNull(@NonNull Object obj) {
        return super.getBooleanOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Boolean getBooleanOrNull(@NonNull Object obj, @Nullable Boolean bool);

    /* bridge */ /* synthetic */ default double getDouble(@NonNull Object obj) {
        return super.getDouble(obj);
    }

    @Override // fa.c
    /* synthetic */ double getDouble(@NonNull Object obj, double d10);

    @Nullable
    /* bridge */ /* synthetic */ default Double getDoubleOrNull(@NonNull Object obj) {
        return super.getDoubleOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Double getDoubleOrNull(@NonNull Object obj, @Nullable Double d10);

    /* bridge */ /* synthetic */ default float getFloat(@NonNull Object obj) {
        return super.getFloat(obj);
    }

    @Override // fa.c
    /* synthetic */ float getFloat(@NonNull Object obj, float f10);

    @Nullable
    /* bridge */ /* synthetic */ default Float getFloatOrNull(@NonNull Object obj) {
        return super.getFloatOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Float getFloatOrNull(@NonNull Object obj, @Nullable Float f10);

    /* bridge */ /* synthetic */ default int getInteger(@NonNull Object obj) {
        return super.getInteger(obj);
    }

    @Override // fa.c
    /* synthetic */ int getInteger(@NonNull Object obj, int i10);

    @Nullable
    /* bridge */ /* synthetic */ default Integer getIntegerOrNull(@NonNull Object obj) {
        return super.getIntegerOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Integer getIntegerOrNull(@NonNull Object obj, @Nullable Integer num);

    @Override // fa.c
    @Nullable
    /* synthetic */ List getListOrNull(@NonNull Object obj);

    @Override // fa.c
    @Nullable
    /* synthetic */ Map getMapOrNull(@NonNull Object obj);

    @Nullable
    /* bridge */ /* synthetic */ default Object getObjectOrNull(@NonNull Object obj) {
        return super.getObjectOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Object getObjectOrNull(@NonNull Object obj, @Nullable Object obj2);

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNull(@NonNull Object obj) throws Exception {
        return super.getOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ Object getOrNull(@NonNull Object obj, @Nullable Object obj2) throws Exception;

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNullSafely(@NonNull Object obj, @NonNull Function function) {
        return super.getOrNullSafely(obj, function);
    }

    @Nullable
    /* bridge */ /* synthetic */ default String getStringOrNull(@NonNull Object obj) {
        return super.getStringOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    /* synthetic */ String getStringOrNull(@NonNull Object obj, @Nullable String str);

    @Nullable
    /* bridge */ /* synthetic */ default Object getOrNullSafely(@NonNull Object obj, @Nullable Object obj2, @NonNull Function function) {
        return super.getOrNullSafely(obj, obj2, function);
    }
}

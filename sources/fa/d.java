package fa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.Function;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f54799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54800b;

    public d() {
        this(new ConcurrentHashMap(), new e());
    }

    public void clear() {
        getParams().clear();
    }

    @Override // fa.c
    public boolean contains(@NonNull Object obj) {
        return getParams().containsKey(obj);
    }

    @Override // fa.c, aa.k
    public /* bridge */ /* synthetic */ boolean getBoolean(@NonNull Object obj) {
        return super.getBoolean(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Boolean getBooleanOrNull(@NonNull Object obj) {
        return super.getBooleanOrNull(obj);
    }

    @Override // fa.c, aa.k
    public /* bridge */ /* synthetic */ double getDouble(@NonNull Object obj) {
        return super.getDouble(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Double getDoubleOrNull(@NonNull Object obj) {
        return super.getDoubleOrNull(obj);
    }

    @Override // fa.c, aa.k
    public /* bridge */ /* synthetic */ float getFloat(@NonNull Object obj) {
        return super.getFloat(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Float getFloatOrNull(@NonNull Object obj) {
        return super.getFloatOrNull(obj);
    }

    @Override // fa.c, aa.k
    public /* bridge */ /* synthetic */ int getInteger(@NonNull Object obj) {
        return super.getInteger(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Integer getIntegerOrNull(@NonNull Object obj) {
        return super.getIntegerOrNull(obj);
    }

    @Override // fa.c
    @Nullable
    public List<Object> getListOrNull(@NonNull Object obj) {
        return this.f54800b.toListOrNull(getObjectOrNull(obj, null));
    }

    @Override // fa.c
    @Nullable
    public Map<Object, Object> getMapOrNull(@NonNull Object obj) {
        return this.f54800b.toMapOrNull(getObjectOrNull(obj, null));
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Object getObjectOrNull(@NonNull Object obj) {
        return super.getObjectOrNull(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNull(@NonNull Object obj) throws Exception {
        return super.getOrNull(obj);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNullSafely(@NonNull Object obj, @NonNull Function function) {
        return super.getOrNullSafely(obj, function);
    }

    @NonNull
    public Map<Object, Object> getParams() {
        return this.f54799a;
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ String getStringOrNull(@NonNull Object obj) {
        return super.getStringOrNull(obj);
    }

    public void put(@NonNull Object obj, @NonNull Object obj2) {
        getParams().put(obj, obj2);
    }

    public void setParams(@Nullable Map<Object, Object> map) {
        clear();
        if (map != null) {
            getParams().putAll(map);
        }
    }

    public d(@NonNull Map<Object, Object> map, @NonNull b bVar) {
        this.f54799a = map;
        this.f54800b = bVar;
    }

    @Override // fa.c
    public boolean getBoolean(@NonNull Object obj, boolean z10) {
        return this.f54800b.toBoolean(getObjectOrNull(obj, Boolean.valueOf(z10)), z10);
    }

    @Override // fa.c
    @Nullable
    public Boolean getBooleanOrNull(@NonNull Object obj, @Nullable Boolean bool) {
        return this.f54800b.toBooleanOrNull(getObjectOrNull(obj, bool), bool);
    }

    @Override // fa.c
    public double getDouble(@NonNull Object obj, double d10) {
        return this.f54800b.toDouble(getObjectOrNull(obj, Double.valueOf(d10)), d10);
    }

    @Override // fa.c
    @Nullable
    public Double getDoubleOrNull(@NonNull Object obj, @Nullable Double d10) {
        return this.f54800b.toDoubleOrNull(getObjectOrNull(obj, d10), d10);
    }

    @Override // fa.c
    public float getFloat(@NonNull Object obj, float f10) {
        return this.f54800b.toFloat(getObjectOrNull(obj, Float.valueOf(f10)), f10);
    }

    @Override // fa.c
    @Nullable
    public Float getFloatOrNull(@NonNull Object obj, @Nullable Float f10) {
        return this.f54800b.toFloatOrNull(getObjectOrNull(obj, f10), f10);
    }

    @Override // fa.c
    public int getInteger(@NonNull Object obj, int i10) {
        return this.f54800b.toInteger(getObjectOrNull(obj, Integer.valueOf(i10)), i10);
    }

    @Override // fa.c
    @Nullable
    public Integer getIntegerOrNull(@NonNull Object obj, @Nullable Integer num) {
        return this.f54800b.toIntegerOrNull(getObjectOrNull(obj, num), num);
    }

    @Override // fa.c
    @Nullable
    public Object getObjectOrNull(@NonNull Object obj, @Nullable Object obj2) {
        return contains(obj) ? getParams().get(obj) : obj2;
    }

    @Override // fa.c
    @Nullable
    public <T> T getOrNull(@NonNull Object obj, @Nullable T t10) throws Exception {
        return (T) this.f54800b.toOrNull(getObjectOrNull(obj, t10), t10);
    }

    @Override // fa.c, aa.k
    @Nullable
    public /* bridge */ /* synthetic */ Object getOrNullSafely(@NonNull Object obj, @Nullable Object obj2, @NonNull Function function) {
        return super.getOrNullSafely(obj, obj2, function);
    }

    @Override // fa.c
    @Nullable
    public String getStringOrNull(@NonNull Object obj, @Nullable String str) {
        return this.f54800b.toStringOrNull(getObjectOrNull(obj, str), str);
    }
}

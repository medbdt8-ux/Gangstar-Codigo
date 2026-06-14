package ba;

import io.bidmachine.util.conversion.TypeConversion;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements TypeConversion {
    protected abstract Object to(Object obj);

    protected abstract Object to(String str);

    @Override // io.bidmachine.util.conversion.TypeConversion
    @Nullable
    public Object toOrDefault(@Nullable Object obj, @Nullable Object obj2) {
        Object obj3;
        return (obj == null || (obj3 = to(obj)) == null) ? obj2 : obj3;
    }

    @Override // io.bidmachine.util.conversion.TypeConversion
    @Nullable
    public Object toOrDefault(@Nullable String str, @Nullable Object obj) {
        Object obj2;
        return (str == null || (obj2 = to(str)) == null) ? obj : obj2;
    }
}

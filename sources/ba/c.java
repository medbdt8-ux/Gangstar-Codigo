package ba;

import io.bidmachine.util.conversion.TypeConversion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double to(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value instanceof Integer ? Double.valueOf(((Number) value).intValue()) : value instanceof Long ? Double.valueOf(((Number) value).longValue()) : value instanceof String ? (Double) TypeConversion.toOrDefault$default((TypeConversion) this, (String) value, (Object) null, 2, (Object) null) : to(value.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double to(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return Double.valueOf(Double.parseDouble(value));
        } catch (Throwable unused) {
            return null;
        }
    }
}

package ba;

import io.bidmachine.util.conversion.TypeConversion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float to(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value instanceof Integer ? Float.valueOf(((Number) value).intValue()) : value instanceof Long ? Float.valueOf(((Number) value).longValue()) : value instanceof String ? (Float) TypeConversion.toOrDefault$default((TypeConversion) this, (String) value, (Object) null, 2, (Object) null) : to(value.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float to(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return Float.valueOf(Float.parseFloat(value));
        } catch (Throwable unused) {
            return null;
        }
    }
}

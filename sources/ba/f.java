package ba;

import io.bidmachine.util.conversion.TypeConversion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long to(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Number) {
            return Long.valueOf(((Number) value).longValue());
        }
        if (value instanceof String) {
            return (Long) TypeConversion.toOrDefault$default((TypeConversion) this, (String) value, (Object) null, 2, (Object) null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Long to(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return Long.valueOf(Long.parseLong(value));
        } catch (Throwable unused) {
            return null;
        }
    }
}

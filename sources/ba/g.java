package ba;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String to(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ba.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String to(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }
}

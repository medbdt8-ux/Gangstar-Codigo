package io.ktor.util;

import com.ironsource.D5;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pc.g;

/* JADX INFO: loaded from: classes10.dex */
final class q implements Map.Entry, g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f69992b;

    public q(Object obj, Object obj2) {
        this.f69991a = obj;
        this.f69992b = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f69991a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f69992b;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        Intrinsics.checkNotNull(key);
        int iHashCode = key.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        Object value = getValue();
        Intrinsics.checkNotNull(value);
        return iHashCode + value.hashCode();
    }

    @Override // java.util.Map.Entry
    public void setValue(Object obj) {
        this.f69992b = obj;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append(D5.T);
        sb2.append(getValue());
        return sb2.toString();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        setValue(obj);
        return getValue();
    }
}

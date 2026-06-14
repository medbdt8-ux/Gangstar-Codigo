package io.odeeo.internal.v0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends j {
    public static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}

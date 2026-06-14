package io.bidmachine.rendering.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public abstract class j {
    public static final boolean a(int i10) {
        return ((i10 >> 24) & 255) == 255;
    }

    public static final int[] a(Object[] objArr, oc.l transform) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int[] iArr = new int[objArr.length];
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Integer num = (Integer) transform.invoke(objArr[i10]);
            if (num != null) {
                iArr[i10] = num.intValue();
            }
        }
        return iArr;
    }
}

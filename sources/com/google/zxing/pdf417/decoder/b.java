package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.PDF417Common;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f30756a = new HashMap();

    b() {
    }

    Integer a(int i10) {
        return (Integer) this.f30756a.get(Integer.valueOf(i10));
    }

    int[] b() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry entry : this.f30756a.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > iIntValue) {
                iIntValue = ((Integer) entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add((Integer) entry.getKey());
            } else if (((Integer) entry.getValue()).intValue() == iIntValue) {
                arrayList.add((Integer) entry.getKey());
            }
        }
        return PDF417Common.toIntArray(arrayList);
    }

    void c(int i10) {
        Integer num = (Integer) this.f30756a.get(Integer.valueOf(i10));
        if (num == null) {
            num = 0;
        }
        this.f30756a.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
    }
}

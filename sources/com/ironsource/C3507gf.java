package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3507gf extends H4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3507gf(@NotNull AbstractC3747v0 adUnitData, @NotNull pg waterfallInstances) {
        super(adUnitData, waterfallInstances);
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
    }

    private final int b(AbstractC3814z abstractC3814z) {
        return abstractC3814z.h().l();
    }

    @Override // com.ironsource.F
    protected boolean a(@NotNull AbstractC3814z instance, @NotNull pg waterfallInstances) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
        return a(waterfallInstances) < b(instance);
    }

    private final int a(pg pgVar) {
        Integer num;
        List<AbstractC3814z> listB = pgVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((AbstractC3814z) obj).w()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(b((AbstractC3814z) it.next()));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(b((AbstractC3814z) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }
}

package io.odeeo.internal.d;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class n0 extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f71118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f71119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f71120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0[] f71121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object[] f71122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<Object, Integer> f71123l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Collection<? extends e0> collection, io.odeeo.internal.c0.f0 f0Var) {
        super(false, f0Var);
        int windowCount = 0;
        int size = collection.size();
        this.f71119h = new int[size];
        this.f71120i = new int[size];
        this.f71121j = new y0[size];
        this.f71122k = new Object[size];
        this.f71123l = new HashMap<>();
        int periodCount = 0;
        int i10 = 0;
        for (e0 e0Var : collection) {
            this.f71121j[i10] = e0Var.getTimeline();
            this.f71120i[i10] = windowCount;
            this.f71119h[i10] = periodCount;
            windowCount += this.f71121j[i10].getWindowCount();
            periodCount += this.f71121j[i10].getPeriodCount();
            this.f71122k[i10] = e0Var.getUid();
            this.f71123l.put(this.f71122k[i10], Integer.valueOf(i10));
            i10++;
        }
        this.f71117f = windowCount;
        this.f71118g = periodCount;
    }

    public List<y0> a() {
        return Arrays.asList(this.f71121j);
    }

    @Override // io.odeeo.internal.d.a
    public int c(int i10) {
        return io.odeeo.internal.s0.g0.binarySearchFloor(this.f71119h, i10 + 1, false, false);
    }

    @Override // io.odeeo.internal.d.a
    public int d(int i10) {
        return io.odeeo.internal.s0.g0.binarySearchFloor(this.f71120i, i10 + 1, false, false);
    }

    @Override // io.odeeo.internal.d.a
    public Object e(int i10) {
        return this.f71122k[i10];
    }

    @Override // io.odeeo.internal.d.a
    public int f(int i10) {
        return this.f71119h[i10];
    }

    @Override // io.odeeo.internal.d.a
    public int g(int i10) {
        return this.f71120i[i10];
    }

    @Override // io.odeeo.internal.d.y0
    public int getPeriodCount() {
        return this.f71118g;
    }

    @Override // io.odeeo.internal.d.y0
    public int getWindowCount() {
        return this.f71117f;
    }

    @Override // io.odeeo.internal.d.a
    public y0 h(int i10) {
        return this.f71121j[i10];
    }

    @Override // io.odeeo.internal.d.a
    public int a(Object obj) {
        Integer num = this.f71123l.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}

package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class e3 extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f21932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f21934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f21935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s3[] f21936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object[] f21937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final HashMap f21938m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Collection<? extends s2> collection, com.google.android.exoplayer2.source.s0 s0Var) {
        super(false, s0Var);
        int windowCount = 0;
        int size = collection.size();
        this.f21934i = new int[size];
        this.f21935j = new int[size];
        this.f21936k = new s3[size];
        this.f21937l = new Object[size];
        this.f21938m = new HashMap();
        int periodCount = 0;
        int i10 = 0;
        for (s2 s2Var : collection) {
            this.f21936k[i10] = s2Var.getTimeline();
            this.f21935j[i10] = windowCount;
            this.f21934i[i10] = periodCount;
            windowCount += this.f21936k[i10].getWindowCount();
            periodCount += this.f21936k[i10].getPeriodCount();
            this.f21937l[i10] = s2Var.getUid();
            this.f21938m.put(this.f21937l[i10], Integer.valueOf(i10));
            i10++;
        }
        this.f21932g = windowCount;
        this.f21933h = periodCount;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected int f(Object obj) {
        Integer num = (Integer) this.f21938m.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected int g(int i10) {
        return Util.binarySearchFloor(this.f21934i, i10 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getPeriodCount() {
        return this.f21933h;
    }

    @Override // com.google.android.exoplayer2.s3
    public int getWindowCount() {
        return this.f21932g;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected int h(int i10) {
        return Util.binarySearchFloor(this.f21935j, i10 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected Object i(int i10) {
        return this.f21937l[i10];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected int j(int i10) {
        return this.f21934i[i10];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected int k(int i10) {
        return this.f21935j[i10];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    protected s3 n(int i10) {
        return this.f21936k[i10];
    }

    List o() {
        return Arrays.asList(this.f21936k);
    }
}

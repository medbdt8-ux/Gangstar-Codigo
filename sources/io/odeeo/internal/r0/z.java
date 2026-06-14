package io.odeeo.internal.r0;

import io.odeeo.internal.r0.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public class z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Comparator<b> f74787h = new Comparator() { // from class: xb.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return z.a((z.b) obj, (z.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Comparator<b> f74788i = new Comparator() { // from class: xb.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((z.b) obj).f74798c, ((z.b) obj2).f74798c);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74789a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74795g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b[] f74791c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f74790b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74792d = -1;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f74798c;

        public b() {
        }
    }

    public z(int i10) {
        this.f74789a = i10;
    }

    public static /* synthetic */ int a(b bVar, b bVar2) {
        return bVar.f74796a - bVar2.f74796a;
    }

    public void addSample(int i10, float f10) {
        b bVar;
        a();
        int i11 = this.f74795g;
        if (i11 > 0) {
            b[] bVarArr = this.f74791c;
            int i12 = i11 - 1;
            this.f74795g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f74793e;
        this.f74793e = i13 + 1;
        bVar.f74796a = i13;
        bVar.f74797b = i10;
        bVar.f74798c = f10;
        this.f74790b.add(bVar);
        this.f74794f += i10;
        while (true) {
            int i14 = this.f74794f;
            int i15 = this.f74789a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f74790b.get(0);
            int i17 = bVar2.f74797b;
            if (i17 <= i16) {
                this.f74794f -= i17;
                this.f74790b.remove(0);
                int i18 = this.f74795g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f74791c;
                    this.f74795g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f74797b = i17 - i16;
                this.f74794f -= i16;
            }
        }
    }

    public float getPercentile(float f10) {
        b();
        float f11 = f10 * this.f74794f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f74790b.size(); i11++) {
            b bVar = this.f74790b.get(i11);
            i10 += bVar.f74797b;
            if (i10 >= f11) {
                return bVar.f74798c;
            }
        }
        if (this.f74790b.isEmpty()) {
            return Float.NaN;
        }
        return this.f74790b.get(r5.size() - 1).f74798c;
    }

    public void reset() {
        this.f74790b.clear();
        this.f74792d = -1;
        this.f74793e = 0;
        this.f74794f = 0;
    }

    public final void a() {
        if (this.f74792d != 1) {
            Collections.sort(this.f74790b, f74787h);
            this.f74792d = 1;
        }
    }

    public final void b() {
        if (this.f74792d != 0) {
            Collections.sort(this.f74790b, f74788i);
            this.f74792d = 0;
        }
    }
}

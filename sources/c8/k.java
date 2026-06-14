package c8;

import c8.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f5105h = new Comparator() { // from class: c8.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.e((k.b) obj, (k.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f5106i = new Comparator() { // from class: c8.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.f((k.b) obj, (k.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5107a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5113g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f5109c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f5108b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5110d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5116c;

        private b() {
        }
    }

    public k(int i10) {
        this.f5107a = i10;
    }

    private void c() {
        if (this.f5110d != 1) {
            Collections.sort(this.f5108b, f5105h);
            this.f5110d = 1;
        }
    }

    private void d() {
        if (this.f5110d != 0) {
            Collections.sort(this.f5108b, f5106i);
            this.f5110d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int e(b bVar, b bVar2) {
        return bVar.f5114a - bVar2.f5114a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(b bVar, b bVar2) {
        return Float.compare(bVar.f5116c, bVar2.f5116c);
    }

    public void addSample(int i10, float f10) {
        b bVar;
        c();
        int i11 = this.f5113g;
        if (i11 > 0) {
            b[] bVarArr = this.f5109c;
            int i12 = i11 - 1;
            this.f5113g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f5111e;
        this.f5111e = i13 + 1;
        bVar.f5114a = i13;
        bVar.f5115b = i10;
        bVar.f5116c = f10;
        this.f5108b.add(bVar);
        this.f5112f += i10;
        while (true) {
            int i14 = this.f5112f;
            int i15 = this.f5107a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = (b) this.f5108b.get(0);
            int i17 = bVar2.f5115b;
            if (i17 <= i16) {
                this.f5112f -= i17;
                this.f5108b.remove(0);
                int i18 = this.f5113g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f5109c;
                    this.f5113g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f5115b = i17 - i16;
                this.f5112f -= i16;
            }
        }
    }

    public float getPercentile(float f10) {
        d();
        float f11 = f10 * this.f5112f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f5108b.size(); i11++) {
            b bVar = (b) this.f5108b.get(i11);
            i10 += bVar.f5115b;
            if (i10 >= f11) {
                return bVar.f5116c;
            }
        }
        if (this.f5108b.isEmpty()) {
            return Float.NaN;
        }
        return ((b) this.f5108b.get(r5.size() - 1)).f5116c;
    }

    public void reset() {
        this.f5108b.clear();
        this.f5110d = -1;
        this.f5111e = 0;
        this.f5112f = 0;
    }
}

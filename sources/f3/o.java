package f3;

import f3.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f54707h = new Comparator() { // from class: f3.m
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return o.e((o.b) obj, (o.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f54708i = new Comparator() { // from class: f3.n
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return o.f((o.b) obj, (o.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54709a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54715g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f54711c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f54710b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54712d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f54717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f54718c;

        private b() {
        }
    }

    public o(int i10) {
        this.f54709a = i10;
    }

    private void c() {
        if (this.f54712d != 1) {
            Collections.sort(this.f54710b, f54707h);
            this.f54712d = 1;
        }
    }

    private void d() {
        if (this.f54712d != 0) {
            Collections.sort(this.f54710b, f54708i);
            this.f54712d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int e(b bVar, b bVar2) {
        return bVar.f54716a - bVar2.f54716a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(b bVar, b bVar2) {
        return Float.compare(bVar.f54718c, bVar2.f54718c);
    }

    public void addSample(int i10, float f10) {
        b bVar;
        c();
        int i11 = this.f54715g;
        if (i11 > 0) {
            b[] bVarArr = this.f54711c;
            int i12 = i11 - 1;
            this.f54715g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f54713e;
        this.f54713e = i13 + 1;
        bVar.f54716a = i13;
        bVar.f54717b = i10;
        bVar.f54718c = f10;
        this.f54710b.add(bVar);
        this.f54714f += i10;
        while (true) {
            int i14 = this.f54714f;
            int i15 = this.f54709a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = (b) this.f54710b.get(0);
            int i17 = bVar2.f54717b;
            if (i17 <= i16) {
                this.f54714f -= i17;
                this.f54710b.remove(0);
                int i18 = this.f54715g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f54711c;
                    this.f54715g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f54717b = i17 - i16;
                this.f54714f -= i16;
            }
        }
    }

    public float getPercentile(float f10) {
        d();
        float f11 = f10 * this.f54714f;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f54710b.size(); i11++) {
            b bVar = (b) this.f54710b.get(i11);
            i10 += bVar.f54717b;
            if (i10 >= f11) {
                return bVar.f54718c;
            }
        }
        if (this.f54710b.isEmpty()) {
            return Float.NaN;
        }
        return ((b) this.f54710b.get(r5.size() - 1)).f54718c;
    }

    public void reset() {
        this.f54710b.clear();
        this.f54712d = -1;
        this.f54713e = 0;
        this.f54714f = 0;
    }
}

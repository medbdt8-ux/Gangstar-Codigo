package p4;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f81544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f81545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81546c;

    public b(int i10, int i11) {
        this.f81544a = i10;
        this.f81545b = i11;
        this.f81546c = i10;
    }

    int a(int i10) {
        if (i10 == 0) {
            return this.f81546c;
        }
        if ((i10 < 200 || i10 >= 400) && i10 < 500) {
            this.f81546c = -1;
        } else {
            int i11 = this.f81546c;
            int i12 = i11 * 2;
            int i13 = this.f81545b;
            if (i12 <= i13) {
                i13 = i11 * 2;
            }
            this.f81546c = i13;
        }
        return this.f81546c;
    }

    void b(int i10, int i11) {
        if (this.f81544a == i10 && this.f81545b == i11) {
            return;
        }
        this.f81544a = i10;
        this.f81545b = i11;
        this.f81546c = i10;
    }

    void c() {
        this.f81546c = this.f81544a;
    }
}

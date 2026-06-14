package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77208b;

    public /* synthetic */ n(int i10, int i11) {
        this.f77207a = i11;
        this.f77208b = i10;
    }

    @Override // j$.time.temporal.m
    public final l b(l lVar) {
        switch (this.f77207a) {
            case 0:
                int iG = lVar.g(a.DAY_OF_WEEK);
                int i10 = this.f77208b;
                if (iG == i10) {
                    return lVar;
                }
                return lVar.l(iG - i10 >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int iG2 = lVar.g(a.DAY_OF_WEEK);
                int i11 = this.f77208b;
                if (iG2 == i11) {
                    return lVar;
                }
                return lVar.c(i11 - iG2 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}

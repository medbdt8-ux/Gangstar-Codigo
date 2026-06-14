package j$.time.format;

/* JADX INFO: renamed from: j$.time.format.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4105d implements InterfaceC4107f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f77082a;

    C4105d(char c10) {
        this.f77082a = c10;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        sb2.append(this.f77082a);
        return true;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        if (i10 == charSequence.length()) {
            return ~i10;
        }
        char cCharAt = charSequence.charAt(i10);
        char c10 = this.f77082a;
        return (cCharAt == c10 || (!wVar.k() && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c10) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c10)))) ? i10 + 1 : ~i10;
    }

    public final String toString() {
        char c10 = this.f77082a;
        if (c10 == '\'') {
            return "''";
        }
        return "'" + c10 + "'";
    }
}

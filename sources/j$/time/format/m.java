package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class m extends n {
    @Override // j$.time.format.n
    protected final n e(String str, String str2, n nVar) {
        return new m(str, str2, nVar, 0);
    }

    @Override // j$.time.format.n
    protected final boolean c(char c10, char c11) {
        return w.c(c10, c11);
    }

    @Override // j$.time.format.n
    protected final boolean h(CharSequence charSequence, int i10, int i11) {
        int length = this.f77103a.length();
        if (length > i11 - i10) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i14 = i12 + 1;
            int i15 = i10 + 1;
            if (!w.c(this.f77103a.charAt(i12), charSequence.charAt(i10))) {
                return false;
            }
            i10 = i15;
            length = i13;
            i12 = i14;
        }
    }
}

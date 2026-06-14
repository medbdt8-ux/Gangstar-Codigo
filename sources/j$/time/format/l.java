package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class l implements InterfaceC4107f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC4107f f77100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f77102c;

    l(InterfaceC4107f interfaceC4107f, int i10, char c10) {
        this.f77100a = interfaceC4107f;
        this.f77101b = i10;
        this.f77102c = c10;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        int length = sb2.length();
        if (!this.f77100a.p(zVar, sb2)) {
            return false;
        }
        int length2 = sb2.length() - length;
        int i10 = this.f77101b;
        if (length2 <= i10) {
            for (int i11 = 0; i11 < i10 - length2; i11++) {
                sb2.insert(length, this.f77102c);
            }
            return true;
        }
        throw new j$.time.c("Cannot print as output of " + length2 + " characters exceeds pad width of " + i10);
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        boolean zL = wVar.l();
        if (i10 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == charSequence.length()) {
            return ~i10;
        }
        int length = this.f77101b + i10;
        if (length > charSequence.length()) {
            if (zL) {
                return ~i10;
            }
            length = charSequence.length();
        }
        int i11 = i10;
        while (i11 < length && wVar.b(charSequence.charAt(i11), this.f77102c)) {
            i11++;
        }
        int iR = this.f77100a.r(wVar, charSequence.subSequence(0, length), i11);
        return (iR == length || !zL) ? iR : ~(i10 + i11);
    }

    public final String toString() {
        String str;
        char c10 = this.f77102c;
        if (c10 == ' ') {
            str = ")";
        } else {
            str = ",'" + c10 + "')";
        }
        return "Pad(" + this.f77100a + "," + this.f77101b + str;
    }
}

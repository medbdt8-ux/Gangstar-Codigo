package com.google.zxing.oned.rss.expanded.decoders;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.ironsource.D5;

/* JADX INFO: loaded from: classes7.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r3.a f30726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CurrentParsingState f30727b = new CurrentParsingState();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f30728c = new StringBuilder();

    q(r3.a aVar) {
        this.f30726a = aVar;
    }

    private l b(int i10) {
        char c10;
        int iF = f(i10, 5);
        if (iF == 15) {
            return new l(i10 + 5, '$');
        }
        if (iF >= 5 && iF < 15) {
            return new l(i10 + 5, (char) (iF + 43));
        }
        int iF2 = f(i10, 6);
        if (iF2 >= 32 && iF2 < 58) {
            return new l(i10 + 6, (char) (iF2 + 33));
        }
        switch (iF2) {
            case 58:
                c10 = '*';
                break;
            case 59:
                c10 = ',';
                break;
            case 60:
                c10 = '-';
                break;
            case 61:
                c10 = '.';
                break;
            case 62:
                c10 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: " + iF2);
        }
        return new l(i10 + 6, c10);
    }

    private l d(int i10) throws FormatException {
        int iF = f(i10, 5);
        if (iF == 15) {
            return new l(i10 + 5, '$');
        }
        char c10 = '+';
        if (iF >= 5 && iF < 15) {
            return new l(i10 + 5, (char) (iF + 43));
        }
        int iF2 = f(i10, 7);
        if (iF2 >= 64 && iF2 < 90) {
            return new l(i10 + 7, (char) (iF2 + 1));
        }
        if (iF2 >= 90 && iF2 < 116) {
            return new l(i10 + 7, (char) (iF2 + 7));
        }
        switch (f(i10, 8)) {
            case 232:
                c10 = '!';
                break;
            case 233:
                c10 = '\"';
                break;
            case 234:
                c10 = '%';
                break;
            case 235:
                c10 = '&';
                break;
            case 236:
                c10 = '\'';
                break;
            case 237:
                c10 = '(';
                break;
            case 238:
                c10 = ')';
                break;
            case 239:
                c10 = '*';
                break;
            case 240:
                break;
            case 241:
                c10 = ',';
                break;
            case 242:
                c10 = '-';
                break;
            case 243:
                c10 = '.';
                break;
            case 244:
                c10 = '/';
                break;
            case 245:
                c10 = ':';
                break;
            case 246:
                c10 = ';';
                break;
            case 247:
                c10 = '<';
                break;
            case 248:
                c10 = D5.T;
                break;
            case 249:
                c10 = '>';
                break;
            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                c10 = '?';
                break;
            case 251:
                c10 = '_';
                break;
            case 252:
                c10 = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new l(i10 + 8, c10);
    }

    private n e(int i10) {
        int i11 = i10 + 7;
        if (i11 > this.f30726a.getSize()) {
            int iF = f(i10, 4);
            return iF == 0 ? new n(this.f30726a.getSize(), 10, 10) : new n(this.f30726a.getSize(), iF - 1, 10);
        }
        int iF2 = f(i10, 7) - 8;
        return new n(i11, iF2 / 11, iF2 % 11);
    }

    static int g(r3.a aVar, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (aVar.get(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    private boolean h(int i10) {
        int i11 = i10 + 3;
        if (i11 > this.f30726a.getSize()) {
            return false;
        }
        while (i10 < i11) {
            if (this.f30726a.get(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private boolean i(int i10) {
        int i11;
        if (i10 + 1 > this.f30726a.getSize()) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i11 = i12 + i10) < this.f30726a.getSize(); i12++) {
            if (i12 == 2) {
                if (!this.f30726a.get(i10 + 2)) {
                    return false;
                }
            } else if (this.f30726a.get(i11)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(int i10) {
        int i11;
        if (i10 + 1 > this.f30726a.getSize()) {
            return false;
        }
        for (int i12 = 0; i12 < 4 && (i11 = i12 + i10) < this.f30726a.getSize(); i12++) {
            if (this.f30726a.get(i11)) {
                return false;
            }
        }
        return true;
    }

    private boolean k(int i10) {
        int iF;
        if (i10 + 5 > this.f30726a.getSize()) {
            return false;
        }
        int iF2 = f(i10, 5);
        if (iF2 < 5 || iF2 >= 16) {
            return i10 + 6 <= this.f30726a.getSize() && (iF = f(i10, 6)) >= 16 && iF < 63;
        }
        return true;
    }

    private boolean l(int i10) {
        int iF;
        if (i10 + 5 > this.f30726a.getSize()) {
            return false;
        }
        int iF2 = f(i10, 5);
        if (iF2 >= 5 && iF2 < 16) {
            return true;
        }
        if (i10 + 7 > this.f30726a.getSize()) {
            return false;
        }
        int iF3 = f(i10, 7);
        if (iF3 < 64 || iF3 >= 116) {
            return i10 + 8 <= this.f30726a.getSize() && (iF = f(i10, 8)) >= 232 && iF < 253;
        }
        return true;
    }

    private boolean m(int i10) {
        if (i10 + 7 > this.f30726a.getSize()) {
            return i10 + 4 <= this.f30726a.getSize();
        }
        int i11 = i10;
        while (true) {
            int i12 = i10 + 3;
            if (i11 >= i12) {
                return this.f30726a.get(i12);
            }
            if (this.f30726a.get(i11)) {
                return true;
            }
            i11++;
        }
    }

    private k n() {
        while (k(this.f30727b.a())) {
            l lVarB = b(this.f30727b.a());
            this.f30727b.h(lVarB.a());
            if (lVarB.c()) {
                return new k(new m(this.f30727b.a(), this.f30728c.toString()), true);
            }
            this.f30728c.append(lVarB.b());
        }
        if (h(this.f30727b.a())) {
            this.f30727b.b(3);
            this.f30727b.g();
        } else if (i(this.f30727b.a())) {
            if (this.f30727b.a() + 5 < this.f30726a.getSize()) {
                this.f30727b.b(5);
            } else {
                this.f30727b.h(this.f30726a.getSize());
            }
            this.f30727b.f();
        }
        return new k();
    }

    private m o() throws FormatException {
        k kVarQ;
        boolean zB;
        do {
            int iA = this.f30727b.a();
            if (this.f30727b.c()) {
                kVarQ = n();
                zB = kVarQ.b();
            } else if (this.f30727b.d()) {
                kVarQ = p();
                zB = kVarQ.b();
            } else {
                kVarQ = q();
                zB = kVarQ.b();
            }
            if (iA == this.f30727b.a() && !zB) {
                break;
            }
        } while (!zB);
        return kVarQ.a();
    }

    private k p() throws FormatException {
        while (l(this.f30727b.a())) {
            l lVarD = d(this.f30727b.a());
            this.f30727b.h(lVarD.a());
            if (lVarD.c()) {
                return new k(new m(this.f30727b.a(), this.f30728c.toString()), true);
            }
            this.f30728c.append(lVarD.b());
        }
        if (h(this.f30727b.a())) {
            this.f30727b.b(3);
            this.f30727b.g();
        } else if (i(this.f30727b.a())) {
            if (this.f30727b.a() + 5 < this.f30726a.getSize()) {
                this.f30727b.b(5);
            } else {
                this.f30727b.h(this.f30726a.getSize());
            }
            this.f30727b.e();
        }
        return new k();
    }

    private k q() {
        while (m(this.f30727b.a())) {
            n nVarE = e(this.f30727b.a());
            this.f30727b.h(nVarE.a());
            if (nVarE.d()) {
                return new k(nVarE.e() ? new m(this.f30727b.a(), this.f30728c.toString()) : new m(this.f30727b.a(), this.f30728c.toString(), nVarE.c()), true);
            }
            this.f30728c.append(nVarE.b());
            if (nVarE.e()) {
                return new k(new m(this.f30727b.a(), this.f30728c.toString()), true);
            }
            this.f30728c.append(nVarE.c());
        }
        if (j(this.f30727b.a())) {
            this.f30727b.e();
            this.f30727b.b(4);
        }
        return new k();
    }

    String a(StringBuilder sb2, int i10) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            m mVarC = c(i10, str);
            String strA = p.a(mVarC.b());
            if (strA != null) {
                sb2.append(strA);
            }
            String strValueOf = mVarC.d() ? String.valueOf(mVarC.c()) : null;
            if (i10 == mVarC.a()) {
                return sb2.toString();
            }
            i10 = mVarC.a();
            str = strValueOf;
        }
    }

    m c(int i10, String str) throws FormatException {
        this.f30728c.setLength(0);
        if (str != null) {
            this.f30728c.append(str);
        }
        this.f30727b.h(i10);
        m mVarO = o();
        return (mVarO == null || !mVarO.d()) ? new m(this.f30727b.a(), this.f30728c.toString()) : new m(this.f30727b.a(), this.f30728c.toString(), mVarO.c());
    }

    int f(int i10, int i11) {
        return g(this.f30726a, i10, i11);
    }
}

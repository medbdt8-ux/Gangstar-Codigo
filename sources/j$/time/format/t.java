package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class t implements InterfaceC4107f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile AbstractMap.SimpleImmutableEntry f77122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile AbstractMap.SimpleImmutableEntry f77123d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$.time.temporal.s f77124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f77125b;

    t(j$.time.temporal.s sVar, String str) {
        this.f77124a = sVar;
        this.f77125b = str;
    }

    @Override // j$.time.format.InterfaceC4107f
    public boolean p(z zVar, StringBuilder sb2) {
        ZoneId zoneId = (ZoneId) zVar.f(this.f77124a);
        if (zoneId == null) {
            return false;
        }
        sb2.append(zoneId.s());
        return true;
    }

    protected n a(w wVar) {
        Set setA = j$.time.zone.j.a();
        int size = setA.size();
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = wVar.k() ? f77122c : f77123d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = wVar.k() ? f77122c : f77123d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), n.g(setA, wVar));
                        if (wVar.k()) {
                            f77122c = simpleImmutableEntry;
                        } else {
                            f77123d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (n) simpleImmutableEntry.getValue();
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        int i11;
        int length = charSequence.length();
        if (i10 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == length) {
            return ~i10;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(wVar, charSequence, i10, i10, k.f77095e);
        }
        int i12 = i10 + 2;
        if (length >= i12) {
            char cCharAt2 = charSequence.charAt(i10 + 1);
            if (wVar.b(cCharAt, 'U') && wVar.b(cCharAt2, 'T')) {
                int i13 = i10 + 3;
                if (length >= i13 && wVar.b(charSequence.charAt(i12), 'C')) {
                    return b(wVar, charSequence, i10, i13, k.f77096f);
                }
                return b(wVar, charSequence, i10, i12, k.f77096f);
            }
            if (wVar.b(cCharAt, 'G') && length >= (i11 = i10 + 3) && wVar.b(cCharAt2, 'M') && wVar.b(charSequence.charAt(i12), 'T')) {
                int i14 = i10 + 4;
                if (length >= i14 && wVar.b(charSequence.charAt(i11), '0')) {
                    wVar.n(ZoneId.K("GMT0"));
                    return i14;
                }
                return b(wVar, charSequence, i10, i11, k.f77096f);
            }
        }
        n nVarA = a(wVar);
        ParsePosition parsePosition = new ParsePosition(i10);
        String strD = nVarA.d(charSequence, parsePosition);
        if (strD == null) {
            if (!wVar.b(cCharAt, 'Z')) {
                return ~i10;
            }
            wVar.n(ZoneOffset.UTC);
            return i10 + 1;
        }
        wVar.n(ZoneId.K(strD));
        return parsePosition.getIndex();
    }

    private static int b(w wVar, CharSequence charSequence, int i10, int i11, k kVar) {
        String upperCase = charSequence.subSequence(i10, i11).toString().toUpperCase();
        if (i11 >= charSequence.length()) {
            wVar.n(ZoneId.K(upperCase));
            return i11;
        }
        if (charSequence.charAt(i11) == '0' || wVar.b(charSequence.charAt(i11), 'Z')) {
            wVar.n(ZoneId.K(upperCase));
            return i11;
        }
        w wVarD = wVar.d();
        int iR = kVar.r(wVarD, charSequence, i11);
        try {
            if (iR < 0) {
                if (kVar == k.f77095e) {
                    return ~i10;
                }
                wVar.n(ZoneId.K(upperCase));
                return i11;
            }
            wVar.n(ZoneId.W(upperCase, ZoneOffset.h0((int) wVarD.j(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
            return iR;
        } catch (j$.time.c unused) {
            return ~i10;
        }
    }

    public final String toString() {
        return this.f77125b;
    }
}

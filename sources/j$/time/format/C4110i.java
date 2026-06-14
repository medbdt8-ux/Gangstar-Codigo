package j$.time.format;

/* JADX INFO: renamed from: j$.time.format.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4110i implements InterfaceC4107f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f77087b;

    public /* synthetic */ C4110i(Object obj, int i10) {
        this.f77086a = i10;
        this.f77087b = obj;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        switch (this.f77086a) {
            case 0:
                Long lE = zVar.e(j$.time.temporal.a.OFFSET_SECONDS);
                if (lE != null) {
                    sb2.append("GMT");
                    int intExact = Math.toIntExact(lE.longValue());
                    if (intExact != 0) {
                        int iAbs = Math.abs((intExact / 3600) % 100);
                        int iAbs2 = Math.abs((intExact / 60) % 60);
                        int iAbs3 = Math.abs(intExact % 60);
                        sb2.append(intExact < 0 ? "-" : "+");
                        if (((H) this.f77087b) == H.FULL) {
                            a(sb2, iAbs);
                            sb2.append(':');
                            a(sb2, iAbs2);
                            if (iAbs3 != 0) {
                                sb2.append(':');
                                a(sb2, iAbs3);
                            }
                        } else {
                            if (iAbs >= 10) {
                                sb2.append((char) ((iAbs / 10) + 48));
                            }
                            sb2.append((char) ((iAbs % 10) + 48));
                            if (iAbs2 != 0 || iAbs3 != 0) {
                                sb2.append(':');
                                a(sb2, iAbs2);
                                if (iAbs3 != 0) {
                                    sb2.append(':');
                                    a(sb2, iAbs3);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                sb2.append((String) this.f77087b);
                break;
        }
        return true;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        int i11;
        int iB;
        int i12;
        int i13;
        int i14;
        int i15;
        switch (this.f77086a) {
            case 0:
                int length = charSequence.length();
                if (wVar.s(charSequence, i10, "GMT", 0, 3)) {
                    int i16 = i10 + 3;
                    if (i16 == length) {
                        return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, 0L, i10, i16);
                    }
                    char cCharAt = charSequence.charAt(i16);
                    if (cCharAt == '+') {
                        i11 = 1;
                    } else {
                        if (cCharAt != '-') {
                            return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, 0L, i10, i16);
                        }
                        i11 = -1;
                    }
                    int i17 = i10 + 4;
                    int i18 = 0;
                    if (((H) this.f77087b) == H.FULL) {
                        int iB2 = b(charSequence, i17);
                        int i19 = i10 + 6;
                        int iB3 = b(charSequence, i10 + 5);
                        if (iB2 >= 0 && iB3 >= 0) {
                            int i20 = i10 + 7;
                            if (charSequence.charAt(i19) == ':') {
                                iB = (iB2 * 10) + iB3;
                                int iB4 = b(charSequence, i20);
                                i15 = i10 + 9;
                                int iB5 = b(charSequence, i10 + 8);
                                if (iB4 >= 0 && iB5 >= 0) {
                                    i14 = (iB4 * 10) + iB5;
                                    int i21 = i10 + 11;
                                    if (i21 < length && charSequence.charAt(i15) == ':') {
                                        int iB6 = b(charSequence, i10 + 10);
                                        int iB7 = b(charSequence, i21);
                                        if (iB6 >= 0 && iB7 >= 0) {
                                            i18 = (iB6 * 10) + iB7;
                                            i15 = i10 + 12;
                                        }
                                    }
                                    i12 = i18;
                                    i13 = i15;
                                }
                            }
                        }
                    } else {
                        int i22 = i10 + 5;
                        iB = b(charSequence, i17);
                        if (iB >= 0) {
                            if (i22 < length) {
                                int iB8 = b(charSequence, i22);
                                if (iB8 >= 0) {
                                    iB = (iB * 10) + iB8;
                                    i22 = i10 + 6;
                                }
                                int i23 = i22 + 2;
                                if (i23 < length && charSequence.charAt(i22) == ':' && i23 < length && charSequence.charAt(i22) == ':') {
                                    int iB9 = b(charSequence, i22 + 1);
                                    int iB10 = b(charSequence, i23);
                                    if (iB9 >= 0 && iB10 >= 0) {
                                        i14 = (iB9 * 10) + iB10;
                                        int i24 = i22 + 3;
                                        int i25 = i22 + 5;
                                        if (i25 < length && charSequence.charAt(i24) == ':') {
                                            int iB11 = b(charSequence, i22 + 4);
                                            int iB12 = b(charSequence, i25);
                                            if (iB11 >= 0 && iB12 >= 0) {
                                                i18 = (iB11 * 10) + iB12;
                                                i15 = i22 + 6;
                                                i12 = i18;
                                                i13 = i15;
                                            }
                                        }
                                        i13 = i24;
                                        i12 = 0;
                                    }
                                }
                            }
                            i12 = 0;
                            i13 = i22;
                            return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i18) * 60) + (((long) iB) * 3600) + ((long) i12)) * ((long) i11), i10, i13);
                        }
                    }
                    i18 = i14;
                    return wVar.o(j$.time.temporal.a.OFFSET_SECONDS, ((((long) i18) * 60) + (((long) iB) * 3600) + ((long) i12)) * ((long) i11), i10, i13);
                }
                return ~i10;
            default:
                if (i10 > charSequence.length() || i10 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                String str = (String) this.f77087b;
                return !wVar.s(charSequence, i10, str, 0, str.length()) ? ~i10 : str.length() + i10;
        }
    }

    public final String toString() {
        switch (this.f77086a) {
            case 0:
                return "LocalizedOffset(" + ((H) this.f77087b) + ")";
            default:
                return "'" + ((String) this.f77087b).replace("'", "''") + "'";
        }
    }

    private static void a(StringBuilder sb2, int i10) {
        sb2.append((char) ((i10 / 10) + 48));
        sb2.append((char) ((i10 % 10) + 48));
    }

    static int b(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }
}

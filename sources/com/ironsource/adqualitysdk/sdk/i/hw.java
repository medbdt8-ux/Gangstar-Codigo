package com.ironsource.adqualitysdk.sdk.i;

import io.bidmachine.protobuf.ErrorReason;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class hw<T> extends cy implements ck, hu<T> {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f2395 = 0;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f2396 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2397 = 111;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2398 = -1476488569;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static short[] f2399 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2400 = -756169735;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Object f2402;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Field f2403;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map f2404;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private hu f2405;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Collection f2406;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static byte[] f2401 = {-103, 105, -78, -76, -76, 91, -72, 103, -103, 85, -50, 89, -86, 123, -58, 87, -99, -57, 80, -63, 101, -56, -51, 86, -55, 122, -90, 92};

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f2394 = 0;

    hw(Field field, Object obj, hu huVar) {
        this.f2403 = field;
        this.f2402 = obj;
        this.f2405 = huVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private hu m6943() {
        int i10 = f2396 + 1;
        int i11 = i10 % 128;
        f2395 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        hu huVar = this.f2405;
        f2396 = (i11 + 17) % 128;
        return huVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private Collection m6944() {
        int i10 = (f2395 + 3) % 128;
        f2396 = i10;
        Collection collection = this.f2406;
        f2395 = (i10 + 63) % 128;
        return collection;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Object m6945() {
        int i10 = f2395 + 25;
        f2396 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2402;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Map m6946() {
        int i10 = f2395 + 45;
        f2396 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2404;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6948(T t10) {
        int i10 = f2396 + 33;
        f2395 = i10 % 128;
        if (i10 % 2 != 0) {
            m6951();
            throw null;
        }
        if (!(!m6951())) {
            try {
                this.f2403.set(this.f2402, t10);
                return;
            } catch (Exception unused) {
            }
        }
        int i11 = f2395 + 67;
        f2396 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean m6951() {
        int i10 = f2396;
        int i11 = i10 + 57;
        f2395 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 49 / 0;
            if (this.f2403 != null) {
                return true;
            }
        } else if (this.f2403 != null) {
            return true;
        }
        int i13 = i10 + 29;
        f2395 = i13 % 128;
        if (i13 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m6952() {
        int i10 = f2396 + 93;
        int i11 = i10 % 128;
        f2395 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (this.f2406 != null) {
            return true;
        }
        int i12 = i11 + 87;
        f2396 = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 86 / 0;
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.hu
    /* JADX INFO: renamed from: ﻐ */
    public final T mo6916() {
        int i10 = f2396 + 65;
        f2395 = i10 % 128;
        if (i10 % 2 != 0) {
            m6951();
            throw null;
        }
        if (m6951()) {
            try {
                return (T) this.f2403.get(this.f2402);
            } catch (Exception unused) {
            }
        } else if (m6952() || m6949()) {
            T t10 = (T) this.f2402;
            f2396 = (f2395 + 1) % 128;
            return t10;
        }
        f2396 = (f2395 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.hu
    /* JADX INFO: renamed from: ﾇ */
    public final Field mo6917() {
        Field field;
        int i10 = f2396 + 39;
        int i11 = i10 % 128;
        f2395 = i11;
        if (i10 % 2 != 0) {
            field = this.f2403;
            int i12 = 30 / 0;
        } else {
            field = this.f2403;
        }
        f2396 = (i11 + 111) % 128;
        return field;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5407(java.lang.String r18, java.util.List<java.lang.Object> r19, com.ironsource.adqualitysdk.sdk.i.ch r20) {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hw.mo5407(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    hw(Collection collection, Object obj, hu huVar) {
        this.f2406 = collection;
        this.f2402 = obj;
        this.f2405 = huVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean m6949() {
        int i10 = f2396;
        int i11 = i10 + 89;
        f2395 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        if (this.f2404 != null) {
            return true;
        }
        int i12 = i10 + 57;
        f2395 = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6947(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2394);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    hw(Map map, Object obj, hu huVar) {
        this.f2404 = map;
        this.f2402 = obj;
        this.f2405 = huVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6950(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2397;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2401;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f2400 + i10] + i13);
                    } else {
                        i14 = (short) (f2399[f2400 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2400 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2398);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2401;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2399;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }
}

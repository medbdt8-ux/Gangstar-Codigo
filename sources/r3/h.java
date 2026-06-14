package r3;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f82128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f82129b;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f82130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f82131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f82132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f82133d;

        boolean e() {
            return this.f82130a == 1000;
        }

        private b(char c10, e eVar, int i10, b bVar, int i11) {
            char c11 = c10 == i11 ? (char) 1000 : c10;
            this.f82130a = c11;
            this.f82131b = i10;
            this.f82132c = bVar;
            int length = c11 == 1000 ? 1 : eVar.encode(c10, i10).length;
            length = (bVar == null ? 0 : bVar.f82131b) != i10 ? length + 3 : length;
            this.f82133d = bVar != null ? length + bVar.f82133d : length;
        }
    }

    public h(String str, Charset charset, int i10) {
        this.f82129b = i10;
        e eVar = new e(str, charset, i10);
        if (eVar.length() != 1) {
            this.f82128a = c(str, eVar, i10);
            return;
        }
        this.f82128a = new int[str.length()];
        for (int i11 = 0; i11 < this.f82128a.length; i11++) {
            char cCharAt = str.charAt(i11);
            int[] iArr = this.f82128a;
            if (cCharAt == i10) {
                cCharAt = 1000;
            }
            iArr[i11] = cCharAt;
        }
    }

    static void a(b[][] bVarArr, int i10, b bVar) {
        if (bVarArr[i10][bVar.f82131b] == null || bVarArr[i10][bVar.f82131b].f82133d > bVar.f82133d) {
            bVarArr[i10][bVar.f82131b] = bVar;
        }
    }

    static void b(String str, e eVar, b[][] bVarArr, int i10, b bVar, int i11) {
        int i12;
        int priorityEncoderIndex;
        char cCharAt = str.charAt(i10);
        int length = eVar.length();
        if (eVar.getPriorityEncoderIndex() < 0 || !(cCharAt == i11 || eVar.canEncode(cCharAt, eVar.getPriorityEncoderIndex()))) {
            i12 = length;
            priorityEncoderIndex = 0;
        } else {
            priorityEncoderIndex = eVar.getPriorityEncoderIndex();
            i12 = priorityEncoderIndex + 1;
        }
        for (int i13 = priorityEncoderIndex; i13 < i12; i13++) {
            if (cCharAt == i11 || eVar.canEncode(cCharAt, i13)) {
                a(bVarArr, i10 + 1, new b(cCharAt, eVar, i13, bVar, i11));
            }
        }
    }

    static int[] c(String str, e eVar, int i10) {
        int length = str.length();
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, eVar.length());
        b(str, eVar, bVarArr, 0, null, i10);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < eVar.length(); i12++) {
                b bVar = bVarArr[i11][i12];
                if (bVar != null && i11 < length) {
                    b(str, eVar, bVarArr, i11, bVar, i10);
                }
            }
            for (int i13 = 0; i13 < eVar.length(); i13++) {
                bVarArr[i11 - 1][i13] = null;
            }
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        for (int i16 = 0; i16 < eVar.length(); i16++) {
            b bVar2 = bVarArr[length][i16];
            if (bVar2 != null && bVar2.f82133d < i15) {
                i15 = bVar2.f82133d;
                i14 = i16;
            }
        }
        if (i14 < 0) {
            throw new IllegalStateException("Failed to encode \"" + str + "\"");
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 = bVarArr[length][i14]; bVar3 != null; bVar3 = bVar3.f82132c) {
            if (bVar3.e()) {
                arrayList.add(0, 1000);
            } else {
                byte[] bArrEncode = eVar.encode(bVar3.f82130a, bVar3.f82131b);
                for (int length2 = bArrEncode.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bArrEncode[length2] & 255));
                }
            }
            if ((bVar3.f82132c == null ? 0 : bVar3.f82132c.f82131b) != bVar3.f82131b) {
                arrayList.add(0, Integer.valueOf(eVar.getECIValue(bVar3.f82131b) + 256));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i17 = 0; i17 < size; i17++) {
            iArr[i17] = ((Integer) arrayList.get(i17)).intValue();
        }
        return iArr;
    }

    @Override // r3.f
    public char charAt(int i10) {
        if (i10 < 0 || i10 >= length()) {
            throw new IndexOutOfBoundsException("" + i10);
        }
        if (!isECI(i10)) {
            return (char) (isFNC1(i10) ? this.f82129b : this.f82128a[i10]);
        }
        throw new IllegalArgumentException("value at " + i10 + " is not a character but an ECI");
    }

    @Override // r3.f
    public int getECIValue(int i10) {
        if (i10 < 0 || i10 >= length()) {
            throw new IndexOutOfBoundsException("" + i10);
        }
        if (isECI(i10)) {
            return this.f82128a[i10] - 256;
        }
        throw new IllegalArgumentException("value at " + i10 + " is not an ECI but a character");
    }

    public int getFNC1Character() {
        return this.f82129b;
    }

    @Override // r3.f
    public boolean haveNCharacters(int i10, int i11) {
        if ((i10 + i11) - 1 >= this.f82128a.length) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (isECI(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // r3.f
    public boolean isECI(int i10) {
        if (i10 >= 0 && i10 < length()) {
            int i11 = this.f82128a[i10];
            return i11 > 255 && i11 <= 999;
        }
        throw new IndexOutOfBoundsException("" + i10);
    }

    public boolean isFNC1(int i10) {
        if (i10 >= 0 && i10 < length()) {
            return this.f82128a[i10] == 1000;
        }
        throw new IndexOutOfBoundsException("" + i10);
    }

    @Override // r3.f
    public int length() {
        return this.f82128a.length;
    }

    @Override // r3.f
    public CharSequence subSequence(int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > length()) {
            throw new IndexOutOfBoundsException("" + i10);
        }
        StringBuilder sb2 = new StringBuilder();
        while (i10 < i11) {
            if (isECI(i10)) {
                throw new IllegalArgumentException("value at " + i10 + " is not a character but an ECI");
            }
            sb2.append(charAt(i10));
            i10++;
        }
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length(); i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            if (isECI(i10)) {
                sb2.append("ECI(");
                sb2.append(getECIValue(i10));
                sb2.append(')');
            } else if (charAt(i10) < 128) {
                sb2.append('\'');
                sb2.append(charAt(i10));
                sb2.append('\'');
            } else {
                sb2.append((int) charAt(i10));
            }
        }
        return sb2.toString();
    }
}

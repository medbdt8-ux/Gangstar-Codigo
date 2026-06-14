package q8;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends l8.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f81979b = new a() { // from class: q8.g
        @Override // q8.h.a
        public final boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
            return h.y(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f81980a;

    public interface a {
        boolean evaluate(int i10, int i11, int i12, int i13, int i14);
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f81981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f81982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f81983c;

        public b(int i10, boolean z10, int i11) {
            this.f81981a = i10;
            this.f81982b = z10;
            this.f81983c = i11;
        }
    }

    public h() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean A(io.bidmachine.media3.common.util.v r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.getPosition()
        L8:
            int r3 = r18.bytesLeft()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r18.readInt()     // Catch: java.lang.Throwable -> L22
            long r8 = r18.readUnsignedInt()     // Catch: java.lang.Throwable -> L22
            int r10 = r18.readUnsignedShort()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r18.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            int r8 = r18.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.setPosition(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.setPosition(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.setPosition(r2)
            return r6
        L9b:
            int r3 = r18.bytesLeft()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.setPosition(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.skipBytes(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.setPosition(r2)
            return r4
        Lb2:
            r1.setPosition(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.h.A(io.bidmachine.media3.common.util.v, int, int, boolean):boolean");
    }

    private static byte[] c(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? Util.f58031f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static q8.a d(v vVar, int i10, int i11) {
        int iX;
        String str;
        int unsignedByte = vVar.readUnsignedByte();
        Charset charsetU = u(unsignedByte);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        vVar.readBytes(bArr, 0, i12);
        if (i11 == 2) {
            str = "image/" + Ascii.toLowerCase(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = MimeTypes.IMAGE_JPEG;
            }
            iX = 2;
        } else {
            iX = x(bArr, 0);
            String lowerCase = Ascii.toLowerCase(new String(bArr, 0, iX, StandardCharsets.ISO_8859_1));
            if (lowerCase.indexOf(47) == -1) {
                str = "image/" + lowerCase;
            } else {
                str = lowerCase;
            }
        }
        int i13 = bArr[iX + 1] & 255;
        int i14 = iX + 2;
        int iW = w(bArr, i14, unsignedByte);
        return new q8.a(str, new String(bArr, i14, iW - i14, charsetU), i13, c(bArr, iW + t(unsignedByte), i12));
    }

    private static q8.b e(v vVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        vVar.readBytes(bArr, 0, i10);
        return new q8.b(str, bArr);
    }

    private static c f(v vVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int position = vVar.getPosition();
        int iX = x(vVar.getData(), position);
        String str = new String(vVar.getData(), position, iX - position, StandardCharsets.ISO_8859_1);
        vVar.setPosition(iX + 1);
        int i13 = vVar.readInt();
        int i14 = vVar.readInt();
        long unsignedInt = vVar.readUnsignedInt();
        long j10 = unsignedInt == 4294967295L ? -1L : unsignedInt;
        long unsignedInt2 = vVar.readUnsignedInt();
        long j11 = unsignedInt2 == 4294967295L ? -1L : unsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i15 = position + i10;
        while (vVar.getPosition() < i15) {
            i iVarI = i(i11, vVar, z10, i12, aVar);
            if (iVarI != null) {
                arrayList.add(iVarI);
            }
        }
        return new c(str, i13, i14, j10, j11, (i[]) arrayList.toArray(new i[0]));
    }

    private static d g(v vVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int position = vVar.getPosition();
        int iX = x(vVar.getData(), position);
        String str = new String(vVar.getData(), position, iX - position, StandardCharsets.ISO_8859_1);
        vVar.setPosition(iX + 1);
        int unsignedByte = vVar.readUnsignedByte();
        boolean z11 = (unsignedByte & 2) != 0;
        boolean z12 = (unsignedByte & 1) != 0;
        int unsignedByte2 = vVar.readUnsignedByte();
        String[] strArr = new String[unsignedByte2];
        for (int i13 = 0; i13 < unsignedByte2; i13++) {
            int position2 = vVar.getPosition();
            int iX2 = x(vVar.getData(), position2);
            strArr[i13] = new String(vVar.getData(), position2, iX2 - position2, StandardCharsets.ISO_8859_1);
            vVar.setPosition(iX2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = position + i10;
        while (vVar.getPosition() < i14) {
            i iVarI = i(i11, vVar, z10, i12, aVar);
            if (iVarI != null) {
                arrayList.add(iVarI);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e h(v vVar, int i10) {
        if (i10 < 4) {
            return null;
        }
        int unsignedByte = vVar.readUnsignedByte();
        Charset charsetU = u(unsignedByte);
        byte[] bArr = new byte[3];
        vVar.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        vVar.readBytes(bArr2, 0, i11);
        int iW = w(bArr2, 0, unsignedByte);
        String str2 = new String(bArr2, 0, iW, charsetU);
        int iT = iW + t(unsignedByte);
        return new e(str, str2, n(bArr2, iT, w(bArr2, iT, unsignedByte), charsetU));
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed A[Catch: all -> 0x011f, Exception -> 0x0122, OutOfMemoryError -> 0x0125, TRY_LEAVE, TryCatch #2 {Exception -> 0x0122, OutOfMemoryError -> 0x0125, all -> 0x011f, blocks: (B:91:0x0119, B:99:0x012a, B:106:0x0140, B:108:0x0148, B:116:0x0162, B:125:0x017a, B:136:0x0195, B:143:0x01a7, B:149:0x01b6, B:154:0x01ce, B:160:0x01e8, B:161:0x01ed), top: B:171:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static q8.i i(int r20, io.bidmachine.media3.common.util.v r21, boolean r22, int r23, q8.h.a r24) {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.h.i(int, io.bidmachine.media3.common.util.v, boolean, int, q8.h$a):q8.i");
    }

    private static f j(v vVar, int i10) {
        int unsignedByte = vVar.readUnsignedByte();
        Charset charsetU = u(unsignedByte);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        int iX = x(bArr, 0);
        String strNormalizeMimeType = io.bidmachine.media3.common.MimeTypes.normalizeMimeType(new String(bArr, 0, iX, StandardCharsets.ISO_8859_1));
        int i12 = iX + 1;
        int iW = w(bArr, i12, unsignedByte);
        String strN = n(bArr, i12, iW, charsetU);
        int iT = iW + t(unsignedByte);
        int iW2 = w(bArr, iT, unsignedByte);
        return new f(strNormalizeMimeType, strN, n(bArr, iT, iW2, charsetU), c(bArr, iW2 + t(unsignedByte), i11));
    }

    private static b k(v vVar) {
        if (vVar.bytesLeft() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int unsignedInt24 = vVar.readUnsignedInt24();
        if (unsignedInt24 != 4801587) {
            Log.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(unsignedInt24)));
            return null;
        }
        int unsignedByte = vVar.readUnsignedByte();
        vVar.skipBytes(1);
        int unsignedByte2 = vVar.readUnsignedByte();
        int synchSafeInt = vVar.readSynchSafeInt();
        if (unsignedByte == 2) {
            if ((unsignedByte2 & 64) != 0) {
                Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (unsignedByte == 3) {
            if ((unsignedByte2 & 64) != 0) {
                int i10 = vVar.readInt();
                vVar.skipBytes(i10);
                synchSafeInt -= i10 + 4;
            }
        } else {
            if (unsignedByte != 4) {
                Log.w("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + unsignedByte);
                return null;
            }
            if ((unsignedByte2 & 64) != 0) {
                int synchSafeInt2 = vVar.readSynchSafeInt();
                vVar.skipBytes(synchSafeInt2 - 4);
                synchSafeInt -= synchSafeInt2;
            }
            if ((unsignedByte2 & 16) != 0) {
                synchSafeInt -= 10;
            }
        }
        return new b(unsignedByte, unsignedByte < 4 && (unsignedByte2 & 128) != 0, synchSafeInt);
    }

    private static k l(v vVar, int i10) {
        int unsignedShort = vVar.readUnsignedShort();
        int unsignedInt24 = vVar.readUnsignedInt24();
        int unsignedInt242 = vVar.readUnsignedInt24();
        int unsignedByte = vVar.readUnsignedByte();
        int unsignedByte2 = vVar.readUnsignedByte();
        u uVar = new u();
        uVar.reset(vVar);
        int i11 = ((i10 - 10) * 8) / (unsignedByte + unsignedByte2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int bits = uVar.readBits(unsignedByte);
            int bits2 = uVar.readBits(unsignedByte2);
            iArr[i12] = bits;
            iArr2[i12] = bits2;
        }
        return new k(unsignedShort, unsignedInt24, unsignedInt242, iArr, iArr2);
    }

    private static l m(v vVar, int i10) {
        byte[] bArr = new byte[i10];
        vVar.readBytes(bArr, 0, i10);
        int iX = x(bArr, 0);
        return new l(new String(bArr, 0, iX, StandardCharsets.ISO_8859_1), c(bArr, iX + 1, i10));
    }

    private static String n(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static m o(v vVar, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = vVar.readUnsignedByte();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        return new m(str, (String) null, p(bArr, unsignedByte, 0));
    }

    private static ImmutableList p(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return ImmutableList.of("");
        }
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        int iW = w(bArr, i11, i10);
        while (i11 < iW) {
            aVarBuilder.add((Object) new String(bArr, i11, iW - i11, u(i10)));
            i11 = t(i10) + iW;
            iW = w(bArr, i11, i10);
        }
        ImmutableList<Object> immutableListBuild = aVarBuilder.build();
        return immutableListBuild.isEmpty() ? ImmutableList.of("") : immutableListBuild;
    }

    private static m q(v vVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = vVar.readUnsignedByte();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        int iW = w(bArr, 0, unsignedByte);
        return new m("TXXX", new String(bArr, 0, iW, u(unsignedByte)), p(bArr, unsignedByte, iW + t(unsignedByte)));
    }

    private static n r(v vVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        vVar.readBytes(bArr, 0, i10);
        return new n(str, null, new String(bArr, 0, x(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    private static n s(v vVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = vVar.readUnsignedByte();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        int iW = w(bArr, 0, unsignedByte);
        String str = new String(bArr, 0, iW, u(unsignedByte));
        int iT = iW + t(unsignedByte);
        return new n("WXXX", str, n(bArr, iT, x(bArr, iT), StandardCharsets.ISO_8859_1));
    }

    private static int t(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset u(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    private static String v(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int w(byte[] bArr, int i10, int i11) {
        int iX = x(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iX;
        }
        while (iX < bArr.length - 1) {
            if ((iX - i10) % 2 == 0 && bArr[iX + 1] == 0) {
                return iX;
            }
            iX = x(bArr, iX + 1);
        }
        return bArr.length;
    }

    private static int x(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean y(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static int z(v vVar, int i10) {
        byte[] data = vVar.getData();
        int position = vVar.getPosition();
        int i11 = position;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= position + i10) {
                return i10;
            }
            if ((data[i11] & 255) == 255 && data[i12] == 0) {
                System.arraycopy(data, i11 + 2, data, i12, (i10 - (i11 - position)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    @Override // l8.c
    protected r a(l8.b bVar, ByteBuffer byteBuffer) {
        return decode(byteBuffer.array(), byteBuffer.limit());
    }

    @Nullable
    public r decode(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        v vVar = new v(bArr, i10);
        b bVarK = k(vVar);
        if (bVarK == null) {
            return null;
        }
        int position = vVar.getPosition();
        int i11 = bVarK.f81981a == 2 ? 6 : 10;
        int iZ = bVarK.f81983c;
        if (bVarK.f81982b) {
            iZ = z(vVar, bVarK.f81983c);
        }
        vVar.setLimit(position + iZ);
        boolean z10 = false;
        if (!A(vVar, bVarK.f81981a, i11, false)) {
            if (bVarK.f81981a != 4 || !A(vVar, 4, i11, true)) {
                Log.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarK.f81981a);
                return null;
            }
            z10 = true;
        }
        while (vVar.bytesLeft() >= i11) {
            i iVarI = i(bVarK.f81981a, vVar, z10, i11, this.f81980a);
            if (iVarI != null) {
                arrayList.add(iVarI);
            }
        }
        return new r(arrayList);
    }

    public h(@Nullable a aVar) {
        this.f81980a = aVar;
    }
}

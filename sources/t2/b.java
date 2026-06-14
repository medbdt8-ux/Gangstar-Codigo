package t2;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import com.google.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p2.c;
import p2.e;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f82595b = new a() { // from class: t2.a
        @Override // t2.b.a
        public final boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
            return b.x(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82596a;

    public interface a {
        boolean evaluate(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: renamed from: t2.b$b, reason: collision with other inner class name */
    private static final class C1116b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f82598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f82599c;

        public C1116b(int i10, boolean z10, int i11) {
            this.f82597a = i10;
            this.f82598b = z10;
            this.f82599c = i11;
        }
    }

    public b() {
        this(null);
    }

    private static byte[] c(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? Util.f25292f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static ApicFrame d(q qVar, int i10, int i11) {
        int iW;
        String lowerCase;
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        qVar.readBytes(bArr, 0, i12);
        if (i11 == 2) {
            lowerCase = "image/" + Ascii.toLowerCase(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(lowerCase)) {
                lowerCase = MimeTypes.IMAGE_JPEG;
            }
            iW = 2;
        } else {
            iW = w(bArr, 0);
            lowerCase = Ascii.toLowerCase(new String(bArr, 0, iW, "ISO-8859-1"));
            if (lowerCase.indexOf(47) == -1) {
                lowerCase = "image/" + lowerCase;
            }
        }
        int i13 = bArr[iW + 1] & 255;
        int i14 = iW + 2;
        int iV = v(bArr, i14, unsignedByte);
        return new ApicFrame(lowerCase, new String(bArr, i14, iV - i14, strT), i13, c(bArr, iV + s(unsignedByte), i12));
    }

    private static BinaryFrame e(q qVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        qVar.readBytes(bArr, 0, i10);
        return new BinaryFrame(str, bArr);
    }

    private static ChapterFrame f(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int position = qVar.getPosition();
        int iW = w(qVar.getData(), position);
        String str = new String(qVar.getData(), position, iW - position, "ISO-8859-1");
        qVar.setPosition(iW + 1);
        int i13 = qVar.readInt();
        int i14 = qVar.readInt();
        long unsignedInt = qVar.readUnsignedInt();
        long j10 = unsignedInt == 4294967295L ? -1L : unsignedInt;
        long unsignedInt2 = qVar.readUnsignedInt();
        long j11 = unsignedInt2 == 4294967295L ? -1L : unsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i15 = position + i10;
        while (qVar.getPosition() < i15) {
            Id3Frame id3FrameI = i(i11, qVar, z10, i12, aVar);
            if (id3FrameI != null) {
                arrayList.add(id3FrameI);
            }
        }
        return new ChapterFrame(str, i13, i14, j10, j11, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static ChapterTocFrame g(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int position = qVar.getPosition();
        int iW = w(qVar.getData(), position);
        String str = new String(qVar.getData(), position, iW - position, "ISO-8859-1");
        qVar.setPosition(iW + 1);
        int unsignedByte = qVar.readUnsignedByte();
        boolean z11 = (unsignedByte & 2) != 0;
        boolean z12 = (unsignedByte & 1) != 0;
        int unsignedByte2 = qVar.readUnsignedByte();
        String[] strArr = new String[unsignedByte2];
        for (int i13 = 0; i13 < unsignedByte2; i13++) {
            int position2 = qVar.getPosition();
            int iW2 = w(qVar.getData(), position2);
            strArr[i13] = new String(qVar.getData(), position2, iW2 - position2, "ISO-8859-1");
            qVar.setPosition(iW2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = position + i10;
        while (qVar.getPosition() < i14) {
            Id3Frame id3FrameI = i(i11, qVar, z10, i12, aVar);
            if (id3FrameI != null) {
                arrayList.add(id3FrameI);
            }
        }
        return new ChapterTocFrame(str, z11, z12, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static CommentFrame h(q qVar, int i10) {
        if (i10 < 4) {
            return null;
        }
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        byte[] bArr = new byte[3];
        qVar.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        qVar.readBytes(bArr2, 0, i11);
        int iV = v(bArr2, 0, unsignedByte);
        String str2 = new String(bArr2, 0, iV, strT);
        int iS = iV + s(unsignedByte);
        return new CommentFrame(str, str2, n(bArr2, iS, v(bArr2, iS, unsignedByte), strT));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea A[Catch: all -> 0x0122, UnsupportedEncodingException -> 0x0218, TryCatch #1 {UnsupportedEncodingException -> 0x0218, blocks: (B:91:0x011c, B:159:0x01f4, B:95:0x0127, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:169:0x0112, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame i(int r19, com.google.android.exoplayer2.util.q r20, boolean r21, int r22, t2.b.a r23) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.b.i(int, com.google.android.exoplayer2.util.q, boolean, int, t2.b$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    private static GeobFrame j(q qVar, int i10) {
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        int iW = w(bArr, 0);
        String str = new String(bArr, 0, iW, "ISO-8859-1");
        int i12 = iW + 1;
        int iV = v(bArr, i12, unsignedByte);
        String strN = n(bArr, i12, iV, strT);
        int iS = iV + s(unsignedByte);
        int iV2 = v(bArr, iS, unsignedByte);
        return new GeobFrame(str, strN, n(bArr, iS, iV2, strT), c(bArr, iV2 + s(unsignedByte), i11));
    }

    private static C1116b k(q qVar) {
        if (qVar.bytesLeft() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int unsignedInt24 = qVar.readUnsignedInt24();
        if (unsignedInt24 != 4801587) {
            Log.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(unsignedInt24)));
            return null;
        }
        int unsignedByte = qVar.readUnsignedByte();
        qVar.skipBytes(1);
        int unsignedByte2 = qVar.readUnsignedByte();
        int synchSafeInt = qVar.readSynchSafeInt();
        if (unsignedByte == 2) {
            if ((unsignedByte2 & 64) != 0) {
                Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (unsignedByte == 3) {
            if ((unsignedByte2 & 64) != 0) {
                int i10 = qVar.readInt();
                qVar.skipBytes(i10);
                synchSafeInt -= i10 + 4;
            }
        } else {
            if (unsignedByte != 4) {
                Log.w("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + unsignedByte);
                return null;
            }
            if ((unsignedByte2 & 64) != 0) {
                int synchSafeInt2 = qVar.readSynchSafeInt();
                qVar.skipBytes(synchSafeInt2 - 4);
                synchSafeInt -= synchSafeInt2;
            }
            if ((unsignedByte2 & 16) != 0) {
                synchSafeInt -= 10;
            }
        }
        return new C1116b(unsignedByte, unsignedByte < 4 && (unsignedByte2 & 128) != 0, synchSafeInt);
    }

    private static MlltFrame l(q qVar, int i10) {
        int unsignedShort = qVar.readUnsignedShort();
        int unsignedInt24 = qVar.readUnsignedInt24();
        int unsignedInt242 = qVar.readUnsignedInt24();
        int unsignedByte = qVar.readUnsignedByte();
        int unsignedByte2 = qVar.readUnsignedByte();
        p pVar = new p();
        pVar.reset(qVar);
        int i11 = ((i10 - 10) * 8) / (unsignedByte + unsignedByte2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int bits = pVar.readBits(unsignedByte);
            int bits2 = pVar.readBits(unsignedByte2);
            iArr[i12] = bits;
            iArr2[i12] = bits2;
        }
        return new MlltFrame(unsignedShort, unsignedInt24, unsignedInt242, iArr, iArr2);
    }

    private static PrivFrame m(q qVar, int i10) {
        byte[] bArr = new byte[i10];
        qVar.readBytes(bArr, 0, i10);
        int iW = w(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iW, "ISO-8859-1"), c(bArr, iW + 1, i10));
    }

    private static String n(byte[] bArr, int i10, int i11, String str) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, str);
    }

    private static TextInformationFrame o(q qVar, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        return new TextInformationFrame(str, null, new String(bArr, 0, v(bArr, 0, unsignedByte), strT));
    }

    private static TextInformationFrame p(q qVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        int iV = v(bArr, 0, unsignedByte);
        String str = new String(bArr, 0, iV, strT);
        int iS = iV + s(unsignedByte);
        return new TextInformationFrame("TXXX", str, n(bArr, iS, v(bArr, iS, unsignedByte), strT));
    }

    private static UrlLinkFrame q(q qVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        qVar.readBytes(bArr, 0, i10);
        return new UrlLinkFrame(str, null, new String(bArr, 0, w(bArr, 0), "ISO-8859-1"));
    }

    private static UrlLinkFrame r(q qVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int unsignedByte = qVar.readUnsignedByte();
        String strT = t(unsignedByte);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        int iV = v(bArr, 0, unsignedByte);
        String str = new String(bArr, 0, iV, strT);
        int iS = iV + s(unsignedByte);
        return new UrlLinkFrame("WXXX", str, n(bArr, iS, w(bArr, iS), "ISO-8859-1"));
    }

    private static int s(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static String t(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : C.UTF16_NAME;
    }

    private static String u(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int v(byte[] bArr, int i10, int i11) {
        int iW = w(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iW;
        }
        while (iW < bArr.length - 1) {
            if ((iW - i10) % 2 == 0 && bArr[iW + 1] == 0) {
                return iW;
            }
            iW = w(bArr, iW + 1);
        }
        return bArr.length;
    }

    private static int w(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean x(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static int y(q qVar, int i10) {
        byte[] data = qVar.getData();
        int position = qVar.getPosition();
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

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean z(com.google.android.exoplayer2.util.q r18, int r19, int r20, boolean r21) {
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
        throw new UnsupportedOperationException("Method not decompiled: t2.b.z(com.google.android.exoplayer2.util.q, int, int, boolean):boolean");
    }

    @Override // p2.e
    protected Metadata a(c cVar, ByteBuffer byteBuffer) {
        return decode(byteBuffer.array(), byteBuffer.limit());
    }

    @Nullable
    public Metadata decode(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        q qVar = new q(bArr, i10);
        C1116b c1116bK = k(qVar);
        if (c1116bK == null) {
            return null;
        }
        int position = qVar.getPosition();
        int i11 = c1116bK.f82597a == 2 ? 6 : 10;
        int iY = c1116bK.f82599c;
        if (c1116bK.f82598b) {
            iY = y(qVar, c1116bK.f82599c);
        }
        qVar.setLimit(position + iY);
        boolean z10 = false;
        if (!z(qVar, c1116bK.f82597a, i11, false)) {
            if (c1116bK.f82597a != 4 || !z(qVar, 4, i11, true)) {
                Log.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c1116bK.f82597a);
                return null;
            }
            z10 = true;
        }
        while (qVar.bytesLeft() >= i11) {
            Id3Frame id3FrameI = i(c1116bK.f82597a, qVar, z10, i11, this.f82596a);
            if (id3FrameI != null) {
                arrayList.add(id3FrameI);
            }
        }
        return new Metadata(arrayList);
    }

    public b(@Nullable a aVar) {
        this.f82596a = aVar;
    }
}

package io.bidmachine.media3.container;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.math.DoubleMath;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class NalUnitUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f58156a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f58157b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f58158c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f58159d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58161b;

        public a(int i10, int i11) {
            this.f58160a = i10;
            this.f58161b = i11;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58164c;

        public b(int i10, int i11, int i12) {
            this.f58162a = i10;
            this.f58163b = i11;
            this.f58164c = i12;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f58166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f58169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58170f;

        public c(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
            this.f58165a = i10;
            this.f58166b = z10;
            this.f58167c = i11;
            this.f58168d = i12;
            this.f58169e = iArr;
            this.f58170f = i13;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImmutableList f58171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f58172b;

        public d(List<c> list, int[] iArr) {
            this.f58171a = ImmutableList.copyOf((Collection) list);
            this.f58172b = iArr;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58177e;

        public e(int i10, int i11, int i12, int i13, int i14) {
            this.f58173a = i10;
            this.f58174b = i11;
            this.f58175c = i12;
            this.f58176d = i13;
            this.f58177e = i14;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImmutableList f58178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f58179b;

        public f(List<e> list, int[] iArr) {
            this.f58178a = ImmutableList.copyOf((Collection) list);
            this.f58179b = iArr;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58186g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f58187h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f58188i;

        public g(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f58180a = i10;
            this.f58181b = i11;
            this.f58182c = i12;
            this.f58183d = i13;
            this.f58184e = i14;
            this.f58185f = i15;
            this.f58186g = i16;
            this.f58187h = i17;
            this.f58188i = i18;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f58189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f58191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f58196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f58197i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float f58198j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f58199k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f58200l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f58201m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f58202n;

        public h(b bVar, int i10, @Nullable c cVar, int i11, int i12, int i13, int i14, int i15, int i16, float f10, int i17, int i18, int i19, int i20) {
            this.f58189a = bVar;
            this.f58190b = i10;
            this.f58191c = cVar;
            this.f58192d = i11;
            this.f58193e = i12;
            this.f58194f = i13;
            this.f58195g = i14;
            this.f58196h = i15;
            this.f58197i = i16;
            this.f58198j = f10;
            this.f58199k = i17;
            this.f58200l = i18;
            this.f58201m = i19;
            this.f58202n = i20;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58205c;

        public i(int i10, int i11, int i12) {
            this.f58203a = i10;
            this.f58204b = i11;
            this.f58205c = i12;
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImmutableList f58206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f58207b;

        public j(List<i> list, int[] iArr) {
            this.f58206a = ImmutableList.copyOf((Collection) list);
            this.f58207b = iArr;
        }
    }

    public static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f58208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ImmutableList f58209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f58210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f58211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final j f58212e;

        public k(b bVar, @Nullable List<a> list, d dVar, @Nullable f fVar, @Nullable j jVar) {
            this.f58208a = bVar;
            this.f58209b = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.of();
            this.f58210c = dVar;
            this.f58211d = fVar;
            this.f58212e = jVar;
        }
    }

    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f58215c;

        public l(int i10, int i11, boolean z10) {
            this.f58213a = i10;
            this.f58214b = i11;
            this.f58215c = z10;
        }
    }

    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58222g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f58223h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f58224i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f58225j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f58226k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f58227l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f58228m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f58229n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f58230o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f58231p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f58232q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f58233r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f58234s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f58235t;

        public m(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10, int i17, int i18, boolean z10, boolean z11, int i19, int i20, int i21, boolean z12, int i22, int i23, int i24, int i25) {
            this.f58216a = i10;
            this.f58217b = i11;
            this.f58218c = i12;
            this.f58219d = i13;
            this.f58220e = i14;
            this.f58221f = i15;
            this.f58222g = i16;
            this.f58223h = f10;
            this.f58224i = i17;
            this.f58225j = i18;
            this.f58226k = z10;
            this.f58227l = z11;
            this.f58228m = i19;
            this.f58229n = i20;
            this.f58230o = i21;
            this.f58231p = z12;
            this.f58232q = i22;
            this.f58233r = i23;
            this.f58234s = i24;
            this.f58235t = i25;
        }
    }

    private static int a(int i10, int i11, int i12, int i13) {
        return i10 - ((i11 == 1 ? 2 : 1) * (i12 + i13));
    }

    private static int b(int i10, int i11, int i12, int i13) {
        int i14 = 2;
        if (i11 != 1 && i11 != 2) {
            i14 = 1;
        }
        return i10 - (i14 * (i12 + i13));
    }

    private static String c(n7.d dVar) {
        dVar.skipBits(4);
        int bits = dVar.readBits(3);
        dVar.skipBit();
        c cVarH = h(dVar, true, bits, null);
        return CodecSpecificDataUtil.buildHevcCodecString(cVarH.f58165a, cVarH.f58166b, cVarH.f58167c, cVarH.f58168d, cVarH.f58169e, cVarH.f58170f);
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static ImmutableList d(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        int i10 = 0;
        while (i10 < bArr.length) {
            int iFindNalUnit = findNalUnit(bArr, i10, bArr.length, zArr);
            if (iFindNalUnit != bArr.length) {
                aVarBuilder.add((Object) Integer.valueOf(iFindNalUnit));
            }
            i10 = iFindNalUnit + 3;
        }
        return aVarBuilder.build();
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & 255;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    private static int e(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    private static boolean f(byte[] bArr, int i10, int i11, Format format) {
        b bVarG = g(new n7.d(bArr, i10, i11 + i10));
        int i12 = bVarG.f58162a;
        if (i12 == 35) {
            return false;
        }
        return (i12 <= 14 && i12 % 2 == 0 && bVarG.f58164c == format.D - 1) ? false : true;
    }

    public static int findNalUnit(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        Assertions.checkState(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            clearPrefixFlags(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            clearPrefixFlags(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    clearPrefixFlags(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    private static b g(n7.d dVar) {
        dVar.skipBit();
        return new b(dVar.readBits(6), dVar.readBits(6), dVar.readBits(3) - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static String getH265BaseLayerCodecsString(List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            byte[] bArr = list.get(i10);
            int length = bArr.length;
            if (length > 3) {
                ImmutableList immutableListD = d(bArr);
                for (int i11 = 0; i11 < immutableListD.size(); i11++) {
                    if (((Integer) immutableListD.get(i11)).intValue() + 3 < length) {
                        n7.d dVar = new n7.d(bArr, ((Integer) immutableListD.get(i11)).intValue() + 3, length);
                        b bVarG = g(dVar);
                        if (bVarG.f58162a == 33 && bVarG.f58163b == 0) {
                            return c(dVar);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int getH265NalUnitType(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i10) {
        return bArr[i10 + 3] & 31;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.container.NalUnitUtil.c h(n7.d r19, boolean r20, int r21, io.bidmachine.media3.container.NalUnitUtil.c r22) {
        /*
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = 6
            int[] r4 = new int[r3]
            r5 = 2
            r6 = 8
            r7 = 0
            if (r20 == 0) goto L42
            int r2 = r0.readBits(r5)
            boolean r8 = r19.readBit()
            r9 = 5
            int r9 = r0.readBits(r9)
            r10 = r7
            r11 = r10
        L1e:
            r12 = 32
            if (r10 >= r12) goto L2e
            boolean r12 = r19.readBit()
            if (r12 == 0) goto L2b
            r12 = 1
            int r12 = r12 << r10
            r11 = r11 | r12
        L2b:
            int r10 = r10 + 1
            goto L1e
        L2e:
            r10 = r7
        L2f:
            if (r10 >= r3) goto L3a
            int r12 = r0.readBits(r6)
            r4[r10] = r12
            int r10 = r10 + 1
            goto L2f
        L3a:
            r13 = r2
        L3b:
            r17 = r4
            r14 = r8
            r15 = r9
            r16 = r11
            goto L57
        L42:
            if (r2 == 0) goto L50
            int r3 = r2.f58165a
            boolean r8 = r2.f58166b
            int r9 = r2.f58167c
            int r11 = r2.f58168d
            int[] r4 = r2.f58169e
            r13 = r3
            goto L3b
        L50:
            r17 = r4
            r13 = r7
            r14 = r13
            r15 = r14
            r16 = r15
        L57:
            int r18 = r0.readBits(r6)
            r2 = r7
        L5c:
            if (r7 >= r1) goto L71
            boolean r3 = r19.readBit()
            if (r3 == 0) goto L66
            int r2 = r2 + 88
        L66:
            boolean r3 = r19.readBit()
            if (r3 == 0) goto L6e
            int r2 = r2 + 8
        L6e:
            int r7 = r7 + 1
            goto L5c
        L71:
            r0.skipBits(r2)
            if (r1 <= 0) goto L7b
            int r6 = r6 - r1
            int r6 = r6 * r5
            r0.skipBits(r6)
        L7b:
            io.bidmachine.media3.container.NalUnitUtil$c r0 = new io.bidmachine.media3.container.NalUnitUtil$c
            r12 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.container.NalUnitUtil.h(n7.d, boolean, int, io.bidmachine.media3.container.NalUnitUtil$c):io.bidmachine.media3.container.NalUnitUtil$c");
    }

    private static e i(n7.d dVar) {
        int i10;
        int i11;
        int bits;
        int bits2 = dVar.readBits(16);
        int bits3 = dVar.readBits(16);
        if (dVar.readBit()) {
            int bits4 = dVar.readBits(2);
            if (bits4 == 3) {
                dVar.skipBit();
            }
            int bits5 = dVar.readBits(4);
            bits = dVar.readBits(4);
            i11 = bits5;
            i10 = bits4;
        } else {
            i10 = 0;
            i11 = 0;
            bits = 0;
        }
        if (dVar.readBit()) {
            int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt2 = dVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt3 = dVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt4 = dVar.readUnsignedExpGolombCodedInt();
            bits2 = b(bits2, i10, unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2);
            bits3 = a(bits3, i10, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt4);
        }
        return new e(i10, i11, bits, bits2, bits3);
    }

    public static boolean isDependedOn(byte[] bArr, int i10, int i11, Format format) {
        if (Objects.equals(format.f57309o, "video/avc")) {
            return isH264NalUnitDependedOn(bArr[i10]);
        }
        if (Objects.equals(format.f57309o, "video/hevc")) {
            return f(bArr, i10, i11, format);
        }
        return true;
    }

    public static boolean isH264NalUnitDependedOn(byte b10) {
        if (((b10 & 96) >> 5) != 0) {
            return true;
        }
        int i10 = b10 & 31;
        return (i10 == 1 || i10 == 9 || i10 == 14) ? false : true;
    }

    @Deprecated
    public static boolean isNalUnitSei(@Nullable String str, byte b10) {
        if ("video/avc".equals(str) && (b10 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b10 & 126) >> 1) == 39;
    }

    private static f j(n7.d dVar, int i10) {
        int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt();
        int i11 = unsignedExpGolombCodedInt + 1;
        ImmutableList.a aVarBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(i11);
        int[] iArr = new int[i10];
        for (int i12 = 0; i12 < i11; i12++) {
            aVarBuilderWithExpectedSize.add((Object) i(dVar));
        }
        int i13 = 1;
        if (i11 <= 1 || !dVar.readBit()) {
            while (i13 < i10) {
                iArr[i13] = Math.min(i13, unsignedExpGolombCodedInt);
                i13++;
            }
        } else {
            int iLog2 = DoubleMath.log2(i11, RoundingMode.CEILING);
            while (i13 < i10) {
                iArr[i13] = dVar.readBits(iLog2);
                i13++;
            }
        }
        return new f(aVarBuilderWithExpectedSize.build(), iArr);
    }

    private static i k(n7.d dVar) {
        dVar.skipBits(3);
        int i10 = dVar.readBit() ? 1 : 2;
        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(dVar.readBits(8));
        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(dVar.readBits(8));
        dVar.skipBits(8);
        return new i(iIsoColorPrimariesToColorSpace, i10, iIsoTransferCharacteristicsToColorTransfer);
    }

    private static j l(n7.d dVar, int i10, int i11, int[] iArr) {
        if (!dVar.readBit() ? dVar.readBit() : true) {
            dVar.skipBit();
        }
        boolean bit = dVar.readBit();
        boolean bit2 = dVar.readBit();
        if (bit || bit2) {
            for (int i12 = 0; i12 < i11; i12++) {
                for (int i13 = 0; i13 < iArr[i12]; i13++) {
                    boolean bit3 = bit ? dVar.readBit() : false;
                    boolean bit4 = bit2 ? dVar.readBit() : false;
                    if (bit3) {
                        dVar.skipBits(32);
                    }
                    if (bit4) {
                        dVar.skipBits(18);
                    }
                }
            }
        }
        boolean bit5 = dVar.readBit();
        int bits = bit5 ? dVar.readBits(4) + 1 : i10;
        ImmutableList.a aVarBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(bits);
        int[] iArr2 = new int[i10];
        for (int i14 = 0; i14 < bits; i14++) {
            aVarBuilderWithExpectedSize.add((Object) k(dVar));
        }
        if (bit5 && bits > 1) {
            for (int i15 = 0; i15 < i10; i15++) {
                iArr2[i15] = dVar.readBits(4);
            }
        }
        return new j(aVarBuilderWithExpectedSize.build(), iArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0546 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.container.NalUnitUtil.k m(n7.d r37, io.bidmachine.media3.container.NalUnitUtil.b r38) {
        /*
            Method dump skipped, instruction units count: 1543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.container.NalUnitUtil.m(n7.d, io.bidmachine.media3.container.NalUnitUtil$b):io.bidmachine.media3.container.NalUnitUtil$k");
    }

    private static void n(n7.d dVar, int i10, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i11 = 1; i11 < i10; i11++) {
            boolean bit = dVar.readBit();
            int i12 = 0;
            while (i12 < iArr[i11]) {
                if ((i12 <= 0 || !bit) ? i12 == 0 : dVar.readBit()) {
                    for (int i13 = 0; i13 < iArr2[i11]; i13++) {
                        if (zArr[i11][i13]) {
                            dVar.readUnsignedExpGolombCodedInt();
                        }
                    }
                    dVar.readUnsignedExpGolombCodedInt();
                    dVar.readUnsignedExpGolombCodedInt();
                }
                i12++;
            }
        }
    }

    public static int numberOfBytesInNalUnitHeader(Format format) {
        if (Objects.equals(format.f57309o, "video/avc")) {
            return 1;
        }
        return (Objects.equals(format.f57309o, "video/hevc") || MimeTypes.containsCodecsCorrespondingToMimeType(format.f57305k, "video/hevc")) ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static void o(n7.d dVar, boolean z10, int i10) {
        ?? r92;
        ?? r12;
        boolean bit;
        boolean bit2;
        if (z10) {
            boolean bit3 = dVar.readBit();
            boolean bit4 = dVar.readBit();
            if (bit3 || bit4) {
                bit = dVar.readBit();
                if (bit) {
                    dVar.skipBits(19);
                }
                dVar.skipBits(8);
                if (bit) {
                    dVar.skipBits(4);
                }
                dVar.skipBits(15);
                r12 = bit4;
                r92 = bit3;
            } else {
                bit = false;
                r12 = bit4;
                r92 = bit3;
            }
        } else {
            r92 = 0;
            r12 = 0;
            bit = false;
        }
        for (int i11 = 0; i11 <= i10; i11++) {
            boolean bit5 = dVar.readBit();
            if (!bit5) {
                bit5 = dVar.readBit();
            }
            if (bit5) {
                dVar.readUnsignedExpGolombCodedInt();
                bit2 = false;
            } else {
                bit2 = dVar.readBit();
            }
            int unsignedExpGolombCodedInt = !bit2 ? dVar.readUnsignedExpGolombCodedInt() : 0;
            int i12 = r92 + r12;
            for (int i13 = 0; i13 < i12; i13++) {
                for (int i14 = 0; i14 <= unsignedExpGolombCodedInt; i14++) {
                    dVar.readUnsignedExpGolombCodedInt();
                    dVar.readUnsignedExpGolombCodedInt();
                    if (bit) {
                        dVar.readUnsignedExpGolombCodedInt();
                        dVar.readUnsignedExpGolombCodedInt();
                    }
                    dVar.skipBit();
                }
            }
        }
    }

    private static void p(n7.d dVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (dVar.readBit()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        dVar.readSignedExpGolombCodedInt();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        dVar.readSignedExpGolombCodedInt();
                    }
                } else {
                    dVar.readUnsignedExpGolombCodedInt();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    @Nullable
    public static g parseH265Sei3dRefDisplayInfo(byte[] bArr, int i10, int i11) {
        byte b10;
        int i12 = i10 + 2;
        do {
            i11--;
            b10 = bArr[i11];
            if (b10 != 0) {
                break;
            }
        } while (i11 > i12);
        if (b10 != 0 && i11 > i12) {
            n7.d dVar = new n7.d(bArr, i12, i11 + 1);
            while (dVar.canReadBits(16)) {
                int bits = dVar.readBits(8);
                int i13 = 0;
                while (bits == 255) {
                    i13 += 255;
                    bits = dVar.readBits(8);
                }
                int i14 = i13 + bits;
                int bits2 = dVar.readBits(8);
                int i15 = 0;
                while (bits2 == 255) {
                    i15 += 255;
                    bits2 = dVar.readBits(8);
                }
                int i16 = i15 + bits2;
                if (i16 == 0 || !dVar.canReadBits(i16)) {
                    break;
                }
                if (i14 == 176) {
                    int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt();
                    boolean bit = dVar.readBit();
                    int unsignedExpGolombCodedInt2 = bit ? dVar.readUnsignedExpGolombCodedInt() : 0;
                    int unsignedExpGolombCodedInt3 = dVar.readUnsignedExpGolombCodedInt();
                    int unsignedExpGolombCodedInt4 = -1;
                    int unsignedExpGolombCodedInt5 = -1;
                    int bits3 = -1;
                    int bits4 = -1;
                    int bits5 = -1;
                    int bits6 = -1;
                    for (int i17 = 0; i17 <= unsignedExpGolombCodedInt3; i17++) {
                        unsignedExpGolombCodedInt4 = dVar.readUnsignedExpGolombCodedInt();
                        unsignedExpGolombCodedInt5 = dVar.readUnsignedExpGolombCodedInt();
                        bits3 = dVar.readBits(6);
                        if (bits3 == 63) {
                            return null;
                        }
                        bits4 = dVar.readBits(bits3 == 0 ? Math.max(0, unsignedExpGolombCodedInt - 30) : Math.max(0, (bits3 + unsignedExpGolombCodedInt) - 31));
                        if (bit) {
                            bits5 = dVar.readBits(6);
                            if (bits5 == 63) {
                                return null;
                            }
                            bits6 = dVar.readBits(bits5 == 0 ? Math.max(0, unsignedExpGolombCodedInt2 - 30) : Math.max(0, (bits5 + unsignedExpGolombCodedInt2) - 31));
                        }
                        if (dVar.readBit()) {
                            dVar.skipBits(10);
                        }
                    }
                    return new g(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3 + 1, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, bits3, bits4, bits5, bits6);
                }
            }
        }
        return null;
    }

    public static h parseH265SpsNalUnit(byte[] bArr, int i10, int i11, @Nullable k kVar) {
        return parseH265SpsNalUnitPayload(bArr, i10 + 2, i11, g(new n7.d(bArr, i10, i11)), kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.container.NalUnitUtil.h parseH265SpsNalUnitPayload(byte[] r22, int r23, int r24, io.bidmachine.media3.container.NalUnitUtil.b r25, @androidx.annotation.Nullable io.bidmachine.media3.container.NalUnitUtil.k r26) {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.container.NalUnitUtil.parseH265SpsNalUnitPayload(byte[], int, int, io.bidmachine.media3.container.NalUnitUtil$b, io.bidmachine.media3.container.NalUnitUtil$k):io.bidmachine.media3.container.NalUnitUtil$h");
    }

    public static k parseH265VpsNalUnit(byte[] bArr, int i10, int i11) {
        n7.d dVar = new n7.d(bArr, i10, i11);
        return m(dVar, g(dVar));
    }

    public static l parsePpsNalUnit(byte[] bArr, int i10, int i11) {
        return parsePpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    public static l parsePpsNalUnitPayload(byte[] bArr, int i10, int i11) {
        n7.d dVar = new n7.d(bArr, i10, i11);
        int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = dVar.readUnsignedExpGolombCodedInt();
        dVar.skipBit();
        return new l(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, dVar.readBit());
    }

    public static m parseSpsNalUnit(byte[] bArr, int i10, int i11) {
        return parseSpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.container.NalUnitUtil.m parseSpsNalUnitPayload(byte[] r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.container.NalUnitUtil.parseSpsNalUnitPayload(byte[], int, int):io.bidmachine.media3.container.NalUnitUtil$m");
    }

    private static void q(n7.d dVar) {
        int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < unsignedExpGolombCodedInt; i12++) {
            if (i12 == 0 || !dVar.readBit()) {
                int unsignedExpGolombCodedInt2 = dVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = dVar.readUnsignedExpGolombCodedInt();
                int[] iArr2 = new int[unsignedExpGolombCodedInt2];
                int i13 = 0;
                while (i13 < unsignedExpGolombCodedInt2) {
                    iArr2[i13] = (i13 > 0 ? iArr2[i13 - 1] : 0) - (dVar.readUnsignedExpGolombCodedInt() + 1);
                    dVar.skipBit();
                    i13++;
                }
                int[] iArr3 = new int[unsignedExpGolombCodedInt3];
                int i14 = 0;
                while (i14 < unsignedExpGolombCodedInt3) {
                    iArr3[i14] = (i14 > 0 ? iArr3[i14 - 1] : 0) + dVar.readUnsignedExpGolombCodedInt() + 1;
                    dVar.skipBit();
                    i14++;
                }
                i10 = unsignedExpGolombCodedInt2;
                iArr = iArr2;
                i11 = unsignedExpGolombCodedInt3;
                iArrCopyOf = iArr3;
            } else {
                int i15 = i10 + i11;
                int unsignedExpGolombCodedInt4 = (1 - ((dVar.readBit() ? 1 : 0) * 2)) * (dVar.readUnsignedExpGolombCodedInt() + 1);
                int i16 = i15 + 1;
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 <= i15; i17++) {
                    if (dVar.readBit()) {
                        zArr[i17] = true;
                    } else {
                        zArr[i17] = dVar.readBit();
                    }
                }
                int[] iArr4 = new int[i16];
                int[] iArr5 = new int[i16];
                int i18 = 0;
                for (int i19 = i11 - 1; i19 >= 0; i19--) {
                    int i20 = iArrCopyOf[i19] + unsignedExpGolombCodedInt4;
                    if (i20 < 0 && zArr[i10 + i19]) {
                        iArr4[i18] = i20;
                        i18++;
                    }
                }
                if (unsignedExpGolombCodedInt4 < 0 && zArr[i15]) {
                    iArr4[i18] = unsignedExpGolombCodedInt4;
                    i18++;
                }
                for (int i21 = 0; i21 < i10; i21++) {
                    int i22 = iArr[i21] + unsignedExpGolombCodedInt4;
                    if (i22 < 0 && zArr[i21]) {
                        iArr4[i18] = i22;
                        i18++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i18);
                int i23 = 0;
                for (int i24 = i10 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + unsignedExpGolombCodedInt4;
                    if (i25 > 0 && zArr[i24]) {
                        iArr5[i23] = i25;
                        i23++;
                    }
                }
                if (unsignedExpGolombCodedInt4 > 0 && zArr[i15]) {
                    iArr5[i23] = unsignedExpGolombCodedInt4;
                    i23++;
                }
                for (int i26 = 0; i26 < i11; i26++) {
                    int i27 = iArrCopyOf[i26] + unsignedExpGolombCodedInt4;
                    if (i27 > 0 && zArr[i10 + i26]) {
                        iArr5[i23] = i27;
                        i23++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i23);
                iArr = iArrCopyOf2;
                i10 = i18;
                i11 = i23;
            }
        }
    }

    private static void r(n7.d dVar) {
        int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt() + 1;
        dVar.skipBits(8);
        for (int i10 = 0; i10 < unsignedExpGolombCodedInt; i10++) {
            dVar.readUnsignedExpGolombCodedInt();
            dVar.readUnsignedExpGolombCodedInt();
            dVar.skipBit();
        }
        dVar.skipBits(20);
    }

    private static void s(n7.d dVar, int i10) {
        int signedExpGolombCodedInt = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (signedExpGolombCodedInt != 0) {
                signedExpGolombCodedInt = ((dVar.readSignedExpGolombCodedInt() + i11) + 256) % 256;
            }
            if (signedExpGolombCodedInt != 0) {
                i11 = signedExpGolombCodedInt;
            }
        }
    }

    private static void t(n7.d dVar, int i10, boolean[][] zArr) {
        int unsignedExpGolombCodedInt = dVar.readUnsignedExpGolombCodedInt() + 2;
        if (dVar.readBit()) {
            dVar.skipBits(unsignedExpGolombCodedInt);
        } else {
            for (int i11 = 1; i11 < i10; i11++) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (zArr[i11][i12]) {
                        dVar.skipBits(unsignedExpGolombCodedInt);
                    }
                }
            }
        }
        int unsignedExpGolombCodedInt2 = dVar.readUnsignedExpGolombCodedInt();
        for (int i13 = 1; i13 <= unsignedExpGolombCodedInt2; i13++) {
            dVar.skipBits(8);
        }
    }

    public static int unescapeStream(byte[] bArr, int i10) {
        int i11;
        synchronized (f58158c) {
            int iE = 0;
            int i12 = 0;
            while (iE < i10) {
                try {
                    iE = e(bArr, iE, i10);
                    if (iE < i10) {
                        int[] iArr = f58159d;
                        if (iArr.length <= i12) {
                            f58159d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f58159d[i12] = iE;
                        iE += 3;
                        i12++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f58159d[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }

    public static boolean isNalUnitSei(Format format, byte b10) {
        if ((Objects.equals(format.f57309o, "video/avc") || MimeTypes.containsCodecsCorrespondingToMimeType(format.f57305k, "video/avc")) && (b10 & 31) == 6) {
            return true;
        }
        return (Objects.equals(format.f57309o, "video/hevc") || MimeTypes.containsCodecsCorrespondingToMimeType(format.f57305k, "video/hevc")) && ((b10 & 126) >> 1) == 39;
    }
}

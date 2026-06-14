package z8;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import v8.d;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f83545a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f83546b = new v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f83547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f83548d;

    private static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f83551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int[] f83552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f83553e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f83554f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Rect f83555g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f83549a = new int[4];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f83556h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f83557i = -1;

        /* JADX INFO: renamed from: z8.a$b$a, reason: collision with other inner class name */
        private static final class C1142a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f83558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f83559b;

            private C1142a() {
            }
        }

        private static int a(int[] iArr, int i10) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        private static int b(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException unused) {
                return 0;
            }
        }

        private void c(int[] iArr, v vVar, int i10) {
            while (vVar.getPosition() < i10 && vVar.bytesLeft() > 0) {
                switch (vVar.readUnsignedByte()) {
                    case 0:
                    case 1:
                    case 2:
                        break;
                    case 3:
                        if (!f(iArr, vVar)) {
                            return;
                        }
                        break;
                    case 4:
                        if (!d(vVar)) {
                            return;
                        }
                        break;
                    case 5:
                        if (!e(vVar)) {
                            return;
                        }
                        break;
                    case 6:
                        if (!g(vVar)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
        }

        private boolean d(v vVar) {
            if (vVar.bytesLeft() < 2 || !this.f83551c) {
                return false;
            }
            int unsignedByte = vVar.readUnsignedByte();
            int unsignedByte2 = vVar.readUnsignedByte();
            int[] iArr = this.f83549a;
            iArr[3] = j(iArr[3], unsignedByte >> 4);
            int[] iArr2 = this.f83549a;
            iArr2[2] = j(iArr2[2], unsignedByte & 15);
            int[] iArr3 = this.f83549a;
            iArr3[1] = j(iArr3[1], unsignedByte2 >> 4);
            int[] iArr4 = this.f83549a;
            iArr4[0] = j(iArr4[0], unsignedByte2 & 15);
            return true;
        }

        private boolean e(v vVar) {
            if (vVar.bytesLeft() < 6) {
                return false;
            }
            int unsignedByte = vVar.readUnsignedByte();
            int unsignedByte2 = vVar.readUnsignedByte();
            int i10 = (unsignedByte << 4) | (unsignedByte2 >> 4);
            int unsignedByte3 = ((unsignedByte2 & 15) << 8) | vVar.readUnsignedByte();
            int unsignedByte4 = vVar.readUnsignedByte();
            int unsignedByte5 = vVar.readUnsignedByte();
            this.f83555g = new Rect(i10, (unsignedByte4 << 4) | (unsignedByte5 >> 4), unsignedByte3 + 1, (vVar.readUnsignedByte() | ((unsignedByte5 & 15) << 8)) + 1);
            return true;
        }

        private boolean f(int[] iArr, v vVar) {
            if (vVar.bytesLeft() < 2) {
                return false;
            }
            int unsignedByte = vVar.readUnsignedByte();
            int unsignedByte2 = vVar.readUnsignedByte();
            this.f83549a[3] = a(iArr, unsignedByte >> 4);
            this.f83549a[2] = a(iArr, unsignedByte & 15);
            this.f83549a[1] = a(iArr, unsignedByte2 >> 4);
            this.f83549a[0] = a(iArr, unsignedByte2 & 15);
            this.f83551c = true;
            return true;
        }

        private boolean g(v vVar) {
            if (vVar.bytesLeft() < 4) {
                return false;
            }
            this.f83556h = vVar.readUnsignedShort();
            this.f83557i = vVar.readUnsignedShort();
            return true;
        }

        private void h(u uVar, boolean z10, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i10 = !z10 ? 1 : 0;
            int i11 = i10 * iWidth;
            C1142a c1142a = new C1142a();
            while (true) {
                int i12 = 0;
                do {
                    i(uVar, iWidth, c1142a);
                    int iMin = Math.min(c1142a.f83559b, iWidth - i12);
                    if (iMin > 0) {
                        int i13 = i11 + iMin;
                        Arrays.fill(iArr, i11, i13, this.f83549a[c1142a.f83558a]);
                        i12 += iMin;
                        i11 = i13;
                    }
                } while (i12 < iWidth);
                i10 += 2;
                if (i10 >= iHeight) {
                    return;
                }
                i11 = i10 * iWidth;
                uVar.byteAlign();
            }
        }

        private static void i(u uVar, int i10, C1142a c1142a) {
            int bits = 0;
            for (int i11 = 1; bits < i11 && i11 <= 64; i11 <<= 2) {
                if (uVar.bitsLeft() < 4) {
                    c1142a.f83558a = -1;
                    c1142a.f83559b = 0;
                    return;
                }
                bits = (bits << 4) | uVar.readBits(4);
            }
            c1142a.f83558a = bits & 3;
            if (bits >= 4) {
                i10 = bits >> 2;
            }
            c1142a.f83559b = i10;
        }

        private static int j(int i10, int i11) {
            return (i10 & ViewCompat.MEASURED_SIZE_MASK) | ((i11 * 17) << 24);
        }

        @Nullable
        public Cue build(v vVar) {
            Rect rect;
            if (this.f83552d == null || !this.f83550b || !this.f83551c || (rect = this.f83555g) == null || this.f83556h == -1 || this.f83557i == -1 || rect.width() < 2 || this.f83555g.height() < 2) {
                return null;
            }
            Rect rect2 = this.f83555g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            u uVar = new u();
            vVar.setPosition(this.f83556h);
            uVar.reset(vVar);
            h(uVar, true, rect2, iArr);
            vVar.setPosition(this.f83557i);
            uVar.reset(vVar);
            h(uVar, false, rect2, iArr);
            return new Cue.b().setBitmap(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).setPosition(rect2.left / this.f83553e).setPositionAnchor(0).setLine(rect2.top / this.f83554f, 0).setLineAnchor(0).setSize(rect2.width() / this.f83553e).setBitmapHeight(rect2.height() / this.f83554f).build();
        }

        public void parseIdx(String str) {
            for (String str2 : Util.split(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrSplit = Util.split(str2.substring(9), ",");
                    this.f83552d = new int[strArrSplit.length];
                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                        this.f83552d[i10] = b(strArrSplit[i10].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrSplit2 = Util.split(str2.substring(6).trim(), "x");
                    if (strArrSplit2.length == 2) {
                        try {
                            this.f83553e = Integer.parseInt(strArrSplit2[0]);
                            this.f83554f = Integer.parseInt(strArrSplit2[1]);
                            this.f83550b = true;
                        } catch (RuntimeException e10) {
                            Log.w("VobsubParser", "Parsing IDX failed", e10);
                        }
                    }
                }
            }
        }

        public void parseSpu(v vVar) {
            int[] iArr = this.f83552d;
            if (iArr == null || !this.f83550b) {
                return;
            }
            vVar.skipBytes(vVar.readUnsignedShort() - 2);
            c(iArr, vVar, vVar.readUnsignedShort());
        }

        public void reset() {
            this.f83551c = false;
            this.f83555g = null;
            this.f83556h = -1;
            this.f83557i = -1;
        }
    }

    public a(List<byte[]> list) {
        b bVar = new b();
        this.f83547c = bVar;
        bVar.parseIdx(new String(list.get(0), StandardCharsets.UTF_8));
    }

    private Cue a() {
        if (this.f83548d == null) {
            this.f83548d = new Inflater();
        }
        if (Util.maybeInflate(this.f83545a, this.f83546b, this.f83548d)) {
            this.f83545a.reset(this.f83546b.getData(), this.f83546b.limit());
        }
        this.f83547c.reset();
        int iBytesLeft = this.f83545a.bytesLeft();
        if (iBytesLeft < 2 || this.f83545a.readUnsignedShort() != iBytesLeft) {
            return null;
        }
        this.f83547c.parseSpu(this.f83545a);
        return this.f83547c.build(this.f83545a);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void parse(byte[] bArr, SubtitleParser.OutputOptions outputOptions, h hVar) {
        super.parse(bArr, outputOptions, hVar);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        return super.parseToLegacySubtitle(bArr, i10, i11);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, h hVar) {
        this.f83545a.reset(bArr, i11 + i10);
        this.f83545a.setPosition(i10);
        Cue cueA = a();
        hVar.accept(new d(cueA != null ? ImmutableList.of(cueA) : ImmutableList.of(), -9223372036854775807L, 5000000L));
    }
}

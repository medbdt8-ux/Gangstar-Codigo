package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.compose.material.MenuKt;
import androidx.work.WorkInfo;
import com.applovin.shadow.okio.Utf8;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import z2.b;
import z2.i;
import z2.m;
import z2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class Cea708Decoder extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f23970g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f23971h = new p();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23972i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f23973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f23974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final CueInfoBuilder[] f23975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CueInfoBuilder f23976m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f23977n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f23978o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f23979p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f23980q;

    private static final class CueInfoBuilder {
        private static final int[] A;
        private static final int[] B;
        private static final boolean[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;
        private static final int[] G;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f23981w = getArgbColorFromCeaColor(2, 2, 2, 0);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f23982x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f23983y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f23984z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f23985a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f23986b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f23987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f23988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f23989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f23990f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f23991g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23992h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f23993i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f23994j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f23995k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f23996l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f23997m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f23998n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f23999o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f24000p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f24001q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f24002r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f24003s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f24004t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f24005u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f24006v;

        static {
            int argbColorFromCeaColor = getArgbColorFromCeaColor(0, 0, 0, 0);
            f23982x = argbColorFromCeaColor;
            int argbColorFromCeaColor2 = getArgbColorFromCeaColor(0, 0, 0, 3);
            f23983y = argbColorFromCeaColor2;
            f23984z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor2};
        }

        public CueInfoBuilder() {
            reset();
        }

        public static int getArgbColorFromCeaColor(int i10, int i11, int i12) {
            return getArgbColorFromCeaColor(i10, i11, i12, 0);
        }

        public void append(char c10) {
            if (c10 != '\n') {
                this.f23986b.append(c10);
                return;
            }
            this.f23985a.add(buildSpannableString());
            this.f23986b.clear();
            if (this.f24000p != -1) {
                this.f24000p = 0;
            }
            if (this.f24001q != -1) {
                this.f24001q = 0;
            }
            if (this.f24002r != -1) {
                this.f24002r = 0;
            }
            if (this.f24004t != -1) {
                this.f24004t = 0;
            }
            while (true) {
                if ((!this.f23995k || this.f23985a.size() < this.f23994j) && this.f23985a.size() < 15) {
                    return;
                } else {
                    this.f23985a.remove(0);
                }
            }
        }

        public void backspace() {
            int length = this.f23986b.length();
            if (length > 0) {
                this.f23986b.delete(length - 1, length);
            }
        }

        @Nullable
        public a build() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (isEmpty()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f23985a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f23985a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            int i11 = this.f23996l;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f23996l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f23990f) {
                f10 = this.f23992h / 99.0f;
                f11 = this.f23991g / 99.0f;
            } else {
                f10 = this.f23992h / 209.0f;
                f11 = this.f23991g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i12 = this.f23993i;
            return new a(spannableStringBuilder, alignment2, f13, 0, i12 / 3 == 0 ? 0 : i12 / 3 == 1 ? 1 : 2, f12, i12 % 3 == 0 ? 0 : i12 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f23999o != f23982x, this.f23999o, this.f23989e);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f23986b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f24000p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f24000p, length, 33);
                }
                if (this.f24001q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f24001q, length, 33);
                }
                if (this.f24002r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f24003s), this.f24002r, length, 33);
                }
                if (this.f24004t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f24005u), this.f24004t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void clear() {
            this.f23985a.clear();
            this.f23986b.clear();
            this.f24000p = -1;
            this.f24001q = -1;
            this.f24002r = -1;
            this.f24004t = -1;
            this.f24006v = 0;
        }

        public void defineWindow(boolean z10, boolean z11, boolean z12, int i10, boolean z13, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f23987c = true;
            this.f23988d = z10;
            this.f23995k = z11;
            this.f23989e = i10;
            this.f23990f = z13;
            this.f23991g = i11;
            this.f23992h = i12;
            this.f23993i = i15;
            int i18 = i13 + 1;
            if (this.f23994j != i18) {
                this.f23994j = i18;
                while (true) {
                    if ((!z11 || this.f23985a.size() < this.f23994j) && this.f23985a.size() < 15) {
                        break;
                    } else {
                        this.f23985a.remove(0);
                    }
                }
            }
            if (i16 != 0 && this.f23997m != i16) {
                this.f23997m = i16;
                int i19 = i16 - 1;
                setWindowAttributes(D[i19], f23983y, C[i19], 0, A[i19], B[i19], f23984z[i19]);
            }
            if (i17 == 0 || this.f23998n == i17) {
                return;
            }
            this.f23998n = i17;
            int i20 = i17 - 1;
            setPenAttributes(0, 1, 1, false, false, F[i20], E[i20]);
            setPenColor(f23981w, G[i20], f23982x);
        }

        public boolean isDefined() {
            return this.f23987c;
        }

        public boolean isEmpty() {
            return !isDefined() || (this.f23985a.isEmpty() && this.f23986b.length() == 0);
        }

        public boolean isVisible() {
            return this.f23988d;
        }

        public void reset() {
            clear();
            this.f23987c = false;
            this.f23988d = false;
            this.f23989e = 4;
            this.f23990f = false;
            this.f23991g = 0;
            this.f23992h = 0;
            this.f23993i = 0;
            this.f23994j = 15;
            this.f23995k = true;
            this.f23996l = 0;
            this.f23997m = 0;
            this.f23998n = 0;
            int i10 = f23982x;
            this.f23999o = i10;
            this.f24003s = f23981w;
            this.f24005u = i10;
        }

        public void setPenAttributes(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f24000p != -1) {
                if (!z10) {
                    this.f23986b.setSpan(new StyleSpan(2), this.f24000p, this.f23986b.length(), 33);
                    this.f24000p = -1;
                }
            } else if (z10) {
                this.f24000p = this.f23986b.length();
            }
            if (this.f24001q == -1) {
                if (z11) {
                    this.f24001q = this.f23986b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f23986b.setSpan(new UnderlineSpan(), this.f24001q, this.f23986b.length(), 33);
                this.f24001q = -1;
            }
        }

        public void setPenColor(int i10, int i11, int i12) {
            if (this.f24002r != -1 && this.f24003s != i10) {
                this.f23986b.setSpan(new ForegroundColorSpan(this.f24003s), this.f24002r, this.f23986b.length(), 33);
            }
            if (i10 != f23981w) {
                this.f24002r = this.f23986b.length();
                this.f24003s = i10;
            }
            if (this.f24004t != -1 && this.f24005u != i11) {
                this.f23986b.setSpan(new BackgroundColorSpan(this.f24005u), this.f24004t, this.f23986b.length(), 33);
            }
            if (i11 != f23982x) {
                this.f24004t = this.f23986b.length();
                this.f24005u = i11;
            }
        }

        public void setPenLocation(int i10, int i11) {
            if (this.f24006v != i10) {
                append('\n');
            }
            this.f24006v = i10;
        }

        public void setVisibility(boolean z10) {
            this.f23988d = z10;
        }

        public void setWindowAttributes(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f23999o = i10;
            this.f23996l = i15;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int getArgbColorFromCeaColor(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                com.google.android.exoplayer2.util.Assertions.checkIndex(r4, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r5, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r6, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L1f
                r3 = 3
                if (r7 == r3) goto L1d
            L1b:
                r7 = r2
                goto L21
            L1d:
                r7 = r0
                goto L21
            L1f:
                r7 = 127(0x7f, float:1.78E-43)
            L21:
                if (r4 <= r1) goto L25
                r4 = r2
                goto L26
            L25:
                r4 = r0
            L26:
                if (r5 <= r1) goto L2a
                r5 = r2
                goto L2b
            L2a:
                r5 = r0
            L2b:
                if (r6 <= r1) goto L2e
                r0 = r2
            L2e:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f24007c = new Comparator() { // from class: com.google.android.exoplayer2.text.cea.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Cea708Decoder.a.c((Cea708Decoder.a) obj, (Cea708Decoder.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z2.b f24008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24009b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            b.C1140b size = new b.C1140b().setText(charSequence).setTextAlignment(alignment).setLine(f10, i10).setLineAnchor(i11).setPosition(f11).setPositionAnchor(i12).setSize(f12);
            if (z10) {
                size.setWindowColor(i13);
            }
            this.f24008a = size.build();
            this.f24009b = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f24009b, aVar.f24009b);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f24012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24013d = 0;

        public b(int i10, int i11) {
            this.f24010a = i10;
            this.f24011b = i11;
            this.f24012c = new byte[(i11 * 2) - 1];
        }
    }

    public Cea708Decoder(int i10, @Nullable List<byte[]> list) {
        this.f23974k = i10 == -1 ? 1 : i10;
        this.f23973j = list != null && CodecSpecificDataUtil.parseCea708InitializationData(list);
        this.f23975l = new CueInfoBuilder[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f23975l[i11] = new CueInfoBuilder();
        }
        this.f23976m = this.f23975l[0];
    }

    private void h() {
        if (this.f23979p == null) {
            return;
        }
        w();
        this.f23979p = null;
    }

    private List i() {
        a aVarBuild;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f23975l[i10].isEmpty() && this.f23975l[i10].isVisible() && (aVarBuild = this.f23975l[i10].build()) != null) {
                arrayList.add(aVarBuild);
            }
        }
        Collections.sort(arrayList, a.f24007c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f24008a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void j(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f23977n = i();
            }
            if (i10 == 8) {
                this.f23976m.backspace();
                return;
            }
            switch (i10) {
                case 12:
                    x();
                    break;
                case 13:
                    this.f23976m.append('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        Log.w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f23971h.skipBits(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        Log.w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f23971h.skipBits(16);
                    } else {
                        Log.w("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void k(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case MRAID_JS_WRITE_FAILED_VALUE:
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
            case OMSDK_JS_WRITE_FAILED_VALUE:
            case 134:
            case 135:
                int i12 = i10 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                if (this.f23980q != i12) {
                    this.f23980q = i12;
                    this.f23976m = this.f23975l[i12];
                }
                break;
            case PRIVACY_URL_ERROR_VALUE:
                while (i11 <= 8) {
                    if (this.f23971h.readBit()) {
                        this.f23975l[8 - i11].clear();
                    }
                    i11++;
                }
                break;
            case TPAT_RETRY_FAILED_VALUE:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f23971h.readBit()) {
                        this.f23975l[8 - i13].setVisibility(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f23971h.readBit()) {
                        this.f23975l[8 - i11].setVisibility(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f23971h.readBit()) {
                        this.f23975l[8 - i14].setVisibility(!r0.isVisible());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f23971h.readBit()) {
                        this.f23975l[8 - i11].reset();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f23971h.skipBits(8);
                break;
            case 142:
                break;
            case 143:
                x();
                break;
            case 144:
                if (this.f23976m.isDefined()) {
                    s();
                } else {
                    this.f23971h.skipBits(16);
                }
                break;
            case 145:
                if (this.f23976m.isDefined()) {
                    t();
                } else {
                    this.f23971h.skipBits(24);
                }
                break;
            case 146:
                if (this.f23976m.isDefined()) {
                    u();
                } else {
                    this.f23971h.skipBits(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                Log.w("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f23976m.isDefined()) {
                    v();
                } else {
                    this.f23971h.skipBits(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                n(i15);
                if (this.f23980q != i15) {
                    this.f23980q = i15;
                    this.f23976m = this.f23975l[i15];
                }
                break;
        }
    }

    private void l(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f23971h.skipBits(8);
        } else if (i10 <= 23) {
            this.f23971h.skipBits(16);
        } else if (i10 <= 31) {
            this.f23971h.skipBits(24);
        }
    }

    private void m(int i10) {
        if (i10 <= 135) {
            this.f23971h.skipBits(32);
            return;
        }
        if (i10 <= 143) {
            this.f23971h.skipBits(40);
        } else if (i10 <= 159) {
            this.f23971h.skipBits(2);
            this.f23971h.skipBits(this.f23971h.readBits(6) * 8);
        }
    }

    private void n(int i10) {
        CueInfoBuilder cueInfoBuilder = this.f23975l[i10];
        this.f23971h.skipBits(2);
        boolean bit = this.f23971h.readBit();
        boolean bit2 = this.f23971h.readBit();
        boolean bit3 = this.f23971h.readBit();
        int bits = this.f23971h.readBits(3);
        boolean bit4 = this.f23971h.readBit();
        int bits2 = this.f23971h.readBits(7);
        int bits3 = this.f23971h.readBits(8);
        int bits4 = this.f23971h.readBits(4);
        int bits5 = this.f23971h.readBits(4);
        this.f23971h.skipBits(2);
        int bits6 = this.f23971h.readBits(6);
        this.f23971h.skipBits(2);
        cueInfoBuilder.defineWindow(bit, bit2, bit3, bits, bit4, bits2, bits3, bits5, bits6, bits4, this.f23971h.readBits(3), this.f23971h.readBits(3));
    }

    private void o(int i10) {
        if (i10 == 127) {
            this.f23976m.append((char) 9835);
        } else {
            this.f23976m.append((char) (i10 & 255));
        }
    }

    private void p(int i10) {
        this.f23976m.append((char) (i10 & 255));
    }

    private void q(int i10) {
        if (i10 == 32) {
            this.f23976m.append(' ');
        }
        if (i10 == 33) {
            this.f23976m.append((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f23976m.append((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f23976m.append((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f23976m.append((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f23976m.append((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f23976m.append((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f23976m.append((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f23976m.append((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f23976m.append((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f23976m.append((char) 9608);
                break;
            case 49:
                this.f23976m.append((char) 8216);
                break;
            case 50:
                this.f23976m.append((char) 8217);
                break;
            case 51:
                this.f23976m.append((char) 8220);
                break;
            case 52:
                this.f23976m.append((char) 8221);
                break;
            case 53:
                this.f23976m.append((char) 8226);
                break;
            default:
                switch (i10) {
                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        this.f23976m.append((char) 8539);
                        break;
                    case JSON_ENCODE_ERROR_VALUE:
                        this.f23976m.append((char) 8540);
                        break;
                    case MenuKt.InTransitionDuration /* 120 */:
                        this.f23976m.append((char) 8541);
                        break;
                    case TPAT_ERROR_VALUE:
                        this.f23976m.append((char) 8542);
                        break;
                    case INVALID_ADS_ENDPOINT_VALUE:
                        this.f23976m.append((char) 9474);
                        break;
                    case INVALID_RI_ENDPOINT_VALUE:
                        this.f23976m.append((char) 9488);
                        break;
                    case 124:
                        this.f23976m.append((char) 9492);
                        break;
                    case INVALID_METRICS_ENDPOINT_VALUE:
                        this.f23976m.append((char) 9472);
                        break;
                    case 126:
                        this.f23976m.append((char) 9496);
                        break;
                    case 127:
                        this.f23976m.append((char) 9484);
                        break;
                    default:
                        Log.w("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }

    private void r(int i10) {
        if (i10 == 160) {
            this.f23976m.append((char) 13252);
            return;
        }
        Log.w("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f23976m.append('_');
    }

    private void s() {
        this.f23976m.setPenAttributes(this.f23971h.readBits(4), this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBit(), this.f23971h.readBit(), this.f23971h.readBits(3), this.f23971h.readBits(3));
    }

    private void t() {
        int argbColorFromCeaColor = CueInfoBuilder.getArgbColorFromCeaColor(this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2));
        int argbColorFromCeaColor2 = CueInfoBuilder.getArgbColorFromCeaColor(this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2));
        this.f23971h.skipBits(2);
        this.f23976m.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2, CueInfoBuilder.getArgbColorFromCeaColor(this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2)));
    }

    private void u() {
        this.f23971h.skipBits(4);
        int bits = this.f23971h.readBits(4);
        this.f23971h.skipBits(2);
        this.f23976m.setPenLocation(bits, this.f23971h.readBits(6));
    }

    private void v() {
        int argbColorFromCeaColor = CueInfoBuilder.getArgbColorFromCeaColor(this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2));
        int bits = this.f23971h.readBits(2);
        int argbColorFromCeaColor2 = CueInfoBuilder.getArgbColorFromCeaColor(this.f23971h.readBits(2), this.f23971h.readBits(2), this.f23971h.readBits(2));
        if (this.f23971h.readBit()) {
            bits |= 4;
        }
        boolean bit = this.f23971h.readBit();
        int bits2 = this.f23971h.readBits(2);
        int bits3 = this.f23971h.readBits(2);
        int bits4 = this.f23971h.readBits(2);
        this.f23971h.skipBits(8);
        this.f23976m.setWindowAttributes(argbColorFromCeaColor, argbColorFromCeaColor2, bit, bits, bits2, bits3, bits4);
    }

    private void w() {
        b bVar = this.f23979p;
        if (bVar.f24013d != (bVar.f24011b * 2) - 1) {
            Log.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f23979p.f24011b * 2) - 1) + ", but current index is " + this.f23979p.f24013d + " (sequence number " + this.f23979p.f24010a + ");");
        }
        p pVar = this.f23971h;
        b bVar2 = this.f23979p;
        pVar.reset(bVar2.f24012c, bVar2.f24013d);
        boolean z10 = false;
        while (true) {
            if (this.f23971h.bitsLeft() <= 0) {
                break;
            }
            int bits = this.f23971h.readBits(3);
            int bits2 = this.f23971h.readBits(5);
            if (bits == 7) {
                this.f23971h.skipBits(2);
                bits = this.f23971h.readBits(6);
                if (bits < 7) {
                    Log.w("Cea708Decoder", "Invalid extended service number: " + bits);
                }
            }
            if (bits2 == 0) {
                if (bits != 0) {
                    Log.w("Cea708Decoder", "serviceNumber is non-zero (" + bits + ") when blockSize is 0");
                }
            } else if (bits != this.f23974k) {
                this.f23971h.skipBytes(bits2);
            } else {
                int position = this.f23971h.getPosition() + (bits2 * 8);
                while (this.f23971h.getPosition() < position) {
                    int bits3 = this.f23971h.readBits(8);
                    if (bits3 == 16) {
                        int bits4 = this.f23971h.readBits(8);
                        if (bits4 <= 31) {
                            l(bits4);
                        } else {
                            if (bits4 <= 127) {
                                q(bits4);
                            } else if (bits4 <= 159) {
                                m(bits4);
                            } else if (bits4 <= 255) {
                                r(bits4);
                            } else {
                                Log.w("Cea708Decoder", "Invalid extended command: " + bits4);
                            }
                            z10 = true;
                        }
                    } else if (bits3 <= 31) {
                        j(bits3);
                    } else {
                        if (bits3 <= 127) {
                            o(bits3);
                        } else if (bits3 <= 159) {
                            k(bits3);
                        } else if (bits3 <= 255) {
                            p(bits3);
                        } else {
                            Log.w("Cea708Decoder", "Invalid base command: " + bits3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f23977n = i();
        }
    }

    private void x() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f23975l[i10].reset();
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    protected i a() {
        List list = this.f23977n;
        this.f23978o = list;
        return new e((List) Assertions.checkNotNull(list));
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    protected void b(m mVar) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(mVar.f21778c);
        this.f23970g.reset(byteBuffer.array(), byteBuffer.limit());
        while (this.f23970g.bytesLeft() >= 3) {
            int unsignedByte = this.f23970g.readUnsignedByte();
            int i10 = unsignedByte & 3;
            boolean z10 = (unsignedByte & 4) == 4;
            byte unsignedByte2 = (byte) this.f23970g.readUnsignedByte();
            byte unsignedByte3 = (byte) this.f23970g.readUnsignedByte();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        h();
                        int i11 = (unsignedByte2 & 192) >> 6;
                        int i12 = this.f23972i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            x();
                            Log.w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f23972i + " current=" + i11);
                        }
                        this.f23972i = i11;
                        int i13 = unsignedByte2 & Utf8.REPLACEMENT_BYTE;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        b bVar = new b(i11, i13);
                        this.f23979p = bVar;
                        byte[] bArr = bVar.f24012c;
                        int i14 = bVar.f24013d;
                        bVar.f24013d = i14 + 1;
                        bArr[i14] = unsignedByte3;
                    } else {
                        Assertions.checkArgument(i10 == 2);
                        b bVar2 = this.f23979p;
                        if (bVar2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f24012c;
                            int i15 = bVar2.f24013d;
                            int i16 = i15 + 1;
                            bVar2.f24013d = i16;
                            bArr2[i15] = unsignedByte2;
                            bVar2.f24013d = i15 + 2;
                            bArr2[i16] = unsignedByte3;
                        }
                    }
                    b bVar3 = this.f23979p;
                    if (bVar3.f24013d == (bVar3.f24011b * 2) - 1) {
                        h();
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    @Nullable
    public /* bridge */ /* synthetic */ m dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    @Nullable
    public /* bridge */ /* synthetic */ n dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    protected boolean e() {
        return this.f23977n != this.f23978o;
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public void flush() {
        super.flush();
        this.f23977n = null;
        this.f23978o = null;
        this.f23980q = 0;
        this.f23976m = this.f23975l[0];
        x();
        this.f23979p = null;
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    public /* bridge */ /* synthetic */ void queueInputBuffer(m mVar) throws SubtitleDecoderException {
        super.queueInputBuffer(mVar);
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }
}

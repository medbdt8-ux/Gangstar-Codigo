package io.bidmachine.media3.extractor.text.cea;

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
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import io.bidmachine.media3.extractor.text.cea.Cea708Decoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import v8.h;
import v8.k;
import v8.l;

/* JADX INFO: loaded from: classes9.dex */
public final class Cea708Decoder extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f62187h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f62188i = new u();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62189j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f62190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f62191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CueInfoBuilder[] f62192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CueInfoBuilder f62193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f62194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f62195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f62196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62197r;

    private static final class CueInfoBuilder {
        private static final int[] A;
        private static final boolean[] B;
        private static final int[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f62198v = getArgbColorFromCeaColor(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f62199w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f62200x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f62201y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f62202z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f62203a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f62204b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f62205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f62206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f62207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f62208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f62209g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f62210h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f62211i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f62212j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f62213k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f62214l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f62215m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f62216n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f62217o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f62218p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f62219q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f62220r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f62221s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f62222t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f62223u;

        static {
            int argbColorFromCeaColor = getArgbColorFromCeaColor(0, 0, 0, 0);
            f62199w = argbColorFromCeaColor;
            int argbColorFromCeaColor2 = getArgbColorFromCeaColor(0, 0, 0, 3);
            f62200x = argbColorFromCeaColor2;
            f62201y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f62202z = new int[]{0, 0, 0, 0, 0, 0, 2};
            A = new int[]{3, 3, 3, 3, 3, 3, 1};
            B = new boolean[]{false, false, false, true, true, true, false};
            C = new int[]{argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor};
            D = new int[]{0, 1, 2, 3, 4, 3, 4};
            E = new int[]{0, 0, 0, 0, 0, 3, 3};
            F = new int[]{argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor2};
        }

        public CueInfoBuilder() {
            reset();
        }

        public static int getArgbColorFromCeaColor(int i10, int i11, int i12) {
            return getArgbColorFromCeaColor(i10, i11, i12, 0);
        }

        public void append(char c10) {
            if (c10 != '\n') {
                this.f62204b.append(c10);
                return;
            }
            this.f62203a.add(buildSpannableString());
            this.f62204b.clear();
            if (this.f62217o != -1) {
                this.f62217o = 0;
            }
            if (this.f62218p != -1) {
                this.f62218p = 0;
            }
            if (this.f62219q != -1) {
                this.f62219q = 0;
            }
            if (this.f62221s != -1) {
                this.f62221s = 0;
            }
            while (true) {
                if (this.f62203a.size() < this.f62212j && this.f62203a.size() < 15) {
                    this.f62223u = this.f62203a.size();
                    return;
                }
                this.f62203a.remove(0);
            }
        }

        public void backspace() {
            int length = this.f62204b.length();
            if (length > 0) {
                this.f62204b.delete(length - 1, length);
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
            for (int i10 = 0; i10 < this.f62203a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f62203a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            int i11 = this.f62213k;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f62213k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f62208f) {
                f10 = this.f62210h / 99.0f;
                f11 = this.f62209g / 99.0f;
            } else {
                f10 = this.f62210h / 209.0f;
                f11 = this.f62209g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i12 = this.f62211i;
            return new a(spannableStringBuilder, alignment2, f13, 0, i12 / 3 == 0 ? 0 : i12 / 3 == 1 ? 1 : 2, f12, i12 % 3 == 0 ? 0 : i12 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f62216n != f62199w, this.f62216n, this.f62207e);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f62204b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f62217o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f62217o, length, 33);
                }
                if (this.f62218p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f62218p, length, 33);
                }
                if (this.f62219q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f62220r), this.f62219q, length, 33);
                }
                if (this.f62221s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f62222t), this.f62221s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void clear() {
            this.f62203a.clear();
            this.f62204b.clear();
            this.f62217o = -1;
            this.f62218p = -1;
            this.f62219q = -1;
            this.f62221s = -1;
            this.f62223u = 0;
        }

        public void defineWindow(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f62205c = true;
            this.f62206d = z10;
            this.f62207e = i10;
            this.f62208f = z11;
            this.f62209g = i11;
            this.f62210h = i12;
            this.f62211i = i14;
            int i17 = i13 + 1;
            if (this.f62212j != i17) {
                this.f62212j = i17;
                while (true) {
                    if (this.f62203a.size() < this.f62212j && this.f62203a.size() < 15) {
                        break;
                    } else {
                        this.f62203a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f62214l != i15) {
                this.f62214l = i15;
                int i18 = i15 - 1;
                setWindowAttributes(C[i18], f62200x, B[i18], 0, f62202z[i18], A[i18], f62201y[i18]);
            }
            if (i16 == 0 || this.f62215m == i16) {
                return;
            }
            this.f62215m = i16;
            int i19 = i16 - 1;
            setPenAttributes(0, 1, 1, false, false, E[i19], D[i19]);
            setPenColor(f62198v, F[i19], f62199w);
        }

        public boolean isDefined() {
            return this.f62205c;
        }

        public boolean isEmpty() {
            return !isDefined() || (this.f62203a.isEmpty() && this.f62204b.length() == 0);
        }

        public boolean isVisible() {
            return this.f62206d;
        }

        public void reset() {
            clear();
            this.f62205c = false;
            this.f62206d = false;
            this.f62207e = 4;
            this.f62208f = false;
            this.f62209g = 0;
            this.f62210h = 0;
            this.f62211i = 0;
            this.f62212j = 15;
            this.f62213k = 0;
            this.f62214l = 0;
            this.f62215m = 0;
            int i10 = f62199w;
            this.f62216n = i10;
            this.f62220r = f62198v;
            this.f62222t = i10;
        }

        public void setPenAttributes(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f62217o != -1) {
                if (!z10) {
                    this.f62204b.setSpan(new StyleSpan(2), this.f62217o, this.f62204b.length(), 33);
                    this.f62217o = -1;
                }
            } else if (z10) {
                this.f62217o = this.f62204b.length();
            }
            if (this.f62218p == -1) {
                if (z11) {
                    this.f62218p = this.f62204b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f62204b.setSpan(new UnderlineSpan(), this.f62218p, this.f62204b.length(), 33);
                this.f62218p = -1;
            }
        }

        public void setPenColor(int i10, int i11, int i12) {
            if (this.f62219q != -1 && this.f62220r != i10) {
                this.f62204b.setSpan(new ForegroundColorSpan(this.f62220r), this.f62219q, this.f62204b.length(), 33);
            }
            if (i10 != f62198v) {
                this.f62219q = this.f62204b.length();
                this.f62220r = i10;
            }
            if (this.f62221s != -1 && this.f62222t != i11) {
                this.f62204b.setSpan(new BackgroundColorSpan(this.f62222t), this.f62221s, this.f62204b.length(), 33);
            }
            if (i11 != f62199w) {
                this.f62221s = this.f62204b.length();
                this.f62222t = i11;
            }
        }

        public void setPenLocation(int i10, int i11) {
            if (this.f62223u != i10) {
                append('\n');
            }
            this.f62223u = i10;
        }

        public void setVisibility(boolean z10) {
            this.f62206d = z10;
        }

        public void setWindowAttributes(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f62216n = i10;
            this.f62213k = i15;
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
                io.bidmachine.media3.common.util.Assertions.checkIndex(r4, r0, r1)
                io.bidmachine.media3.common.util.Assertions.checkIndex(r5, r0, r1)
                io.bidmachine.media3.common.util.Assertions.checkIndex(r6, r0, r1)
                io.bidmachine.media3.common.util.Assertions.checkIndex(r7, r0, r1)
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
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.cea.Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f62224c = new Comparator() { // from class: io.bidmachine.media3.extractor.text.cea.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Cea708Decoder.a.c((Cea708Decoder.a) obj, (Cea708Decoder.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Cue f62225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62226b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            Cue.b size = new Cue.b().setText(charSequence).setTextAlignment(alignment).setLine(f10, i10).setLineAnchor(i11).setPosition(f11).setPositionAnchor(i12).setSize(f12);
            if (z10) {
                size.setWindowColor(i13);
            }
            this.f62225a = size.build();
            this.f62226b = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f62226b, aVar.f62226b);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f62229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62230d = 0;

        public b(int i10, int i11) {
            this.f62227a = i10;
            this.f62228b = i11;
            this.f62229c = new byte[(i11 * 2) - 1];
        }
    }

    public Cea708Decoder(int i10, @Nullable List<byte[]> list) {
        this.f62191l = i10 == -1 ? 1 : i10;
        this.f62190k = list != null && CodecSpecificDataUtil.parseCea708InitializationData(list);
        this.f62192m = new CueInfoBuilder[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f62192m[i11] = new CueInfoBuilder();
        }
        this.f62193n = this.f62192m[0];
    }

    private void h() {
        if (this.f62196q == null) {
            return;
        }
        w();
        this.f62196q = null;
    }

    private List i() {
        a aVarBuild;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f62192m[i10].isEmpty() && this.f62192m[i10].isVisible() && (aVarBuild = this.f62192m[i10].build()) != null) {
                arrayList.add(aVarBuild);
            }
        }
        Collections.sort(arrayList, a.f62224c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f62225a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void j(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f62194o = i();
            }
            if (i10 == 8) {
                this.f62193n.backspace();
                return;
            }
            switch (i10) {
                case 12:
                    x();
                    break;
                case 13:
                    this.f62193n.append('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        Log.w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f62188i.skipBits(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        Log.w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f62188i.skipBits(16);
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
                if (this.f62197r != i12) {
                    this.f62197r = i12;
                    this.f62193n = this.f62192m[i12];
                }
                break;
            case PRIVACY_URL_ERROR_VALUE:
                while (i11 <= 8) {
                    if (this.f62188i.readBit()) {
                        this.f62192m[8 - i11].clear();
                    }
                    i11++;
                }
                break;
            case TPAT_RETRY_FAILED_VALUE:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f62188i.readBit()) {
                        this.f62192m[8 - i13].setVisibility(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f62188i.readBit()) {
                        this.f62192m[8 - i11].setVisibility(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f62188i.readBit()) {
                        this.f62192m[8 - i14].setVisibility(!r0.isVisible());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f62188i.readBit()) {
                        this.f62192m[8 - i11].reset();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f62188i.skipBits(8);
                break;
            case 142:
                break;
            case 143:
                x();
                break;
            case 144:
                if (this.f62193n.isDefined()) {
                    s();
                } else {
                    this.f62188i.skipBits(16);
                }
                break;
            case 145:
                if (this.f62193n.isDefined()) {
                    t();
                } else {
                    this.f62188i.skipBits(24);
                }
                break;
            case 146:
                if (this.f62193n.isDefined()) {
                    u();
                } else {
                    this.f62188i.skipBits(16);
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
                if (this.f62193n.isDefined()) {
                    v();
                } else {
                    this.f62188i.skipBits(32);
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
                if (this.f62197r != i15) {
                    this.f62197r = i15;
                    this.f62193n = this.f62192m[i15];
                }
                break;
        }
    }

    private void l(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f62188i.skipBits(8);
        } else if (i10 <= 23) {
            this.f62188i.skipBits(16);
        } else if (i10 <= 31) {
            this.f62188i.skipBits(24);
        }
    }

    private void m(int i10) {
        if (i10 <= 135) {
            this.f62188i.skipBits(32);
            return;
        }
        if (i10 <= 143) {
            this.f62188i.skipBits(40);
        } else if (i10 <= 159) {
            this.f62188i.skipBits(2);
            this.f62188i.skipBits(this.f62188i.readBits(6) * 8);
        }
    }

    private void n(int i10) {
        CueInfoBuilder cueInfoBuilder = this.f62192m[i10];
        this.f62188i.skipBits(2);
        boolean bit = this.f62188i.readBit();
        this.f62188i.skipBits(2);
        int bits = this.f62188i.readBits(3);
        boolean bit2 = this.f62188i.readBit();
        int bits2 = this.f62188i.readBits(7);
        int bits3 = this.f62188i.readBits(8);
        int bits4 = this.f62188i.readBits(4);
        int bits5 = this.f62188i.readBits(4);
        this.f62188i.skipBits(2);
        this.f62188i.skipBits(6);
        this.f62188i.skipBits(2);
        cueInfoBuilder.defineWindow(bit, bits, bit2, bits2, bits3, bits5, bits4, this.f62188i.readBits(3), this.f62188i.readBits(3));
    }

    private void o(int i10) {
        if (i10 == 127) {
            this.f62193n.append((char) 9835);
        } else {
            this.f62193n.append((char) (i10 & 255));
        }
    }

    private void p(int i10) {
        this.f62193n.append((char) (i10 & 255));
    }

    private void q(int i10) {
        if (i10 == 32) {
            this.f62193n.append(' ');
        }
        if (i10 == 33) {
            this.f62193n.append((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f62193n.append((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f62193n.append((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f62193n.append((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f62193n.append((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f62193n.append((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f62193n.append((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f62193n.append((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f62193n.append((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f62193n.append((char) 9608);
                break;
            case 49:
                this.f62193n.append((char) 8216);
                break;
            case 50:
                this.f62193n.append((char) 8217);
                break;
            case 51:
                this.f62193n.append((char) 8220);
                break;
            case 52:
                this.f62193n.append((char) 8221);
                break;
            case 53:
                this.f62193n.append((char) 8226);
                break;
            default:
                switch (i10) {
                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        this.f62193n.append((char) 8539);
                        break;
                    case JSON_ENCODE_ERROR_VALUE:
                        this.f62193n.append((char) 8540);
                        break;
                    case MenuKt.InTransitionDuration /* 120 */:
                        this.f62193n.append((char) 8541);
                        break;
                    case TPAT_ERROR_VALUE:
                        this.f62193n.append((char) 8542);
                        break;
                    case INVALID_ADS_ENDPOINT_VALUE:
                        this.f62193n.append((char) 9474);
                        break;
                    case INVALID_RI_ENDPOINT_VALUE:
                        this.f62193n.append((char) 9488);
                        break;
                    case 124:
                        this.f62193n.append((char) 9492);
                        break;
                    case INVALID_METRICS_ENDPOINT_VALUE:
                        this.f62193n.append((char) 9472);
                        break;
                    case 126:
                        this.f62193n.append((char) 9496);
                        break;
                    case 127:
                        this.f62193n.append((char) 9484);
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
            this.f62193n.append((char) 13252);
            return;
        }
        Log.w("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f62193n.append('_');
    }

    private void s() {
        this.f62193n.setPenAttributes(this.f62188i.readBits(4), this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBit(), this.f62188i.readBit(), this.f62188i.readBits(3), this.f62188i.readBits(3));
    }

    private void t() {
        int argbColorFromCeaColor = CueInfoBuilder.getArgbColorFromCeaColor(this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2));
        int argbColorFromCeaColor2 = CueInfoBuilder.getArgbColorFromCeaColor(this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2));
        this.f62188i.skipBits(2);
        this.f62193n.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2, CueInfoBuilder.getArgbColorFromCeaColor(this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2)));
    }

    private void u() {
        this.f62188i.skipBits(4);
        int bits = this.f62188i.readBits(4);
        this.f62188i.skipBits(2);
        this.f62193n.setPenLocation(bits, this.f62188i.readBits(6));
    }

    private void v() {
        int argbColorFromCeaColor = CueInfoBuilder.getArgbColorFromCeaColor(this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2));
        int bits = this.f62188i.readBits(2);
        int argbColorFromCeaColor2 = CueInfoBuilder.getArgbColorFromCeaColor(this.f62188i.readBits(2), this.f62188i.readBits(2), this.f62188i.readBits(2));
        if (this.f62188i.readBit()) {
            bits |= 4;
        }
        boolean bit = this.f62188i.readBit();
        int bits2 = this.f62188i.readBits(2);
        int bits3 = this.f62188i.readBits(2);
        int bits4 = this.f62188i.readBits(2);
        this.f62188i.skipBits(8);
        this.f62193n.setWindowAttributes(argbColorFromCeaColor, argbColorFromCeaColor2, bit, bits, bits2, bits3, bits4);
    }

    private void w() {
        b bVar = this.f62196q;
        if (bVar.f62230d != (bVar.f62228b * 2) - 1) {
            Log.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f62196q.f62228b * 2) - 1) + ", but current index is " + this.f62196q.f62230d + " (sequence number " + this.f62196q.f62227a + ");");
        }
        u uVar = this.f62188i;
        b bVar2 = this.f62196q;
        uVar.reset(bVar2.f62229c, bVar2.f62230d);
        boolean z10 = false;
        while (true) {
            if (this.f62188i.bitsLeft() <= 0) {
                break;
            }
            int bits = this.f62188i.readBits(3);
            int bits2 = this.f62188i.readBits(5);
            if (bits == 7) {
                this.f62188i.skipBits(2);
                bits = this.f62188i.readBits(6);
                if (bits < 7) {
                    Log.w("Cea708Decoder", "Invalid extended service number: " + bits);
                }
            }
            if (bits2 == 0) {
                if (bits != 0) {
                    Log.w("Cea708Decoder", "serviceNumber is non-zero (" + bits + ") when blockSize is 0");
                }
            } else if (bits != this.f62191l) {
                this.f62188i.skipBytes(bits2);
            } else {
                int position = this.f62188i.getPosition() + (bits2 * 8);
                while (this.f62188i.getPosition() < position) {
                    int bits3 = this.f62188i.readBits(8);
                    if (bits3 == 16) {
                        int bits4 = this.f62188i.readBits(8);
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
            this.f62194o = i();
        }
    }

    private void x() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f62192m[i10].reset();
        }
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    protected h a() {
        List list = this.f62194o;
        this.f62195p = list;
        return new e((List) Assertions.checkNotNull(list));
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    protected void b(k kVar) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(kVar.f58454e);
        this.f62187h.reset(byteBuffer.array(), byteBuffer.limit());
        while (this.f62187h.bytesLeft() >= 3) {
            int unsignedByte = this.f62187h.readUnsignedByte();
            int i10 = unsignedByte & 3;
            boolean z10 = (unsignedByte & 4) == 4;
            byte unsignedByte2 = (byte) this.f62187h.readUnsignedByte();
            byte unsignedByte3 = (byte) this.f62187h.readUnsignedByte();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        h();
                        int i11 = (unsignedByte2 & 192) >> 6;
                        int i12 = this.f62189j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            x();
                            Log.w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f62189j + " current=" + i11);
                        }
                        this.f62189j = i11;
                        int i13 = unsignedByte2 & Utf8.REPLACEMENT_BYTE;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        b bVar = new b(i11, i13);
                        this.f62196q = bVar;
                        byte[] bArr = bVar.f62229c;
                        int i14 = bVar.f62230d;
                        bVar.f62230d = i14 + 1;
                        bArr[i14] = unsignedByte3;
                    } else {
                        Assertions.checkArgument(i10 == 2);
                        b bVar2 = this.f62196q;
                        if (bVar2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f62229c;
                            int i15 = bVar2.f62230d;
                            int i16 = i15 + 1;
                            bVar2.f62230d = i16;
                            bArr2[i15] = unsignedByte2;
                            bVar2.f62230d = i15 + 2;
                            bArr2[i16] = unsignedByte3;
                        }
                    }
                    b bVar3 = this.f62196q;
                    if (bVar3.f62230d == (bVar3.f62228b * 2) - 1) {
                        h();
                    }
                }
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    @Nullable
    public /* bridge */ /* synthetic */ k dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    @Nullable
    public /* bridge */ /* synthetic */ l dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    protected boolean e() {
        return this.f62194o != this.f62195p;
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public void flush() {
        super.flush();
        this.f62194o = null;
        this.f62195p = null;
        this.f62197r = 0;
        this.f62193n = this.f62192m[0];
        x();
        this.f62196q = null;
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    public /* bridge */ /* synthetic */ void queueInputBuffer(k kVar) throws SubtitleDecoderException {
        super.queueInputBuffer(kVar);
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }
}

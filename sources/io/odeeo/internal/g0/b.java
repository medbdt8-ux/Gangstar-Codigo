package io.odeeo.internal.g0;

import android.graphics.Color;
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
import io.odeeo.internal.f0.a;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.f0.h;
import io.odeeo.internal.f0.k;
import io.odeeo.internal.f0.l;
import io.odeeo.internal.g0.b;
import io.odeeo.internal.s0.e;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.w;
import io.odeeo.internal.s0.x;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.odeeo.internal.g0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f72115g = new x();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f72116h = new w();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72117i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f72118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f72119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0963b[] f72120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0963b f72121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public List<io.odeeo.internal.f0.a> f72122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public List<io.odeeo.internal.f0.a> f72123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public c f72124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f72125q;

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Comparator<a> f72126c = new Comparator() { // from class: fb.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((b.a) obj2).f72128b, ((b.a) obj).f72128b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.f0.a f72127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72128b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            a.b size = new a.b().setText(charSequence).setTextAlignment(alignment).setLine(f10, i10).setLineAnchor(i11).setPosition(f11).setPositionAnchor(i12).setSize(f12);
            if (z10) {
                size.setWindowColor(i13);
            }
            this.f72127a = size.build();
            this.f72128b = i14;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.g0.b$b, reason: collision with other inner class name */
    public static final class C0963b {
        public static final int[] A;
        public static final int[] B;
        public static final boolean[] C;
        public static final int[] D;
        public static final int[] E;
        public static final int[] F;
        public static final int[] G;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f72129w = getArgbColorFromCeaColor(2, 2, 2, 0);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f72130x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f72131y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int[] f72132z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<SpannableString> f72133a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SpannableStringBuilder f72134b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f72135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f72136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f72138f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f72139g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f72140h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f72141i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f72142j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f72143k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f72144l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f72145m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f72146n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f72147o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f72148p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f72149q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f72150r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f72151s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f72152t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f72153u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f72154v;

        static {
            int argbColorFromCeaColor = getArgbColorFromCeaColor(0, 0, 0, 0);
            f72130x = argbColorFromCeaColor;
            int argbColorFromCeaColor2 = getArgbColorFromCeaColor(0, 0, 0, 3);
            f72131y = argbColorFromCeaColor2;
            f72132z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor, argbColorFromCeaColor};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor, argbColorFromCeaColor2, argbColorFromCeaColor2};
        }

        public C0963b() {
            reset();
        }

        public static int getArgbColorFromCeaColor(int i10, int i11, int i12) {
            return getArgbColorFromCeaColor(i10, i11, i12, 0);
        }

        public void append(char c10) {
            if (c10 != '\n') {
                this.f72134b.append(c10);
                return;
            }
            this.f72133a.add(buildSpannableString());
            this.f72134b.clear();
            if (this.f72148p != -1) {
                this.f72148p = 0;
            }
            if (this.f72149q != -1) {
                this.f72149q = 0;
            }
            if (this.f72150r != -1) {
                this.f72150r = 0;
            }
            if (this.f72152t != -1) {
                this.f72152t = 0;
            }
            while (true) {
                if ((!this.f72143k || this.f72133a.size() < this.f72142j) && this.f72133a.size() < 15) {
                    return;
                } else {
                    this.f72133a.remove(0);
                }
            }
        }

        public void backspace() {
            int length = this.f72134b.length();
            if (length > 0) {
                this.f72134b.delete(length - 1, length);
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
            for (int i10 = 0; i10 < this.f72133a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f72133a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            int i11 = this.f72144l;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f72144l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f72138f) {
                f10 = this.f72140h / 99.0f;
                f11 = this.f72139g / 99.0f;
            } else {
                f10 = this.f72140h / 209.0f;
                f11 = this.f72139g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i12 = this.f72141i;
            int i13 = i12 / 3;
            int i14 = i12 % 3;
            return new a(spannableStringBuilder, alignment2, f13, 0, i13 == 0 ? 0 : i13 == 1 ? 1 : 2, f12, i14 == 0 ? 0 : i14 == 1 ? 1 : 2, -3.4028235E38f, this.f72147o != f72130x, this.f72147o, this.f72137e);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f72134b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f72148p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f72148p, length, 33);
                }
                if (this.f72149q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f72149q, length, 33);
                }
                if (this.f72150r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f72151s), this.f72150r, length, 33);
                }
                if (this.f72152t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f72153u), this.f72152t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void clear() {
            this.f72133a.clear();
            this.f72134b.clear();
            this.f72148p = -1;
            this.f72149q = -1;
            this.f72150r = -1;
            this.f72152t = -1;
            this.f72154v = 0;
        }

        public void defineWindow(boolean z10, boolean z11, boolean z12, int i10, boolean z13, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f72135c = true;
            this.f72136d = z10;
            this.f72143k = z11;
            this.f72137e = i10;
            this.f72138f = z13;
            this.f72139g = i11;
            this.f72140h = i12;
            this.f72141i = i15;
            int i18 = i13 + 1;
            if (this.f72142j != i18) {
                this.f72142j = i18;
                while (true) {
                    if ((!z11 || this.f72133a.size() < this.f72142j) && this.f72133a.size() < 15) {
                        break;
                    } else {
                        this.f72133a.remove(0);
                    }
                }
            }
            if (i16 != 0 && this.f72145m != i16) {
                this.f72145m = i16;
                int i19 = i16 - 1;
                setWindowAttributes(D[i19], f72131y, C[i19], 0, A[i19], B[i19], f72132z[i19]);
            }
            if (i17 == 0 || this.f72146n == i17) {
                return;
            }
            this.f72146n = i17;
            int i20 = i17 - 1;
            setPenAttributes(0, 1, 1, false, false, F[i20], E[i20]);
            setPenColor(f72129w, G[i20], f72130x);
        }

        public boolean isDefined() {
            return this.f72135c;
        }

        public boolean isEmpty() {
            return !isDefined() || (this.f72133a.isEmpty() && this.f72134b.length() == 0);
        }

        public boolean isVisible() {
            return this.f72136d;
        }

        public void reset() {
            clear();
            this.f72135c = false;
            this.f72136d = false;
            this.f72137e = 4;
            this.f72138f = false;
            this.f72139g = 0;
            this.f72140h = 0;
            this.f72141i = 0;
            this.f72142j = 15;
            this.f72143k = true;
            this.f72144l = 0;
            this.f72145m = 0;
            this.f72146n = 0;
            int i10 = f72130x;
            this.f72147o = i10;
            this.f72151s = f72129w;
            this.f72153u = i10;
        }

        public void setPenAttributes(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f72148p != -1) {
                if (!z10) {
                    this.f72134b.setSpan(new StyleSpan(2), this.f72148p, this.f72134b.length(), 33);
                    this.f72148p = -1;
                }
            } else if (z10) {
                this.f72148p = this.f72134b.length();
            }
            if (this.f72149q == -1) {
                if (z11) {
                    this.f72149q = this.f72134b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f72134b.setSpan(new UnderlineSpan(), this.f72149q, this.f72134b.length(), 33);
                this.f72149q = -1;
            }
        }

        public void setPenColor(int i10, int i11, int i12) {
            if (this.f72150r != -1 && this.f72151s != i10) {
                this.f72134b.setSpan(new ForegroundColorSpan(this.f72151s), this.f72150r, this.f72134b.length(), 33);
            }
            if (i10 != f72129w) {
                this.f72150r = this.f72134b.length();
                this.f72151s = i10;
            }
            if (this.f72152t != -1 && this.f72153u != i11) {
                this.f72134b.setSpan(new BackgroundColorSpan(this.f72153u), this.f72152t, this.f72134b.length(), 33);
            }
            if (i11 != f72130x) {
                this.f72152t = this.f72134b.length();
                this.f72153u = i11;
            }
        }

        public void setPenLocation(int i10, int i11) {
            if (this.f72154v != i10) {
                append('\n');
            }
            this.f72154v = i10;
        }

        public void setVisibility(boolean z10) {
            this.f72136d = z10;
        }

        public void setWindowAttributes(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f72147o = i10;
            this.f72144l = i15;
        }

        public static int getArgbColorFromCeaColor(int i10, int i11, int i12, int i13) {
            io.odeeo.internal.s0.a.checkIndex(i10, 0, 4);
            io.odeeo.internal.s0.a.checkIndex(i11, 0, 4);
            io.odeeo.internal.s0.a.checkIndex(i12, 0, 4);
            io.odeeo.internal.s0.a.checkIndex(i13, 0, 4);
            return Color.argb(i13 != 2 ? i13 != 3 ? 255 : 0 : 127, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f72157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72158d = 0;

        public c(int i10, int i11) {
            this.f72155a = i10;
            this.f72156b = i11;
            this.f72157c = new byte[(i11 * 2) - 1];
        }
    }

    public b(int i10, @Nullable List<byte[]> list) {
        this.f72119k = i10 == -1 ? 1 : i10;
        this.f72118j = list != null && e.parseCea708InitializationData(list);
        this.f72120l = new C0963b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f72120l[i11] = new C0963b();
        }
        this.f72121m = this.f72120l[0];
    }

    @Override // io.odeeo.internal.g0.c
    public f a() {
        List<io.odeeo.internal.f0.a> list = this.f72122n;
        this.f72123o = list;
        return new d((List) io.odeeo.internal.s0.a.checkNotNull(list));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void b(int i10) {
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
                if (this.f72125q != i12) {
                    this.f72125q = i12;
                    this.f72121m = this.f72120l[i12];
                }
                break;
            case PRIVACY_URL_ERROR_VALUE:
                while (i11 <= 8) {
                    if (this.f72116h.readBit()) {
                        this.f72120l[8 - i11].clear();
                    }
                    i11++;
                }
                break;
            case TPAT_RETRY_FAILED_VALUE:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f72116h.readBit()) {
                        this.f72120l[8 - i13].setVisibility(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f72116h.readBit()) {
                        this.f72120l[8 - i11].setVisibility(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f72116h.readBit()) {
                        this.f72120l[8 - i14].setVisibility(!r0.isVisible());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f72116h.readBit()) {
                        this.f72120l[8 - i11].reset();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f72116h.skipBits(8);
                break;
            case 142:
                break;
            case 143:
                l();
                break;
            case 144:
                if (this.f72121m.isDefined()) {
                    g();
                } else {
                    this.f72116h.skipBits(16);
                }
                break;
            case 145:
                if (this.f72121m.isDefined()) {
                    h();
                } else {
                    this.f72116h.skipBits(24);
                }
                break;
            case 146:
                if (this.f72121m.isDefined()) {
                    i();
                } else {
                    this.f72116h.skipBits(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                p.w("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f72121m.isDefined()) {
                    j();
                } else {
                    this.f72116h.skipBits(32);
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
                e(i15);
                if (this.f72125q != i15) {
                    this.f72125q = i15;
                    this.f72121m = this.f72120l[i15];
                }
                break;
        }
    }

    public final void c(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f72116h.skipBits(8);
        } else if (i10 <= 23) {
            this.f72116h.skipBits(16);
        } else if (i10 <= 31) {
            this.f72116h.skipBits(24);
        }
    }

    @Override // io.odeeo.internal.g0.c
    public boolean d() {
        return this.f72122n != this.f72123o;
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public /* bridge */ /* synthetic */ k dequeueInputBuffer() throws h {
        return super.dequeueInputBuffer();
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public /* bridge */ /* synthetic */ l dequeueOutputBuffer() throws h {
        return super.dequeueOutputBuffer();
    }

    public final void e() {
        if (this.f72124p == null) {
            return;
        }
        k();
        this.f72124p = null;
    }

    public final void f(int i10) {
        if (i10 == 127) {
            this.f72121m.append((char) 9835);
        } else {
            this.f72121m.append((char) (i10 & 255));
        }
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void flush() {
        super.flush();
        this.f72122n = null;
        this.f72123o = null;
        this.f72125q = 0;
        this.f72121m = this.f72120l[0];
        l();
        this.f72124p = null;
    }

    public final void g(int i10) {
        this.f72121m.append((char) (i10 & 255));
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public String getName() {
        return "Cea708Decoder";
    }

    public final void h(int i10) {
        if (i10 == 32) {
            this.f72121m.append(' ');
        }
        if (i10 == 33) {
            this.f72121m.append((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f72121m.append((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f72121m.append((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f72121m.append((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f72121m.append((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f72121m.append((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f72121m.append((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f72121m.append((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f72121m.append((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f72121m.append((char) 9608);
                break;
            case 49:
                this.f72121m.append((char) 8216);
                break;
            case 50:
                this.f72121m.append((char) 8217);
                break;
            case 51:
                this.f72121m.append((char) 8220);
                break;
            case 52:
                this.f72121m.append((char) 8221);
                break;
            case 53:
                this.f72121m.append((char) 8226);
                break;
            default:
                switch (i10) {
                    case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        this.f72121m.append((char) 8539);
                        break;
                    case JSON_ENCODE_ERROR_VALUE:
                        this.f72121m.append((char) 8540);
                        break;
                    case MenuKt.InTransitionDuration /* 120 */:
                        this.f72121m.append((char) 8541);
                        break;
                    case TPAT_ERROR_VALUE:
                        this.f72121m.append((char) 8542);
                        break;
                    case INVALID_ADS_ENDPOINT_VALUE:
                        this.f72121m.append((char) 9474);
                        break;
                    case INVALID_RI_ENDPOINT_VALUE:
                        this.f72121m.append((char) 9488);
                        break;
                    case 124:
                        this.f72121m.append((char) 9492);
                        break;
                    case INVALID_METRICS_ENDPOINT_VALUE:
                        this.f72121m.append((char) 9472);
                        break;
                    case 126:
                        this.f72121m.append((char) 9496);
                        break;
                    case 127:
                        this.f72121m.append((char) 9484);
                        break;
                    default:
                        p.w("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }

    public final void i(int i10) {
        if (i10 == 160) {
            this.f72121m.append((char) 13252);
            return;
        }
        p.w("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f72121m.append('_');
    }

    public final void j() {
        int argbColorFromCeaColor = C0963b.getArgbColorFromCeaColor(this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2));
        int bits = this.f72116h.readBits(2);
        int argbColorFromCeaColor2 = C0963b.getArgbColorFromCeaColor(this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2));
        if (this.f72116h.readBit()) {
            bits |= 4;
        }
        boolean bit = this.f72116h.readBit();
        int bits2 = this.f72116h.readBits(2);
        int bits3 = this.f72116h.readBits(2);
        int bits4 = this.f72116h.readBits(2);
        this.f72116h.skipBits(8);
        this.f72121m.setWindowAttributes(argbColorFromCeaColor, argbColorFromCeaColor2, bit, bits, bits2, bits3, bits4);
    }

    public final void k() {
        c cVar = this.f72124p;
        if (cVar.f72158d != (cVar.f72156b * 2) - 1) {
            p.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f72124p.f72156b * 2) - 1) + ", but current index is " + this.f72124p.f72158d + " (sequence number " + this.f72124p.f72155a + ");");
        }
        w wVar = this.f72116h;
        c cVar2 = this.f72124p;
        wVar.reset(cVar2.f72157c, cVar2.f72158d);
        int bits = this.f72116h.readBits(3);
        int bits2 = this.f72116h.readBits(5);
        if (bits == 7) {
            this.f72116h.skipBits(2);
            bits = this.f72116h.readBits(6);
            if (bits < 7) {
                p.w("Cea708Decoder", "Invalid extended service number: " + bits);
            }
        }
        if (bits2 == 0) {
            if (bits != 0) {
                p.w("Cea708Decoder", "serviceNumber is non-zero (" + bits + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (bits != this.f72119k) {
            return;
        }
        boolean z10 = false;
        while (this.f72116h.bitsLeft() > 0) {
            int bits3 = this.f72116h.readBits(8);
            if (bits3 == 16) {
                int bits4 = this.f72116h.readBits(8);
                if (bits4 <= 31) {
                    c(bits4);
                } else {
                    if (bits4 <= 127) {
                        h(bits4);
                    } else if (bits4 <= 159) {
                        d(bits4);
                    } else if (bits4 <= 255) {
                        i(bits4);
                    } else {
                        p.w("Cea708Decoder", "Invalid extended command: " + bits4);
                    }
                    z10 = true;
                }
            } else if (bits3 <= 31) {
                a(bits3);
            } else {
                if (bits3 <= 127) {
                    f(bits3);
                } else if (bits3 <= 159) {
                    b(bits3);
                } else if (bits3 <= 255) {
                    g(bits3);
                } else {
                    p.w("Cea708Decoder", "Invalid base command: " + bits3);
                }
                z10 = true;
            }
        }
        if (z10) {
            this.f72122n = f();
        }
    }

    public final void l() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f72120l[i10].reset();
        }
    }

    @Override // io.odeeo.internal.g0.c
    public /* bridge */ /* synthetic */ void queueInputBuffer(k kVar) throws h {
        super.queueInputBuffer(kVar);
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }

    public final void d(int i10) {
        if (i10 <= 135) {
            this.f72116h.skipBits(32);
            return;
        }
        if (i10 <= 143) {
            this.f72116h.skipBits(40);
        } else if (i10 <= 159) {
            this.f72116h.skipBits(2);
            this.f72116h.skipBits(this.f72116h.readBits(6) * 8);
        }
    }

    public final void g() {
        this.f72121m.setPenAttributes(this.f72116h.readBits(4), this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBit(), this.f72116h.readBit(), this.f72116h.readBits(3), this.f72116h.readBits(3));
    }

    @Override // io.odeeo.internal.g0.c
    public void a(k kVar) {
        ByteBuffer byteBuffer = (ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(kVar.f72046c);
        this.f72115g.reset(byteBuffer.array(), byteBuffer.limit());
        while (this.f72115g.bytesLeft() >= 3) {
            int unsignedByte = this.f72115g.readUnsignedByte();
            int i10 = unsignedByte & 3;
            boolean z10 = (unsignedByte & 4) == 4;
            byte unsignedByte2 = (byte) this.f72115g.readUnsignedByte();
            byte unsignedByte3 = (byte) this.f72115g.readUnsignedByte();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        e();
                        int i11 = (unsignedByte2 & 192) >> 6;
                        int i12 = this.f72117i;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            l();
                            p.w("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f72117i + " current=" + i11);
                        }
                        this.f72117i = i11;
                        int i13 = unsignedByte2 & Utf8.REPLACEMENT_BYTE;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        c cVar = new c(i11, i13);
                        this.f72124p = cVar;
                        byte[] bArr = cVar.f72157c;
                        int i14 = cVar.f72158d;
                        cVar.f72158d = i14 + 1;
                        bArr[i14] = unsignedByte3;
                    } else {
                        io.odeeo.internal.s0.a.checkArgument(i10 == 2);
                        c cVar2 = this.f72124p;
                        if (cVar2 == null) {
                            p.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f72157c;
                            int i15 = cVar2.f72158d;
                            bArr2[i15] = unsignedByte2;
                            cVar2.f72158d = i15 + 2;
                            bArr2[i15 + 1] = unsignedByte3;
                        }
                    }
                    c cVar3 = this.f72124p;
                    if (cVar3.f72158d == (cVar3.f72156b * 2) - 1) {
                        e();
                    }
                }
            }
        }
    }

    public final List<io.odeeo.internal.f0.a> f() {
        a aVarBuild;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f72120l[i10].isEmpty() && this.f72120l[i10].isVisible() && (aVarBuild = this.f72120l[i10].build()) != null) {
                arrayList.add(aVarBuild);
            }
        }
        Collections.sort(arrayList, a.f72126c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f72127a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final void e(int i10) {
        C0963b c0963b = this.f72120l[i10];
        this.f72116h.skipBits(2);
        boolean bit = this.f72116h.readBit();
        boolean bit2 = this.f72116h.readBit();
        boolean bit3 = this.f72116h.readBit();
        int bits = this.f72116h.readBits(3);
        boolean bit4 = this.f72116h.readBit();
        int bits2 = this.f72116h.readBits(7);
        int bits3 = this.f72116h.readBits(8);
        int bits4 = this.f72116h.readBits(4);
        int bits5 = this.f72116h.readBits(4);
        this.f72116h.skipBits(2);
        int bits6 = this.f72116h.readBits(6);
        this.f72116h.skipBits(2);
        c0963b.defineWindow(bit, bit2, bit3, bits, bit4, bits2, bits3, bits5, bits6, bits4, this.f72116h.readBits(3), this.f72116h.readBits(3));
    }

    public final void i() {
        this.f72116h.skipBits(4);
        int bits = this.f72116h.readBits(4);
        this.f72116h.skipBits(2);
        this.f72121m.setPenLocation(bits, this.f72116h.readBits(6));
    }

    public final void a(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f72122n = f();
                return;
            }
            if (i10 != 8) {
                switch (i10) {
                    case 12:
                        l();
                        break;
                    case 13:
                        this.f72121m.append('\n');
                        break;
                    case 14:
                        break;
                    default:
                        if (i10 >= 17 && i10 <= 23) {
                            p.w("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                            this.f72116h.skipBits(8);
                        } else if (i10 >= 24 && i10 <= 31) {
                            p.w("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                            this.f72116h.skipBits(16);
                        } else {
                            p.w("Cea708Decoder", "Invalid C0 command: " + i10);
                        }
                        break;
                }
                return;
            }
            this.f72121m.backspace();
        }
    }

    public final void h() {
        int argbColorFromCeaColor = C0963b.getArgbColorFromCeaColor(this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2));
        int argbColorFromCeaColor2 = C0963b.getArgbColorFromCeaColor(this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2));
        this.f72116h.skipBits(2);
        this.f72121m.setPenColor(argbColorFromCeaColor, argbColorFromCeaColor2, C0963b.getArgbColorFromCeaColor(this.f72116h.readBits(2), this.f72116h.readBits(2), this.f72116h.readBits(2)));
    }
}

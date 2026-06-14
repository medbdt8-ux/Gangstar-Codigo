package io.odeeo.internal.g0;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.compose.material.MenuKt;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import io.odeeo.internal.f0.a;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.f0.h;
import io.odeeo.internal.f0.k;
import io.odeeo.internal.f0.l;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f72087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f72088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f72089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f72090k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public List<io.odeeo.internal.f0.a> f72093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public List<io.odeeo.internal.f0.a> f72094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f72095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f72096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f72097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f72098s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte f72099t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f72100u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f72102w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f72103x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f72084y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f72085z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 108, 109, 110, 111, 112, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, MenuKt.InTransitionDuration, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, 209, 241, 9632};
    public static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};
    public static final int[] D = {193, 201, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    public static final int[] E = {195, 227, 205, 204, 236, 210, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, 124, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f72086g = new x();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<C0961a> f72091l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0961a f72092m = new C0961a(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f72101v = 0;

    /* JADX INFO: renamed from: io.odeeo.internal.g0.a$a, reason: collision with other inner class name */
    public static final class C0961a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<C0962a> f72104a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<SpannableString> f72105b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final StringBuilder f72106c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f72109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f72110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f72111h;

        /* JADX INFO: renamed from: io.odeeo.internal.g0.a$a$a, reason: collision with other inner class name */
        public static class C0962a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f72112a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f72113b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f72114c;

            public C0962a(int i10, boolean z10, int i11) {
                this.f72112a = i10;
                this.f72113b = z10;
                this.f72114c = i11;
            }
        }

        public C0961a(int i10, int i11) {
            reset(i10);
            this.f72111h = i11;
        }

        public void append(char c10) {
            if (this.f72106c.length() < 32) {
                this.f72106c.append(c10);
            }
        }

        public void backspace() {
            int length = this.f72106c.length();
            if (length > 0) {
                this.f72106c.delete(length - 1, length);
                for (int size = this.f72104a.size() - 1; size >= 0; size--) {
                    C0962a c0962a = this.f72104a.get(size);
                    int i10 = c0962a.f72114c;
                    if (i10 != length) {
                        return;
                    }
                    c0962a.f72114c = i10 - 1;
                }
            }
        }

        @Nullable
        public io.odeeo.internal.f0.a build(int i10) {
            float f10;
            int i11 = this.f72108e + this.f72109f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i13 = 0; i13 < this.f72105b.size(); i13++) {
                spannableStringBuilder.append(g0.truncateAscii(this.f72105b.get(i13), i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(g0.truncateAscii(a(), i12));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i12 - spannableStringBuilder.length();
            int i14 = i11 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f72110g != 2 || (Math.abs(i14) >= 3 && length >= 0)) ? (this.f72110g != 2 || i14 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i15 = this.f72107d;
            if (i15 > 7) {
                i15 -= 17;
            } else if (this.f72110g == 1) {
                i15 -= this.f72111h - 1;
            }
            return new a.b().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i15, 1).setPosition(f10).setPositionAnchor(i10).build();
        }

        public boolean isEmpty() {
            return this.f72104a.isEmpty() && this.f72105b.isEmpty() && this.f72106c.length() == 0;
        }

        public void reset(int i10) {
            this.f72110g = i10;
            this.f72104a.clear();
            this.f72105b.clear();
            this.f72106c.setLength(0);
            this.f72107d = 15;
            this.f72108e = 0;
            this.f72109f = 0;
        }

        public void rollUp() {
            this.f72105b.add(a());
            this.f72106c.setLength(0);
            this.f72104a.clear();
            int iMin = Math.min(this.f72111h, this.f72107d);
            while (this.f72105b.size() >= iMin) {
                this.f72105b.remove(0);
            }
        }

        public void setCaptionMode(int i10) {
            this.f72110g = i10;
        }

        public void setCaptionRowCount(int i10) {
            this.f72111h = i10;
        }

        public void setStyle(int i10, boolean z10) {
            this.f72104a.add(new C0962a(i10, z10, this.f72106c.length()));
        }

        public static void b(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public final SpannableString a() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f72106c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f72104a.size()) {
                C0962a c0962a = this.f72104a.get(i14);
                boolean z11 = c0962a.f72113b;
                int i16 = c0962a.f72112a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.A[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0962a.f72114c;
                i14++;
                if (i17 != (i14 < this.f72104a.size() ? this.f72104a.get(i14).f72114c : length)) {
                    if (i10 != -1 && !z11) {
                        b(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        a(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        a(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                b(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                a(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                a(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public static void a(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        public static void a(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }
    }

    public a(String str, int i10, long j10) {
        this.f72090k = j10 > 0 ? j10 * 1000 : -9223372036854775807L;
        this.f72087h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f72089j = 0;
            this.f72088i = 0;
        } else if (i10 == 2) {
            this.f72089j = 1;
            this.f72088i = 0;
        } else if (i10 == 3) {
            this.f72089j = 0;
            this.f72088i = 1;
        } else if (i10 != 4) {
            p.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f72089j = 0;
            this.f72088i = 0;
        } else {
            this.f72089j = 1;
            this.f72088i = 1;
        }
        a(0);
        g();
        this.f72102w = true;
        this.f72103x = -9223372036854775807L;
    }

    public static int b(byte b10) {
        return (b10 >> 3) & 1;
    }

    public static boolean c(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    public static boolean d(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    public static boolean e(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    public static boolean f(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    public static boolean g(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    public static boolean h(byte b10) {
        return (b10 & 224) == 0;
    }

    public static boolean i(byte b10) {
        return (b10 & 240) == 16;
    }

    public static boolean j(byte b10) {
        return (b10 & 247) == 20;
    }

    public static boolean k(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    @Override // io.odeeo.internal.g0.c
    public f a() {
        List<io.odeeo.internal.f0.a> list = this.f72093n;
        this.f72094o = list;
        return new d((List) io.odeeo.internal.s0.a.checkNotNull(list));
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public /* bridge */ /* synthetic */ k dequeueInputBuffer() throws h {
        return super.dequeueInputBuffer();
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void flush() {
        super.flush();
        this.f72093n = null;
        this.f72094o = null;
        a(0);
        b(4);
        g();
        this.f72097r = false;
        this.f72098s = false;
        this.f72099t = (byte) 0;
        this.f72100u = (byte) 0;
        this.f72101v = 0;
        this.f72102w = true;
        this.f72103x = -9223372036854775807L;
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public String getName() {
        return "Cea608Decoder";
    }

    public final boolean l(byte b10) {
        if (h(b10)) {
            this.f72101v = b(b10);
        }
        return this.f72101v == this.f72089j;
    }

    @Override // io.odeeo.internal.g0.c
    public /* bridge */ /* synthetic */ void queueInputBuffer(k kVar) throws h {
        super.queueInputBuffer(kVar);
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void release() {
    }

    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }

    public static char c(byte b10) {
        return (char) D[b10 & 31];
    }

    public static boolean h(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    public final void b(byte b10, byte b11) {
        int i10 = f72084y[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f72092m.f72107d) {
            if (this.f72095p != 1 && !this.f72092m.isEmpty()) {
                C0961a c0961a = new C0961a(this.f72095p, this.f72096q);
                this.f72092m = c0961a;
                this.f72091l.add(c0961a);
            }
            this.f72092m.f72107d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f72092m.setStyle(z10 ? 8 : i11, z11);
        if (z10) {
            this.f72092m.f72108e = f72085z[i11];
        }
    }

    @Override // io.odeeo.internal.g0.c
    public boolean d() {
        return this.f72093n != this.f72094o;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.g0.c, io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public l dequeueOutputBuffer() throws h {
        l lVarB;
        l lVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (lVarDequeueOutputBuffer != null) {
            return lVarDequeueOutputBuffer;
        }
        if (!h() || (lVarB = b()) == null) {
            return null;
        }
        this.f72093n = Collections.emptyList();
        this.f72103x = -9223372036854775807L;
        lVarB.setContent(c(), a(), Long.MAX_VALUE);
        return lVarB;
    }

    public final void f(byte b10) {
        this.f72092m.append(' ');
        this.f72092m.setStyle((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    public final void g(byte b10) {
        if (b10 == 32) {
            a(2);
            return;
        }
        if (b10 == 41) {
            a(3);
            return;
        }
        switch (b10) {
            case 37:
                a(1);
                b(2);
                break;
            case 38:
                a(1);
                b(3);
                break;
            case 39:
                a(1);
                b(4);
                break;
            default:
                int i10 = this.f72095p;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f72093n = Collections.emptyList();
                                int i11 = this.f72095p;
                                if (i11 == 1 || i11 == 3) {
                                    g();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f72092m.isEmpty()) {
                                    this.f72092m.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                g();
                                break;
                            case 47:
                                this.f72093n = f();
                                g();
                                break;
                        }
                    } else {
                        this.f72092m.backspace();
                        break;
                    }
                }
                break;
        }
    }

    public final void i(byte b10, byte b11) {
        if (k(b10)) {
            this.f72102w = false;
            return;
        }
        if (j(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f72102w = false;
                                break;
                        }
                }
            }
            this.f72102w = true;
        }
    }

    public static char d(byte b10) {
        return (char) E[b10 & 31];
    }

    public static char e(byte b10) {
        return (char) C[b10 & 15];
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    @Override // io.odeeo.internal.g0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(io.odeeo.internal.f0.k r10) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.g0.a.a(io.odeeo.internal.f0.k):void");
    }

    public final boolean h() {
        return (this.f72090k == -9223372036854775807L || this.f72103x == -9223372036854775807L || c() - this.f72103x < this.f72090k) ? false : true;
    }

    public final List<io.odeeo.internal.f0.a> f() {
        int size = this.f72091l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            io.odeeo.internal.f0.a aVarBuild = this.f72091l.get(i10).build(Integer.MIN_VALUE);
            arrayList.add(aVarBuild);
            if (aVarBuild != null) {
                iMin = Math.min(iMin, aVarBuild.f71885i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            io.odeeo.internal.f0.a aVar = (io.odeeo.internal.f0.a) arrayList.get(i11);
            if (aVar != null) {
                if (aVar.f71885i != iMin) {
                    aVar = (io.odeeo.internal.f0.a) io.odeeo.internal.s0.a.checkNotNull(this.f72091l.get(i11).build(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    public final void b(int i10) {
        this.f72096q = i10;
        this.f72092m.setCaptionRowCount(i10);
    }

    public final void g() {
        this.f72092m.reset(this.f72095p);
        this.f72091l.clear();
        this.f72091l.add(this.f72092m);
    }

    public final boolean a(boolean z10, byte b10, byte b11) {
        if (z10 && i(b10)) {
            if (this.f72098s && this.f72099t == b10 && this.f72100u == b11) {
                this.f72098s = false;
                return true;
            }
            this.f72098s = true;
            this.f72099t = b10;
            this.f72100u = b11;
        } else {
            this.f72098s = false;
        }
        return false;
    }

    public final void a(int i10) {
        int i11 = this.f72095p;
        if (i11 == i10) {
            return;
        }
        this.f72095p = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f72091l.size(); i12++) {
                this.f72091l.get(i12).setCaptionMode(i10);
            }
            return;
        }
        g();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f72093n = Collections.emptyList();
        }
    }

    public static char a(byte b10) {
        return (char) B[(b10 & 127) - 32];
    }

    public static char a(byte b10, byte b11) {
        if ((b10 & 1) == 0) {
            return c(b11);
        }
        return d(b11);
    }
}

package com.google.android.exoplayer2.text.cea;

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
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.b;
import z2.i;
import z2.m;
import z2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f24017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f24018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f24019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f24020k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f24023n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f24024o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24025p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f24027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24028s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f24029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f24030u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24032w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f24033x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f24014y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f24015z = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] A = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, -256, -65281};
    private static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 108, 109, 110, 111, 112, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, MenuKt.InTransitionDuration, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, 209, 241, 9632};
    private static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};
    private static final int[] D = {193, 201, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    private static final int[] E = {195, 227, 205, 204, 236, 210, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, 124, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f24016g = new q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f24021l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0312a f24022m = new C0312a(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24031v = 0;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.text.cea.a$a, reason: collision with other inner class name */
    private static final class C0312a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f24034a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f24035b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f24036c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f24038e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f24040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f24041h;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.text.cea.a$a$a, reason: collision with other inner class name */
        private static class C0313a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f24042a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f24043b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f24044c;

            public C0313a(int i10, boolean z10, int i11) {
                this.f24042a = i10;
                this.f24043b = z10;
                this.f24044c = i11;
            }
        }

        public C0312a(int i10, int i11) {
            reset(i10);
            this.f24041h = i11;
        }

        private SpannableString e() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f24036c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f24034a.size()) {
                C0313a c0313a = (C0313a) this.f24034a.get(i14);
                boolean z11 = c0313a.f24043b;
                int i16 = c0313a.f24042a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.A[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0313a.f24044c;
                i14++;
                if (i17 != (i14 < this.f24034a.size() ? ((C0313a) this.f24034a.get(i14)).f24044c : length)) {
                    if (i10 != -1 && !z11) {
                        h(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        g(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        f(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                h(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                g(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                f(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void g(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void h(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void append(char c10) {
            if (this.f24036c.length() < 32) {
                this.f24036c.append(c10);
            }
        }

        public void backspace() {
            int length = this.f24036c.length();
            if (length > 0) {
                this.f24036c.delete(length - 1, length);
                for (int size = this.f24034a.size() - 1; size >= 0; size--) {
                    C0313a c0313a = (C0313a) this.f24034a.get(size);
                    int i10 = c0313a.f24044c;
                    if (i10 != length) {
                        return;
                    }
                    c0313a.f24044c = i10 - 1;
                }
            }
        }

        @Nullable
        public z2.b build(int i10) {
            float f10;
            int i11 = this.f24038e + this.f24039f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i13 = 0; i13 < this.f24035b.size(); i13++) {
                spannableStringBuilder.append(Util.truncateAscii((CharSequence) this.f24035b.get(i13), i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(Util.truncateAscii(e(), i12));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i12 - spannableStringBuilder.length();
            int i14 = i11 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f24040g != 2 || (Math.abs(i14) >= 3 && length >= 0)) ? (this.f24040g != 2 || i14 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i15 = this.f24037d;
            if (i15 > 7) {
                i15 -= 17;
            } else if (this.f24040g == 1) {
                i15 -= this.f24041h - 1;
            }
            return new b.C1140b().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i15, 1).setPosition(f10).setPositionAnchor(i10).build();
        }

        public boolean isEmpty() {
            return this.f24034a.isEmpty() && this.f24035b.isEmpty() && this.f24036c.length() == 0;
        }

        public void reset(int i10) {
            this.f24040g = i10;
            this.f24034a.clear();
            this.f24035b.clear();
            this.f24036c.setLength(0);
            this.f24037d = 15;
            this.f24038e = 0;
            this.f24039f = 0;
        }

        public void rollUp() {
            this.f24035b.add(e());
            this.f24036c.setLength(0);
            this.f24034a.clear();
            int iMin = Math.min(this.f24041h, this.f24037d);
            while (this.f24035b.size() >= iMin) {
                this.f24035b.remove(0);
            }
        }

        public void setCaptionMode(int i10) {
            this.f24040g = i10;
        }

        public void setCaptionRowCount(int i10) {
            this.f24041h = i10;
        }

        public void setStyle(int i10, boolean z10) {
            this.f24034a.add(new C0313a(i10, z10, this.f24036c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        this.f24020k = j10 > 0 ? j10 * 1000 : -9223372036854775807L;
        this.f24017h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f24019j = 0;
            this.f24018i = 0;
        } else if (i10 == 2) {
            this.f24019j = 1;
            this.f24018i = 0;
        } else if (i10 == 3) {
            this.f24019j = 0;
            this.f24018i = 1;
        } else if (i10 != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f24019j = 0;
            this.f24018i = 0;
        } else {
            this.f24019j = 1;
            this.f24018i = 1;
        }
        F(0);
        E();
        this.f24032w = true;
        this.f24033x = -9223372036854775807L;
    }

    private static boolean A(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean B(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean C(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void D(byte b10, byte b11) {
        if (C(b10)) {
            this.f24032w = false;
            return;
        }
        if (z(b10)) {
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
                                this.f24032w = false;
                                break;
                        }
                }
            }
            this.f24032w = true;
        }
    }

    private void E() {
        this.f24022m.reset(this.f24025p);
        this.f24021l.clear();
        this.f24021l.add(this.f24022m);
    }

    private void F(int i10) {
        int i11 = this.f24025p;
        if (i11 == i10) {
            return;
        }
        this.f24025p = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f24021l.size(); i12++) {
                ((C0312a) this.f24021l.get(i12)).setCaptionMode(i10);
            }
            return;
        }
        E();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f24023n = Collections.emptyList();
        }
    }

    private void G(int i10) {
        this.f24026q = i10;
        this.f24022m.setCaptionRowCount(i10);
    }

    private boolean H() {
        return (this.f24020k == -9223372036854775807L || this.f24033x == -9223372036854775807L || d() - this.f24033x < this.f24020k) ? false : true;
    }

    private boolean I(byte b10) {
        if (s(b10)) {
            this.f24031v = j(b10);
        }
        return this.f24031v == this.f24019j;
    }

    private static char i(byte b10) {
        return (char) B[(b10 & 127) - 32];
    }

    private static int j(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List k() {
        int size = this.f24021l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            z2.b bVarBuild = ((C0312a) this.f24021l.get(i10)).build(Integer.MIN_VALUE);
            arrayList.add(bVarBuild);
            if (bVarBuild != null) {
                iMin = Math.min(iMin, bVarBuild.f83470j);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            z2.b bVar = (z2.b) arrayList.get(i11);
            if (bVar != null) {
                if (bVar.f83470j != iMin) {
                    bVar = (z2.b) Assertions.checkNotNull(((C0312a) this.f24021l.get(i11)).build(iMin));
                }
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    private static char l(byte b10) {
        return (char) D[b10 & 31];
    }

    private static char m(byte b10) {
        return (char) E[b10 & 31];
    }

    private static char n(byte b10, byte b11) {
        return (b10 & 1) == 0 ? l(b11) : m(b11);
    }

    private static char o(byte b10) {
        return (char) C[b10 & 15];
    }

    private void p(byte b10) {
        this.f24022m.append(' ');
        this.f24022m.setStyle((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    private void q(byte b10) {
        if (b10 == 32) {
            F(2);
            return;
        }
        if (b10 == 41) {
            F(3);
            return;
        }
        switch (b10) {
            case 37:
                F(1);
                G(2);
                break;
            case 38:
                F(1);
                G(3);
                break;
            case 39:
                F(1);
                G(4);
                break;
            default:
                int i10 = this.f24025p;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f24023n = Collections.emptyList();
                                int i11 = this.f24025p;
                                if (i11 == 1 || i11 == 3) {
                                    E();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f24022m.isEmpty()) {
                                    this.f24022m.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                E();
                                break;
                            case 47:
                                this.f24023n = k();
                                E();
                                break;
                        }
                    } else {
                        this.f24022m.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void r(byte b10, byte b11) {
        int i10 = f24014y[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f24022m.f24037d) {
            if (this.f24025p != 1 && !this.f24022m.isEmpty()) {
                C0312a c0312a = new C0312a(this.f24025p, this.f24026q);
                this.f24022m = c0312a;
                this.f24021l.add(c0312a);
            }
            this.f24022m.f24037d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f24022m.setStyle(z10 ? 8 : i11, z11);
        if (z10) {
            this.f24022m.f24038e = f24015z[i11];
        }
    }

    private static boolean s(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean t(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean u(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean v(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean w(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean x(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean y(boolean z10, byte b10, byte b11) {
        if (!z10 || !x(b10)) {
            this.f24028s = false;
        } else {
            if (this.f24028s && this.f24029t == b10 && this.f24030u == b11) {
                this.f24028s = false;
                return true;
            }
            this.f24028s = true;
            this.f24029t = b10;
            this.f24030u = b11;
        }
        return false;
    }

    private static boolean z(byte b10) {
        return (b10 & 246) == 20;
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    protected i a() {
        List list = this.f24023n;
        this.f24024o = list;
        return new e((List) Assertions.checkNotNull(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // com.google.android.exoplayer2.text.cea.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void b(z2.m r10) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.a.b(z2.m):void");
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    @Nullable
    public /* bridge */ /* synthetic */ m dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    protected boolean e() {
        return this.f24023n != this.f24024o;
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public void flush() {
        super.flush();
        this.f24023n = null;
        this.f24024o = null;
        F(0);
        G(4);
        E();
        this.f24027r = false;
        this.f24028s = false;
        this.f24029t = (byte) 0;
        this.f24030u = (byte) 0;
        this.f24031v = 0;
        this.f24032w = true;
        this.f24033x = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.cea.d
    public /* bridge */ /* synthetic */ void queueInputBuffer(m mVar) throws SubtitleDecoderException {
        super.queueInputBuffer(mVar);
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    public void release() {
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }

    @Override // com.google.android.exoplayer2.text.cea.d, z2.j, k2.d
    @Nullable
    public n dequeueOutputBuffer() throws SubtitleDecoderException {
        n nVarC;
        n nVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (nVarDequeueOutputBuffer != null) {
            return nVarDequeueOutputBuffer;
        }
        if (!H() || (nVarC = c()) == null) {
            return null;
        }
        this.f24023n = Collections.emptyList();
        this.f24033x = -9223372036854775807L;
        nVarC.setContent(d(), a(), Long.MAX_VALUE);
        return nVarC;
    }
}

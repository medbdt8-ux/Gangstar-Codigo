package io.bidmachine.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.compose.material.MenuKt;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.extractor.text.cea.Cea608Decoder;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v8.h;
import v8.k;
import v8.l;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f62233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f62234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f62235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f62236l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f62239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f62240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f62243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f62244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f62245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f62246v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f62248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f62249y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f62231z = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] B = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, -256, -65281};
    private static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 108, 109, 110, 111, 112, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, MenuKt.InTransitionDuration, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, 209, 241, 9632};
    private static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};
    private static final int[] E = {193, 201, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    private static final int[] F = {195, 227, 205, 204, 236, 210, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, 124, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f62232h = new v();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList f62237m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0857a f62238n = new C0857a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f62247w = 0;

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.text.cea.a$a, reason: collision with other inner class name */
    private static final class C0857a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f62250a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f62251b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f62252c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f62253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f62254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f62255f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f62256g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f62257h;

        /* JADX INFO: renamed from: io.bidmachine.media3.extractor.text.cea.a$a$a, reason: collision with other inner class name */
        private static class C0858a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f62258a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f62259b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f62260c;

            public C0858a(int i10, boolean z10, int i11) {
                this.f62258a = i10;
                this.f62259b = z10;
                this.f62260c = i11;
            }
        }

        public C0857a(int i10, int i11) {
            reset(i10);
            this.f62257h = i11;
        }

        private SpannableString e() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f62252c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f62250a.size()) {
                C0858a c0858a = (C0858a) this.f62250a.get(i14);
                boolean z11 = c0858a.f62259b;
                int i16 = c0858a.f62258a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0858a.f62260c;
                i14++;
                if (i17 != (i14 < this.f62250a.size() ? ((C0858a) this.f62250a.get(i14)).f62260c : length)) {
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
            if (this.f62252c.length() < 32) {
                this.f62252c.append(c10);
            }
        }

        public void backspace() {
            int length = this.f62252c.length();
            if (length > 0) {
                this.f62252c.delete(length - 1, length);
                for (int size = this.f62250a.size() - 1; size >= 0; size--) {
                    C0858a c0858a = (C0858a) this.f62250a.get(size);
                    int i10 = c0858a.f62260c;
                    if (i10 != length) {
                        return;
                    }
                    c0858a.f62260c = i10 - 1;
                }
            }
        }

        @Nullable
        public Cue build(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f62251b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f62251b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) e());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f62254e + this.f62255f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f62256g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f62256g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f62253d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f62256g == 1) {
                i14 -= this.f62257h - 1;
            }
            return new Cue.b().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i14, 1).setPosition(f10).setPositionAnchor(i10).build();
        }

        public boolean isEmpty() {
            return this.f62250a.isEmpty() && this.f62251b.isEmpty() && this.f62252c.length() == 0;
        }

        public void reset(int i10) {
            this.f62256g = i10;
            this.f62250a.clear();
            this.f62251b.clear();
            this.f62252c.setLength(0);
            this.f62253d = 15;
            this.f62254e = 0;
            this.f62255f = 0;
        }

        public void rollUp() {
            this.f62251b.add(e());
            this.f62252c.setLength(0);
            this.f62250a.clear();
            int iMin = Math.min(this.f62257h, this.f62253d);
            while (this.f62251b.size() >= iMin) {
                this.f62251b.remove(0);
            }
        }

        public void setCaptionMode(int i10) {
            this.f62256g = i10;
        }

        public void setCaptionRowCount(int i10) {
            this.f62257h = i10;
        }

        public void setStyle(int i10, boolean z10) {
            this.f62250a.add(new C0858a(i10, z10, this.f62252c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            Assertions.checkArgument(j10 >= Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
            this.f62236l = j10 * 1000;
        } else {
            this.f62236l = -9223372036854775807L;
        }
        this.f62233i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f62235k = 0;
            this.f62234j = 0;
        } else if (i10 == 2) {
            this.f62235k = 1;
            this.f62234j = 0;
        } else if (i10 == 3) {
            this.f62235k = 0;
            this.f62234j = 1;
        } else if (i10 != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f62235k = 0;
            this.f62234j = 0;
        } else {
            this.f62235k = 1;
            this.f62234j = 1;
        }
        F(0);
        E();
        this.f62248x = true;
        this.f62249y = -9223372036854775807L;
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
            this.f62248x = false;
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
                                this.f62248x = false;
                                break;
                        }
                }
            }
            this.f62248x = true;
        }
    }

    private void E() {
        this.f62238n.reset(this.f62241q);
        this.f62237m.clear();
        this.f62237m.add(this.f62238n);
    }

    private void F(int i10) {
        int i11 = this.f62241q;
        if (i11 == i10) {
            return;
        }
        this.f62241q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f62237m.size(); i12++) {
                ((C0857a) this.f62237m.get(i12)).setCaptionMode(i10);
            }
            return;
        }
        E();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f62239o = Collections.emptyList();
        }
    }

    private void G(int i10) {
        this.f62242r = i10;
        this.f62238n.setCaptionRowCount(i10);
    }

    private boolean H() {
        return (this.f62236l == -9223372036854775807L || this.f62249y == -9223372036854775807L || d() - this.f62249y < this.f62236l) ? false : true;
    }

    private boolean I(byte b10) {
        if (s(b10)) {
            this.f62247w = j(b10);
        }
        return this.f62247w == this.f62235k;
    }

    private static char i(byte b10) {
        return (char) C[(b10 & 127) - 32];
    }

    private static int j(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List k() {
        int size = this.f62237m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            Cue cueBuild = ((C0857a) this.f62237m.get(i10)).build(Integer.MIN_VALUE);
            arrayList.add(cueBuild);
            if (cueBuild != null) {
                iMin = Math.min(iMin, cueBuild.f57926i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            Cue cue = (Cue) arrayList.get(i11);
            if (cue != null) {
                if (cue.f57926i != iMin) {
                    cue = (Cue) Assertions.checkNotNull(((C0857a) this.f62237m.get(i11)).build(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    private static char l(byte b10) {
        return (char) E[b10 & 31];
    }

    private static char m(byte b10) {
        return (char) F[b10 & 31];
    }

    private static char n(byte b10, byte b11) {
        return (b10 & 1) == 0 ? l(b11) : m(b11);
    }

    private static char o(byte b10) {
        return (char) D[b10 & 15];
    }

    private void p(byte b10) {
        this.f62238n.append(' ');
        this.f62238n.setStyle((b10 >> 1) & 7, (b10 & 1) == 1);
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
                int i10 = this.f62241q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f62239o = Collections.emptyList();
                                int i11 = this.f62241q;
                                if (i11 == 1 || i11 == 3) {
                                    E();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f62238n.isEmpty()) {
                                    this.f62238n.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                E();
                                break;
                            case 47:
                                this.f62239o = k();
                                E();
                                break;
                        }
                    } else {
                        this.f62238n.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void r(byte b10, byte b11) {
        int i10 = f62231z[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f62238n.f62253d) {
            if (this.f62241q != 1 && !this.f62238n.isEmpty()) {
                C0857a c0857a = new C0857a(this.f62241q, this.f62242r);
                this.f62238n = c0857a;
                this.f62237m.add(c0857a);
            }
            this.f62238n.f62253d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f62238n.setStyle(z10 ? 8 : i11, z11);
        if (z10) {
            this.f62238n.f62254e = A[i11];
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
            this.f62244t = false;
        } else {
            if (this.f62244t && this.f62245u == b10 && this.f62246v == b11) {
                this.f62244t = false;
                return true;
            }
            this.f62244t = true;
            this.f62245u = b10;
            this.f62246v = b11;
        }
        return false;
    }

    private static boolean z(byte b10) {
        return (b10 & 246) == 20;
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    protected h a() {
        List list = this.f62239o;
        this.f62240p = list;
        return new e((List) Assertions.checkNotNull(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // io.bidmachine.media3.extractor.text.cea.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void b(v8.k r10) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.cea.a.b(v8.k):void");
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    @Nullable
    public /* bridge */ /* synthetic */ k dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    protected boolean e() {
        return this.f62239o != this.f62240p;
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public void flush() {
        super.flush();
        this.f62239o = null;
        this.f62240p = null;
        F(0);
        G(4);
        E();
        this.f62243s = false;
        this.f62244t = false;
        this.f62245u = (byte) 0;
        this.f62246v = (byte) 0;
        this.f62247w = 0;
        this.f62248x = true;
        this.f62249y = -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d
    public /* bridge */ /* synthetic */ void queueInputBuffer(k kVar) throws SubtitleDecoderException {
        super.queueInputBuffer(kVar);
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    public void release() {
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i
    public /* bridge */ /* synthetic */ void setPositionUs(long j10) {
        super.setPositionUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.text.cea.d, v8.i, q7.d
    @Nullable
    public l dequeueOutputBuffer() throws SubtitleDecoderException {
        l lVarC;
        l lVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (lVarDequeueOutputBuffer != null) {
            return lVarDequeueOutputBuffer;
        }
        if (!H() || (lVarC = c()) == null) {
            return null;
        }
        this.f62239o = Collections.emptyList();
        this.f62249y = -9223372036854775807L;
        lVarC.setContent(d(), a(), Long.MAX_VALUE);
        return lVarC;
    }
}

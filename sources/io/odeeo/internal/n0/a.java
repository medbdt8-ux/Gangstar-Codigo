package io.odeeo.internal.n0;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import io.odeeo.internal.f0.a;
import io.odeeo.internal.f0.e;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.f0.h;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f73485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f73486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f73487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f73488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f73489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f73490t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f73491u;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.f73485o = new x();
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f73487q = 0;
            this.f73488r = -1;
            this.f73489s = "sans-serif";
            this.f73486p = false;
            this.f73490t = 0.85f;
            this.f73491u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f73487q = bArr[24];
        this.f73488r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f73489s = "Serif".equals(g0.fromUtf8Bytes(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f73491u = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f73486p = z10;
        if (z10) {
            this.f73490t = g0.constrainValue(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f73490t = 0.85f;
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    @Override // io.odeeo.internal.f0.e
    public f a(byte[] bArr, int i10, boolean z10) throws h {
        this.f73485o.reset(bArr, i10);
        String strA = a(this.f73485o);
        if (strA.isEmpty()) {
            return b.f73492b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA);
        b(spannableStringBuilder, this.f73487q, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.f73488r, -1, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.f73489s, 0, spannableStringBuilder.length());
        float fConstrainValue = this.f73490t;
        while (this.f73485o.bytesLeft() >= 8) {
            int position = this.f73485o.getPosition();
            int i11 = this.f73485o.readInt();
            int i12 = this.f73485o.readInt();
            if (i12 == 1937013100) {
                a(this.f73485o.bytesLeft() >= 2);
                int unsignedShort = this.f73485o.readUnsignedShort();
                for (int i13 = 0; i13 < unsignedShort; i13++) {
                    a(this.f73485o, spannableStringBuilder);
                }
            } else if (i12 == 1952608120 && this.f73486p) {
                a(this.f73485o.bytesLeft() >= 2);
                fConstrainValue = g0.constrainValue(this.f73485o.readUnsignedShort() / this.f73491u, 0.0f, 0.95f);
            }
            this.f73485o.setPosition(position + i11);
        }
        return new b(new a.b().setText(spannableStringBuilder).setLine(fConstrainValue, 0).setLineAnchor(0).build());
    }

    public static String a(x xVar) throws h {
        char cPeekChar;
        a(xVar.bytesLeft() >= 2);
        int unsignedShort = xVar.readUnsignedShort();
        if (unsignedShort == 0) {
            return "";
        }
        if (xVar.bytesLeft() >= 2 && ((cPeekChar = xVar.peekChar()) == 65279 || cPeekChar == 65534)) {
            return xVar.readString(unsignedShort, io.odeeo.internal.v0.e.f75457f);
        }
        return xVar.readString(unsignedShort, io.odeeo.internal.v0.e.f75454c);
    }

    public final void a(x xVar, SpannableStringBuilder spannableStringBuilder) throws h {
        a(xVar.bytesLeft() >= 12);
        int unsignedShort = xVar.readUnsignedShort();
        int unsignedShort2 = xVar.readUnsignedShort();
        xVar.skipBytes(2);
        int unsignedByte = xVar.readUnsignedByte();
        xVar.skipBytes(1);
        int i10 = xVar.readInt();
        if (unsignedShort2 > spannableStringBuilder.length()) {
            p.w("Tx3gDecoder", "Truncating styl end (" + unsignedShort2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            unsignedShort2 = spannableStringBuilder.length();
        }
        if (unsignedShort >= unsignedShort2) {
            p.w("Tx3gDecoder", "Ignoring styl with start (" + unsignedShort + ") >= end (" + unsignedShort2 + ").");
            return;
        }
        int i11 = unsignedShort2;
        b(spannableStringBuilder, unsignedByte, this.f73487q, unsignedShort, i11, 0);
        a(spannableStringBuilder, i10, this.f73488r, unsignedShort, i11, 0);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    public static void a(boolean z10) throws h {
        if (!z10) {
            throw new h("Unexpected subtitle format.");
        }
    }
}

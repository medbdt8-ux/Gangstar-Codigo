package e3;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.util.List;
import z2.b;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q f54449o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f54450p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f54451q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f54452r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f54453s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f54454t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f54455u;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.f54449o = new q();
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f54451q = 0;
            this.f54452r = -1;
            this.f54453s = "sans-serif";
            this.f54450p = false;
            this.f54454t = 0.85f;
            this.f54455u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f54451q = bArr[24];
        this.f54452r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f54453s = "Serif".equals(Util.fromUtf8Bytes(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f54455u = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f54450p = z10;
        if (z10) {
            this.f54454t = Util.constrainValue(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f54454t = 0.85f;
        }
    }

    private void u(q qVar, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        v(qVar.bytesLeft() >= 12);
        int unsignedShort = qVar.readUnsignedShort();
        int unsignedShort2 = qVar.readUnsignedShort();
        qVar.skipBytes(2);
        int unsignedByte = qVar.readUnsignedByte();
        qVar.skipBytes(1);
        int i10 = qVar.readInt();
        if (unsignedShort2 > spannableStringBuilder.length()) {
            Log.w("Tx3gDecoder", "Truncating styl end (" + unsignedShort2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            unsignedShort2 = spannableStringBuilder.length();
        }
        if (unsignedShort < unsignedShort2) {
            int i11 = unsignedShort2;
            x(spannableStringBuilder, unsignedByte, this.f54451q, unsignedShort, i11, 0);
            w(spannableStringBuilder, i10, this.f54452r, unsignedShort, i11, 0);
            return;
        }
        Log.w("Tx3gDecoder", "Ignoring styl with start (" + unsignedShort + ") >= end (" + unsignedShort2 + ").");
    }

    private static void v(boolean z10) throws SubtitleDecoderException {
        if (!z10) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    private static void w(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void x(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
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

    private static void y(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String z(q qVar) throws SubtitleDecoderException {
        char cPeekChar;
        v(qVar.bytesLeft() >= 2);
        int unsignedShort = qVar.readUnsignedShort();
        return unsignedShort == 0 ? "" : (qVar.bytesLeft() < 2 || !((cPeekChar = qVar.peekChar()) == 65279 || cPeekChar == 65534)) ? qVar.readString(unsignedShort, com.google.common.base.a.f26137c) : qVar.readString(unsignedShort, com.google.common.base.a.f26140f);
    }

    @Override // z2.h
    protected i t(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        this.f54449o.reset(bArr, i10);
        String strZ = z(this.f54449o);
        if (strZ.isEmpty()) {
            return b.f54456b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strZ);
        x(spannableStringBuilder, this.f54451q, 0, 0, spannableStringBuilder.length(), 16711680);
        w(spannableStringBuilder, this.f54452r, -1, 0, spannableStringBuilder.length(), 16711680);
        y(spannableStringBuilder, this.f54453s, 0, spannableStringBuilder.length());
        float fConstrainValue = this.f54454t;
        while (this.f54449o.bytesLeft() >= 8) {
            int position = this.f54449o.getPosition();
            int i11 = this.f54449o.readInt();
            int i12 = this.f54449o.readInt();
            if (i12 == 1937013100) {
                v(this.f54449o.bytesLeft() >= 2);
                int unsignedShort = this.f54449o.readUnsignedShort();
                for (int i13 = 0; i13 < unsignedShort; i13++) {
                    u(this.f54449o, spannableStringBuilder);
                }
            } else if (i12 == 1952608120 && this.f54450p) {
                v(this.f54449o.bytesLeft() >= 2);
                fConstrainValue = Util.constrainValue(this.f54449o.readUnsignedShort() / this.f54455u, 0.0f, 0.95f);
            }
            this.f54449o.setPosition(position + i11);
        }
        return new b(new b.C1140b().setText(spannableStringBuilder).setLine(fConstrainValue, 0).setLineAnchor(0).build());
    }
}

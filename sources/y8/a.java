package y8;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import v8.d;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f83399a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f83400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f83403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f83404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f83405g;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f83401c = 0;
            this.f83402d = -1;
            this.f83403e = "sans-serif";
            this.f83400b = false;
            this.f83404f = 0.85f;
            this.f83405g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f83401c = bArr[24];
        this.f83402d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f83403e = "Serif".equals(Util.fromUtf8Bytes(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f83405g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f83400b = z10;
        if (z10) {
            this.f83404f = Util.constrainValue(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f83404f = 0.85f;
        }
    }

    private void a(v vVar, SpannableStringBuilder spannableStringBuilder) {
        Assertions.checkArgument(vVar.bytesLeft() >= 12);
        int unsignedShort = vVar.readUnsignedShort();
        int unsignedShort2 = vVar.readUnsignedShort();
        vVar.skipBytes(2);
        int unsignedByte = vVar.readUnsignedByte();
        vVar.skipBytes(1);
        int i10 = vVar.readInt();
        if (unsignedShort2 > spannableStringBuilder.length()) {
            Log.w("Tx3gParser", "Truncating styl end (" + unsignedShort2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            unsignedShort2 = spannableStringBuilder.length();
        }
        if (unsignedShort < unsignedShort2) {
            int i11 = unsignedShort2;
            c(spannableStringBuilder, unsignedByte, this.f83401c, unsignedShort, i11, 0);
            b(spannableStringBuilder, i10, this.f83402d, unsignedShort, i11, 0);
            return;
        }
        Log.w("Tx3gParser", "Ignoring styl with start (" + unsignedShort + ") >= end (" + unsignedShort2 + ").");
    }

    private static void b(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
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

    private static void d(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String e(v vVar) {
        Assertions.checkArgument(vVar.bytesLeft() >= 2);
        int unsignedShort = vVar.readUnsignedShort();
        if (unsignedShort == 0) {
            return "";
        }
        int position = vVar.getPosition();
        Charset utfCharsetFromBom = vVar.readUtfCharsetFromBom();
        int position2 = unsignedShort - (vVar.getPosition() - position);
        if (utfCharsetFromBom == null) {
            utfCharsetFromBom = StandardCharsets.UTF_8;
        }
        return vVar.readString(position2, utfCharsetFromBom);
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
        this.f83399a.reset(bArr, i10 + i11);
        this.f83399a.setPosition(i10);
        String strE = e(this.f83399a);
        if (strE.isEmpty()) {
            hVar.accept(new d(ImmutableList.of(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strE);
        c(spannableStringBuilder, this.f83401c, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.f83402d, -1, 0, spannableStringBuilder.length(), 16711680);
        d(spannableStringBuilder, this.f83403e, 0, spannableStringBuilder.length());
        float fConstrainValue = this.f83404f;
        while (this.f83399a.bytesLeft() >= 8) {
            int position = this.f83399a.getPosition();
            int i12 = this.f83399a.readInt();
            int i13 = this.f83399a.readInt();
            if (i13 == 1937013100) {
                Assertions.checkArgument(this.f83399a.bytesLeft() >= 2);
                int unsignedShort = this.f83399a.readUnsignedShort();
                for (int i14 = 0; i14 < unsignedShort; i14++) {
                    a(this.f83399a, spannableStringBuilder);
                }
            } else if (i13 == 1952608120 && this.f83400b) {
                Assertions.checkArgument(this.f83399a.bytesLeft() >= 2);
                fConstrainValue = Util.constrainValue(this.f83399a.readUnsignedShort() / this.f83405g, 0.0f, 0.95f);
            }
            this.f83399a.setPosition(position + i12);
        }
        hVar.accept(new d(ImmutableList.of(new Cue.b().setText(spannableStringBuilder).setLine(fConstrainValue, 0).setLineAnchor(0).build()), -9223372036854775807L, -9223372036854775807L));
    }
}

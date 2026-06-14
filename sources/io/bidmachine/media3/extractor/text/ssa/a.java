package io.bidmachine.media3.extractor.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.base.Ascii;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.text.ssa.SsaStyle;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v8.d;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f62317g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f62318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SsaDialogueFormat f62319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f62320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f62321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f62322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f62323f;

    public a() {
        this(null);
    }

    private static int a(long j10, List list, List list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i10 - 1)));
        return i10;
    }

    private static float b(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static Cue c(String str, SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        Cue.b text = new Cue.b().setText(spannableString);
        if (ssaStyle != null) {
            if (ssaStyle.f62292c != null) {
                spannableString.setSpan(new ForegroundColorSpan(ssaStyle.f62292c.intValue()), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f62299j == 3 && ssaStyle.f62293d != null) {
                spannableString.setSpan(new BackgroundColorSpan(ssaStyle.f62293d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = ssaStyle.f62294e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                text.setTextSize(f12 / f11, 1);
            }
            boolean z10 = ssaStyle.f62295f;
            if (z10 && ssaStyle.f62296g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f62296g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f62297h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f62298i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = overrides.f62315a;
        if (i10 == -1) {
            i10 = ssaStyle != null ? ssaStyle.f62291b : -1;
        }
        text.setTextAlignment(m(i10)).setPositionAnchor(l(i10)).setLineAnchor(k(i10));
        PointF pointF = overrides.f62316b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            text.setPosition(b(text.getPositionAnchor()));
            text.setLine(b(text.getLineAnchor()), 0);
        } else {
            text.setPosition(pointF.x / f10);
            text.setLine(overrides.f62316b.y / f11, 0);
        }
        return text.build();
    }

    private Charset d(v vVar) {
        Charset utfCharsetFromBom = vVar.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    private void e(String str, SsaDialogueFormat ssaDialogueFormat, List list, List list2) {
        int i10;
        Assertions.checkArgument(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", ssaDialogueFormat.f62289e);
        if (strArrSplit.length != ssaDialogueFormat.f62289e) {
            Log.w("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long j10 = j(strArrSplit[ssaDialogueFormat.f62285a]);
        if (j10 == -9223372036854775807L) {
            Log.w("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long j11 = j(strArrSplit[ssaDialogueFormat.f62286b]);
        if (j11 == -9223372036854775807L || j11 <= j10) {
            Log.w("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f62321d;
        SsaStyle ssaStyle = (map == null || (i10 = ssaDialogueFormat.f62287c) == -1) ? null : (SsaStyle) map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[ssaDialogueFormat.f62288d];
        Cue cueC = c(SsaStyle.Overrides.stripStyleOverrides(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.parseFromDialogue(str2), this.f62322e, this.f62323f);
        int iA = a(j11, list2, list);
        for (int iA2 = a(j10, list2, list); iA2 < iA; iA2++) {
            ((List) list.get(iA2)).add(cueC);
        }
    }

    private void f(v vVar, List list, List list2, Charset charset) {
        SsaDialogueFormat ssaDialogueFormatFromFormatLine = this.f62318a ? this.f62319b : null;
        while (true) {
            String line = vVar.readLine(charset);
            if (line == null) {
                return;
            }
            if (line.startsWith("Format:")) {
                ssaDialogueFormatFromFormatLine = SsaDialogueFormat.fromFormatLine(line);
            } else if (line.startsWith("Dialogue:")) {
                if (ssaDialogueFormatFromFormatLine == null) {
                    Log.w("SsaParser", "Skipping dialogue line before complete format: " + line);
                } else {
                    e(line, ssaDialogueFormatFromFormatLine, list, list2);
                }
            }
        }
    }

    private void g(v vVar, Charset charset) {
        while (true) {
            String line = vVar.readLine(charset);
            if (line == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(line)) {
                h(vVar, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(line)) {
                this.f62321d = i(vVar, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(line)) {
                Log.i("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(line)) {
                return;
            }
        }
    }

    private void h(v vVar, Charset charset) {
        while (true) {
            String line = vVar.readLine(charset);
            if (line == null) {
                return;
            }
            if (vVar.bytesLeft() != 0 && vVar.peekChar(charset) == '[') {
                return;
            }
            String[] strArrSplit = line.split(CertificateUtil.DELIMITER);
            if (strArrSplit.length == 2) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.f62322e = Float.parseFloat(strArrSplit[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.f62323f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map i(v vVar, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatFromFormatLine = null;
        while (true) {
            String line = vVar.readLine(charset);
            if (line == null || (vVar.bytesLeft() != 0 && vVar.peekChar(charset) == '[')) {
                break;
            }
            if (line.startsWith("Format:")) {
                formatFromFormatLine = SsaStyle.Format.fromFormatLine(line);
            } else if (line.startsWith("Style:")) {
                if (formatFromFormatLine == null) {
                    Log.w("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + line);
                } else {
                    SsaStyle ssaStyleFromStyleLine = SsaStyle.fromStyleLine(line, formatFromFormatLine);
                    if (ssaStyleFromStyleLine != null) {
                        linkedHashMap.put(ssaStyleFromStyleLine.f62290a, ssaStyleFromStyleLine);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long j(String str) {
        Matcher matcher = f62317g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) Util.castNonNull(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.castNonNull(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.castNonNull(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.castNonNull(matcher.group(4))) * WorkRequest.MIN_BACKOFF_MILLIS);
        }
        return -9223372036854775807L;
    }

    private static int k(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                Log.w("SsaParser", "Unknown alignment: " + i10);
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int l(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                Log.w("SsaParser", "Unknown alignment: " + i10);
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static Layout.Alignment m(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                Log.w("SsaParser", "Unknown alignment: " + i10);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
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

    public a(@Nullable List<byte[]> list) {
        this.f62322e = -3.4028235E38f;
        this.f62323f = -3.4028235E38f;
        this.f62320c = new v();
        if (list == null || list.isEmpty()) {
            this.f62318a = false;
            this.f62319b = null;
            return;
        }
        this.f62318a = true;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(list.get(0));
        Assertions.checkArgument(strFromUtf8Bytes.startsWith("Format:"));
        this.f62319b = (SsaDialogueFormat) Assertions.checkNotNull(SsaDialogueFormat.fromFormatLine(strFromUtf8Bytes));
        g(new v(list.get(1)), StandardCharsets.UTF_8);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, h hVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.f62320c.reset(bArr, i10 + i11);
        this.f62320c.setPosition(i10);
        Charset charsetD = d(this.f62320c);
        if (!this.f62318a) {
            g(this.f62320c, charsetD);
        }
        f(this.f62320c, arrayList3, arrayList4, charsetD);
        ArrayList arrayList5 = (outputOptions.f62167a == -9223372036854775807L || !outputOptions.f62168b) ? null : new ArrayList();
        int i12 = 0;
        while (i12 < arrayList3.size()) {
            List list = (List) arrayList3.get(i12);
            if (list.isEmpty() && i12 != 0) {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
            } else {
                if (i12 == arrayList3.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList4.get(i12)).longValue();
                long jLongValue2 = ((Long) arrayList4.get(i12 + 1)).longValue() - ((Long) arrayList4.get(i12)).longValue();
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                long j10 = outputOptions.f62167a;
                if (j10 == -9223372036854775807L || jLongValue >= j10) {
                    hVar.accept(new d(list, jLongValue, jLongValue2));
                } else if (arrayList5 != null) {
                    arrayList5.add(new d(list, jLongValue, jLongValue2));
                }
            }
            i12++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        }
        if (arrayList5 != null) {
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                hVar.accept((d) it.next());
            }
        }
    }
}

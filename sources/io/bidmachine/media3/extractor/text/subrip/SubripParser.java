package io.bidmachine.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v8.d;

/* JADX INFO: loaded from: classes9.dex */
public final class SubripParser implements SubtitleParser {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f62324d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f62325e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f62326a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f62327b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f62328c = new v();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private io.bidmachine.media3.common.text.Cue a(android.text.Spanned r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.subrip.SubripParser.a(android.text.Spanned, java.lang.String):io.bidmachine.media3.common.text.Cue");
    }

    private Charset b(v vVar) {
        Charset utfCharsetFromBom = vVar.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    private static long c(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    private String d(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f62325e.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @VisibleForTesting(otherwise = 2)
    public static float getFractionalPositionForAnchorType(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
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

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, h hVar) {
        String str;
        h hVar2;
        String line;
        String str2;
        String str3;
        h hVar3;
        h hVar4 = hVar;
        String str4 = "SubripParser";
        this.f62328c.reset(bArr, i10 + i11);
        this.f62328c.setPosition(i10);
        Charset charsetB = b(this.f62328c);
        ArrayList arrayList = (outputOptions.f62167a == -9223372036854775807L || !outputOptions.f62168b) ? null : new ArrayList();
        while (true) {
            String line2 = this.f62328c.readLine(charsetB);
            if (line2 == null) {
                break;
            }
            if (line2.length() != 0) {
                try {
                    Integer.parseInt(line2);
                    line = this.f62328c.readLine(charsetB);
                } catch (NumberFormatException unused) {
                    str = str4;
                    hVar2 = hVar4;
                    Log.w(str, "Skipping invalid index: " + line2);
                }
                if (line == null) {
                    Log.w(str4, "Unexpected end");
                    break;
                }
                Matcher matcher = f62324d.matcher(line);
                if (matcher.matches()) {
                    long jC = c(matcher, 1);
                    long jC2 = c(matcher, 6);
                    int i12 = 0;
                    this.f62326a.setLength(0);
                    this.f62327b.clear();
                    String line3 = this.f62328c.readLine(charsetB);
                    while (!TextUtils.isEmpty(line3)) {
                        if (this.f62326a.length() > 0) {
                            this.f62326a.append("<br>");
                        }
                        this.f62326a.append(d(line3, this.f62327b));
                        line3 = this.f62328c.readLine(charsetB);
                    }
                    Spanned spannedFromHtml = Html.fromHtml(this.f62326a.toString());
                    while (true) {
                        if (i12 >= this.f62327b.size()) {
                            str2 = str4;
                            str3 = null;
                            break;
                        } else {
                            str3 = (String) this.f62327b.get(i12);
                            if (str3.matches("\\{\\\\an[1-9]\\}")) {
                                str2 = str4;
                                break;
                            }
                            i12++;
                        }
                    }
                    long j10 = outputOptions.f62167a;
                    if (j10 == -9223372036854775807L || jC >= j10) {
                        hVar3 = hVar;
                        hVar3.accept(new d(ImmutableList.of(a(spannedFromHtml, str3)), jC, jC2 - jC));
                    } else {
                        if (arrayList != null) {
                            arrayList.add(new d(ImmutableList.of(a(spannedFromHtml, str3)), jC, jC2 - jC));
                        }
                        hVar3 = hVar;
                    }
                    hVar4 = hVar3;
                    str4 = str2;
                } else {
                    String str5 = str4;
                    hVar2 = hVar4;
                    str = str5;
                    Log.w(str, "Skipping invalid timing: " + line);
                    hVar4 = hVar2;
                    str4 = str;
                }
            }
        }
        h hVar5 = hVar4;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hVar5.accept((d) it.next());
            }
        }
    }
}

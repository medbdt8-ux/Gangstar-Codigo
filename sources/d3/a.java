package d3;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f54222q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f54223r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final StringBuilder f54224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f54225p;

    public a() {
        super("SubripDecoder");
        this.f54224o = new StringBuilder();
        this.f54225p = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private z2.b u(android.text.Spanned r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.a.u(android.text.Spanned, java.lang.String):z2.b");
    }

    static float v(int i10) {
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

    private static long w(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    private String x(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f54223r.matcher(strTrim);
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

    @Override // z2.h
    protected i t(byte[] bArr, int i10, boolean z10) {
        String str;
        ArrayList arrayList = new ArrayList();
        m mVar = new m();
        q qVar = new q(bArr, i10);
        while (true) {
            String line = qVar.readLine();
            int i11 = 0;
            if (line == null) {
                break;
            }
            if (line.length() != 0) {
                try {
                    Integer.parseInt(line);
                    String line2 = qVar.readLine();
                    if (line2 == null) {
                        Log.w("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f54222q.matcher(line2);
                    if (matcher.matches()) {
                        mVar.add(w(matcher, 1));
                        mVar.add(w(matcher, 6));
                        this.f54224o.setLength(0);
                        this.f54225p.clear();
                        for (String line3 = qVar.readLine(); !TextUtils.isEmpty(line3); line3 = qVar.readLine()) {
                            if (this.f54224o.length() > 0) {
                                this.f54224o.append("<br>");
                            }
                            this.f54224o.append(x(line3, this.f54225p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f54224o.toString());
                        while (true) {
                            if (i11 >= this.f54225p.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f54225p.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        arrayList.add(u(spannedFromHtml, str));
                        arrayList.add(z2.b.f83460s);
                    } else {
                        Log.w("SubripDecoder", "Skipping invalid timing: " + line2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w("SubripDecoder", "Skipping invalid index: " + line);
                }
            }
        }
        return new b((z2.b[]) arrayList.toArray(new z2.b[0]), mVar.toArray());
    }
}

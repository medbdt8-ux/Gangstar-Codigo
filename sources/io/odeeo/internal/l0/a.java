package io.odeeo.internal.l0;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import io.odeeo.internal.f0.e;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.q;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f72965q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f72966r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final StringBuilder f72967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<String> f72968p;

    public a() {
        super("SubripDecoder");
        this.f72967o = new StringBuilder();
        this.f72968p = new ArrayList<>();
    }

    public static float b(int i10) {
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

    @Override // io.odeeo.internal.f0.e
    public f a(byte[] bArr, int i10, boolean z10) {
        String str;
        ArrayList arrayList = new ArrayList();
        q qVar = new q();
        x xVar = new x(bArr, i10);
        while (true) {
            String line = xVar.readLine();
            int i11 = 0;
            if (line == null) {
                break;
            }
            if (line.length() != 0) {
                try {
                    Integer.parseInt(line);
                    String line2 = xVar.readLine();
                    if (line2 == null) {
                        p.w("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f72965q.matcher(line2);
                    if (matcher.matches()) {
                        qVar.add(a(matcher, 1));
                        qVar.add(a(matcher, 6));
                        this.f72967o.setLength(0);
                        this.f72968p.clear();
                        for (String line3 = xVar.readLine(); !TextUtils.isEmpty(line3); line3 = xVar.readLine()) {
                            if (this.f72967o.length() > 0) {
                                this.f72967o.append("<br>");
                            }
                            this.f72967o.append(a(line3, this.f72968p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f72967o.toString());
                        while (true) {
                            if (i11 >= this.f72968p.size()) {
                                str = null;
                                break;
                            }
                            str = this.f72968p.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        arrayList.add(a(spannedFromHtml, str));
                        arrayList.add(io.odeeo.internal.f0.a.f71875r);
                    } else {
                        p.w("SubripDecoder", "Skipping invalid timing: " + line2);
                    }
                } catch (NumberFormatException unused) {
                    p.w("SubripDecoder", "Skipping invalid index: " + line);
                }
            }
        }
        return new b((io.odeeo.internal.f0.a[]) arrayList.toArray(new io.odeeo.internal.f0.a[0]), qVar.toArray());
    }

    public final String a(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f72966r.matcher(strTrim);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.odeeo.internal.f0.a a(android.text.Spanned r17, @androidx.annotation.Nullable java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l0.a.a(android.text.Spanned, java.lang.String):io.odeeo.internal.f0.a");
    }

    public static long a(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) io.odeeo.internal.s0.a.checkNotNull(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }
}

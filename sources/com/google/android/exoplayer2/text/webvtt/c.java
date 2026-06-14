package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f24194c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f24195d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f24196a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f24197b = new StringBuilder();

    private void a(d dVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f24194c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                dVar.setTargetVoice((String) Assertions.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrSplit = Util.split(str, "\\.");
        String str2 = strArrSplit[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            dVar.setTargetTagName(str2.substring(0, iIndexOf2));
            dVar.setTargetId(str2.substring(iIndexOf2 + 1));
        } else {
            dVar.setTargetTagName(str2);
        }
        if (strArrSplit.length > 1) {
            dVar.setTargetClasses((String[]) Util.nullSafeArrayCopyOfRange(strArrSplit, 1, strArrSplit.length));
        }
    }

    private static boolean b(q qVar) {
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        byte[] data = qVar.getData();
        if (position + 2 > iLimit) {
            return false;
        }
        int i10 = position + 1;
        if (data[position] != 47) {
            return false;
        }
        int i11 = position + 2;
        if (data[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iLimit) {
                qVar.skipBytes(iLimit - qVar.getPosition());
                return true;
            }
            if (((char) data[i11]) == '*' && ((char) data[i12]) == '/') {
                i11 += 2;
                iLimit = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(q qVar) {
        char cJ = j(qVar, qVar.getPosition());
        if (cJ != '\t' && cJ != '\n' && cJ != '\f' && cJ != '\r' && cJ != ' ') {
            return false;
        }
        qVar.skipBytes(1);
        return true;
    }

    private static void d(String str, d dVar) {
        Matcher matcher = f24195d.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            Log.w("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) Assertions.checkNotNull(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                dVar.setFontSizeUnit(3);
                break;
            case "em":
                dVar.setFontSizeUnit(2);
                break;
            case "px":
                dVar.setFontSizeUnit(1);
                break;
            default:
                throw new IllegalStateException();
        }
        dVar.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
    }

    private static String e(q qVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        while (position < iLimit && !z10) {
            char c10 = (char) qVar.getData()[position];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                position++;
                sb2.append(c10);
            }
        }
        qVar.skipBytes(position - qVar.getPosition());
        return sb2.toString();
    }

    static String f(q qVar, StringBuilder sb2) {
        m(qVar);
        if (qVar.bytesLeft() == 0) {
            return null;
        }
        String strE = e(qVar, sb2);
        if (!"".equals(strE)) {
            return strE;
        }
        return "" + ((char) qVar.readUnsignedByte());
    }

    private static String g(q qVar, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int position = qVar.getPosition();
            String strF = f(qVar, sb2);
            if (strF == null) {
                return null;
            }
            if ("}".equals(strF) || ";".equals(strF)) {
                qVar.setPosition(position);
                z10 = true;
            } else {
                sb3.append(strF);
            }
        }
        return sb3.toString();
    }

    private static String h(q qVar, StringBuilder sb2) {
        m(qVar);
        if (qVar.bytesLeft() < 5 || !"::cue".equals(qVar.readString(5))) {
            return null;
        }
        int position = qVar.getPosition();
        String strF = f(qVar, sb2);
        if (strF == null) {
            return null;
        }
        if ("{".equals(strF)) {
            qVar.setPosition(position);
            return "";
        }
        String strK = "(".equals(strF) ? k(qVar) : null;
        if (")".equals(f(qVar, sb2))) {
            return strK;
        }
        return null;
    }

    private static void i(q qVar, d dVar, StringBuilder sb2) {
        m(qVar);
        String strE = e(qVar, sb2);
        if (!"".equals(strE) && CertificateUtil.DELIMITER.equals(f(qVar, sb2))) {
            m(qVar);
            String strG = g(qVar, sb2);
            if (strG == null || "".equals(strG)) {
                return;
            }
            int position = qVar.getPosition();
            String strF = f(qVar, sb2);
            if (!";".equals(strF)) {
                if (!"}".equals(strF)) {
                    return;
                } else {
                    qVar.setPosition(position);
                }
            }
            if ("color".equals(strE)) {
                dVar.setFontColor(ColorParser.parseCssColor(strG));
                return;
            }
            if ("background-color".equals(strE)) {
                dVar.setBackgroundColor(ColorParser.parseCssColor(strG));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strE)) {
                if ("over".equals(strG)) {
                    dVar.setRubyPosition(1);
                    return;
                } else {
                    if ("under".equals(strG)) {
                        dVar.setRubyPosition(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strE)) {
                if (!TtmlNode.COMBINE_ALL.equals(strG) && !strG.startsWith("digits")) {
                    z10 = false;
                }
                dVar.setCombineUpright(z10);
                return;
            }
            if ("text-decoration".equals(strE)) {
                if ("underline".equals(strG)) {
                    dVar.setUnderline(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strE)) {
                dVar.setFontFamily(strG);
                return;
            }
            if ("font-weight".equals(strE)) {
                if ("bold".equals(strG)) {
                    dVar.setBold(true);
                }
            } else if ("font-style".equals(strE)) {
                if ("italic".equals(strG)) {
                    dVar.setItalic(true);
                }
            } else if ("font-size".equals(strE)) {
                d(strG, dVar);
            }
        }
    }

    private static char j(q qVar, int i10) {
        return (char) qVar.getData()[i10];
    }

    private static String k(q qVar) {
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        boolean z10 = false;
        while (position < iLimit && !z10) {
            int i10 = position + 1;
            z10 = ((char) qVar.getData()[position]) == ')';
            position = i10;
        }
        return qVar.readString((position - 1) - qVar.getPosition()).trim();
    }

    static void l(q qVar) {
        while (!TextUtils.isEmpty(qVar.readLine())) {
        }
    }

    static void m(q qVar) {
        while (true) {
            for (boolean z10 = true; qVar.bytesLeft() > 0 && z10; z10 = false) {
                if (c(qVar) || b(qVar)) {
                    break;
                }
            }
            return;
        }
    }

    public List<d> parseBlock(q qVar) {
        this.f24197b.setLength(0);
        int position = qVar.getPosition();
        l(qVar);
        this.f24196a.reset(qVar.getData(), qVar.getPosition());
        this.f24196a.setPosition(position);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strH = h(this.f24196a, this.f24197b);
            if (strH == null) {
                return arrayList;
            }
            if (!"{".equals(f(this.f24196a, this.f24197b))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, strH);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int position2 = this.f24196a.getPosition();
                String strF = f(this.f24196a, this.f24197b);
                boolean z11 = strF == null || "}".equals(strF);
                if (!z11) {
                    this.f24196a.setPosition(position2);
                    i(this.f24196a, dVar, this.f24197b);
                }
                str = strF;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }
}

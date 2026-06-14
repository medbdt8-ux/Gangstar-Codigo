package io.bidmachine.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.base.Ascii;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.ColorParser;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f62426c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f62427d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f62428a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f62429b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f62426c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.setTargetVoice((String) Assertions.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrSplit = Util.split(str, "\\.");
        String str2 = strArrSplit[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.setTargetTagName(str2.substring(0, iIndexOf2));
            cVar.setTargetId(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.setTargetTagName(str2);
        }
        if (strArrSplit.length > 1) {
            cVar.setTargetClasses((String[]) Util.nullSafeArrayCopyOfRange(strArrSplit, 1, strArrSplit.length));
        }
    }

    private static boolean b(v vVar) {
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        byte[] data = vVar.getData();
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
                vVar.skipBytes(iLimit - vVar.getPosition());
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

    private static boolean c(v vVar) {
        char cJ = j(vVar, vVar.getPosition());
        if (cJ != '\t' && cJ != '\n' && cJ != '\f' && cJ != '\r' && cJ != ' ') {
            return false;
        }
        vVar.skipBytes(1);
        return true;
    }

    private static void d(String str, c cVar) {
        Matcher matcher = f62427d.matcher(Ascii.toLowerCase(str));
        if (!matcher.matches()) {
            Log.w("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) Assertions.checkNotNull(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                cVar.setFontSizeUnit(3);
                break;
            case "em":
                cVar.setFontSizeUnit(2);
                break;
            case "px":
                cVar.setFontSizeUnit(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
    }

    private static String e(v vVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        while (position < iLimit && !z10) {
            char c10 = (char) vVar.getData()[position];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                position++;
                sb2.append(c10);
            }
        }
        vVar.skipBytes(position - vVar.getPosition());
        return sb2.toString();
    }

    static String f(v vVar, StringBuilder sb2) {
        m(vVar);
        if (vVar.bytesLeft() == 0) {
            return null;
        }
        String strE = e(vVar, sb2);
        if (!"".equals(strE)) {
            return strE;
        }
        return "" + ((char) vVar.readUnsignedByte());
    }

    private static String g(v vVar, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int position = vVar.getPosition();
            String strF = f(vVar, sb2);
            if (strF == null) {
                return null;
            }
            if ("}".equals(strF) || ";".equals(strF)) {
                vVar.setPosition(position);
                z10 = true;
            } else {
                sb3.append(strF);
            }
        }
        return sb3.toString();
    }

    private static String h(v vVar, StringBuilder sb2) {
        m(vVar);
        if (vVar.bytesLeft() < 5 || !"::cue".equals(vVar.readString(5))) {
            return null;
        }
        int position = vVar.getPosition();
        String strF = f(vVar, sb2);
        if (strF == null) {
            return null;
        }
        if ("{".equals(strF)) {
            vVar.setPosition(position);
            return "";
        }
        String strK = "(".equals(strF) ? k(vVar) : null;
        if (")".equals(f(vVar, sb2))) {
            return strK;
        }
        return null;
    }

    private static void i(v vVar, c cVar, StringBuilder sb2) {
        m(vVar);
        String strE = e(vVar, sb2);
        if (!"".equals(strE) && CertificateUtil.DELIMITER.equals(f(vVar, sb2))) {
            m(vVar);
            String strG = g(vVar, sb2);
            if (strG == null || "".equals(strG)) {
                return;
            }
            int position = vVar.getPosition();
            String strF = f(vVar, sb2);
            if (!";".equals(strF)) {
                if (!"}".equals(strF)) {
                    return;
                } else {
                    vVar.setPosition(position);
                }
            }
            if ("color".equals(strE)) {
                cVar.setFontColor(ColorParser.parseCssColor(strG));
                return;
            }
            if ("background-color".equals(strE)) {
                cVar.setBackgroundColor(ColorParser.parseCssColor(strG));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strE)) {
                if ("over".equals(strG)) {
                    cVar.setRubyPosition(1);
                    return;
                } else {
                    if ("under".equals(strG)) {
                        cVar.setRubyPosition(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strE)) {
                if (!TtmlNode.COMBINE_ALL.equals(strG) && !strG.startsWith("digits")) {
                    z10 = false;
                }
                cVar.setCombineUpright(z10);
                return;
            }
            if ("text-decoration".equals(strE)) {
                if ("underline".equals(strG)) {
                    cVar.setUnderline(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strE)) {
                cVar.setFontFamily(strG);
                return;
            }
            if ("font-weight".equals(strE)) {
                if ("bold".equals(strG)) {
                    cVar.setBold(true);
                }
            } else if ("font-style".equals(strE)) {
                if ("italic".equals(strG)) {
                    cVar.setItalic(true);
                }
            } else if ("font-size".equals(strE)) {
                d(strG, cVar);
            }
        }
    }

    private static char j(v vVar, int i10) {
        return (char) vVar.getData()[i10];
    }

    private static String k(v vVar) {
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        boolean z10 = false;
        while (position < iLimit && !z10) {
            int i10 = position + 1;
            z10 = ((char) vVar.getData()[position]) == ')';
            position = i10;
        }
        return vVar.readString((position - 1) - vVar.getPosition()).trim();
    }

    static void l(v vVar) {
        while (!TextUtils.isEmpty(vVar.readLine())) {
        }
    }

    static void m(v vVar) {
        while (true) {
            for (boolean z10 = true; vVar.bytesLeft() > 0 && z10; z10 = false) {
                if (c(vVar) || b(vVar)) {
                    break;
                }
            }
            return;
        }
    }

    public List<c> parseBlock(v vVar) {
        this.f62429b.setLength(0);
        int position = vVar.getPosition();
        l(vVar);
        this.f62428a.reset(vVar.getData(), vVar.getPosition());
        this.f62428a.setPosition(position);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strH = h(this.f62428a, this.f62429b);
            if (strH == null) {
                return arrayList;
            }
            if (!"{".equals(f(this.f62428a, this.f62429b))) {
                return arrayList;
            }
            c cVar = new c();
            a(cVar, strH);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int position2 = this.f62428a.getPosition();
                String strF = f(this.f62428a, this.f62429b);
                boolean z11 = strF == null || "}".equals(strF);
                if (!z11) {
                    this.f62428a.setPosition(position2);
                    i(this.f62428a, cVar, this.f62429b);
                }
                str = strF;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
    }
}

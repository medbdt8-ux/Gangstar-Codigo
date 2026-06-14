package com.google.android.exoplayer2.text.ssa;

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
import com.google.android.exoplayer2.text.ssa.SsaStyle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z2.b;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f24087t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f24088o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SsaDialogueFormat f24089p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f24090q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f24091r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f24092s;

    public a() {
        this(null);
    }

    private void A(q qVar) {
        while (true) {
            String line = qVar.readLine();
            if (line == null) {
                return;
            }
            if (qVar.bytesLeft() != 0 && qVar.peekUnsignedByte() == 91) {
                return;
            }
            String[] strArrSplit = line.split(CertificateUtil.DELIMITER);
            if (strArrSplit.length == 2) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.f24091r = Float.parseFloat(strArrSplit[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.f24092s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map B(q qVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatFromFormatLine = null;
        while (true) {
            String line = qVar.readLine();
            if (line == null || (qVar.bytesLeft() != 0 && qVar.peekUnsignedByte() == 91)) {
                break;
            }
            if (line.startsWith("Format:")) {
                formatFromFormatLine = SsaStyle.Format.fromFormatLine(line);
            } else if (line.startsWith("Style:")) {
                if (formatFromFormatLine == null) {
                    Log.w("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + line);
                } else {
                    SsaStyle ssaStyleFromStyleLine = SsaStyle.fromStyleLine(line, formatFromFormatLine);
                    if (ssaStyleFromStyleLine != null) {
                        linkedHashMap.put(ssaStyleFromStyleLine.f24060a, ssaStyleFromStyleLine);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long C(String str) {
        Matcher matcher = f24087t.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) Util.castNonNull(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.castNonNull(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.castNonNull(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.castNonNull(matcher.group(4))) * WorkRequest.MIN_BACKOFF_MILLIS);
        }
        return -9223372036854775807L;
    }

    private static int D(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                Log.w("SsaDecoder", "Unknown alignment: " + i10);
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

    private static int E(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                Log.w("SsaDecoder", "Unknown alignment: " + i10);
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

    private static Layout.Alignment F(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                Log.w("SsaDecoder", "Unknown alignment: " + i10);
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

    private static int u(long j10, List list, List list2) {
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

    private static float v(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static z2.b w(String str, SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        b.C1140b text = new b.C1140b().setText(spannableString);
        if (ssaStyle != null) {
            if (ssaStyle.f24062c != null) {
                spannableString.setSpan(new ForegroundColorSpan(ssaStyle.f24062c.intValue()), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f24069j == 3 && ssaStyle.f24063d != null) {
                spannableString.setSpan(new BackgroundColorSpan(ssaStyle.f24063d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = ssaStyle.f24064e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                text.setTextSize(f12 / f11, 1);
            }
            boolean z10 = ssaStyle.f24065f;
            if (z10 && ssaStyle.f24066g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f24066g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f24067h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f24068i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = overrides.f24085a;
        if (i10 == -1) {
            i10 = ssaStyle != null ? ssaStyle.f24061b : -1;
        }
        text.setTextAlignment(F(i10)).setPositionAnchor(E(i10)).setLineAnchor(D(i10));
        PointF pointF = overrides.f24086b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            text.setPosition(v(text.getPositionAnchor()));
            text.setLine(v(text.getLineAnchor()), 0);
        } else {
            text.setPosition(pointF.x / f10);
            text.setLine(overrides.f24086b.y / f11, 0);
        }
        return text.build();
    }

    private void x(String str, SsaDialogueFormat ssaDialogueFormat, List list, List list2) {
        int i10;
        Assertions.checkArgument(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", ssaDialogueFormat.f24059e);
        if (strArrSplit.length != ssaDialogueFormat.f24059e) {
            Log.w("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jC = C(strArrSplit[ssaDialogueFormat.f24055a]);
        if (jC == -9223372036854775807L) {
            Log.w("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long jC2 = C(strArrSplit[ssaDialogueFormat.f24056b]);
        if (jC2 == -9223372036854775807L) {
            Log.w("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f24090q;
        SsaStyle ssaStyle = (map == null || (i10 = ssaDialogueFormat.f24057c) == -1) ? null : (SsaStyle) map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[ssaDialogueFormat.f24058d];
        z2.b bVarW = w(SsaStyle.Overrides.stripStyleOverrides(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.parseFromDialogue(str2), this.f24091r, this.f24092s);
        int iU = u(jC2, list2, list);
        for (int iU2 = u(jC, list2, list); iU2 < iU; iU2++) {
            ((List) list.get(iU2)).add(bVarW);
        }
    }

    private void y(q qVar, List list, List list2) {
        SsaDialogueFormat ssaDialogueFormatFromFormatLine = this.f24088o ? this.f24089p : null;
        while (true) {
            String line = qVar.readLine();
            if (line == null) {
                return;
            }
            if (line.startsWith("Format:")) {
                ssaDialogueFormatFromFormatLine = SsaDialogueFormat.fromFormatLine(line);
            } else if (line.startsWith("Dialogue:")) {
                if (ssaDialogueFormatFromFormatLine == null) {
                    Log.w("SsaDecoder", "Skipping dialogue line before complete format: " + line);
                } else {
                    x(line, ssaDialogueFormatFromFormatLine, list, list2);
                }
            }
        }
    }

    private void z(q qVar) {
        while (true) {
            String line = qVar.readLine();
            if (line == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(line)) {
                A(qVar);
            } else if ("[V4+ Styles]".equalsIgnoreCase(line)) {
                this.f24090q = B(qVar);
            } else if ("[V4 Styles]".equalsIgnoreCase(line)) {
                Log.i("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(line)) {
                return;
            }
        }
    }

    @Override // z2.h
    protected i t(byte[] bArr, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        q qVar = new q(bArr, i10);
        if (!this.f24088o) {
            z(qVar);
        }
        y(qVar, arrayList, arrayList2);
        return new b(arrayList, arrayList2);
    }

    public a(@Nullable List<byte[]> list) {
        super("SsaDecoder");
        this.f24091r = -3.4028235E38f;
        this.f24092s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f24088o = false;
            this.f24089p = null;
            return;
        }
        this.f24088o = true;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(list.get(0));
        Assertions.checkArgument(strFromUtf8Bytes.startsWith("Format:"));
        this.f24089p = (SsaDialogueFormat) Assertions.checkNotNull(SsaDialogueFormat.fromFormatLine(strFromUtf8Bytes));
        z(new q(list.get(1)));
    }
}

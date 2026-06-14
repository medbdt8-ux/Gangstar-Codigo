package io.bidmachine.media3.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class f implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f63211a;

    public f(Resources resources) {
        this.f63211a = (Resources) Assertions.checkNotNull(resources);
    }

    private String a(Format format) {
        int i10 = format.E;
        return (i10 == -1 || i10 < 1) ? "" : i10 != 1 ? i10 != 2 ? (i10 == 6 || i10 == 7) ? this.f63211a.getString(R$string.B) : i10 != 8 ? this.f63211a.getString(R$string.A) : this.f63211a.getString(R$string.C) : this.f63211a.getString(R$string.f63052z) : this.f63211a.getString(R$string.f63043q);
    }

    private String b(Format format) {
        int i10 = format.f57304j;
        return i10 == -1 ? "" : this.f63211a.getString(R$string.f63042p, Float.valueOf(i10 / 1000000.0f));
    }

    private String c(Format format) {
        return TextUtils.isEmpty(format.f57296b) ? "" : format.f57296b;
    }

    private String d(Format format) {
        String strI = i(e(format), g(format));
        return TextUtils.isEmpty(strI) ? c(format) : strI;
    }

    private String e(Format format) {
        String str = format.f57298d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale defaultDisplayLocale = Util.getDefaultDisplayLocale();
        String displayName = localeForLanguageTag.getDisplayName(defaultDisplayLocale);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(defaultDisplayLocale) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String f(Format format) {
        int i10 = format.f57316v;
        int i11 = format.f57317w;
        return (i10 == -1 || i11 == -1) ? "" : this.f63211a.getString(R$string.f63044r, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String g(Format format) {
        String string = (format.f57300f & 2) != 0 ? this.f63211a.getString(R$string.f63045s) : "";
        if ((format.f57300f & 4) != 0) {
            string = i(string, this.f63211a.getString(R$string.f63048v));
        }
        if ((format.f57300f & 8) != 0) {
            string = i(string, this.f63211a.getString(R$string.f63047u));
        }
        return (format.f57300f & 1088) != 0 ? i(string, this.f63211a.getString(R$string.f63046t)) : string;
    }

    private static int h(Format format) {
        int trackType = MimeTypes.getTrackType(format.f57309o);
        if (trackType != -1) {
            return trackType;
        }
        if (MimeTypes.getVideoMediaMimeType(format.f57305k) != null) {
            return 2;
        }
        if (MimeTypes.getAudioMediaMimeType(format.f57305k) != null) {
            return 1;
        }
        if (format.f57316v == -1 && format.f57317w == -1) {
            return (format.E == -1 && format.F == -1) ? -1 : 1;
        }
        return 2;
    }

    private String i(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f63211a.getString(R$string.f63041o, string, str);
            }
        }
        return string;
    }

    @Override // io.bidmachine.media3.ui.v0
    public String getTrackName(Format format) {
        int iH = h(format);
        String strI = iH == 2 ? i(g(format), f(format), b(format)) : iH == 1 ? i(d(format), a(format), b(format)) : d(format);
        if (strI.length() != 0) {
            return strI;
        }
        String str = format.f57298d;
        return (str == null || str.trim().isEmpty()) ? this.f63211a.getString(R$string.D) : this.f63211a.getString(R$string.E, str);
    }
}

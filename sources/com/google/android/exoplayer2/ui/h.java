package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class h implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f24754a;

    public h(Resources resources) {
        this.f24754a = (Resources) Assertions.checkNotNull(resources);
    }

    private String a(Format format) {
        int i10 = format.f21111z;
        return (i10 == -1 || i10 < 1) ? "" : i10 != 1 ? i10 != 2 ? (i10 == 6 || i10 == 7) ? this.f24754a.getString(R$string.B) : i10 != 8 ? this.f24754a.getString(R$string.A) : this.f24754a.getString(R$string.C) : this.f24754a.getString(R$string.f24595z) : this.f24754a.getString(R$string.f24586q);
    }

    private String b(Format format) {
        int i10 = format.f21094i;
        return i10 == -1 ? "" : this.f24754a.getString(R$string.f24585p, Float.valueOf(i10 / 1000000.0f));
    }

    private String c(Format format) {
        return TextUtils.isEmpty(format.f21088b) ? "" : format.f21088b;
    }

    private String d(Format format) {
        String strI = i(e(format), g(format));
        return TextUtils.isEmpty(strI) ? c(format) : strI;
    }

    private String e(Format format) {
        String str = format.f21089c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Util.f25287a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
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
        int i10 = format.f21103r;
        int i11 = format.f21104s;
        return (i10 == -1 || i11 == -1) ? "" : this.f24754a.getString(R$string.f24587r, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String g(Format format) {
        String string = (format.f21091f & 2) != 0 ? this.f24754a.getString(R$string.f24588s) : "";
        if ((format.f21091f & 4) != 0) {
            string = i(string, this.f24754a.getString(R$string.f24591v));
        }
        if ((format.f21091f & 8) != 0) {
            string = i(string, this.f24754a.getString(R$string.f24590u));
        }
        return (format.f21091f & 1088) != 0 ? i(string, this.f24754a.getString(R$string.f24589t)) : string;
    }

    private static int h(Format format) {
        int trackType = MimeTypes.getTrackType(format.f21098m);
        if (trackType != -1) {
            return trackType;
        }
        if (MimeTypes.getVideoMediaMimeType(format.f21095j) != null) {
            return 2;
        }
        if (MimeTypes.getAudioMediaMimeType(format.f21095j) != null) {
            return 1;
        }
        if (format.f21103r == -1 && format.f21104s == -1) {
            return (format.f21111z == -1 && format.A == -1) ? -1 : 1;
        }
        return 2;
    }

    private String i(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f24754a.getString(R$string.f24584o, string, str);
            }
        }
        return string;
    }

    @Override // com.google.android.exoplayer2.ui.n0
    public String getTrackName(Format format) {
        int iH = h(format);
        String strI = iH == 2 ? i(g(format), f(format), b(format)) : iH == 1 ? i(d(format), a(format), b(format)) : d(format);
        return strI.length() == 0 ? this.f24754a.getString(R$string.D) : strI;
    }
}

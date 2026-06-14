package com.mbridge.msdk.mbsignalcommon.windvane;

import androidx.media3.common.MimeTypes;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes7.dex */
public enum d {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", MimeTypes.IMAGE_JPEG),
    JPEG("jpep", MimeTypes.IMAGE_JPEG),
    PNG("png", MimeTypes.IMAGE_PNG),
    WEBP("webp", MimeTypes.IMAGE_WEBP),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML(TJAdUnitConstants.String.HTML, "text/html");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43689b;

    d(String str, String str2) {
        this.f43688a = str;
        this.f43689b = str2;
    }

    public String d() {
        return this.f43689b;
    }

    public String g() {
        return this.f43688a;
    }
}

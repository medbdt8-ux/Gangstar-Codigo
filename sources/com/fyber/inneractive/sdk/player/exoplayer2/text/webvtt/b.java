package com.fyber.inneractive.sdk.player.exoplayer2.text.webvtt;

import com.facebook.internal.security.CertificateUtil;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f17855a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f17856b = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");

    public static long a(String str) {
        String[] strArrSplit = str.split("\\.", 2);
        long j10 = 0;
        for (String str2 : strArrSplit[0].split(CertificateUtil.DELIMITER)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        return (Long.parseLong(strArrSplit[1]) + (j10 * 1000)) * 1000;
    }
}

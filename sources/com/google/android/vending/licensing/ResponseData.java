package com.google.android.vending.licensing;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class ResponseData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25943g;

    public static ResponseData parse(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(58);
        strSubstring = "";
        if (-1 != iIndexOf) {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = iIndexOf < str.length() ? str.substring(iIndexOf + 1) : "";
            str = strSubstring2;
        }
        String[] strArrSplit = TextUtils.split(str, Pattern.quote("|"));
        if (strArrSplit.length < 6) {
            throw new IllegalArgumentException("Wrong number of fields.");
        }
        ResponseData responseData = new ResponseData();
        responseData.f25943g = strSubstring;
        responseData.f25937a = Integer.parseInt(strArrSplit[0]);
        responseData.f25938b = Integer.parseInt(strArrSplit[1]);
        responseData.f25939c = strArrSplit[2];
        responseData.f25940d = strArrSplit[3];
        responseData.f25941e = strArrSplit[4];
        responseData.f25942f = Long.parseLong(strArrSplit[5]);
        return responseData;
    }

    public String toString() {
        return TextUtils.join("|", new Object[]{Integer.valueOf(this.f25937a), Integer.valueOf(this.f25938b), this.f25939c, this.f25940d, this.f25941e, Long.valueOf(this.f25942f)});
    }
}

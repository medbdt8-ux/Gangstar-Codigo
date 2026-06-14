package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3598m5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37722d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f37723e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f37724f = "C38FB23A402222A0C17D34A92F971D1F";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f37725g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f37726h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f37727i = 32;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C3598m5 f37728j = new C3598m5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37729a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f37730b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f37731c = "";

    private String a(String str, int i10) {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(str.charAt(random.nextInt(str.length())));
        }
        return sb2.toString();
    }

    public static C3598m5 b() {
        return f37728j;
    }

    public String c() {
        if (TextUtils.isEmpty(this.f37729a)) {
            this.f37729a = f37724f;
        }
        return this.f37729a;
    }

    public synchronized String d() {
        try {
            if (TextUtils.isEmpty(this.f37730b)) {
                this.f37730b = a(f37726h, 32);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f37730b;
    }

    public String a() throws JSONException {
        if (TextUtils.isEmpty(this.f37731c)) {
            try {
                this.f37731c = C3399aa.a(d(), f37725g);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                String str = "Session key encryption exception: " + e10.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f37731c;
    }
}

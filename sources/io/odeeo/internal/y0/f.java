package io.odeeo.internal.y0;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76377b;

    public f(String str, int i10) {
        this.f76376a = str;
        this.f76377b = i10;
    }

    public static f a(String str) {
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        char cCharAt = str.charAt(0);
        int i10 = 16;
        if (str.startsWith("0x") || str.startsWith("0X")) {
            str = str.substring(2);
        } else if (cCharAt == '#') {
            str = str.substring(1);
        } else if (cCharAt != '0' || str.length() <= 1) {
            i10 = 10;
        } else {
            str = str.substring(1);
            i10 = 8;
        }
        return new f(str, i10);
    }
}

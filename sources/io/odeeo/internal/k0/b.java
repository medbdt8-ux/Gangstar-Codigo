package io.odeeo.internal.k0;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72756e;

    public b(int i10, int i11, int i12, int i13, int i14) {
        this.f72752a = i10;
        this.f72753b = i11;
        this.f72754c = i12;
        this.f72755d = i13;
        this.f72756e = i14;
    }

    @Nullable
    public static b fromFormatLine(String str) {
        io.odeeo.internal.s0.a.checkArgument(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String lowerCase = io.odeeo.internal.v0.c.toLowerCase(strArrSplit[i14].trim());
            lowerCase.hashCode();
            switch (lowerCase) {
                case "end":
                    i11 = i14;
                    break;
                case "text":
                    i13 = i14;
                    break;
                case "start":
                    i10 = i14;
                    break;
                case "style":
                    i12 = i14;
                    break;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new b(i10, i11, i12, i13, strArrSplit.length);
    }
}

package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes5.dex */
final class SsaDialogueFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24059e;

    private SsaDialogueFormat(int i10, int i11, int i12, int i13, int i14) {
        this.f24055a = i10;
        this.f24056b = i11;
        this.f24057c = i12;
        this.f24058d = i13;
        this.f24059e = i14;
    }

    @Nullable
    public static SsaDialogueFormat fromFormatLine(String str) {
        Assertions.checkArgument(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String lowerCase = Ascii.toLowerCase(strArrSplit[i14].trim());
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
        return new SsaDialogueFormat(i10, i11, i12, i13, strArrSplit.length);
    }
}

package io.bidmachine.iab.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class MraidOrientationProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f56548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56549b;

    public MraidOrientationProperties(boolean z10, int i10) {
        this.f56548a = z10;
        this.f56549b = i10;
    }

    public static int forceOrientationFromString(String str) {
        int iIndexOf = Arrays.asList("portrait", "landscape", "none").indexOf(str);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        return 2;
    }

    public String forceOrientationString() {
        int i10 = this.f56549b;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "error" : "none" : "landscape" : "portrait";
    }

    public int obtainTargetActivityOrientation(@NonNull Context context) {
        int i10 = context.getResources().getConfiguration().orientation == 1 ? 1 : 0;
        int i11 = this.f56549b;
        if (i11 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return 0;
        }
        if (this.f56548a) {
            return -1;
        }
        return i10;
    }

    @NonNull
    public String toString() {
        return "MRAIDOrientationProperties{allowOrientationChange=" + this.f56548a + ", forceOrientation=" + forceOrientationString() + '}';
    }
}

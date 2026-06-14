package io.bidmachine.iab.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f56641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f56642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f56643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f56644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f56645e;

    public h(@NonNull Context context, @Nullable String[] strArr) {
        this(context, (List<String>) (strArr != null ? Arrays.asList(strArr) : null));
    }

    private boolean a(String str, List list) {
        return list != null && list.contains(str);
    }

    public boolean isCalendarFeatureAvailable() {
        return this.f56644d;
    }

    public boolean isInlineVideoFeatureAvailable() {
        return this.f56643c;
    }

    public boolean isSmsFeatureAvailable() {
        return this.f56641a;
    }

    public boolean isStorePictureFeatureAvailable() {
        return this.f56645e;
    }

    public boolean isTelFeatureAvailable() {
        return this.f56642b;
    }

    public h(@NonNull Context context, @Nullable List<String> list) {
        e7.o oVar = new e7.o(context);
        boolean z10 = false;
        this.f56641a = a("sms", list) && oVar.hasTelephony();
        if (a("tel", list) && oVar.hasTelephony()) {
            z10 = true;
        }
        this.f56642b = z10;
        this.f56643c = a("inlineVideo", list);
        this.f56644d = a("calendar", list);
        this.f56645e = a("storePicture", list);
    }
}

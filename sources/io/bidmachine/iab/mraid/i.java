package io.bidmachine.iab.mraid;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f56646a;

    i(h hVar) {
        this.f56646a = hVar;
    }

    boolean a(String str) {
        if (str == null) {
            return true;
        }
        if (str.startsWith("sms")) {
            return this.f56646a.isSmsFeatureAvailable();
        }
        if (str.startsWith("tel")) {
            return this.f56646a.isTelFeatureAvailable();
        }
        if (str.startsWith("calendar")) {
            return this.f56646a.isCalendarFeatureAvailable();
        }
        if (str.startsWith("storePicture")) {
            return this.f56646a.isStorePictureFeatureAvailable();
        }
        return true;
    }
}

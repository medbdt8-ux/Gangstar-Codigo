package io.bidmachine.iab.mraid;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class MraidNativeFeature {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f56547a = {"sms", "tel", "inlineVideo", "calendar", "storePicture"};

    private static ArrayList a(h hVar) {
        ArrayList arrayList = new ArrayList();
        if (hVar.isTelFeatureAvailable()) {
            arrayList.add("tel");
        }
        if (hVar.isSmsFeatureAvailable()) {
            arrayList.add("sms");
        }
        if (hVar.isInlineVideoFeatureAvailable()) {
            arrayList.add("inlineVideo");
        }
        if (hVar.isCalendarFeatureAvailable()) {
            arrayList.add("calendar");
        }
        if (hVar.isStorePictureFeatureAvailable()) {
            arrayList.add("storePicture");
        }
        return arrayList;
    }

    @NonNull
    public static String[] getSupportedFeatures(@NonNull Context context) {
        return (String[]) a(new h(context, f56547a)).toArray(new String[0]);
    }
}

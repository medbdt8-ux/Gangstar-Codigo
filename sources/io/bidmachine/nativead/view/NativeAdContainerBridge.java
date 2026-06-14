package io.bidmachine.nativead.view;

import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class NativeAdContainerBridge {
    public static void configureContainer(@NonNull m mVar, @NonNull ViewGroup viewGroup) {
        mVar.a(viewGroup);
    }

    public static void deConfigureContainer(@NonNull m mVar) {
        mVar.b();
    }
}

package io.bidmachine.rendering.ad.fullscreen;

import android.os.Bundle;
import io.bidmachine.rendering.internal.a;
import io.bidmachine.util.UiUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class FullScreenActivity extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FullScreenAd f63551a;

    private final void e() {
        UiUtilsKt.finishActivityWithoutAnimationSafely(this);
        FullScreenAd fullScreenAd = this.f63551a;
        if (fullScreenAd != null) {
            fullScreenAd.processAdClosed();
        }
        this.f63551a = null;
    }

    @Override // io.bidmachine.rendering.internal.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FullScreenAd fullScreenAd = FullScreenActivityKt.f63552a;
        this.f63551a = fullScreenAd;
        if (fullScreenAd == null) {
            e();
        } else {
            fullScreenAd.showInActivity(this);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isChangingConfigurations()) {
            return;
        }
        if (Intrinsics.areEqual(FullScreenActivityKt.f63552a, this.f63551a)) {
            FullScreenActivityKt.f63552a = null;
        }
        e();
    }
}

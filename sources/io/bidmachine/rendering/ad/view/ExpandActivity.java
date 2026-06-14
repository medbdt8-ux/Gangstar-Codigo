package io.bidmachine.rendering.ad.view;

import android.os.Bundle;
import io.bidmachine.rendering.internal.a;
import io.bidmachine.util.UiUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class ExpandActivity extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdView f63572a;

    private final void e() {
        UiUtilsKt.finishActivityWithoutAnimationSafely(this);
        AdView adView = this.f63572a;
        if (adView != null) {
            adView.collapse();
        }
        this.f63572a = null;
    }

    @Override // io.bidmachine.rendering.internal.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WeakReference weakReference = ExpandActivityKt.f63573a;
        AdView adView = weakReference != null ? (AdView) weakReference.get() : null;
        this.f63572a = adView;
        if (adView == null) {
            e();
        } else {
            adView.showInActivity(this);
            adView.onExpanded();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isChangingConfigurations()) {
            return;
        }
        WeakReference weakReference = ExpandActivityKt.f63573a;
        if (Intrinsics.areEqual(weakReference != null ? (AdView) weakReference.get() : null, this.f63572a)) {
            ExpandActivityKt.a();
        }
        e();
    }
}

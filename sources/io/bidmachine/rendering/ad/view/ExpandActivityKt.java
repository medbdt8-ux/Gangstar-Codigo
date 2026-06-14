package io.bidmachine.rendering.ad.view;

import android.content.Context;
import io.bidmachine.rendering.internal.b;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ExpandActivityKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference f63573a;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a() {
        WeakReference weakReference = f63573a;
        if (weakReference != null) {
            weakReference.clear();
        }
        f63573a = null;
    }

    public static final void startExpandActivity(@NotNull AdView adView) {
        Intrinsics.checkNotNullParameter(adView, "<this>");
        try {
            f63573a = new WeakReference(adView);
            Context context = adView.getContext();
            Context context2 = adView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            context.startActivity(b.a(context2, ExpandActivity.class));
        } catch (Throwable unused) {
            adView.collapse();
        }
    }
}

package io.didomi.sdk.view.ctv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class KeyInterceptFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private l f68235a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KeyInterceptFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NotNull KeyEvent event) {
        l lVar;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && (lVar = this.f68235a) != null && ((Boolean) lVar.invoke(event)).booleanValue()) {
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Nullable
    public final l getOnKeyInterceptListener() {
        return this.f68235a;
    }

    public final void setOnKeyInterceptListener(@Nullable l lVar) {
        this.f68235a = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KeyInterceptFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ KeyInterceptFrameLayout(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyInterceptFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

package io.didomi.sdk;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class y extends LinkMovementMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final oc.l f68482a;

    public y(@NotNull oc.l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f68482a = listener;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(@NotNull TextView widget, @NotNull Spannable buffer, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 1) {
            return super.onTouchEvent(widget, buffer, event);
        }
        int x10 = (((int) event.getX()) - widget.getTotalPaddingStart()) + widget.getScrollX();
        int y10 = (((int) event.getY()) - widget.getTotalPaddingTop()) + widget.getScrollY();
        Layout layout = widget.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y10), x10);
        URLSpan[] uRLSpanArr = (URLSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        if (uRLSpanArr.length == 0) {
            return super.onTouchEvent(widget, buffer, event);
        }
        String url = uRLSpanArr[0].getURL();
        oc.l lVar = this.f68482a;
        Intrinsics.checkNotNull(url);
        if (((Boolean) lVar.invoke(url)).booleanValue()) {
            return true;
        }
        return super.onTouchEvent(widget, buffer, event);
    }
}

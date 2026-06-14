package io.bidmachine.iab.mraid;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class v extends GestureDetector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f56718a;

    private static final class a extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f56719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile long f56720b;

        public final long a() {
            return this.f56720b;
        }

        public final boolean b() {
            return this.f56719a;
        }

        public final void c() {
            this.f56719a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            this.f56719a = true;
            this.f56720b = System.currentTimeMillis();
            return super.onSingleTapUp(e10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context) {
        this(context, new a());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final long getClickTimeMs() {
        return this.f56718a.a();
    }

    public final boolean isClicked() {
        return this.f56718a.b();
    }

    public final void resetClick() {
        this.f56718a.c();
    }

    private v(Context context, a aVar) {
        super(context, aVar);
        this.f56718a = aVar;
        setIsLongpressEnabled(false);
    }
}

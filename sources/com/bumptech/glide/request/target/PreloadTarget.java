package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.g;
import com.bumptech.glide.request.e;
import g0.c;

/* JADX INFO: loaded from: classes.dex */
public final class PreloadTarget<Z> extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Handler f11212b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f11213a;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((PreloadTarget) message.obj).a();
            return true;
        }
    }

    private PreloadTarget(g gVar, int i10, int i11) {
        super(i10, i11);
        this.f11213a = gVar;
    }

    public static <Z> PreloadTarget<Z> obtain(g gVar, int i10, int i11) {
        return new PreloadTarget<>(gVar, i10, i11);
    }

    void a() {
        this.f11213a.clear(this);
    }

    @Override // g0.c, g0.i
    public void onLoadCleared(@Nullable Drawable drawable) {
    }

    @Override // g0.c, g0.i
    public void onResourceReady(@NonNull Z z10, @Nullable com.bumptech.glide.request.transition.c cVar) {
        e request = getRequest();
        if (request == null || !request.isComplete()) {
            return;
        }
        f11212b.obtainMessage(1, this).sendToTarget();
    }
}

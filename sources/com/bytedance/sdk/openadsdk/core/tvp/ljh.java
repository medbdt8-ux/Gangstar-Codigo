package com.bytedance.sdk.openadsdk.core.tvp;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.fs;
import com.bytedance.sdk.openadsdk.utils.ax;

/* JADX INFO: loaded from: classes4.dex */
public class ljh extends GestureDetector {
    private final qdl qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.lnr.mo f13121ud;

    static class qdl extends GestureDetector.SimpleOnGestureListener {
        boolean qdl = false;

        qdl() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.qdl = true;
            return super.onSingleTapUp(motionEvent);
        }

        void qdl() {
            this.qdl = false;
        }

        boolean ud() {
            return this.qdl;
        }
    }

    public ljh(Context context) {
        this(context, new qdl());
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f13121ud.qdl(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    void qdl() {
        this.qdl.qdl();
    }

    public boolean ud() {
        return this.qdl.ud();
    }

    public ljh(Context context, qdl qdlVar) {
        super(context, qdlVar);
        this.qdl = qdlVar;
        this.f13121ud = new com.bytedance.sdk.openadsdk.core.lnr.mo();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.fs qdl(Context context, View view) {
        if (this.f13121ud == null) {
            return new fs.qdl().qdl();
        }
        return new fs.qdl().mo(this.f13121ud.qdl).mzz(this.f13121ud.f12909ud).mml(this.f13121ud.lnr).lnr(this.f13121ud.mml).ud(this.f13121ud.mzz).qdl(this.f13121ud.mo).qdl(ax.qdl(view)).ud(ax.lnr(view)).mml(this.f13121ud.f12910wd).mzz(this.f13121ud.jpc).mo(this.f13121ud.tvp).qdl(this.f13121ud.fs).ud(com.bytedance.sdk.openadsdk.core.tvp.ud().qdl() ? 1 : 2).qdl("vessel").qdl(ax.jpc(context)).lnr(ax.to(context)).ud(ax.tvp(context)).qdl();
    }
}

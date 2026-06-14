package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f8753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f8755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f8756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r2 f8757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8758f;

    public void a(int i10) {
        this.f8758f = i10;
    }

    public r2 b() {
        return this.f8757e;
    }

    public int a() {
        return this.f8758f;
    }

    public void a(r2 r2Var) {
        this.f8757e = r2Var;
        this.f8753a.setText(r2Var.k());
        this.f8753a.setTextColor(r2Var.l());
        if (this.f8754b != null) {
            if (!TextUtils.isEmpty(r2Var.f())) {
                this.f8754b.setTypeface(null, 0);
                this.f8754b.setVisibility(0);
                this.f8754b.setText(r2Var.f());
                this.f8754b.setTextColor(r2Var.g());
                if (r2Var.p()) {
                    this.f8754b.setTypeface(null, 1);
                }
            } else {
                this.f8754b.setVisibility(8);
            }
        }
        if (this.f8755c != null) {
            if (r2Var.h() > 0) {
                this.f8755c.setImageResource(r2Var.h());
                this.f8755c.setColorFilter(r2Var.i());
                this.f8755c.setVisibility(0);
            } else {
                this.f8755c.setVisibility(8);
            }
        }
        if (this.f8756d != null) {
            if (r2Var.d() > 0) {
                this.f8756d.setImageResource(r2Var.d());
                this.f8756d.setColorFilter(r2Var.e());
                this.f8756d.setVisibility(0);
                return;
            }
            this.f8756d.setVisibility(8);
        }
    }
}

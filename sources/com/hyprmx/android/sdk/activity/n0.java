package com.hyprmx.android.sdk.activity;

import android.app.DatePickerDialog;
import android.view.Window;
import android.widget.DatePicker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DatePickerDialog.OnDateSetListener f31424a;

    public n0(DatePickerDialog.OnDateSetListener onDateSetListener) {
        this.f31424a = onDateSetListener;
    }

    public final void a(DatePickerDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        Intrinsics.checkNotNull(window);
        window.getDecorView().getViewTreeObserver().addOnWindowAttachListener(new m0(this));
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker view, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(view, "view");
        DatePickerDialog.OnDateSetListener onDateSetListener = this.f31424a;
        if (onDateSetListener != null) {
            onDateSetListener.onDateSet(view, i10, i11, i12);
        }
    }
}

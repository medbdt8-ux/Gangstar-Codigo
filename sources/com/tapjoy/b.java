package com.tapjoy;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJActivity f53201a;

    public b(TJActivity tJActivity) {
        this.f53201a = tJActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f53201a.a();
        dialogInterface.cancel();
    }
}

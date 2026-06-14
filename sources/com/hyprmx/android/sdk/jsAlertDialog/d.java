package com.hyprmx.android.sdk.jsAlertDialog;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f31966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f31967d;

    public d(e jsAlertDialogView, c webViewPresenter, a adDialogPresenter) {
        Intrinsics.checkNotNullParameter(jsAlertDialogView, "jsAlertDialogView");
        Intrinsics.checkNotNullParameter(webViewPresenter, "webViewPresenter");
        Intrinsics.checkNotNullParameter(adDialogPresenter, "adDialogPresenter");
        this.f31964a = jsAlertDialogView;
        this.f31965b = webViewPresenter;
        this.f31966c = adDialogPresenter;
        this.f31967d = new LinkedHashMap();
        jsAlertDialogView.setPresenter(this);
    }
}

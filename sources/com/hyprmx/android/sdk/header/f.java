package com.hyprmx.android.sdk.header;

import com.hyprmx.android.sdk.utility.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f31915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f31916c;

    public f(b headerUIModel, WebTrafficHeaderFragment webTrafficHeaderView, boolean z10, c navigationPresenter) {
        Intrinsics.checkNotNullParameter(headerUIModel, "headerUIModel");
        Intrinsics.checkNotNullParameter(webTrafficHeaderView, "webTrafficHeaderView");
        Intrinsics.checkNotNullParameter(navigationPresenter, "navigationPresenter");
        this.f31914a = headerUIModel;
        this.f31915b = webTrafficHeaderView;
        this.f31916c = navigationPresenter;
        webTrafficHeaderView.setPresenter((Object) this);
        if (z10) {
            webTrafficHeaderView.showCloseButton(z.a(headerUIModel.d()));
        }
        webTrafficHeaderView.setBackgroundColor(z.a(headerUIModel.c()));
        webTrafficHeaderView.setMinHeight(headerUIModel.e());
    }
}

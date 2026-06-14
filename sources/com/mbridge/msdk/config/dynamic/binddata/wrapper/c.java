package com.mbridge.msdk.config.dynamic.binddata.wrapper;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f41431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f41433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f41435e = new AtomicBoolean(false);

    public c(String str, String str2, View view, int i10) {
        this.f41433c = view;
        this.f41431a = str;
        this.f41432b = str2;
        this.f41434d = i10;
    }

    private boolean b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("mbridge_")) {
            return false;
        }
        try {
            com.mbridge.msdk.config.dynamic.utils.c.valueOf(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public View a() {
        return this.f41433c;
    }

    @Override // com.mbridge.msdk.config.dynamic.binddata.wrapper.b
    public void a(String str, Object obj) {
        if (b(this.f41431a)) {
            a(String.valueOf(obj));
        } else {
            b(str, obj);
        }
    }

    private void b(String str, Object obj) {
        KeyEvent.Callback callback = this.f41433c;
        if (callback instanceof com.mbridge.msdk.config.dynamic.baseview.inter.a) {
            ((com.mbridge.msdk.config.dynamic.baseview.inter.a) callback).updateBindData(str, obj);
        }
    }

    private void a(String str) {
        View view;
        if (this.f41435e.get() || (view = this.f41433c) == null) {
            return;
        }
        try {
            com.mbridge.msdk.config.dynamic.utils.a.a(view, this.f41431a, this.f41432b, str);
        } catch (Exception e10) {
            q0.b("ViewObserverImpl", e10.getMessage());
        }
    }
}

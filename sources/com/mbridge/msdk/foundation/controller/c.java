package com.mbridge.msdk.foundation.controller;

import android.annotation.SuppressLint;
import com.mbridge.msdk.foundation.controller.a;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile c f42162t;

    private c() {
    }

    public static c n() {
        if (f42162t == null) {
            synchronized (c.class) {
                try {
                    if (f42162t == null) {
                        f42162t = new c();
                    }
                } finally {
                }
            }
        }
        return f42162t;
    }

    @Override // com.mbridge.msdk.foundation.controller.a
    protected void a(a.e eVar) {
    }
}

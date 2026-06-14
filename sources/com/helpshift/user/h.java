package com.helpshift.user;

import java.util.Map;
import y3.a0;

/* JADX INFO: loaded from: classes7.dex */
public class h implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4.e f31228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f31229b;

    public h(e4.e eVar, a0 a0Var) {
        this.f31228a = eVar;
        this.f31229b = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, Map map) {
        a0 a0Var = this.f31229b;
        if (a0Var != null) {
            a0Var.onLoginFailure(str, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        a0 a0Var = this.f31229b;
        if (a0Var != null) {
            a0Var.onLoginSuccess();
        }
    }

    @Override // y3.a0
    public void onLoginFailure(final String str, final Map<String, String> map) {
        this.f31228a.runOnUIThread(new Runnable() { // from class: com.helpshift.user.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f31224a.c(str, map);
            }
        });
    }

    @Override // y3.a0
    public void onLoginSuccess() {
        this.f31228a.runOnUIThread(new Runnable() { // from class: com.helpshift.user.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f31227a.d();
            }
        });
    }
}

package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile k0 f53364a;

    public abstract TJPlacement a(Context context, k0 k0Var);

    public boolean a() {
        return !TapjoyConnectCore.getInstance().isViewOpen();
    }

    public abstract String b();

    public final void c() {
        k0 k0Var;
        if (a()) {
            synchronized (this) {
                try {
                    if (this.f53364a == null) {
                        k0Var = new k0(this);
                        this.f53364a = k0Var;
                    } else {
                        k0Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (k0Var != null) {
                k0Var.a();
            }
        }
    }

    public final void a(k0 k0Var) {
        synchronized (this) {
            try {
                if (this.f53364a == k0Var) {
                    this.f53364a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

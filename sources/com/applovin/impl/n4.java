package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import com.applovin.impl.sdk.ad.b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes3.dex */
public class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f8405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8409e;

    public n4(Activity activity) {
        this.f8405a = activity;
        int iD = n7.d(activity);
        this.f8407c = iD;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.f8408d = zIsTablet;
        this.f8406b = a(iD, zIsTablet);
        this.f8409e = zIsTablet && 2 == a(activity);
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        int i10;
        if (!bVar.x0() || (i10 = this.f8406b) == -1) {
            a(bVar.W());
        } else {
            a(i10);
        }
    }

    private int a(int i10, boolean z10) {
        if (z10 && this.f8409e) {
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 1) {
                return 9;
            }
            if (i10 == 2) {
                return 8;
            }
            return i10 == 3 ? 1 : -1;
        }
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 9;
        }
        return i10 == 3 ? 8 : -1;
    }

    private void a(b.c cVar) {
        if (cVar == b.c.ACTIVITY_PORTRAIT) {
            if (this.f8408d && this.f8409e) {
                int i10 = this.f8407c;
                if (i10 != 1 && i10 != 3) {
                    a(1);
                    return;
                } else if (i10 == 1) {
                    a(9);
                    return;
                } else {
                    a(1);
                    return;
                }
            }
            int i11 = this.f8407c;
            if (i11 != 0 && i11 != 2) {
                a(1);
                return;
            } else {
                a(i11 != 0 ? 9 : 1);
                return;
            }
        }
        if (cVar == b.c.ACTIVITY_LANDSCAPE) {
            if (this.f8408d && this.f8409e) {
                int i12 = this.f8407c;
                if (i12 != 0 && i12 != 2) {
                    a(0);
                    return;
                } else {
                    a(i12 != 2 ? 0 : 8);
                    return;
                }
            }
            int i13 = this.f8407c;
            if (i13 != 1 && i13 != 3) {
                a(0);
            } else {
                a(i13 == 1 ? 0 : 8);
            }
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = n7.f(context).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    private void a(int i10) {
        try {
            this.f8405a.setRequestedOrientation(i10);
        } catch (Throwable unused) {
        }
    }
}

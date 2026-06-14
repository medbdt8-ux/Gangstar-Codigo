package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43282c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f43283a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43284b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.util.a$a, reason: collision with other inner class name */
    class RunnableC0515a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f43285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignUnit f43287c;

        RunnableC0515a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, CampaignUnit campaignUnit) {
            this.f43285a = bVar;
            this.f43286b = str;
            this.f43287c = campaignUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.f43285a;
            if (bVar != null) {
                bVar.a(this.f43286b, this.f43287c, a.this.f43284b);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f43289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f43290b;

        b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.f43289a = bVar;
            this.f43290b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f43289a != null) {
                this.f43290b.a(a.this.f43284b);
                this.f43289a.a(this.f43290b);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f43292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f43294c;

        c(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i10) {
            this.f43292a = bVar;
            this.f43293b = str;
            this.f43294c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.f43292a;
            if (bVar != null) {
                bVar.a(this.f43293b, this.f43294c, a.this.f43284b);
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f43296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f43297b;

        d(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.f43296a = bVar;
            this.f43297b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f43296a != null) {
                this.f43297b.a(a.this.f43284b);
                this.f43296a.b(this.f43297b);
            }
        }
    }

    public void b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        q0.b(f43282c, "postResourceFail unitId=" + bVar2);
        this.f43283a.post(new d(bVar, bVar2));
    }

    public void a(boolean z10) {
        this.f43284b = z10;
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, CampaignUnit campaignUnit, String str) {
        q0.b(f43282c, "postCampaignSuccess unitId=" + str);
        this.f43283a.post(new RunnableC0515a(bVar, str, campaignUnit));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        this.f43283a.post(new b(bVar, bVar2));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i10) {
        q0.b(f43282c, "postResourceSuccess unitId=" + str);
        this.f43283a.post(new c(bVar, str, i10));
    }
}

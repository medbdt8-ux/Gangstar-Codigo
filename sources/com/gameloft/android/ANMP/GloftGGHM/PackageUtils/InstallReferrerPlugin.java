package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public class InstallReferrerPlugin implements u1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Activity f19434b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    InstallReferrerClient f19435a;

    class a implements InstallReferrerStateListener {
        a() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            if (i10 != 0) {
                return;
            }
            try {
                ReferrerDetails installReferrer = InstallReferrerPlugin.this.f19435a.getInstallReferrer();
                if (installReferrer == null) {
                    InstallReferrerPlugin.this.a();
                    return;
                }
                String strB = InstallReferrerPlugin.this.b(installReferrer.getInstallReferrer());
                SharedPreferences.Editor editorEdit = InstallReferrerPlugin.f19434b.getApplicationContext().getSharedPreferences("rsend_referrer", 0).edit();
                if (strB == null || strB == "") {
                    editorEdit.putString("referrer", "");
                    editorEdit.apply();
                } else {
                    editorEdit.putString("referrer", strB);
                    editorEdit.apply();
                }
                InstallReferrerPlugin.this.a();
            } catch (RemoteException unused) {
                InstallReferrerPlugin.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            this.f19435a.endConnection();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        try {
            str2 = new URI(str).getQuery().split("referrer=")[1];
        } catch (Exception unused) {
            str2 = "";
        }
        return (!str2.equals("") || (!str.contains("utm_source") && str.indexOf("utm_source") <= -1)) ? str2 : str;
    }

    private void c() {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(f19434b.getApplicationContext()).build();
        this.f19435a = installReferrerClientBuild;
        installReferrerClientBuild.startConnection(new a());
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        f19434b = activity;
        String referrer = InstallReferrerUtils.getReferrer(activity.getApplicationContext());
        if (referrer == "" || !referrer.contains("utm_source")) {
            try {
                c();
            } catch (Exception unused) {
            }
        }
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }
}

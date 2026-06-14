package com.helpshift;

import com.helpshift.log.HSPreInstallLogger;
import com.helpshift.util.FileUtil;
import com.helpshift.util.Utils;
import java.io.File;
import r4.d;

/* JADX INFO: loaded from: classes7.dex */
public class HSInstallCredsChangeManager {
    private static void a(File file, File file2, d dVar, d dVar2, d dVar3) {
        b(dVar, dVar2, dVar3);
        c(file);
        d(file2);
    }

    private static void b(d dVar, d dVar2, d dVar3) {
        HSPreInstallLogger.w("HSCredsChangeManager", "Deleting SDK Shared Preferences store");
        dVar.clear();
        dVar2.clear();
        dVar3.clear();
    }

    private static void c(File file) {
        HSPreInstallLogger.w("HSCredsChangeManager", "Deleting Helpshift cache directory");
        FileUtil.deleteDir(new File(file, "helpshift").getAbsolutePath());
    }

    public static void changeInstallCredentials(String str, String str2, d dVar, d dVar2, d dVar3, d dVar4, File file, File file2) {
        try {
            String strG = g(str, str2);
            String string = dVar.getString("hs_sdkx_install_creds_hash");
            if (Utils.isEmpty(string)) {
                HSPreInstallLogger.d("HSCredsChangeManager", "No stored credentials found, Saving current Credentials in storage, Continue install call");
                dVar.putString("hs_sdkx_install_creds_hash", strG);
                return;
            }
            if (strG.equals(string)) {
                HSPreInstallLogger.d("HSCredsChangeManager", "Current Credentials matches with stored credentials, Continue install call");
                return;
            }
            HSPreInstallLogger.w("HSCredsChangeManager", "Credentials Changed, Deleting old SDK data");
            String strE = e(dVar2);
            String strF = f(dVar2);
            a(file, file2, dVar2, dVar3, dVar4);
            dVar.putString("hs_sdkx_install_creds_hash", strG);
            HSPreInstallLogger.d("HSCredsChangeManager", "New credentials updated in storage");
            h(dVar2, strE);
            i(dVar2, strF);
        } catch (Exception e10) {
            HSPreInstallLogger.e("HSCredsChangeManager", "Failed to update install credentials", e10);
        }
    }

    private static void d(File file) {
        HSPreInstallLogger.w("HSCredsChangeManager", "Deleting Helpshift debug logs");
        FileUtil.deleteDir(new File(file, "helpshift").getAbsolutePath());
    }

    private static String e(d dVar) {
        return dVar.getString("hs_did");
    }

    private static String f(d dVar) {
        return dVar.getString("current_push_token");
    }

    private static String g(String str, String str2) {
        return Utils.getSHAHash(str + "|" + str2);
    }

    private static void h(d dVar, String str) {
        if (!Utils.isNotEmpty(str)) {
            HSPreInstallLogger.e("HSCredsChangeManager", "Device_id empty, Failed to restore device_id in storage");
        } else {
            HSPreInstallLogger.w("HSCredsChangeManager", "Restored device_id in storage");
            dVar.putString("hs_did", str);
        }
    }

    private static void i(d dVar, String str) {
        if (Utils.isNotEmpty(str)) {
            HSPreInstallLogger.w("HSCredsChangeManager", "Restoring push token");
            dVar.putString("current_push_token", str);
        }
    }
}

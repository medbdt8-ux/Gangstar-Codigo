package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.ironsource.N6;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: loaded from: classes5.dex */
public class EmulatorDetector {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f19419h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f19420i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f19421j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static EmulatorDetector f19422k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f19424b = {"intel", "amd"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f19425c = {"qcom", "exynos", "samsungex", GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL, "hi", "kirin", N6.f35381a1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f19426d = {"/", "/system/user/idc/", "/system/usr/idc/", "/system/lib/hw/"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f19427e = {"android_x86", "bluestacks", ".nox", ".memu", "vbox86", "vm_x86"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f19428f = {"/selinux_version", "/default.prop"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19429g = false;

    private EmulatorDetector(Context context) {
        this.f19423a = context;
    }

    public static boolean IsGameRunOnEmulator() {
        Activity activity = SUtils.getActivity();
        if (activity == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        if (f19422k == null) {
            f19422k = new EmulatorDetector(activity);
        }
        return f19422k.i();
    }

    public static native boolean NativeReadFileContent(String str, String str2);

    private boolean a() {
        if (b()) {
            j("ADVANCED_LOG You device is using Emulator buildprint", 1);
            return true;
        }
        if (d()) {
            j("ADVANCED_LOG You device is using Emulator Filesystem", 1);
            return true;
        }
        if (!h("bluestacks")) {
            return this.f19429g;
        }
        j("ADVANCED_LOG You device is using Emulator wifiSSID", 1);
        return true;
    }

    private boolean b() {
        for (String str : this.f19427e) {
            for (String str2 : this.f19428f) {
                if (f(str2, str)) {
                    f19421j = "Fingerprint is emulator";
                    return true;
                }
            }
        }
        return false;
    }

    private boolean c() {
        j("ADVANCED_LOG BuildProp :" + k(), 1);
        String str = Build.FINGERPRINT;
        if (str.toLowerCase().contains("generic") || str.toLowerCase().contains("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        return str2.toLowerCase().contains("sdk") || str2.toLowerCase().contains("emulator") || Build.BRAND.toLowerCase().contains("generic") || Build.DEVICE.toLowerCase().contains("generic");
    }

    private boolean d() {
        for (String str : this.f19427e) {
            for (String str2 : this.f19426d) {
                if (e(str2, str)) {
                    f19421j = "Have some file which being used in emulator";
                    return true;
                }
            }
        }
        return false;
    }

    private boolean e(String str, String str2) {
        boolean z10;
        try {
            File[] fileArrListFiles = new File(str).listFiles();
            String str3 = "";
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    str3 = str3 + name + " ";
                    if (name.toLowerCase().contains(str2)) {
                        z10 = true;
                        break;
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
            j("ALL_LOG " + str2 + " isFound:" + z10 + " Data -->" + str + " listFile:" + str3, 2);
            return z10;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean f(String str, String str2) {
        boolean z10;
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String str3 = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    z10 = false;
                    break;
                }
                str3 = str3 + line + "; ";
                if (line.toLowerCase().contains(str2)) {
                    z10 = true;
                    break;
                }
            }
            j("ALL_LOG " + str2 + " isFound:" + z10 + " Data -->" + str + " Content:" + str3, 2);
            bufferedReader.close();
            fileReader.close();
            return z10;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean g() {
        boolean z10;
        boolean z11;
        String[] strArr = this.f19424b;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = false;
                break;
            }
            if (NativeReadFileContent("/proc/cpuinfo", strArr[i10])) {
                z10 = true;
                break;
            }
            i10++;
        }
        j("ADVANCED_LOG isContainsEmuProc:" + z10, 1);
        String[] strArr2 = this.f19425c;
        int length2 = strArr2.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length2) {
                z11 = false;
                break;
            }
            if (Build.HARDWARE.toLowerCase().contains(strArr2[i11])) {
                z11 = true;
                break;
            }
            i11++;
        }
        j("ADVANCED_LOG isContainAndroidProc:" + z11, 1);
        return z10 && z11;
    }

    private boolean h(String str) {
        try {
            String ssid = ((WifiManager) this.f19423a.getSystemService("wifi")).getConnectionInfo().getSSID();
            j("ALL_LOG ssid --> " + ssid, 2);
            return ssid.toLowerCase().contains(str);
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean i() {
        String str;
        if (!this.f19429g) {
            if (g()) {
                this.f19429g = true;
                j("BASIC_LOG Check Proc " + this.f19429g, 0);
                f19421j = "You are using emulator processor";
            }
            if (c()) {
                this.f19429g = true;
                j("BASIC_LOG Check Build Prop " + this.f19429g, 0);
                f19421j = "You are using emulator Build Prop";
            }
        }
        if (!this.f19429g && a()) {
            this.f19429g = true;
            j("BASIC_LOG Check Advanced " + this.f19429g, 0);
        }
        if (!this.f19429g && SensorPlugin.IsEmulator()) {
            this.f19429g = true;
            j("BASIC_LOG Check Accelerometer " + this.f19429g, 0);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BASIC_LOG isEmulator:");
        sb2.append(this.f19429g);
        if (this.f19429g) {
            str = " Message:" + f19421j;
        } else {
            str = "";
        }
        sb2.append(str);
        j(sb2.toString(), 0);
        return this.f19429g;
    }

    private void j(String str, int i10) {
        isDebug();
    }

    private String k() {
        return ((((" HARDWARE=" + Build.HARDWARE) + " FINGERPRINT=" + Build.FINGERPRINT) + " MODEL=" + Build.MODEL) + " BRAND=" + Build.BRAND) + " DEVICE=" + Build.DEVICE;
    }

    public static void setDebug(boolean z10, int i10) {
        f19419h = z10;
        f19420i = i10;
    }

    public boolean isDebug() {
        return f19419h;
    }
}

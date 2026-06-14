package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import androidx.exifinterface.media.ExifInterface;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Device;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.XPlayer;

/* JADX INFO: loaded from: classes5.dex */
public class Tracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Device f20201a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static XPlayer f20202b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f20203c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f20204d = new Object();

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20207c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f20208e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f20209f;

        a(int i10, int i11, boolean z10, boolean z11, String str) {
            this.f20205a = i10;
            this.f20206b = i11;
            this.f20207c = z10;
            this.f20208e = z11;
            this.f20209f = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (Tracker.f20204d) {
                try {
                    String qryRequestType = Tracker.getQryRequestType(this.f20205a, this.f20206b, this.f20207c, this.f20208e, this.f20209f);
                    if (this.f20206b == 0 && this.f20208e && SUtils.getPreferenceBoolean(SUtils.getApplicationContext(), qryRequestType, false, "MainActivityTInfo")) {
                        return;
                    }
                    Device device = new Device();
                    Tracker.f20201a = device;
                    device.setUserID(Tracker.f20203c);
                    XPlayer xPlayer = new XPlayer(Tracker.f20201a);
                    Tracker.f20202b = xPlayer;
                    xPlayer.sendInstallerTrackingOptionsRequest(qryRequestType);
                    while (!Tracker.f20202b.handleInstallerTrackingOptionsRequest()) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused) {
                        }
                    }
                    if (XPlayer.getLastErrorCode() == 0) {
                        SUtils.setPreference(SUtils.getApplicationContext(), qryRequestType, Boolean.TRUE, "MainActivityTInfo");
                    }
                    Tracker.f20202b = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void UnsupportedDeviceTracker() {
        sendInstallerTrackingOptions(0, 3, false, false, "");
    }

    public static void downloadFinishTracker(int i10, boolean z10) {
        sendInstallerTrackingOptions(i10, 2, z10, false, "");
    }

    public static void downloadStartTracker(int i10, boolean z10) {
        sendInstallerTrackingOptions(i10, 1, z10, false, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getQryRequestType(int i10, int i11, boolean z10, boolean z11, String str) {
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("&action=Launchinstaller");
            sb2.append(i10 == 1 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : "B");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(!z11 ? "NOWifi" : "");
            return sb3.toString();
        }
        if (i11 == 1) {
            String str2 = "&action=Downloadstart";
            if (i10 == 1) {
                return str2 + ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
            }
            String str3 = str2 + "B";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str3);
            sb4.append(z10 ? "3G" : "Wifi");
            return sb4.toString();
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return "&action=";
            }
            return "&action=UnsupportedDevice";
        }
        String str4 = "&action=Downloadfinish";
        if (i10 == 1) {
            return str4 + ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
        }
        String str5 = str4 + "B";
        StringBuilder sb5 = new StringBuilder();
        sb5.append(str5);
        sb5.append(z10 ? "3G" : "Wifi");
        return sb5.toString();
    }

    public static void launchInstallerTracker(int i10, boolean z10) {
        sendInstallerTrackingOptions(i10, 0, false, z10, "");
    }

    public static void sendInstallerTrackingOptions(int i10, int i11, boolean z10, boolean z11, String str) {
        new a(i10, i11, z10, z11, str).start();
    }

    public static void setUserID(String str) {
        f20203c = str;
    }
}

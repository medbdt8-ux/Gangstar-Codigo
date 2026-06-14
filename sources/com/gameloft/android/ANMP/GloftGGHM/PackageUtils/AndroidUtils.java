package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.MediaStore;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.textclassifier.TextClassifier;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.common.MimeTypes;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Device;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.VirtualKeyboard;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.LaunchPushService;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.SignatureChecker;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.gameloft.android.InAppReview.GoogleIAR;
import gadsme.sdk.Gadsme;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference f19382a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AlertDialog f19383b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f19384c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f19385d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f19386e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static u f19387f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f19388g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f19389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f19390i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(SUtils.getActivity(), SUtils.getActivity().getString(R.string.f19694w2), 0).show();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19392b;

        b(String str, String str2) {
            this.f19391a = str;
            this.f19392b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            new f(null).execute(this.f19391a, this.f19392b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f19395c;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                AndroidUtils.ExitApplication(false);
                boolean unused = AndroidUtils.f19389h = true;
                boolean unused2 = AndroidUtils.f19390i = true;
            }
        }

        class b implements DialogInterface.OnKeyListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                if (i10 != 4) {
                    return false;
                }
                try {
                    AndroidUtils.ShowMessageFromID("CAN_GO_BACK", 300);
                    return false;
                } catch (Exception unused) {
                    return false;
                }
            }
        }

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils$c$c, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0282c implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0282c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                boolean unused = AndroidUtils.f19389h = true;
                boolean unused2 = AndroidUtils.f19390i = false;
            }
        }

        c(String str, String str2, boolean z10) {
            this.f19393a = str;
            this.f19394b = str2;
            this.f19395c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(SUtils.getActivity());
            builder.setTitle(this.f19393a).setMessage(this.f19394b).setCancelable(false);
            builder.setPositiveButton(R.string.A1, new a());
            builder.setOnKeyListener(new b());
            if (this.f19395c) {
                builder.setNegativeButton(R.string.f19703z1, new DialogInterfaceOnClickListenerC0282c());
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f19401c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f19402e;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                AlertDialog unused = AndroidUtils.f19383b = null;
            }
        }

        d(String str, String str2, boolean z10, String str3) {
            this.f19399a = str;
            this.f19400b = str2;
            this.f19401c = z10;
            this.f19402e = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog unused = AndroidUtils.f19383b = new AlertDialog.Builder(SUtils.getActivity()).setTitle(this.f19399a).setMessage(this.f19400b).setCancelable(this.f19401c).setPositiveButton(this.f19402e, new a()).create();
            AndroidUtils.f19383b.setCanceledOnTouchOutside(false);
            AndroidUtils.f19383b.show();
            synchronized (this) {
                notify();
            }
        }
    }

    static class e extends AsyncTask {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(String... strArr) throws Throwable {
            int i10 = 0;
            for (String str : strArr) {
                HttpURLConnection httpURLConnection = null;
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection2.setRequestMethod("GET");
                        httpURLConnection2.setConnectTimeout(30000);
                        httpURLConnection2.setInstanceFollowRedirects(true);
                        httpURLConnection2.getInputStream();
                        i10++;
                        httpURLConnection2.disconnect();
                    } catch (Exception unused) {
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            return Integer.valueOf(i10);
        }
    }

    private static class f extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Dialog f19404a;

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            String str = strArr[0];
            ((TextView) this.f19404a.findViewById(R.id.F)).setText(strArr[1]);
            try {
                return BitmapFactory.decodeStream(new URL(str).openStream());
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            ((ImageView) this.f19404a.findViewById(R.id.E)).setImageBitmap(bitmap);
            this.f19404a.show();
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            Dialog dialog = new Dialog(SUtils.getActivity());
            this.f19404a = dialog;
            dialog.setContentView(R.layout.f19597k);
            this.f19404a.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    public static boolean AreNotificationsEnabled() {
        return NotificationManagerCompat.from(SUtils.getApplicationContext()).areNotificationsEnabled();
    }

    public static boolean CheckInternet() {
        return CheckNetworkConnection.CheckInternet(SUtils.getApplicationContext());
    }

    public static boolean CheckVPN() {
        return CheckNetworkConnection.CheckVPN(SUtils.getApplicationContext());
    }

    public static int CreatePngFile(String str) {
        if (f19382a.get() == null) {
            return 0;
        }
        String str2 = Environment.DIRECTORY_PICTURES + File.separator + "Gangstar";
        ContentResolver contentResolver = ((Activity) f19382a.get()).getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", MimeTypes.IMAGE_PNG);
        contentValues.put("relative_path", str2);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return 0;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "rw");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return 0;
            }
            int iDetachFd = parcelFileDescriptorOpenFileDescriptor.detachFd();
            parcelFileDescriptorOpenFileDescriptor.close();
            return iDetachFd;
        } catch (IOException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public static void DeleteFile(String str) {
        SUtils.deleteFile(str);
    }

    public static int DetectConnectionType() {
        return CheckNetworkConnection.DetectConnectionType(SUtils.getApplicationContext());
    }

    public static void DisableUserLocation() {
    }

    public static void EnableUserLocation() {
    }

    public static void ExitApplication(boolean z10) {
        ((MainActivity) f19382a.get()).ExitApplication(z10);
    }

    public static void Gadsme_init() {
        Gadsme.bind(SUtils.getActivity());
        Gadsme.createThread();
    }

    public static void Gadsme_update(double d10) {
    }

    public static boolean GenericUnzipArchive(String str, String str2) {
        return SUtils.genericUnzipArchive(str, str2);
    }

    public static int GetAPILevel() {
        return Device.getDeviceAPILevel();
    }

    public static Activity GetActivity() {
        return SUtils.getActivity();
    }

    public static String GetAndroidID() {
        return Device.getAndroidId();
    }

    public static String GetApkPath() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = SUtils.getApplicationContext().getPackageManager().getApplicationInfo(SUtils.getApplicationContext().getPackageName(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        return applicationInfo.sourceDir;
    }

    public static String[] GetApkPaths() {
        ApplicationInfo applicationInfo;
        String[] strArr;
        try {
            applicationInfo = SUtils.getApplicationContext().getPackageManager().getApplicationInfo(SUtils.getApplicationContext().getPackageName(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        return (applicationInfo == null || (strArr = applicationInfo.splitSourceDirs) == null) ? new String[0] : strArr;
    }

    public static String GetApkPathsSingleString() {
        try {
            SUtils.getApplicationContext().getPackageManager().getApplicationInfo(SUtils.getApplicationContext().getPackageName(), 0);
        } catch (Exception unused) {
        }
        String str = "";
        for (String str2 : GetApkPaths()) {
            str = str + str2 + "\n";
        }
        return str;
    }

    public static byte[] GetAssetAsString(String str) {
        try {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            DataInputStream dataInputStream = new DataInputStream(SUtils.getApplicationContext().getAssets().open(str, 2));
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            return bArr;
        } catch (IOException unused) {
            return null;
        }
    }

    public static AssetManager GetAssetManager() {
        return ((Activity) f19382a.get()).getAssets();
    }

    public static int GetAvailableRamSize() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) SUtils.getActivity().getSystemService("activity")).getMemoryInfo(memoryInfo);
        return (int) (memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static String GetBuildBoard() {
        return Build.BOARD;
    }

    public static String GetCPUAbi() {
        return Device.getCPUAbi();
    }

    public static String GetCPUSerial() {
        return Device.retrieveCPUSerial();
    }

    public static int GetCachedOrientation() {
        return ((MainActivity) f19382a.get()).GetCachedScreenOrientation();
    }

    public static String GetCarrierAgent() {
        return Device.retrieveDeviceCarrier();
    }

    public static String GetCountry() {
        return Device.retrieveDeviceCountry();
    }

    public static String GetDefaultIGP() {
        return "GGHM";
    }

    public static String GetDeviceHardware() {
        return Device.getDeviceHardware();
    }

    public static String GetDeviceIMEI() {
        return "";
    }

    public static String GetDeviceIpAddress() {
        Context applicationContext = SUtils.getApplicationContext();
        SUtils.getApplicationContext();
        int ipAddress = ((WifiManager) applicationContext.getSystemService("wifi")).getConnectionInfo().getIpAddress();
        return String.format("%d.%d.%d.%d", Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255));
    }

    public static String GetDeviceLanguage() {
        return Device.retrieveDeviceLanguage();
    }

    public static String GetDeviceLocale() {
        return Device.retrieveDeviceLocale();
    }

    public static String GetDeviceManufacturer() {
        return Device.getPhoneManufacturer();
    }

    public static String GetDeviceModel() {
        return Device.getPhoneModel();
    }

    public static String GetDeviceSettingsCountryCode() {
        return Device.GetDeviceSettingsCountryCode();
    }

    public static long GetDiskFreeSpace(String str) {
        return SUtils.getFreeSpace(str);
    }

    public static int GetDiskTotalSpace() {
        return SUtils.getTotalSpace();
    }

    public static int GetDisplayRefreshRate() {
        return (int) ((Activity) f19382a.get()).getWindowManager().getDefaultDisplay().getRefreshRate();
    }

    public static String GetFirmware() {
        return Device.getDeviceFirmware();
    }

    public static String GetGameName() {
        return SUtils.getGameName();
    }

    public static String GetGoogleAdId() {
        return Device.getGoogleAdId();
    }

    public static int GetGoogleAdIdStatus() {
        return Device.getGoogleAdIdStatus();
    }

    public static String GetHDIDFV() {
        return Device.getHDIDFV();
    }

    public static String GetInjectedIGP() {
        return SUtils.getInjectedIGP(SUtils.getApplicationContext());
    }

    public static String GetInjectedSerialKey() {
        return SUtils.getInjectedSerialKey(SUtils.getApplicationContext());
    }

    public static String GetLanguageFromText(String str) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return "N/A";
            }
            TextClassifier textClassifier = l.a(SUtils.getApplicationContext().getSystemService(k.a())).getTextClassifier();
            com.gameloft.android.ANMP.GloftGGHM.PackageUtils.e.a();
            return textClassifier.detectLanguage(com.gameloft.android.ANMP.GloftGGHM.PackageUtils.d.a(str).build()).getLocale(0).getLanguage();
        } catch (Exception unused) {
            return "N/A";
        }
    }

    public static int GetLastMemoryWarning() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.lastTrimLevel;
    }

    public static String GetMAName() {
        try {
            PackageManager packageManager = SUtils.getApplicationContext().getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(packageManager.getLaunchIntentForPackage(SUtils.getApplicationContext().getPackageName()), 0);
            return listQueryIntentActivities != null ? listQueryIntentActivities.get(0).activityInfo.name : "N/A";
        } catch (Exception unused) {
            return "N/A";
        }
    }

    public static String GetMacAddress() {
        return "02:00:00:00:00:00";
    }

    public static String GetMetaDataValue(String str) {
        return SUtils.getMetaDataValue(str);
    }

    public static int GetOrientation() {
        return ((MainActivity) f19382a.get()).GetCurrentScreenOrientation();
    }

    public static String GetPhoneDevice() {
        return Device.getPhoneDevice();
    }

    public static String GetPhoneProduct() {
        return Device.getPhoneProduct();
    }

    public static boolean GetPreferenceBool(String str, String str2, boolean z10) {
        return SUtils.getPreferenceBoolean(SUtils.getApplicationContext(), str, z10, str2);
    }

    public static int GetPreferenceInt(String str, String str2, int i10) {
        return SUtils.getPreferenceInt(SUtils.getApplicationContext(), str, i10, str2);
    }

    public static long GetPreferenceLong(String str, String str2, long j10) {
        return SUtils.getPreferenceLong(SUtils.getApplicationContext(), str, j10, str2);
    }

    public static String GetPreferenceString(String str, String str2, String str3) {
        return SUtils.getPreferenceString(SUtils.getApplicationContext(), str, str3, str2);
    }

    public static String GetSerial() {
        return Device.getSerial();
    }

    public static String GetSignature(int i10) {
        return SignatureChecker.getCertificate(SUtils.getApplicationContext(), i10);
    }

    public static String GetSimIsoCountryCode() {
        return Device.getSimCountryIso();
    }

    public static float GetThermalHeadroomSeconds(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return ((PowerManager) SUtils.getApplicationContext().getSystemService("power")).getThermalHeadroom(i10);
        }
        return 0.0f;
    }

    public static int GetThermalStatus() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ((PowerManager) SUtils.getApplicationContext().getSystemService("power")).getCurrentThermalStatus();
        }
        return 0;
    }

    public static String GetUserAgent() {
        return Device.getUserAgent();
    }

    public static String GetVKeyboardText() {
        return VirtualKeyboard.GetVirtualKeyboardText();
    }

    public static float GetXDpi() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) f19382a.get()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.xdpi;
    }

    public static float GetYDpi() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) f19382a.get()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.ydpi;
    }

    public static void HandleLaunchURL(String str) {
        if (str != null) {
            JNIBridge.NativeHandleLaunchURL(str.toString());
        }
    }

    public static void HideKeyboard() {
        VirtualKeyboard.HideKeyboard();
    }

    public static void HttpExecuteAsync(String str) {
        try {
            new e().execute(str);
        } catch (Exception unused) {
        }
    }

    public static boolean IsAmplitudeSupported() {
        return f19387f.isAmplitudeSupported();
    }

    public static boolean IsAndroidTV() {
        if (f19386e == null) {
            f19386e = Boolean.valueOf(((UiModeManager) ((Context) f19382a.get()).getSystemService("uimode")).getCurrentModeType() == 4);
        }
        return f19386e.booleanValue();
    }

    public static boolean IsAppLaunchedAfterInstall() {
        long jLastModified = new File(GetApkPath()).lastModified();
        if (GetPreferenceLong("lastInstallTime", "lastInstallTime", 0L) == jLastModified) {
            return false;
        }
        SavePreferenceLong("lastInstallTime", "lastInstallTime", jLastModified);
        return true;
    }

    public static boolean IsAssertVisible() {
        return f19383b != null;
    }

    public static boolean IsDualVibratorSupported() {
        return f19387f.isDualVibratorSupported();
    }

    public static boolean IsKeyboardVisible() {
        return VirtualKeyboard.isKeyboardVisible();
    }

    public static boolean IsMusicActive() {
        return ((AudioManager) SUtils.getApplicationContext().getSystemService("audio")).isMusicActive();
    }

    public static boolean IsSimReady() {
        return Device.isSimReady();
    }

    public static boolean IsStereoVibratorSupported() {
        GetDeviceModel().matches("(.*)I001D(.*)|(.*)ZS660(.*)");
        return true;
    }

    public static boolean IsTablet() {
        if (f19385d == null) {
            f19385d = Boolean.valueOf(SUtils.getApplicationContext().getResources().getBoolean(R.bool.f19553a));
        }
        return f19385d.booleanValue();
    }

    public static boolean IsVibrationSupported() {
        return f19387f.isVibrationSupported();
    }

    public static int IsVideoCompleted() {
        return 1;
    }

    public static boolean LaunchBrowser(String str) {
        if (str == null || str.length() <= 0 || !ShouldAllowBrowser()) {
            return false;
        }
        try {
            ((Activity) f19382a.get()).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean LaunchVideoPlayer(String str) {
        return false;
    }

    public static boolean LaunchWifiSettings() {
        try {
            ((Activity) f19382a.get()).startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void MinimizeApplication() {
        ((MainActivity) f19382a.get()).MinimizeApplication();
    }

    public static void OpenSettings() {
        ((Activity) f19382a.get()).startActivityForResult(new Intent("android.settings.SETTINGS"), 0);
    }

    public static void PlayRGBLight(int i10, int i11, int i12, int i13, int i14, int i15) {
        f19387f.PlayRGBLight(i10, i11, i12, i13, i14, i15);
    }

    public static void PlayStereoVibrateFX(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        f19387f.StopVibrateFX();
        f19387f.PlayStereoVibrateFX(i10, i11, i12, i13, i14, i15, z10);
    }

    public static void PlayVibrateFX(int i10, float f10, float f11, int i11) {
        f19387f.StopVibrateFX();
        f19387f.PlayVibrateFX(i10, f10, f11, i11);
    }

    public static int RegisterHapticEffect(long[] jArr, int[] iArr) {
        return f19387f.RegisterHapticEffect(jArr, iArr);
    }

    public static boolean RemoveDirectoryRecursively(String str) {
        return SUtils.removeDirectoryRecursively(str);
    }

    public static void RemovePreference(String str, String str2) {
        SUtils.removePreference(SUtils.getApplicationContext(), str, str2);
    }

    public static String RetrieveDataPath() {
        String preferenceString = SUtils.getPreferenceString(SUtils.getApplicationContext(), "SDFolder", GameInstaller.mPreferencesName);
        return preferenceString != "" ? preferenceString : SUtils.getApplicationContext().getExternalFilesDir(null).getAbsolutePath();
    }

    public static String RetrieveNativeLibraryPath() {
        return SUtils.getApplicationContext().getApplicationInfo().nativeLibraryDir;
    }

    public static String RetrieveObbPath() {
        if (SUtils.getApplicationContext().getObbDir() != null) {
            return SUtils.getApplicationContext().getObbDir().getAbsolutePath();
        }
        return Environment.getExternalStorageDirectory() + "/Android/obb/" + SUtils.getApplicationContext().getPackageName();
    }

    public static String RetrievePicturePath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath();
    }

    public static String RetrieveSDCardPath() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static String RetrieveSavePath() {
        return SUtils.getApplicationContext().getFilesDir().getAbsolutePath();
    }

    public static String RetrieveTempPath() {
        return SUtils.getApplicationContext().getCacheDir().getAbsolutePath();
    }

    public static void SavePreferenceBool(String str, String str2, boolean z10) {
        SUtils.setPreferenceSync(SUtils.getApplicationContext(), str, Boolean.valueOf(z10), str2);
    }

    public static void SavePreferenceInt(String str, String str2, int i10) {
        SUtils.setPreferenceSync(SUtils.getApplicationContext(), str, Integer.valueOf(i10), str2);
    }

    public static void SavePreferenceLong(String str, String str2, long j10) {
        SUtils.setPreferenceSync(SUtils.getApplicationContext(), str, Long.valueOf(j10), str2);
    }

    public static void SavePreferenceString(String str, String str2, String str3) {
        SUtils.setPreferenceSync(SUtils.getApplicationContext(), str, str3, str2);
    }

    public static void SetActivityRef(Activity activity) {
        if (f19382a == null) {
            f19382a = new WeakReference(activity);
            SUtils.setActivity(activity);
            Device.init();
            f19387f = new u((Context) f19382a.get());
        }
    }

    public static void SetKeepScreenOn(boolean z10) {
        ((MainActivity) f19382a.get()).SetKeepScreenOn(z10);
    }

    public static void SetOrientation(boolean z10) {
        ((MainActivity) f19382a.get()).SetOrientationLock(z10);
    }

    public static void SetVKeyboardText(String str) {
        VirtualKeyboard.SetKeyboardText(str);
    }

    public static void SharePhoto(String str, String str2) {
        File file = new File(str);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image//*");
        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(SUtils.getActivity(), SUtils.getApplicationContext().getPackageName() + ".provider", file));
        SUtils.getActivity().startActivity(Intent.createChooser(intent, str2));
    }

    public static boolean ShouldAllowBrowser() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://www.google.com"));
            intent.setFlags(268435456);
            boolean z10 = SUtils.getActivity().getPackageManager().queryIntentActivities(intent, 65536).size() != 0;
            if (!z10) {
                SUtils.getActivity().runOnUiThread(new a());
            }
            return z10;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ShowAssert(String str, String str2, String str3, boolean z10) {
        d dVar = new d(str, str2, z10, str3);
        synchronized (dVar) {
            SUtils.runOnUiThread(dVar);
            try {
                dVar.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public static void ShowDLCNotification(String str, int i10, int i11, boolean z10) {
        try {
            NotificationManager notificationManager = (NotificationManager) SUtils.getApplicationContext().getSystemService("notification");
            Intent intent = new Intent(SUtils.getApplicationContext(), (Class<?>) LaunchPushService.class);
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            PendingIntent service = PendingIntent.getService(SUtils.getApplicationContext(), 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            PushBuilder builder = PushBuilder.getBuilder(SUtils.getApplicationContext());
            if (Build.VERSION.SDK_INT >= 26) {
                TextUtils.isEmpty("GangstarVegasHD");
                TextUtils.isEmpty("GangstarVegasHD");
                androidx.media3.common.util.j.a();
                NotificationChannel notificationChannelA = androidx.browser.trusted.f.a("com.gameloft.android.ANMP.GloftGGHM_channel_00", "GangstarVegasHD", 3);
                notificationChannelA.setDescription("GangstarVegasHD");
                notificationChannelA.setSound(null, null);
                notificationChannelA.enableLights(false);
                notificationChannelA.enableVibration(false);
                notificationManager.createNotificationChannel(notificationChannelA);
                builder.setChannel("com.gameloft.android.ANMP.GloftGGHM_channel_00");
            }
            builder.setTitle("Gangstar Vegas");
            if (z10) {
                builder.setSilent(true);
            } else {
                builder.setSilent(false);
            }
            builder.setMessage(str);
            builder.setContentIntent(service);
            builder.setProgress(i10, i11, false);
            notificationManager.notify(7176, builder.build());
        } catch (Exception unused) {
        }
    }

    public static boolean ShowGameDialog(String str, String str2, boolean z10) {
        f19389h = false;
        f19390i = false;
        SUtils.getActivity().runOnUiThread(new c(str, str2, z10));
        while (!f19389h) {
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return f19390i;
    }

    public static void ShowIAR() {
        GoogleIAR.ShowIAR((Activity) f19382a.get());
    }

    public static void ShowKeyboard(String str, int i10, int i11, int i12, int i13) {
        VirtualKeyboard.ShowKeyboard(str, i10, i11, i12, i13);
    }

    public static void ShowMessageFromID(String str, int i10) {
        SUtils.ShowMessageFromID(str, i10);
    }

    public static boolean ShowQRCodeDialogURL(String str, String str2) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0 || SUtils.getActivity() == null) {
            return false;
        }
        try {
            SUtils.getActivity().runOnUiThread(new b("https://chart.googleapis.com/chart?chs=500x500&cht=qr&chl=" + URLEncoder.encode(str, "UTF-8") + "&choe=UTF-8", str2));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ShowSettingPanel(int i10) {
        ((Activity) f19382a.get()).startActivityForResult(new Intent(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : "android.settings.panel.action.VOLUME" : "android.settings.panel.action.NFC" : "android.settings.panel.action.WIFI" : "android.settings.panel.action.INTERNET_CONNECTIVITY"), 545);
    }

    public static void ShowToastMessage(String str, int i10) {
        SUtils.ShowToastMessage(str, i10);
    }

    public static void StopRGBLight(int i10) {
        f19387f.StopRGBLight(i10);
    }

    public static void StopVibrateFX() {
        f19387f.StopVibrateFX();
    }

    public static void TryToVibrateDevice() {
        Vibrator vibrator = (Vibrator) SUtils.getApplicationContext().getSystemService("vibrator");
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createPredefined(0));
        } else {
            vibrator.vibrate(500L);
        }
    }

    public static void disableAppShortcutFlag() {
        MainActivity.disableAppShortcutFlag();
    }

    public static String getAppShortcutMenu() {
        return MainActivity.getAppShortcutMenu();
    }

    public static double getFreeMemory() {
        try {
            ((ActivityManager) SUtils.getApplicationContext().getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
            return r1.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static int getOptionsQuality() {
        return f19388g;
    }

    public static float getUserLocationAccuracy() {
        return 0.0f;
    }

    public static double getUserLocationLatitude() {
        return 0.0d;
    }

    public static double getUserLocationLongitude() {
        return 0.0d;
    }

    public static int getUserLocationStatus() {
        return -2;
    }

    public static String getUserLocationTime() {
        return "0";
    }

    public static void initBatteryInfo() {
        WeakReference weakReference = f19382a;
        if (weakReference == null) {
            return;
        }
        UtilsBatteryStateReceiver.SetInitialBatteryState((Context) weakReference.get());
    }

    public static int initCheckConnectionType() {
        if (f19382a == null) {
            return 0;
        }
        return UtilsNetworkStateReceiver.CheckConnectionType(SUtils.getApplicationContext());
    }

    public static boolean isLaunchFromAppShortcuts() {
        return MainActivity.isLaunchFromAppShortcuts();
    }

    public static boolean isPermissionEnabled(String str) {
        return ContextCompat.checkSelfPermission(SUtils.getApplicationContext(), str) == 0;
    }

    public static boolean isProfileQualityExist() {
        return f19384c;
    }

    public static void onPause() {
        JNIBridge.NativeOnPause();
    }

    public static void onPostNativePause() {
    }

    public static void onPostNativeResume() {
    }

    public static void onPreNativePause() {
    }

    public static void onPreNativeResume() {
        SUtils.setActivity((Activity) f19382a.get());
    }

    public static void onResume() {
        JNIBridge.NativeOnResume();
    }

    public static int[] retrieveBarrels() {
        return SUtils.retrieveBarrels();
    }

    public static void writeGameOptions(String str, int i10) {
        String strRetrieveDataPath = RetrieveDataPath();
        File file = new File(strRetrieveDataPath + "/profileQuality.txt");
        try {
            if (file.exists()) {
                f19384c = true;
            } else {
                file.createNewFile();
                f19384c = false;
            }
        } catch (IOException unused) {
        }
        SUtils.setOverriddenSetting(strRetrieveDataPath + "/profileQuality.txt", "OPTIONS_QUALITY", str);
        SUtils.setOverriddenSetting(strRetrieveDataPath + "/profileQuality.txt", "CHANGE", Integer.toString(i10));
    }
}

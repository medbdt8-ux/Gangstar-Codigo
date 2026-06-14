package com.gameloft.android.ANMP.GloftGGHM.installer;

import android.accounts.AccountManager;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.autofill.HintConstants;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.common.C;
import androidx.webkit.ProxyConfig;
import com.gameloft.android.ANMP.GloftGGHM.FrameworkApplication;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.CutoutHelper;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.DefReader;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Device;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.LowProfileListener;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Tracking;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.XPlayer;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.CustomProgressDialog;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.CRC;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.DownloadComponent;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.HttpClient;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.Tracker;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class GameInstaller extends Activity implements Runnable {
    private static final String CPK = "8xXpyJ/aaU+WyaTOuk/h+YoKvMgdqz/Xa+7fVPUlYxzMgKZSPIJ21eiUJwfKv3dIMnJk/RkEmdTZ0OPBMbF/buNJmKfBRae86KtsoRjMQNqhTvyLyE8+zyQfYXoOx3hHA8fPPdZx0MggRkv89U4utGJTh48Gw4dEtEU/p4PqK8hobA9wETms1JhHvH+OXW8bMDhA4Buryg5NnaCYel13qoxYGR4aRGT2Nl2c0o2xdGaarkJqBM7QBRGsJsMQcwahuuzzqfapmqRbjqf3/k4S/tAHLmFXj2g2Zd3VV907YaIW+EQD8FCad7CMFA3skV3LHSxQVkgjJpxL6UNDWYxD8Mr+yFlwcOjZfekXO5Uq9JWJK9PUMt7YUYINcfVl7uGCjZAc/2CnFVmo4c/ZCMIPW4C21i3G8vG+pEdMn1Z0CgrxNUD9gFY/B8498n0zaT/miKAGHIZ7jCAMw4NLc7NtC/0WjM2YbzPFRE77qLqVuu/65FEV/0u/Pn+5C2NwyAPif9vp4NqsSwf9JYSFnNasUg==";
    private static final String DKEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0apk+aD46nv4t2utni2rYmToO0pFHM9UlqohWyCvaYQo18ElxTRyPLN5cHpyypZltSPNx+QnlZYV9aM/CVoKgTH58djTrnIok8YABn1tz89nHR9wsP5Akz5js3E2AaiJLWm/HsAuERH3pLg/oHoWTBBr0+iXuWUGeLH0KATN/6STKLNZLpdXyHXyQayUzFdSuYKOOnxHVJX79ty5kluCqRlSpfHHOd93lKi6L8+p92RB9pwcXeEjjHfAw7EGzdS7slkE1na/L75TcoBNhQxG9RdvZfnXfWnHJ07n+051qlVwF7FXgbpHrnOpC9uJOFjrSJa+VM25pQfymmzoR6LEDwIDAQAB";
    public static final long GOOGLE_GRACE_PERIOD = 1209600;
    private static final String KEY = "GGHM";
    public static final int LAYOUT_BLACK = 24;
    public static final int LAYOUT_CHECKING_REQUIRED_FILES = 0;
    public static final int LAYOUT_CONFIRM_3G = 1;
    public static final int LAYOUT_CONFIRM_UPDATE = 2;
    public static final int LAYOUT_CONFIRM_WAITING_FOR_WIFI = 3;
    public static final int LAYOUT_DOWNLOAD_ANYTIME = 4;
    public static final int LAYOUT_DOWNLOAD_FILES = 5;
    public static final int LAYOUT_DOWNLOAD_FILES_CANCEL_QUESTION = 7;
    public static final int LAYOUT_DOWNLOAD_FILES_ERROR = 8;
    public static final int LAYOUT_DOWNLOAD_FILES_NO_WIFI_QUESTION = 9;
    public static final int LAYOUT_DOWNLOAD_FILES_QUESTION = 10;
    public static final int LAYOUT_LICENSE_INFO = 13;
    public static final int LAYOUT_LOGO = 14;
    public static final int LAYOUT_MKP_DEVICE_NOT_SUPPORTED = 15;
    public static final int LAYOUT_NO_DATA_CONNECTION_FOUND = 16;
    public static final int LAYOUT_NO_GP_ACCOUNT_DETECTED = 29;
    public static final int LAYOUT_RETRY_UPDATE_VERSION = 17;
    public static final int LAYOUT_SD_SPACE_INFO = 18;
    public static final int LAYOUT_SEARCHING_FOR_NEW_VERSION = 19;
    public static final int LAYOUT_SEARCHING_FOR_WIFI = 20;
    public static final int LAYOUT_SUCCESS_DOWNLOADED = 21;
    public static final int LAYOUT_UNZIP_FILES = 27;
    public static final int LAYOUT_UNZIP_FILES_CANCEL_QUESTION = 28;
    public static final int LAYOUT_VERIFYING_FILES = 22;
    public static final int LAYOUT_WAITING_FOR_WIFI = 23;
    public static final int PERMISSION_REQUEST_ALLOW = 1;
    public static final int PERMISSION_REQUEST_DENY = 2;
    public static final int PERMISSION_REQUEST_WAITING = 0;
    public static TelephonyManager mDeviceInfo;
    public static String mKey;
    private static AlertDialog m_Dialog;
    public static long m_iDownloadedSize;
    public static long m_iRealRequiredSize;
    public static com.gameloft.android.ANMP.GloftGGHM.installer.utils.b m_pDownloader;
    public String I1;
    DecimalFormat Q;
    private Device V1;
    private XPlayer W1;
    private com.gameloft.android.ANMP.GloftGGHM.installer.utils.c Y1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog.Builder f19951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomProgressDialog f19955b;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f19961c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    AssetManager f19963d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f19964d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    HttpClient f19967e0;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    Vector f19969e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    Vector f19973f2;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f19976g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private HttpURLConnection f19977g2;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f19980h1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private ArrayList f20009o2;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.b f20020r1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    NotificationManager f20034v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    WifiManager f20036v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    PendingIntent f20037v2;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    ConnectivityManager f20040w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    WifiManager.WifiLock f20044x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    PowerManager.WakeLock f20048y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private Handler f20049y2;
    public static final byte[] SALT = {-46, 65, 30, -128, -103, -57, 74, -64, 51, 88, -95, -45, 77, -117, -36, -113, -11, 32, -64, 89};
    private static String epk = null;
    private static RelativeLayout mView = null;
    public static boolean sbStarted = false;
    public static boolean s_isPauseGame = false;
    public static GameInstaller m_sInstance = null;
    public static String mPreferencesName = "MainActivityPrefs";
    private static boolean sUpdateAPK = false;
    public static String m_portalCode = "";
    public static String SaveFolder = null;
    public static String sd_folder = "";
    public static String DATA_PATH = "";
    public static String LIBS_PATH = "/libs/";
    public static boolean s_files_changed = false;
    public static String marketPath = Environment.getExternalStorageDirectory() + "/Android/obb/" + SUtils.getApplicationContext().getPackageName();
    static long slLastIndex = 0;
    private static int requestStatus = 0;
    public static Boolean isReached = null;
    public static boolean bIsPaused = false;
    private static long startTime = 0;
    private static int leftTapCount = 0;
    private static int rightTapCount = 0;
    private static int TAP_COUNT_MAX = 3;
    private static int m_toastSize = 0;
    private static int m_delayTime = 1500;
    private static int m_toastExtra = 20;
    private static Object m_objectToastLock = new Object();
    private static String m_errorMessage = "";
    private static String m_prevErrorMessage = "";
    private static String m_errorMessageToTrack = "";
    private static int counterFailed = 0;
    private static boolean statePressA = false;
    private static boolean statePressB = false;
    private static boolean statePressC = false;
    private static long pack_biggestFile = -1;
    private static int pack_NoFiles = -1;
    private static ArrayList<String> sNativeLibs = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19959c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19966e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19970f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19974g = "/pack.info";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19978h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19982i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f19986j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f19990k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f19994l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f19998m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f20002n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f20006o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f20010p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20014q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f20018r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20022s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f20026t = 32768;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f20030u = 7176;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f20038w = "com.gameloft.android.ANMP.GloftGGHM.MainActivity";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f20042x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f20046y = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ArrayList f20050z = new ArrayList();
    public boolean A = false;
    Vector B = null;
    Vector C = new Vector();
    Vector D = new Vector();
    long E = 0;
    long F = 0;
    long G = 0;
    long H = 0;
    long I = 0;
    long J = 0;
    long K = 0;
    boolean L = false;
    long M = 0;
    long N = 0;
    long O = 0;
    long P = 0;
    final int R = 0;
    final int S = -1;
    final int T = -2;
    final int U = -3;
    final int V = -4;
    final int W = -5;
    private int X = 0;
    private boolean Y = false;
    private final int Z = 3000;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final int f19952a0 = 30000;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f19956b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f19960c0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    boolean f19971f0 = false;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    int f19975g0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    int f19979h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    boolean f19983i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f19987j0 = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public CutoutHelper f19991k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private volatile int f19995l0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f19999m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f20003n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f20007o0 = 2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f20011p0 = 3;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int f20015q0 = 4;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int f20019r0 = 5;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f20023s0 = 6;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final int f20027t0 = 7;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int f20031u0 = 8;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final int f20035v0 = 9;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final int f20039w0 = 10;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final int f20043x0 = 11;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final int f20047y0 = 12;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f20051z0 = 13;
    public final int A0 = 14;
    public final int B0 = 20;
    public final int C0 = 21;
    public final int D0 = 23;
    public final int E0 = 24;
    public final int F0 = 25;
    public final int G0 = 26;
    public final int H0 = 27;
    public final int I0 = 28;
    public final int J0 = 29;
    public final int K0 = 30;
    public final int L0 = 31;
    public final int M0 = 32;
    public final int N0 = 33;
    public final int O0 = 41;
    public final int P0 = 42;
    public final int Q0 = -1;
    public final int R0 = 0;
    public final int S0 = 1;
    public final int T0 = 2;
    public final int U0 = 3;
    public final int V0 = 4;
    public final int W0 = 5;
    public final int X0 = 6;
    public final int Y0 = 7;
    public final int Z0 = 8;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final int f19953a1 = 9;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final int f19957b1 = 10;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f19968e1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f19984i1 = 0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public int f19988j1 = 1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public int f19992k1 = 2;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public int f19996l1 = 3;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final int f20000m1 = 0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final int f20004n1 = 1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final int f20008o1 = 2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final int f20012p1 = 3;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final int f20016q1 = 4;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private long f20024s1 = 0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public int[] f20028t1 = {0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private int f20032u1 = -1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public boolean f20052z1 = false;
    public boolean A1 = false;
    FileOutputStream B1 = null;
    int C1 = 0;
    int D1 = 0;
    com.gameloft.android.ANMP.GloftGGHM.installer.utils.e E1 = null;
    int F1 = 0;
    public boolean G1 = false;
    public boolean H1 = false;
    public boolean J1 = true;
    public int K1 = 0;
    public int L1 = 0;
    public int M1 = 0;
    public final int N1 = 30;
    public boolean O1 = false;
    public boolean P1 = false;
    public boolean Q1 = true;
    public int R1 = 0;
    private int S1 = 0;
    private boolean T1 = false;
    NetworkInfo U1 = null;
    private boolean X1 = false;
    private boolean Z1 = false;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private final int f19954a2 = 0;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final int f19958b2 = 1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final int f19962c2 = 2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private final int f19965d2 = 3;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private boolean f19981h2 = false;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public boolean f19985i2 = false;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    BroadcastReceiver f19989j2 = null;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    BroadcastReceiver f19993k2 = null;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public boolean f19997l2 = false;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public boolean f20001m2 = false;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public boolean f20005n2 = true;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f20013p2 = -1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private int f20017q2 = 0;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private int f20021r2 = -1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private int f20025s2 = 0;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private int f20029t2 = 0;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public View.OnClickListener f20033u2 = new f();

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private long f20041w2 = 0;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private long f20045x2 = 1000;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    PushBuilder f20053z2 = null;
    private int A2 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f19972f1 = 0;

    class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            GameInstaller.this.f19991k0 = new CutoutHelper(windowInsetsCompat.getDisplayCutout());
            return windowInsetsCompat;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DataInputStream f20055a;

        b(DataInputStream dataInputStream) {
            this.f20055a = dataInputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DataInputStream dataInputStream = this.f20055a;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                if (GameInstaller.this.f19977g2 != null) {
                    GameInstaller.this.f19977g2.disconnect();
                }
            } catch (Exception unused) {
            }
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            GameInstaller gameInstaller = GameInstaller.this;
            if (gameInstaller.f20005n2) {
                gameInstaller.f20005n2 = false;
                return;
            }
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if ("android.net.wifi.STATE_CHANGE".equals(action) && wifiManager.getWifiState() == 3) {
                GameInstaller gameInstaller2 = GameInstaller.this;
                if (gameInstaller2.f19976g1 != 6) {
                    gameInstaller2.N(6);
                }
            }
        }
    }

    class d extends Thread {
        d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Iterator it = GameInstaller.this.f20050z.iterator();
            while (it.hasNext()) {
                ((DownloadComponent) it.next()).StopDownload();
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f20061c;

        e(int i10, int i11, Context context) {
            this.f20059a = i10;
            this.f20060b = i11;
            this.f20061c = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x069b A[Catch: Exception -> 0x0a75, TryCatch #1 {Exception -> 0x0a75, blocks: (B:2:0x0000, B:4:0x0018, B:5:0x0028, B:9:0x003c, B:10:0x0095, B:11:0x00e8, B:13:0x0153, B:14:0x0170, B:15:0x018d, B:17:0x0195, B:18:0x01a6, B:19:0x01d8, B:21:0x0223, B:22:0x023e, B:23:0x0259, B:24:0x0297, B:25:0x02bb, B:29:0x0305, B:31:0x030d, B:33:0x0312, B:32:0x0310, B:28:0x0304, B:34:0x0336, B:35:0x0380, B:36:0x03ca, B:38:0x03d2, B:39:0x03d5, B:40:0x0428, B:41:0x0487, B:42:0x04e1, B:44:0x0538, B:45:0x0570, B:47:0x0578, B:48:0x05b0, B:50:0x05b8, B:51:0x060b, B:53:0x064e, B:55:0x0654, B:56:0x069b, B:57:0x06ae, B:58:0x06f8, B:60:0x075d, B:61:0x0770, B:63:0x0778, B:64:0x0786, B:65:0x0792, B:67:0x07d6, B:70:0x07e1, B:72:0x07e9, B:75:0x083c, B:77:0x0846, B:73:0x0805, B:74:0x0821, B:78:0x084d, B:80:0x08df, B:81:0x0917, B:82:0x0934, B:84:0x0984, B:86:0x098e, B:87:0x09a1, B:89:0x09d6, B:90:0x09f2, B:91:0x0a30), top: B:102:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 2750
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.e.run():void");
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2;
            try {
                id2 = ((Button) view).getId();
            } catch (Exception unused) {
                id2 = ((ImageButton) view).getId();
            }
            GameInstaller.this.buttonsAction(id2);
        }
    }

    class g extends Thread {
        g() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Iterator it = GameInstaller.this.f20050z.iterator();
            while (it.hasNext()) {
                ((DownloadComponent) it.next()).StopDownload();
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20066b;

        h(String str, String str2) {
            this.f20065a = str;
            this.f20066b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewInflate = GameInstaller.this.getLayoutInflater().inflate(R.layout.f19593g, (ViewGroup) GameInstaller.this.findViewById(R.id.G));
            ((TextView) viewInflate.findViewById(R.id.f19578r)).setText(this.f20065a);
            if (this.f20066b != null) {
                ((TextView) viewInflate.findViewById(R.id.f19579s)).setText(this.f20066b);
            }
            Toast toast = new Toast(GameInstaller.this.getApplicationContext());
            toast.setGravity(17, 0, 0);
            toast.setDuration(1);
            toast.setView(viewInflate);
            toast.show();
        }
    }

    class i implements DialogInterface.OnKeyListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            return true;
        }
    }

    class j implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20069a;

        j(int i10) {
            this.f20069a = i10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            GameInstaller.this.dismissDialog(this.f20069a);
            GameInstaller.this.k();
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ProgressBar progressBar = (ProgressBar) GameInstaller.this.findViewById(R.id.f19573m);
                if (progressBar != null) {
                    progressBar.setProgress(GameInstaller.this.R1);
                }
            } catch (Exception unused) {
            }
        }
    }

    class l implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20072a;

        l(int i10) {
            this.f20072a = i10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            GameInstaller.this.dismissDialog(this.f20072a);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://market.android.com/details?id=" + GameInstaller.this.getPackageName()));
            GameInstaller.this.j();
            GameInstaller.this.startActivity(intent);
            GameInstaller.this.k();
        }
    }

    class m implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20074a;

        m(int i10) {
            this.f20074a = i10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            GameInstaller.this.dismissDialog(this.f20074a);
            GameInstaller.this.k();
        }
    }

    class n implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20076a;

        n(int i10) {
            this.f20076a = i10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            GameInstaller.this.removeDialog(this.f20076a);
            if (this.f20076a == 5) {
                GameInstaller.this.S();
            }
        }
    }

    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (GameInstaller.this.f19955b != null) {
                    GameInstaller.this.f19955b.hideProgress();
                    GameInstaller.this.f19955b = null;
                }
            } catch (Exception unused) {
            }
        }
    }

    class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f20079a;

        p(Button button) {
            this.f20079a = button;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20079a.setFocusableInTouchMode(true);
                this.f20079a.requestFocus();
            } catch (Exception unused) {
            }
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f20081a;

        q(Button button) {
            this.f20081a = button;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20081a.performClick();
            } catch (Exception unused) {
            }
        }
    }

    class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ProgressBar progressBar = (ProgressBar) GameInstaller.this.findViewById(R.id.f19573m);
                if (progressBar != null) {
                    GameInstaller gameInstaller = GameInstaller.this;
                    int i10 = gameInstaller.f19976g1;
                    if (i10 == 20 || i10 == 41) {
                        progressBar.setProgress(gameInstaller.R1);
                    } else {
                        progressBar.setProgress(((int) (gameInstaller.N / 1024)) + gameInstaller.R1);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20084a;

        s(String str) {
            this.f20084a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TextView textView = (TextView) GameInstaller.this.findViewById(R.id.f19577q);
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(this.f20084a);
                }
            } catch (Exception unused) {
            }
        }
    }

    class t implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20087b;

        t(int i10, boolean z10) {
            this.f20086a = i10;
            this.f20087b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((FrameLayout) ((Button) GameInstaller.this.findViewById(this.f20086a)).getParent()).setVisibility(this.f20087b ? 0 : 8);
            } catch (Exception unused) {
            }
        }
    }

    class u implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20090b;

        u(int i10, boolean z10) {
            this.f20089a = i10;
            this.f20090b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((ProgressBar) GameInstaller.this.findViewById(this.f20089a)).setVisibility(this.f20090b ? 0 : 8);
            } catch (Exception unused) {
            }
        }
    }

    class v implements Runnable {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                GameInstaller.this.f19995l0 = 2;
            }
        }

        v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(GameInstaller.this);
            builder.setTitle(R.string.f19649l1).setMessage(R.string.f19645k1).setNegativeButton(R.string.A1, new a());
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    class w implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20096c;

        class a implements DialogInterface.OnKeyListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                if (i10 != 4) {
                    return false;
                }
                GameInstaller.this.S1 = 1;
                return true;
            }
        }

        class b implements DialogInterface.OnClickListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                GameInstaller.this.S1 = 1;
            }
        }

        class c implements DialogInterface.OnClickListener {
            c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                GameInstaller.this.S1 = 2;
                GameInstaller.this.T1 = true;
            }
        }

        class d implements DialogInterface.OnClickListener {
            d() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                GameInstaller.this.S1 = 2;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + SUtils.getApplicationContext().getPackageName()));
                    intent.setFlags(268435456);
                    GameInstaller.this.startActivity(intent);
                } catch (Exception unused) {
                    Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
                    intent2.setFlags(268435456);
                    GameInstaller.this.startActivity(intent2);
                }
            }
        }

        w(String str, String str2, boolean z10) {
            this.f20094a = str;
            this.f20095b = str2;
            this.f20096c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(GameInstaller.this);
            builder.setTitle(this.f20094a).setMessage(this.f20095b).setCancelable(true).setNegativeButton(R.string.f19703z1, new b()).setOnKeyListener(new a());
            if (!this.f20096c || GameInstaller.this.T1) {
                builder.setPositiveButton(R.string.B1, new d());
            } else {
                builder.setPositiveButton(R.string.C1, new c());
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        }
    }

    class x implements i3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i3.b f20102a;

        x(i3.b bVar) {
            this.f20102a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            GameInstaller.this.showDialog(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            GameInstaller.this.showDialog(3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            GameInstaller.this.showDialog(5);
        }

        @Override // i3.d
        public void allow(int i10) {
            String strGroup;
            String expansionFileName;
            SUtils.setPreference("TimeStamp", Long.valueOf(System.currentTimeMillis() / 1000), "ExpansionPrefs");
            Iterator it = GameInstaller.this.f20050z.iterator();
            while (it.hasNext()) {
                DownloadComponent downloadComponent = (DownloadComponent) it.next();
                if (downloadComponent.getName().startsWith("patch") || downloadComponent.getName().startsWith(C3411b4.i.Z)) {
                    it.remove();
                }
            }
            if (this.f20102a.getExpansionURLCount() > 0) {
                SUtils.removePreference("mainFileName", "ExpansionPrefs");
                SUtils.removePreference("patchFileName", "ExpansionPrefs");
            }
            for (int i11 = 0; i11 < this.f20102a.getExpansionURLCount(); i11++) {
                try {
                    Matcher matcher = Pattern.compile("(\\w+).(\\d{1,3})").matcher(this.f20102a.getExpansionFileName(i11));
                    if (matcher.find()) {
                        expansionFileName = this.f20102a.getExpansionFileName(i11);
                        try {
                            strGroup = matcher.group(2);
                        } catch (Exception unused) {
                            strGroup = "";
                        }
                    } else {
                        strGroup = "";
                        expansionFileName = strGroup;
                    }
                    try {
                        SUtils.setPreference(matcher.group(1) + "FileName", this.f20102a.getExpansionFileName(i11), "ExpansionPrefs");
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    strGroup = "";
                    expansionFileName = strGroup;
                }
                String str = strGroup;
                String str2 = expansionFileName;
                long expansionFileSize = this.f20102a.getExpansionFileSize(i11);
                boolean z10 = false;
                for (DownloadComponent downloadComponent2 : GameInstaller.this.f20050z) {
                    if (downloadComponent2.getName().equals(str2)) {
                        downloadComponent2.setServerUrl(this.f20102a.getExpansionURL(i11));
                        downloadComponent2.setServerFileSize(expansionFileSize);
                        downloadComponent2.setServerFileName(this.f20102a.getExpansionFileName(i11));
                        downloadComponent2.setVersion(str);
                        downloadComponent2.setFixedPath(true);
                        z10 = true;
                    }
                }
                if (!z10) {
                    GameInstaller.this.f20050z.add(new DownloadComponent(false, this.f20102a.getExpansionURL(i11), str2, str, this.f20102a.getExpansionFileName(i11), expansionFileSize, true));
                }
            }
            GameInstaller.this.N(2);
        }

        @Override // i3.d
        public void applicationError(int i10) {
            GameInstaller.this.runOnUiThread(new Runnable() { // from class: com.gameloft.android.ANMP.GloftGGHM.installer.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20131a.d();
                }
            });
        }

        @Override // i3.d
        public void dontAllow(int i10) {
            if (i10 == 256 || i10 == 291) {
                GameInstaller.this.runOnUiThread(new Runnable() { // from class: com.gameloft.android.ANMP.GloftGGHM.installer.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20133a.f();
                    }
                });
            } else {
                if (i10 != 561) {
                    return;
                }
                GameInstaller.this.runOnUiThread(new Runnable() { // from class: com.gameloft.android.ANMP.GloftGGHM.installer.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20132a.e();
                    }
                });
            }
        }
    }

    class y extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20104a;

        y(String str) {
            this.f20104a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f20104a).openConnection();
                httpURLConnection.connect();
                GameInstaller.isReached = Boolean.TRUE;
                httpURLConnection.disconnect();
            } catch (Exception unused) {
                GameInstaller.isReached = Boolean.FALSE;
            }
        }
    }

    private String A() {
        return SUtils.ReadFile(SaveFolder + "/prefs/gl_ver");
    }

    private void B() {
        if (this.f20032u1 != 0) {
            WifiManager.WifiLock wifiLock = this.f20044x1;
            if (wifiLock != null) {
                if (wifiLock.isHeld()) {
                    this.f20044x1.release();
                }
                this.f20044x1 = null;
            }
            PowerManager.WakeLock wakeLock = this.f20048y1;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    this.f20048y1.release();
                }
                this.f20048y1 = null;
            }
        }
    }

    private int C() {
        requestStatus = 0;
        Intent intent = new Intent();
        intent.setClassName(getPackageName(), "com.gameloft.android.ANMP.GloftGGHM.PackageUtils.PermissionActivity");
        intent.putExtra("permissionType", "android.permission.READ_EXTERNAL_STORAGE");
        startActivityForResult(intent, 700);
        while (true) {
            int i10 = requestStatus;
            if (i10 != 0) {
                return i10;
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
    }

    private int D() {
        requestStatus = 0;
        Intent intent = new Intent();
        intent.setClassName(getPackageName(), "com.gameloft.android.ANMP.GloftGGHM.PackageUtils.PermissionActivity");
        intent.putExtra("permissionType", "android.permission.WRITE_EXTERNAL_STORAGE");
        startActivityForResult(intent, 700);
        while (true) {
            int i10 = requestStatus;
            if (i10 != 0) {
                return i10;
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
    }

    private void E() {
        SUtils.setPreference("canSendInvalidFilesEvent", Boolean.TRUE, mPreferencesName);
        F("97031");
    }

    public static void EnableEdgeToEdge(@NonNull Window window) {
        Objects.requireNonNull(window);
        window.getDecorView();
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = i10 >= 30 ? 3 : 1;
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.layoutInDisplayCutoutMode != i11) {
                attributes.layoutInDisplayCutoutMode = i11;
                window.setAttributes(attributes);
            }
        }
        if (i10 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
    }

    private void F(String str) {
        try {
            String str2 = SaveFolder + "/prefs/gl_ver";
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            } else {
                new File(file.getParent()).mkdirs();
            }
            SUtils.WriteFile(str2, str);
        } catch (Exception unused) {
        }
    }

    private void G() {
        if (SUtils.getPreferenceBoolean("HDIDFV_sent", false, mPreferencesName)) {
            return;
        }
        Device.getHDIDFV();
        SUtils.setPreference("HDIDFV_sent", Boolean.TRUE, mPreferencesName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int i10, boolean z10) {
        runOnUiThread(new u(i10, z10));
    }

    private void I(Button button) {
        runOnUiThread(new p(button));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i10, boolean z10) {
        runOnUiThread(new t(i10, z10));
    }

    private void K() {
        this.f20042x = getDataServerUrl(-1);
    }

    private void L(long j10) {
        if (sd_folder.equals("")) {
            for (Pair pair : this.f19969e2) {
                if (((Long) pair.second).longValue() >= j10) {
                    String str = (String) pair.first;
                    sd_folder = str;
                    SUtils.setPreference("SDFolder", str, mPreferencesName);
                    DATA_PATH = sd_folder + "/";
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        r8.f19969e2 = new java.util.Vector();
        r8.f19973f2 = new java.util.Vector();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r1.hasNext() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        r2 = (java.lang.String) r1.next();
        r8.f19969e2.add(new android.util.Pair(r2, java.lang.Long.valueOf(h(r2))));
        r4 = r8.f19973f2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r4.hasNext() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
    
        if (((java.lang.Long) ((android.util.Pair) r4.next()).second).equals(java.lang.Long.valueOf(h(r2))) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        r8.f19973f2.add(new android.util.Pair(r2, java.lang.Long.valueOf(h(r2))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (r3.equals("") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a5, code lost:
    
        if (r3.equals("") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
    
        return com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils.getSDFolder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String M() {
        /*
            r8 = this;
            java.lang.String r0 = ""
            java.util.Vector r1 = new java.util.Vector     // Catch: java.lang.Exception -> L2e
            r1.<init>()     // Catch: java.lang.Exception -> L2e
            java.util.Vector r1 = r8.q()     // Catch: java.lang.Exception -> L2e
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Exception -> L2e
        Lf:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L2e
            if (r3 == 0) goto L30
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L2e
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L2e
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L2e
            r4.<init>(r3)     // Catch: java.lang.Exception -> L2e
            boolean r5 = r4.exists()     // Catch: java.lang.Exception -> L2e
            if (r5 == 0) goto Lf
            java.lang.String[] r4 = r4.list()     // Catch: java.lang.Exception -> L2e
            int r4 = r4.length     // Catch: java.lang.Exception -> L2e
            if (r4 <= 0) goto Lf
            goto L31
        L2e:
            r3 = r0
            goto La1
        L30:
            r3 = r0
        L31:
            java.util.Vector r2 = new java.util.Vector     // Catch: java.lang.Exception -> La1
            r2.<init>()     // Catch: java.lang.Exception -> La1
            r8.f19969e2 = r2     // Catch: java.lang.Exception -> La1
            java.util.Vector r2 = new java.util.Vector     // Catch: java.lang.Exception -> La1
            r2.<init>()     // Catch: java.lang.Exception -> La1
            r8.f19973f2 = r2     // Catch: java.lang.Exception -> La1
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> La1
        L43:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L99
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> La1
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> La1
            java.util.Vector r4 = r8.f19969e2     // Catch: java.lang.Exception -> La1
            android.util.Pair r5 = new android.util.Pair     // Catch: java.lang.Exception -> La1
            long r6 = r8.h(r2)     // Catch: java.lang.Exception -> La1
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> La1
            r5.<init>(r2, r6)     // Catch: java.lang.Exception -> La1
            r4.add(r5)     // Catch: java.lang.Exception -> La1
            java.util.Vector r4 = r8.f19973f2     // Catch: java.lang.Exception -> La1
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> La1
        L67:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> La1
            if (r5 == 0) goto L86
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> La1
            android.util.Pair r5 = (android.util.Pair) r5     // Catch: java.lang.Exception -> La1
            java.lang.Object r5 = r5.second     // Catch: java.lang.Exception -> La1
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Exception -> La1
            long r6 = r8.h(r2)     // Catch: java.lang.Exception -> La1
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> La1
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Exception -> La1
            if (r5 == 0) goto L67
            goto L43
        L86:
            java.util.Vector r4 = r8.f19973f2     // Catch: java.lang.Exception -> La1
            android.util.Pair r5 = new android.util.Pair     // Catch: java.lang.Exception -> La1
            long r6 = r8.h(r2)     // Catch: java.lang.Exception -> La1
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> La1
            r5.<init>(r2, r6)     // Catch: java.lang.Exception -> La1
            r4.add(r5)     // Catch: java.lang.Exception -> La1
            goto L43
        L99:
            boolean r1 = r3.equals(r0)     // Catch: java.lang.Exception -> La1
            if (r1 == 0) goto La0
            return r0
        La0:
            return r3
        La1:
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lac
            java.lang.String r0 = com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils.getSDFolder()
            return r0
        Lac:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.M():java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i10) {
        if (i10 == 1 || i10 == 14 || i10 == 5 || i10 == 31) {
            clearErrorHistory();
        }
        if (i10 == 1) {
            goToLayout(R.layout.f19590d, 13);
        } else if (i10 != 21) {
            if (i10 == 24) {
                goToLayout(R.layout.f19592f, 19);
            } else if (i10 == 31) {
                goToLayout(R.layout.f19590d, 15);
            } else if (i10 == 42) {
                goToLayout(R.layout.f19590d, 29);
            } else if (i10 != 13) {
                try {
                    if (i10 != 14) {
                        if (i10 == 27) {
                            goToLayout(R.layout.f19590d, 2);
                        } else if (i10 != 28) {
                            switch (i10) {
                                case 3:
                                    this.f19956b0 = System.currentTimeMillis();
                                    goToLayout(R.layout.f19594h, 14);
                                    if (this.f20042x.equals("")) {
                                        K();
                                    }
                                    Tracking.onLaunchGame(1);
                                    int wifiMode = getWifiMode();
                                    this.f20014q = wifiMode;
                                    Tracker.launchInstallerTracker(wifiMode, isWifiAlive());
                                    break;
                                case 4:
                                    goToLayout(R.layout.f19590d, 18);
                                    break;
                                case 5:
                                    goToLayout(R.layout.f19592f, 9);
                                    break;
                                case 6:
                                    PackageManager packageManager = getApplicationContext().getPackageManager();
                                    int i11 = this.f20014q;
                                    if ((i11 == 0 || i11 == 2) && packageManager.checkPermission("android.permission.CHANGE_WIFI_STATE", SUtils.getApplicationContext().getPackageName()) == 0) {
                                        goToLayout(R.layout.f19592f, 20);
                                    } else {
                                        Intent intent = m_portalCode.equals("amazon") ? new Intent("android.settings.WIRELESS_SETTINGS") : new Intent("android.settings.WIFI_SETTINGS");
                                        intent.setFlags(268435456);
                                        startActivity(intent);
                                        this.f20022s = true;
                                    }
                                    break;
                                case 7:
                                    initWifiListener();
                                    this.f19960c0 = System.currentTimeMillis();
                                    goToLayout(R.layout.f19590d, 23);
                                    break;
                                case 8:
                                    goToLayout(R.layout.f19590d, 3);
                                    break;
                            }
                        } else {
                            goToLayout(R.layout.f19590d, 17);
                        }
                    } else if (this.f20021r2 != 4) {
                        goToLayout(R.layout.f19590d, 8);
                        new d().start();
                        if ((isWifiAlive() || isOtherNetAlive()) && !TextUtils.isEmpty(m_errorMessageToTrack)) {
                            this.f20020r1.installerErrorEvent(266539, m_errorMessageToTrack);
                            m_errorMessageToTrack = "";
                        }
                        boolean z10 = this.f19985i2;
                        if (!z10) {
                            if (z10) {
                                Intent intent2 = getIntent();
                                intent2.addFlags(4194304);
                                intent2.addFlags(131072);
                                intent2.addFlags(536870912);
                                startActivity(intent2);
                            } else {
                                O(14, "", 0, 0);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } else {
                boolean z11 = this.f19985i2;
                if (!z11) {
                    if (z11) {
                        Intent intent3 = getIntent();
                        try {
                            intent3.addFlags(4194304);
                            intent3.addFlags(131072);
                            intent3.addFlags(536870912);
                            startActivity(intent3);
                        } catch (Exception unused2) {
                        }
                    } else {
                        O(13, "", 0, 0);
                    }
                }
                if (getErrorPresent(3)) {
                    E();
                }
            }
        } else if (!this.H1 && this.J1) {
            N(23);
            return;
        }
        this.f19980h1 = this.f19976g1;
        this.f19976g1 = i10;
        if (this.f19961c1 != 5) {
            this.f19961c1 = -1;
        }
    }

    private void P(String str, String str2, boolean z10) {
        runOnUiThread(new w(str, str2, z10));
        while (this.S1 == 0) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        requestStatus = 0;
        if (this.A && ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            if (this.f19995l0 == 0) {
                this.f19995l0 = 1;
                this.T1 = false;
                b();
            }
            int iD = D();
            if (iD == 2) {
                this.S1 = 0;
                int i10 = R.string.f19633h1;
                boolean zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_EXTERNAL_STORAGE");
                if (!zShouldShowRequestPermissionRationale) {
                    i10 = R.string.f19637i1;
                }
                P(SUtils.getApplicationContext().getString(R.string.f19641j1), SUtils.getApplicationContext().getString(i10), zShouldShowRequestPermissionRationale);
                if (this.S1 == 1) {
                    this.J1 = false;
                    N(21);
                }
                if (this.S1 == 2) {
                    this.Q1 = true;
                    N(0);
                    return;
                }
                return;
            }
            if (iD == 1 && Build.VERSION.SDK_INT >= 26) {
                C();
            }
        }
        SUtils.getApplicationContext().getObbDir();
        String injectedOverriddenSettings = SUtils.getInjectedOverriddenSettings("qaTestingConfigs.txt", "SKIP_VALIDATION");
        if (injectedOverriddenSettings == null) {
            injectedOverriddenSettings = SUtils.getOverriddenSetting(DATA_PATH + "qaTestingConfigs.txt", "SKIP_VALIDATION");
        }
        if (injectedOverriddenSettings == null && (injectedOverriddenSettings = SUtils.getInjectedOverriddenSettings("qaTestingConfigs.txt", "SKIP_VALIDATION")) == null) {
            injectedOverriddenSettings = SUtils.getOverriddenSetting(marketPath + "/qaTestingConfigs.txt", "SKIP_VALIDATION");
        }
        if (injectedOverriddenSettings != null && injectedOverriddenSettings.equals("1")) {
            N(2);
            return;
        }
        for (DownloadComponent downloadComponent : this.f20050z) {
            if (downloadComponent.getName().equals("")) {
                downloadComponent.setImportance(0);
            }
        }
        A();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long preferenceLong = SUtils.getPreferenceLong("TimeStamp", 0L, "ExpansionPrefs");
        boolean z10 = (SUtils.getPreferenceString("mainFileName", "", "ExpansionPrefs").equals("") && SUtils.getPreferenceString("patchFileName", "", "ExpansionPrefs").equals("")) ? false : true;
        if (z10) {
            String preferenceString = SUtils.getPreferenceString("mainFileName", "", "ExpansionPrefs");
            String preferenceString2 = SUtils.getPreferenceString("patchFileName", "", "ExpansionPrefs");
            if (!preferenceString.equals("")) {
                this.f20050z.add(new DownloadComponent(false, "", preferenceString, "9.7.0", preferenceString, 0L, true));
            }
            if (!preferenceString2.equals("")) {
                this.f20050z.add(new DownloadComponent(false, "", preferenceString2, "9.7.0", preferenceString2, 0L, true));
            }
            readInstallerResource();
        }
        if (z10 && jCurrentTimeMillis - preferenceLong < GOOGLE_GRACE_PERIOD && W() == 0) {
            N(2);
            return;
        }
        if (g() == 0) {
            N(42);
            return;
        }
        i3.b bVar = new i3.b(this, new i3.a(SALT, SUtils.getApplicationContext().getPackageName(), Device.getHDIDFV()));
        bVar.resetPolicy();
        System.setProperty("https.keepAlive", TJAdUnitConstants.String.FALSE);
        System.setProperty("http.keepAlive", TJAdUnitConstants.String.FALSE);
        new com.google.android.vending.licensing.a(this, bVar, p()).checkAccess(new x(bVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T() {
        boolean z10 = false;
        switch (this.f19961c1) {
            case 2:
                d();
                this.f19967e0 = new HttpClient();
                this.X = 0;
                this.f19961c1 = 10;
                goToLayout(R.layout.f19592f, 0);
                break;
            case 3:
                if (s()) {
                    readInstallerResource();
                    this.f19961c1 = 8;
                } else {
                    addErrorNumber(203);
                    N(14);
                }
                break;
            case 5:
            case 7:
                if ((isWifiAlive() || isOtherNetAlive()) && !TextUtils.isEmpty(m_errorMessageToTrack)) {
                    this.f20020r1.installerErrorEvent(266539, m_errorMessageToTrack);
                    m_errorMessageToTrack = "";
                }
                if ((this.f20032u1 == 1 && !isWifiAlive()) || (this.f20032u1 == 0 && (isWifiAlive() || !isOtherNetAlive()))) {
                    Iterator it = this.f20050z.iterator();
                    while (it.hasNext()) {
                        ((DownloadComponent) it.next()).cancelDownload();
                    }
                    addErrorNumber(246);
                    if (this.f19961c1 == 5) {
                        this.f19961c1 = 0;
                    }
                    N(14);
                    return;
                }
                Iterator it2 = this.f20050z.iterator();
                while (it2.hasNext()) {
                    ((DownloadComponent) it2.next()).Update();
                }
                m_iDownloadedSize = 0L;
                Iterator it3 = this.f20050z.iterator();
                while (it3.hasNext()) {
                    m_iDownloadedSize += ((DownloadComponent) it3.next()).getDownloadedSizeForDownloader();
                }
                this.R1 = (int) (m_iDownloadedSize >> 10);
                Iterator it4 = this.f20050z.iterator();
                Object[] objArr = true;
                while (it4.hasNext()) {
                    if (!((DownloadComponent) it4.next()).isDownloadCompleted()) {
                        objArr = false;
                    }
                }
                if (objArr != false) {
                    N(13);
                }
                Iterator it5 = this.f20050z.iterator();
                while (it5.hasNext()) {
                    if (((DownloadComponent) it5.next()).isDownloadFailed()) {
                        z10 = true;
                    }
                }
                if (z10) {
                    addErrorNumber(550);
                    N(14);
                }
                break;
                break;
            case 6:
                d();
                for (DownloadComponent downloadComponent : this.f20050z) {
                    if (downloadComponent.getName().startsWith("patch") || downloadComponent.getName().startsWith(C3411b4.i.Z)) {
                        downloadComponent.StartDownload(marketPath);
                    } else {
                        downloadComponent.StartDownload(sd_folder);
                    }
                }
                for (DownloadComponent downloadComponent2 : this.f20050z) {
                    if (downloadComponent2.getVersionInt() != SUtils.getPreferenceInt("CurrentVersion" + downloadComponent2.getName(), 0, mPreferencesName)) {
                        downloadComponent2.UpdateVersion();
                        SUtils.setPreference("CurrentVersion" + downloadComponent2.getName(), Integer.valueOf(downloadComponent2.getVersionInt()), mPreferencesName);
                        SUtils.setPreference("IsGenericBuild" + downloadComponent2.getName(), Boolean.valueOf(downloadComponent2.isGenericBuild()), mPreferencesName);
                    }
                }
                this.f19961c1 = 7;
                break;
            case 8:
                this.f19972f1 = 0;
                setErrorPresent(0, hasSDCard());
                setErrorPresent(3, y() ? 1 : 0);
                setErrorPresent(2, W());
                if (getErrorPresent(2)) {
                    setErrorPresent(1, checkSDAvailable());
                }
                if (getErrorPresent(0) || getErrorPresent(1) || getErrorPresent(2)) {
                    int i10 = getErrorPresent(0) ? 3 : getErrorPresent(1) ? 2 : (getErrorPresent(2) && SUtils.getPreferenceBoolean("canSendInvalidFilesEvent", false, mPreferencesName)) ? 4 : -1;
                    if (i10 != -1) {
                        this.f20020r1.installerErrorEvent(266538, i10);
                    }
                }
                if (getErrorPresent(0) || getErrorPresent(1)) {
                    N(4);
                } else if (getErrorPresent(3)) {
                    N(20);
                } else if (!getErrorPresent(2)) {
                    this.f19961c1 = 9;
                } else if (r() <= 0) {
                    addErrorNumber(201);
                    N(14);
                } else if (isWifiAlive() || !t() || this.f19983i0) {
                    N(9);
                } else {
                    N(5);
                }
                break;
            case 9:
                for (DownloadComponent downloadComponent3 : this.f20050z) {
                    if (downloadComponent3.getVersionInt() != SUtils.getPreferenceInt("CurrentVersion" + downloadComponent3.getName(), 0, mPreferencesName)) {
                        downloadComponent3.UpdateVersion();
                        SUtils.setPreference("CurrentVersion" + downloadComponent3.getName(), Integer.valueOf(downloadComponent3.getVersionInt()), mPreferencesName);
                        SUtils.setPreference("IsGenericBuild" + downloadComponent3.getName(), Boolean.valueOf(downloadComponent3.isGenericBuild()), mPreferencesName);
                    }
                }
                SaveDateLastUpdate(DATA_PATH);
                N(13);
                break;
            case 10:
                if (this.f20042x.equals("")) {
                    K();
                }
                if (this.f19970f) {
                    setErrorPresent(4, 0);
                    this.f19959c = 1;
                    this.f19966e = false;
                    for (DownloadComponent downloadComponent4 : this.f20050z) {
                        downloadComponent4.UpdateVersion();
                        SUtils.setPreference("CurrentVersion" + downloadComponent4.getName(), Integer.valueOf(this.f19959c), mPreferencesName);
                        SUtils.setPreference("IsGenericBuild" + downloadComponent4.getName(), Boolean.valueOf(this.f19966e), mPreferencesName);
                    }
                    this.f19961c1 = 3;
                } else {
                    for (DownloadComponent downloadComponent5 : this.f20050z) {
                        if (downloadComponent5.requestForNewVersion()) {
                            downloadComponent5.handleRequestForNewVersion();
                            if (downloadComponent5.getVersionInt() != SUtils.getPreferenceInt("CurrentVersion" + downloadComponent5.getName(), 0, mPreferencesName)) {
                                downloadComponent5.UpdateVersion();
                                SUtils.setPreference("CurrentVersion" + downloadComponent5.getName(), Integer.valueOf(downloadComponent5.getVersionInt()), mPreferencesName);
                                SUtils.setPreference("IsGenericBuild" + downloadComponent5.getName(), Boolean.valueOf(downloadComponent5.isGenericBuild()), mPreferencesName);
                            }
                        }
                    }
                    setErrorPresent(4, 0);
                    this.f19961c1 = 3;
                }
                break;
        }
        updateProgressBar();
        V();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void U() {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.U():void");
    }

    private void V() {
        int i10;
        int i11 = this.f19976g1;
        if (i11 != 12) {
            return;
        }
        if (i11 != 12 || (i10 = this.f19961c1) == 7 || (i10 == 5 && bIsPaused)) {
            float f10 = (float) (((this.N / 1024.0d) + ((double) this.R1)) / 1024.0d);
            float f11 = (float) (this.M / 1048576.0d);
            if (f10 > f11) {
                f10 = f11;
            }
            String strReplace = getString(R.string.f19619e).replace("{SIZE}", "" + this.Q.format(f10)).replace("{TOTAL_SIZE}", "" + this.Q.format((double) f11));
            boolean z10 = bIsPaused;
            if (!z10 && this.f19961c1 != 5) {
                runOnUiThread(new s(strReplace));
            } else if (z10) {
                O(12, strReplace, (int) ((this.M / 1024) + 1), ((int) (this.N / 1024)) + this.R1);
            }
        }
    }

    private int W() {
        if (this.f19976g1 == 20) {
            ProgressBar progressBar = (ProgressBar) findViewById(R.id.f19573m);
            Iterator it = this.f20050z.iterator();
            int infoFileLength = 0;
            while (it.hasNext()) {
                infoFileLength += ((DownloadComponent) it.next()).getInfoFileLength();
            }
            int size = infoFileLength + this.D.size();
            if (progressBar != null) {
                progressBar.setMax(size);
            }
        }
        this.M = 0L;
        this.N = 0L;
        this.G = 0L;
        m_iRealRequiredSize = 0L;
        this.R1 = 0;
        this.P = 0L;
        int i10 = 0;
        for (DownloadComponent downloadComponent : this.f20050z) {
            if (downloadComponent.validateFiles(this.L, this) == 1) {
                m_iRealRequiredSize += downloadComponent.getRealRequiredSize();
                i10 = 1;
            }
            this.M += downloadComponent.getTotalSize();
            this.N += downloadComponent.getDownloadedSize();
            ArrayList<String> soFiles = downloadComponent.getSoFiles();
            if (soFiles != null) {
                Iterator<String> it2 = soFiles.iterator();
                while (it2.hasNext()) {
                    addNativeLib(it2.next());
                }
            }
            if (!downloadComponent.fixedPath()) {
                this.P += downloadComponent.getMBRequired();
            }
        }
        if (this.f19976g1 == 20) {
            for (int i11 = 0; i11 < this.D.size(); i11++) {
                String name = ((com.gameloft.android.ANMP.GloftGGHM.installer.utils.e) this.D.get(i11)).getName();
                String folder = ((com.gameloft.android.ANMP.GloftGGHM.installer.utils.e) this.D.get(i11)).getFolder();
                Iterator it3 = this.f20050z.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((DownloadComponent) it3.next()).haveFile((com.gameloft.android.ANMP.GloftGGHM.installer.utils.e) this.D.get(i11))) {
                            break;
                        }
                    } else {
                        if (name.endsWith(".split_0001")) {
                            name = name.substring(0, name.lastIndexOf(46));
                        }
                        File file = new File((name.startsWith(C3411b4.i.Z) || name.startsWith("patch")) ? marketPath + folder.replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + name : DATA_PATH + folder.replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + name);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                }
                this.R1++;
                updateProgressBar();
            }
        }
        long j10 = this.P;
        if (j10 > 0) {
            L(j10);
        } else {
            L(0L);
        }
        return i10;
    }

    public static void addErrorNumber(int i10) {
        synchronized (m_objectToastLock) {
            try {
                if (!m_errorMessage.contains("" + i10)) {
                    m_errorMessage += " " + i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void addNativeLib(String str) {
        if (sNativeLibs.contains(str)) {
            return;
        }
        sNativeLibs.add(str);
    }

    private void b() {
        runOnUiThread(new v());
        while (this.f19995l0 != 2) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    private static void clearErrorHistory() {
        String str = m_errorMessage;
        m_prevErrorMessage = str;
        m_errorMessageToTrack = str;
        m_errorMessage = "";
    }

    private void d() {
        if (this.f20032u1 != 0) {
            if (this.f20044x1 == null) {
                this.f20044x1 = this.f20036v1.createWifiLock(1, "Installer");
            }
            if (!this.f20044x1.isHeld()) {
                this.f20044x1.acquire();
            }
            if (this.f20048y1 == null) {
                this.f20048y1 = ((PowerManager) getSystemService("power")).newWakeLock(1, "Installer_PowerLock");
            }
            if (this.f20048y1.isHeld()) {
                return;
            }
            this.f20048y1.acquire();
        }
    }

    private static void deleteExtraFile(int i10) {
        String preferenceString = SUtils.getPreferenceString("ExtraFile", "", mPreferencesName);
        if (preferenceString.equals("")) {
            return;
        }
        try {
            File file = new File(sd_folder + "/" + preferenceString);
            if (file.exists()) {
                file.delete();
                SUtils.setPreference("ExtraFile", "", mPreferencesName);
                SUtils.setPreference("ExtraFileSize", 0, mPreferencesName);
            }
        } catch (Exception unused) {
        }
    }

    private void e() {
        switch (this.f20021r2) {
            case 0:
            case 14:
            case 22:
            case 24:
                SUtils.ShowMessageFromID("CAN_GO_BACK", 300);
                break;
            case 2:
                buttonsAction(R.id.f19575o);
                break;
            case 5:
                buttonsAction(R.id.f19572l);
                break;
            case 7:
                buttonsAction(R.id.f19575o);
                break;
            case 8:
                buttonsAction(R.id.f19575o);
                break;
            case 9:
                buttonsAction(R.id.f19572l);
                break;
            case 10:
                buttonsAction(R.id.f19575o);
                break;
            case 13:
                buttonsAction(R.id.f19580t);
                break;
            case 15:
                buttonsAction(R.id.f19580t);
                break;
            case 16:
                buttonsAction(R.id.f19575o);
                break;
            case 17:
                buttonsAction(R.id.f19575o);
                break;
            case 18:
                buttonsAction(R.id.f19580t);
                break;
            case 20:
                buttonsAction(R.id.f19572l);
                break;
            case 21:
                buttonsAction(R.id.f19580t);
                break;
            case 23:
                buttonsAction(R.id.f19575o);
                break;
            case 27:
                buttonsAction(R.id.f19572l);
                break;
            case 29:
                buttonsAction(R.id.f19580t);
                break;
        }
    }

    private int g() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.GET_ACCOUNTS") != 0) {
            return 1;
        }
        try {
            return AccountManager.get(getApplicationContext()).getAccountsByType(AccountType.GOOGLE).length;
        } catch (Exception unused) {
            return 1;
        }
    }

    private static String getSDFolder() {
        return sd_folder;
    }

    private long h(String str) {
        boolean z10;
        try {
            File file = new File(str + "/");
            if (file.exists()) {
                z10 = false;
            } else {
                file.mkdirs();
                z10 = true;
            }
            StatFs statFs = new StatFs(str);
            this.F = (int) ((((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (z10 || file.list().length == 0) {
                if (file.getAbsolutePath().endsWith("/files") || file.getAbsolutePath().endsWith("/files/")) {
                    file.delete();
                    new File(file.getAbsolutePath().substring(0, file.getAbsolutePath().lastIndexOf("/files"))).delete();
                } else {
                    file.delete();
                }
            }
            setErrorPresent(0, 1);
            return this.F;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private void i(String str) {
        SUtils.createNoMedia(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        runOnUiThread(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        try {
            Thread.sleep(1000L);
        } catch (Exception unused) {
        }
        if (!this.f19981h2) {
            this.f19981h2 = true;
        }
        setResult(2);
        finish();
    }

    private void l() {
        try {
            Thread.sleep(1000L);
        } catch (Exception unused) {
        }
        setResult(1);
        finish();
    }

    private String m() {
        String str;
        String str2 = ((("1") + "1") + "1") + "0";
        int i10 = this.f20014q;
        if (i10 == 0) {
            str = str2 + "1";
        } else if (i10 == 1) {
            str = str2 + "0";
        } else if (i10 != 2) {
            str = str2 + "x";
        } else {
            str = str2 + "2";
        }
        return (str + "-google_market") + "-1622";
    }

    public static void makeLibExecutable(String str) {
        new File(str).setExecutable(true);
    }

    private int n() {
        Iterator it = this.f20050z.iterator();
        int infoFileLength = 0;
        while (it.hasNext()) {
            infoFileLength += ((DownloadComponent) it.next()).getInfoFileLength();
        }
        return infoFileLength;
    }

    private String o() {
        Context applicationContext = SUtils.getApplicationContext();
        int preferenceInt = SUtils.getPreferenceInt("count", 1, "license_check_counter");
        if (preferenceInt > 3) {
            return getString(R.string.f19665p1, this);
        }
        SUtils.setPreference(applicationContext, "count", Integer.valueOf(preferenceInt + 1), "license_check_counter");
        return getString(R.string.f19603a, this);
    }

    private String p() {
        if (epk == null) {
            epk = DefReader.getInstance().getPlainDef(CPK, KEY);
        }
        if (epk == null) {
            epk = DKEY;
        }
        return epk;
    }

    private Vector q() {
        DataInputStream dataInputStream;
        BufferedReader bufferedReader;
        Vector vector = new Vector();
        try {
            File externalFilesDir = getExternalFilesDir(null);
            if (externalFilesDir != null) {
                vector.add(externalFilesDir.getAbsolutePath());
                if (externalFilesDir.exists() || externalFilesDir.list().length == 0) {
                    externalFilesDir.delete();
                    new File(externalFilesDir.getAbsolutePath().substring(0, externalFilesDir.getAbsolutePath().lastIndexOf("/files"))).delete();
                }
            }
        } catch (Exception unused) {
        }
        try {
            dataInputStream = new DataInputStream(new FileInputStream("/proc/mounts"));
            bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
        } catch (Exception unused2) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            if (line.contains("/mnt/sdcard") || line.contains("/storage/sdcard")) {
                if (!line.contains("android_secure")) {
                    String strSubstring = line.substring(line.indexOf(32) + 1);
                    vector.add(strSubstring.substring(0, strSubstring.indexOf(32)) + "/Android/data/" + SUtils.getApplicationContext().getPackageName() + "/files");
                }
            }
            return vector;
        }
        bufferedReader.close();
        dataInputStream.close();
        return vector;
    }

    private int r() {
        Iterator it = this.f20050z.iterator();
        int requiredResourcesSize = 0;
        while (it.hasNext()) {
            requiredResourcesSize += ((DownloadComponent) it.next()).getRequiredResourcesSize();
        }
        return requiredResourcesSize;
    }

    private boolean s() {
        Iterator it = this.f20050z.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((DownloadComponent) it.next()).getRequiredResourcesValues(false)) {
                z10 = false;
            }
        }
        return z10;
    }

    public static void startGame() {
        sbStarted = true;
        m_sInstance.l();
    }

    private boolean t() {
        int i10 = this.f19987j0;
        if (i10 == -1) {
            return false;
        }
        if (i10 == 0) {
            return true;
        }
        long j10 = m_iRealRequiredSize;
        return j10 > 0 && ((int) (j10 >> 20)) >= i10;
    }

    private void u(String str) {
    }

    private void v() {
        String[] list = new File(SaveFolder).list();
        for (int i10 = 0; i10 < list.length; i10++) {
            if (list[i10].startsWith("pack") && list[i10].endsWith(".info")) {
                try {
                    this.D.addAll(new com.gameloft.android.ANMP.GloftGGHM.installer.utils.f(this).read(SaveFolder + "/" + list[i10]));
                } catch (Exception unused) {
                }
            }
        }
    }

    private void w() {
        if (this.f20034v == null) {
            this.f20034v = (NotificationManager) getSystemService("notification");
        }
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        this.f20037v2 = PendingIntent.getActivity(this, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        this.f20053z2 = PushBuilder.getBuilder(this);
        if (Build.VERSION.SDK_INT >= 26) {
            String str = SUtils.getApplicationContext().getPackageName() + "_channel_00";
            String string = getString(R.string.F1);
            if (TextUtils.isEmpty(string.toString())) {
                string = "GangstarVegasHD";
            }
            String string2 = getString(R.string.F1);
            String str2 = TextUtils.isEmpty(string2) ? "GangstarVegasHD" : string2;
            NotificationChannel notificationChannelA = androidx.browser.trusted.f.a(str, string, 3);
            notificationChannelA.setDescription(str2);
            notificationChannelA.setSound(null, null);
            notificationChannelA.enableLights(false);
            notificationChannelA.enableVibration(false);
            this.f20034v.createNotificationChannel(notificationChannelA);
            this.f20053z2.setChannel(str);
        }
        this.f20053z2.setTitle(getString(R.string.F1));
        this.f20053z2.setTime(System.currentTimeMillis());
        this.f20053z2.setContentIntent(this.f20037v2);
        this.f20053z2.setSilent(true);
    }

    private boolean x() {
        int iDetectConnectionType = AndroidUtils.DetectConnectionType();
        return iDetectConnectionType == 3 || iDetectConnectionType == 8;
    }

    private boolean y() {
        if (!new File(DATA_PATH).exists()) {
            return false;
        }
        String strA = A();
        boolean z10 = strA == null || strA.length() <= 0 || strA.compareTo("97031") != 0;
        if (z10) {
            SUtils.setPreference("ZipHasCRCtest", Boolean.TRUE, mPreferencesName);
        }
        return z10;
    }

    private void z(Button button) {
        runOnUiThread(new q(button));
    }

    public boolean CheckDayToUpdateNewVersion() {
        long j10;
        if (!new File(DATA_PATH + "InsTime").exists()) {
            SaveDateLastUpdate(DATA_PATH);
            return false;
        }
        String strReadFile = SUtils.ReadFile(DATA_PATH + "InsTime");
        if (strReadFile == null) {
            SaveDateLastUpdate(DATA_PATH);
            return false;
        }
        String[] strArrSplit = strReadFile.split("/");
        if (strArrSplit[0].equals("")) {
            SaveDateLastUpdate(DATA_PATH);
            return false;
        }
        try {
            j10 = Long.parseLong(strArrSplit[0]);
        } catch (NumberFormatException unused) {
            j10 = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (strArrSplit.length > 2) {
            SaveDateLastUpdate(DATA_PATH);
            return false;
        }
        long j11 = jCurrentTimeMillis - j10;
        if (j11 >= 604800) {
            SaveDateLastUpdate(DATA_PATH);
            return true;
        }
        if (j11 < 0) {
            SaveDateLastUpdate(DATA_PATH);
        }
        return false;
    }

    public String GetCurrentVersion(String str) {
        try {
            String[] strArrSplit = {""};
            if (!sUpdateAPK) {
                strArrSplit = str.split("SERVER_URL");
            }
            String str2 = strArrSplit[0].split("VERSION_AVAILABLE")[1];
            return str2.substring(2, str2.length() - 2);
        } catch (Exception unused) {
            return "3.1.4";
        }
    }

    public String GetLayoutName(int i10) {
        switch (i10) {
            case 0:
                return "LAYOUT_CHECKING_REQUIRED_FILES";
            case 1:
                return "LAYOUT_CONFIRM_3G";
            case 2:
                return "LAYOUT_CONFIRM_UPDATE";
            case 3:
                return "LAYOUT_CONFIRM_WAITING_FOR_WIFI";
            case 4:
                return "LAYOUT_DOWNLOAD_ANYTIME";
            case 5:
                return "LAYOUT_DOWNLOAD_FILES";
            case 6:
            case 11:
            case 12:
            case 25:
            case 26:
            case 28:
            default:
                return "Unknown Layout(" + i10 + ")";
            case 7:
                return "LAYOUT_DOWNLOAD_FILES_CANCEL_QUESTION";
            case 8:
                return "LAYOUT_DOWNLOAD_FILES_ERROR";
            case 9:
                return "LAYOUT_DOWNLOAD_FILES_NO_WIFI_QUESTION";
            case 10:
                return "LAYOUT_DOWNLOAD_FILES_QUESTION";
            case 13:
                return "LAYOUT_LICENSE_INFO";
            case 14:
                return "LAYOUT_LOGO";
            case 15:
                return "LAYOUT_MKP_DEVICE_NOT_SUPPORTED";
            case 16:
                return "LAYOUT_NO_DATA_CONNECTION_FOUND";
            case 17:
                return "LAYOUT_RETRY_UPDATE_VERSION";
            case 18:
                return "LAYOUT_SD_SPACE_INFO";
            case 19:
                return "LAYOUT_SEARCHING_FOR_NEW_VERSION";
            case 20:
                return "LAYOUT_SEARCHING_FOR_WIFI";
            case 21:
                return "LAYOUT_SUCCESS_DOWNLOADED";
            case 22:
                return "LAYOUT_VERIFYING_FILES";
            case 23:
                return "LAYOUT_WAITING_FOR_WIFI";
            case 24:
                return "LAYOUT_MAIN";
            case 27:
                return "LAYOUT_UNZIP_FILES";
            case 29:
                return "LAYOUT_NO_GP_ACCOUNT_DETECTED";
        }
    }

    public String GetUrl(String str) {
        return str.substring(str.indexOf(ProxyConfig.MATCH_HTTP));
    }

    void O(int i10, String str, int i11, int i12) {
        if (i10 == 12) {
            try {
                if (System.currentTimeMillis() - this.f20041w2 <= this.f20045x2) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (this.f20053z2 == null) {
            w();
        }
        switch (i10) {
            case 12:
                this.f20053z2.setMessage(str);
                this.f20053z2.setProgress(i11, i12, false);
                break;
            case 13:
                this.f20053z2.setMessage(getString(R.string.f19609b1));
                this.f20053z2.setProgress(0, 0, false);
                Q(getString(R.string.f19609b1));
                break;
            case 14:
                this.f20053z2.setMessage(getString(R.string.f19605a1));
                this.f20053z2.setProgress(0, 0, false);
                Q(getString(R.string.f19605a1));
                break;
        }
        this.f20041w2 = System.currentTimeMillis();
        this.f20034v.notify(7176, this.f20053z2.build());
    }

    void Q(String str) {
        R(null, str);
    }

    void R(String str, String str2) {
        this.f20049y2.post(new h(str2, str));
    }

    public boolean SaveDateLastUpdate(String str) {
        SUtils.WriteFile(str + "InsTime", String.format("%d/", Long.valueOf(System.currentTimeMillis() / 1000)));
        return true;
    }

    void a() {
        this.f20013p2 = -1;
    }

    public int activateWifi() {
        HttpClient httpClient;
        int i10 = this.L1;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            if (isWifiAlive() || x()) {
                                this.M1 = -1;
                                this.L1 = 0;
                                this.f20032u1 = 1;
                                N(12);
                                this.f20052z1 = true;
                                i11 = 1;
                            } else {
                                this.L1--;
                                this.M1++;
                                try {
                                    Thread.sleep(1000L);
                                } catch (Exception unused) {
                                }
                                if (this.M1 > 30) {
                                    if (this.U1 == null && (httpClient = this.f19967e0) != null) {
                                        httpClient.close();
                                        this.f19967e0 = null;
                                    }
                                    this.L1 = -1;
                                    this.M1 = 0;
                                    i11 = -1;
                                }
                            }
                        }
                    } else if (this.f20036v1.getConnectionInfo() != null || x()) {
                        this.M1 = 0;
                    } else {
                        this.L1--;
                        this.M1++;
                        try {
                            Thread.sleep(1000L);
                        } catch (Exception unused2) {
                        }
                        if (this.M1 > 30) {
                            HttpClient httpClient2 = this.f19967e0;
                            if (httpClient2 != null) {
                                httpClient2.close();
                                this.f19967e0 = null;
                            }
                            i11 = -1;
                        }
                    }
                } else if (!this.f20044x1.isHeld()) {
                    this.f20044x1.acquire();
                    this.L1--;
                }
            } else if (this.f20044x1 == null) {
                this.f20044x1 = this.f20036v1.createWifiLock(1, "Installer");
                this.L1--;
            }
        } else if (!this.f20036v1.isWifiEnabled()) {
            this.f20036v1.setWifiEnabled(true);
            this.L1--;
        }
        this.L1++;
        return i11;
    }

    public void buttonsAction(int i10) {
        int i11 = this.f20021r2;
        if (i11 == 2) {
            if (i10 == R.id.f19580t) {
                F("0.0.1");
                N(30);
                return;
            } else {
                if (i10 == R.id.f19575o) {
                    XPlayer xPlayer = this.W1;
                    if (xPlayer != null && xPlayer.f19292e) {
                        this.J1 = false;
                        N(21);
                        return;
                    }
                    N(21);
                }
                return;
            }
        }
        if (i11 == 5) {
            if (i10 == R.id.f19572l && this.f19976g1 == 12) {
                HashMap map = new HashMap();
                int iCurrentTimeMillis = ((int) (System.currentTimeMillis() - this.f20024s1)) / 1000;
                long j10 = this.N;
                int i12 = this.R1;
                float f10 = (float) (((j10 / 1024.0d) + ((double) i12)) / 1024.0d);
                map.put("download_size", Float.valueOf(f10));
                map.put("remaining_size", Float.valueOf(((this.M / 1024.0f) / 1024.0f) - f10));
                map.put("user_space", Float.valueOf((AndroidUtils.GetDiskFreeSpace(AndroidUtils.RetrieveSDCardPath()) / 1024.0f) / 1024.0f));
                map.put("uncompressed_size", Float.valueOf(this.P));
                map.put("download_speed", Float.valueOf(((float) ((j10 / 1024.0d) + ((double) i12))) / ((System.currentTimeMillis() - this.f20024s1) / 1000.0f)));
                map.put("time_spent", Integer.valueOf(iCurrentTimeMillis));
                this.f20020r1.installerStatusEvent(2, map);
                this.f19964d1 = this.f19961c1;
                this.f19961c1 = 5;
                goToLayout(R.layout.f19590d, 7);
                return;
            }
            return;
        }
        if (i11 == 13) {
            if (i10 == R.id.f19580t) {
                this.J1 = false;
                N(21);
                k();
                return;
            }
            return;
        }
        if (i11 == 15) {
            if (i10 == R.id.f19580t) {
                this.J1 = false;
                N(21);
                k();
                return;
            }
            return;
        }
        if (i11 == 7) {
            if (i10 != R.id.f19580t) {
                if (i10 == R.id.f19575o && this.f19976g1 == 12) {
                    this.f19961c1 = this.f19964d1;
                    goToLayout(R.layout.f19591e, 5);
                    return;
                }
                return;
            }
            new g().start();
            this.J1 = false;
            N(21);
            k();
            try {
                this.J1 = false;
                destroyObjects();
                com.gameloft.android.ANMP.GloftGGHM.installer.utils.e eVar = (com.gameloft.android.ANMP.GloftGGHM.installer.utils.e) this.C.get(this.f19972f1);
                File file = new File(DATA_PATH + eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + eVar.getZipName());
                if (file.exists()) {
                    file.delete();
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i11 == 8) {
            if (i10 != R.id.f19580t) {
                if (i10 == R.id.f19575o) {
                    HttpClient httpClient = this.f19967e0;
                    if (httpClient != null) {
                        httpClient.close();
                        this.f19967e0 = null;
                    }
                    this.J1 = false;
                    N(21);
                    return;
                }
                return;
            }
            this.f19972f1 = 0;
            destroyObjects();
            if (isWifiAlive()) {
                N(12);
                return;
            }
            addErrorNumber(244);
            if (t()) {
                N(5);
                return;
            } else if (this.f20014q == 0) {
                N(12);
                return;
            } else {
                N(6);
                return;
            }
        }
        if (i11 == 9) {
            if (i10 == R.id.f19580t) {
                N(6);
                return;
            }
            if (i10 != R.id.f19575o) {
                if (i10 == R.id.f19572l) {
                    this.J1 = false;
                    N(21);
                    return;
                }
                return;
            }
            if (this.f20014q == 1) {
                this.J1 = false;
                N(21);
                return;
            }
            if (this.f20036v1.isWifiEnabled() && getApplicationContext().getPackageManager().checkPermission("android.permission.CHANGE_WIFI_STATE", SUtils.getApplicationContext().getPackageName()) == 0) {
                this.f20036v1.setWifiEnabled(false);
                try {
                    Thread.sleep(70L);
                } catch (Exception unused2) {
                }
                this.A1 = true;
            }
            if (!isOtherNetAlive()) {
                Intent intent = new Intent("android.settings.WIRELESS_SETTINGS");
                intent.setFlags(268435456);
                startActivity(intent);
                this.f20022s = true;
                return;
            }
            this.f20032u1 = 0;
            this.f19983i0 = true;
            if (t()) {
                N(12);
                return;
            } else {
                N(9);
                return;
            }
        }
        if (i11 == 17) {
            if (i10 == R.id.f19580t) {
                N(24);
                return;
            } else {
                if (i10 == R.id.f19575o) {
                    this.X = 0;
                    N(21);
                    return;
                }
                return;
            }
        }
        if (i11 == 18) {
            if (i10 == R.id.f19580t) {
                this.J1 = false;
                N(21);
                k();
                return;
            }
            return;
        }
        switch (i11) {
            case 27:
                if (i10 == R.id.f19572l) {
                    goToLayout(R.layout.f19590d, 28);
                }
                break;
            case 28:
                if (i10 == R.id.f19580t) {
                    this.f19971f0 = true;
                    N(21);
                    k();
                } else if (i10 == R.id.f19575o) {
                    goToLayout(R.layout.f19591e, 27);
                }
                break;
            case 29:
                if (i10 == R.id.f19580t) {
                    this.J1 = false;
                    N(21);
                    k();
                }
                break;
        }
    }

    void c(int i10) {
        int i11;
        try {
            int size = getButtonList().size();
            if (size > 0) {
                if (i10 != 19 && i10 != 22) {
                    if (i10 != 20 && i10 != 21) {
                        if (i10 != 96 || (i11 = this.f20013p2) < 0 || i11 >= size) {
                            return;
                        }
                        z(getButtonList().get(this.f20013p2));
                        return;
                    }
                    int i12 = this.f20013p2 - 1;
                    this.f20013p2 = i12;
                    if (i12 < 0) {
                        this.f20013p2 = 0;
                    }
                    I(getButtonList().get(this.f20013p2));
                    return;
                }
                int i13 = this.f20013p2 + 1;
                this.f20013p2 = i13;
                if (i13 >= size) {
                    this.f20013p2 = size - 1;
                }
                I(getButtonList().get(this.f20013p2));
            }
        } catch (Exception unused) {
        }
    }

    public boolean canReach(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        new y(str).start();
        while (isReached == null && System.currentTimeMillis() - jCurrentTimeMillis < C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
        }
        if (isReached == null) {
            isReached = Boolean.FALSE;
        }
        return isReached.booleanValue();
    }

    public void cancelDialog() {
        AlertDialog alertDialog = m_Dialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void changeWiFiListener(Context context) {
        this.f19993k2 = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        context.registerReceiver(this.f19993k2, intentFilter);
    }

    public int checkSDAvailable() {
        StatFs statFs;
        StatFs statFs2;
        File file;
        this.G = 0L;
        StatFs statFs3 = null;
        try {
            String preferenceString = SUtils.getPreferenceString("SDFolder", "", mPreferencesName);
            File file2 = preferenceString.contains(SUtils.getApplicationContext().getPackageName()) ? new File(preferenceString.substring(0, preferenceString.indexOf(SUtils.getApplicationContext().getPackageName()))) : preferenceString == SUtils.getSDFolder() ? new File("/sdcard/") : new File(preferenceString);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            statFs2 = new StatFs(file2.getAbsolutePath());
            try {
                long blockSize = (int) ((((long) statFs2.getBlockSize()) * ((long) statFs2.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                this.F = blockSize;
                if (blockSize == 0 && !getErrorPresent(0)) {
                    setErrorPresent(0, hasSDCard());
                }
                if (marketPath.contains(SUtils.getApplicationContext().getPackageName())) {
                    String str = marketPath;
                    file = new File(str.substring(0, str.indexOf(SUtils.getApplicationContext().getPackageName())));
                } else {
                    file = marketPath == SUtils.getSDFolder() ? new File("/sdcard/") : new File(marketPath);
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                statFs = new StatFs(file.getAbsolutePath());
                try {
                    this.H = (int) ((((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                } catch (Exception unused) {
                    statFs3 = statFs2;
                    this.F = 0L;
                    this.H = 0L;
                    statFs2 = statFs3;
                }
            } catch (Exception unused2) {
                statFs = null;
            }
        } catch (Exception unused3) {
            statFs = null;
        }
        this.I = 0L;
        for (DownloadComponent downloadComponent : this.f20050z) {
            if (downloadComponent.getName().startsWith(C3411b4.i.Z) || downloadComponent.getName().startsWith("patch")) {
                this.I += downloadComponent.getMBRequiredJustArhive();
            } else {
                this.G += downloadComponent.getMBRequired();
            }
        }
        long j10 = this.G;
        if (j10 > 0) {
            this.G = j10;
        }
        if (statFs2 == null || statFs == null) {
            this.G = this.I;
        } else if (statFs2.getBlockSize() == statFs.getBlockSize() && statFs2.getAvailableBlocks() == statFs.getAvailableBlocks() && statFs2.getBlockCount() == statFs.getBlockCount()) {
            long j11 = this.G + this.I;
            this.G = j11;
            if (j11 >= this.F) {
                return 1;
            }
        } else {
            long j12 = this.F;
            if (j12 > 0 && this.G >= j12) {
                this.I = 0L;
                return 1;
            }
            long j13 = this.I;
            if (j13 >= this.H) {
                this.G = j13;
                return 1;
            }
        }
        return 0;
    }

    public void destroyObjects() {
        try {
            FileOutputStream fileOutputStream = this.B1;
            if (fileOutputStream != null) {
                fileOutputStream.close();
                this.B1 = null;
            }
            HttpClient httpClient = this.f19967e0;
            if (httpClient != null) {
                httpClient.close();
            }
        } catch (Exception unused) {
        }
    }

    void f() {
        if (this.f20034v == null) {
            this.f20034v = (NotificationManager) getSystemService("notification");
        }
        this.f20034v.cancel(7176);
    }

    public ArrayList<Button> getButtonList() {
        return this.f20009o2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getDataServerUrl(int r15) {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.getDataServerUrl(int):java.lang.String");
    }

    public boolean getErrorPresent(int i10) {
        return this.f20028t1[i10] == 1;
    }

    public String getInstallerDataCenter() {
        this.V1 = new Device();
        XPlayer xPlayer = new XPlayer(this.V1);
        this.W1 = xPlayer;
        xPlayer.sendDataCenterRequest();
        while (!this.W1.handleDataCenterRequest()) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
        }
        if (XPlayer.getWHTTP().f19311i == null) {
            this.f20020r1.installerErrorEvent(266538, 0);
            return "";
        }
        if (XPlayer.getLastErrorCode() == 0) {
            try {
                JSONArray jSONArray = new JSONArray(XPlayer.getWHTTP().f19311i);
                String string = null;
                String string2 = null;
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (string == null) {
                        string = jSONObject.getString("name");
                        string2 = jSONObject.getString("status");
                        jSONObject.getString("preferred");
                    } else if (jSONObject.getString("preferred").equals("true")) {
                        string = jSONObject.getString("name");
                        string2 = jSONObject.getString("status");
                        jSONObject.getString("preferred");
                        if (string != null) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                if (string2.equals(AppMeasurementSdk.ConditionalUserProperty.ACTIVE) && string != null) {
                    return string;
                }
            } catch (Exception unused2) {
                this.f20020r1.installerErrorEvent(266538, 0);
                return "";
            }
        }
        this.f20020r1.installerErrorEvent(266538, 0);
        return "";
    }

    public String getInstallerResourcesURL(String str) {
        this.V1 = new Device();
        XPlayer xPlayer = new XPlayer(this.V1);
        this.W1 = xPlayer;
        xPlayer.sendInstallerResourcesURLRequest(str);
        while (!this.W1.handleInstallerResourcesURLRequest()) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
        }
        if (XPlayer.getWHTTP().f19311i == null) {
            this.f20020r1.installerErrorEvent(266538, 1);
            return "";
        }
        if (XPlayer.getLastErrorCode() == 0) {
            try {
                JSONArray jSONArray = new JSONArray(C3411b4.j.f36700d + XPlayer.getWHTTP().f19311i + C3411b4.j.f36702e);
                String string = jSONArray.length() > 0 ? jSONArray.getJSONObject(0).getString("ecomm_api_root") : null;
                if (string != null) {
                    return string;
                }
            } catch (Exception unused2) {
                this.f20020r1.installerErrorEvent(266538, 1);
                return "";
            }
        }
        this.f20020r1.installerErrorEvent(266538, 1);
        return "";
    }

    public String getRealSizeNeddedString(String str) {
        return str.replace("$", "" + ((this.E / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + 1));
    }

    public String getStringFormated(int i10, String str, String str2) {
        String string = getString(i10);
        if (str == null) {
            str = "{SIZE}";
        }
        return string.replace(str, str2);
    }

    public int getWifiMode() {
        String strOvWifiMode = ovWifiMode();
        if (strOvWifiMode != null) {
            if (strOvWifiMode.equals("WIFI_ONLY") || strOvWifiMode.equals("TRUE")) {
                if (mDeviceInfo.getPhoneType() == 2 || !(mDeviceInfo.getSimState() == 1 || mDeviceInfo.getSimState() == 0)) {
                    this.f19987j0 = 0;
                } else {
                    this.f19987j0 = -1;
                }
                return 1;
            }
            if (strOvWifiMode.equals("WIFI_3G") || strOvWifiMode.equals("FALSE")) {
                return 0;
            }
            if (strOvWifiMode.equals("WIFI_3G_ORANGE_IL")) {
                return 2;
            }
        }
        if (mDeviceInfo.getPhoneType() != 2 && (mDeviceInfo.getSimState() == 1 || mDeviceInfo.getSimState() == 0)) {
            return 1;
        }
        this.V1 = new Device();
        XPlayer xPlayer = new XPlayer(this.V1);
        this.W1 = xPlayer;
        xPlayer.sendWifiModeRequest();
        while (!this.W1.handleWifiModeRequest()) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
        }
        if (XPlayer.getWHTTP().f19311i != null && XPlayer.getLastErrorCode() == 0) {
            if (XPlayer.getWHTTP().f19311i.contains("|")) {
                try {
                    this.f19987j0 = Integer.parseInt(XPlayer.getWHTTP().f19311i.split("\\|")[1]);
                } catch (Exception unused2) {
                    this.f19987j0 = -1;
                }
            }
            if (XPlayer.getWHTTP().f19311i.contains("WIFI_ONLY")) {
                this.f19987j0 = 0;
                return 1;
            }
            if (!XPlayer.getWHTTP().f19311i.contains("WIFI_3G") && XPlayer.getWHTTP().f19311i.contains("WIFI_3G_ORANGE_IL")) {
                return 2;
            }
        }
        return 0;
    }

    public void goToLayout(int i10, int i11) {
        setButtonList(new ArrayList<>());
        getButtonList().clear();
        runOnUiThread(new e(i10, i11, getApplicationContext()));
    }

    public int hasSDCard() {
        String externalStorageState = Environment.getExternalStorageState();
        return ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) ? 0 : 1;
    }

    public void initWifiListener() {
        this.f19997l2 = true;
        if (this.f19993k2 == null) {
            this.f20005n2 = true;
            changeWiFiListener(this);
        }
    }

    public boolean isEnoughInternalSpace() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        statFs.getBlockSize();
        statFs.getAvailableBlocks();
        return true;
    }

    public boolean isOtherNetAlive() {
        int iDetectConnectionType = AndroidUtils.DetectConnectionType();
        return (this.f20014q == 1 || iDetectConnectionType == 0 || iDetectConnectionType == 9) ? false : true;
    }

    public boolean isWifiAlive() {
        int iDetectConnectionType = AndroidUtils.DetectConnectionType();
        return iDetectConnectionType == 1 || iDetectConnectionType == 3 || iDetectConnectionType == 6 || iDetectConnectionType == 8;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 700) {
            requestStatus = i11;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EnableEdgeToEdge(getWindow());
        try {
            int length = new File(AndroidUtils.RetrieveObbPath()).listFiles().length;
        } catch (Exception unused) {
            this.A = true;
        }
        SUtils.setActivity(this);
        FrameworkApplication.getContext(this);
        SUtils.checkNewVersionInstalled(SUtils.getApplicationContext());
        SaveFolder = SUtils.getSaveFolder();
        LIBS_PATH = SaveFolder + LIBS_PATH;
        this.f19974g = SaveFolder + this.f19974g;
        Intent intent = getIntent();
        if (SUtils.getPreferenceString("SDFolder", "", mPreferencesName).equals("")) {
            String strM = M();
            sd_folder = strM;
            SUtils.setPreference("SDFolder", strM, mPreferencesName);
        } else {
            sd_folder = SUtils.getPreferenceString("SDFolder", "", mPreferencesName);
        }
        DATA_PATH = sd_folder + "/";
        SUtils.getApplicationContext().getExternalFilesDir(null);
        if (intent != null && intent.getExtras() != null && intent.getExtras().getBoolean("finishGame")) {
            k();
            return;
        }
        this.f20049y2 = new Handler(Looper.getMainLooper());
        mView = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        mView.addView(new ProgressBar(this, null, android.R.attr.progressBarStyleLarge), layoutParams);
        mView.setBackgroundColor(Color.parseColor("#000000"));
        setContentView(mView);
        ViewCompat.setOnApplyWindowInsetsListener(mView, new a());
        m_portalCode = "google_market";
        this.f20036v1 = (WifiManager) getSystemService("wifi");
        mDeviceInfo = (TelephonyManager) getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        this.f20040w1 = (ConnectivityManager) getSystemService("connectivity");
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.c cVar = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.c();
        this.Y1 = cVar;
        cVar.readSettings(this);
        v();
        boolean zY = y();
        if (zY || this.f19970f) {
            if (zY) {
                SUtils.setPreference("siloCheckCount", 0, mPreferencesName);
                SUtils.setPreference("canSendInvalidFilesEvent", Boolean.FALSE, mPreferencesName);
            }
            String[] list = new File(SaveFolder).list();
            for (int i10 = 0; i10 < list.length; i10++) {
                if (list[i10].startsWith("pack") && list[i10].endsWith(".info")) {
                    try {
                        File file = new File(SaveFolder + "/" + list[i10]);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        this.X = 0;
        this.J1 = false;
        Tracking.init();
        m_sInstance = this;
        String overriddenSetting = SUtils.getOverriddenSetting(DATA_PATH + "profileQuality.txt", "OPTIONS_QUALITY");
        String overriddenSetting2 = SUtils.getOverriddenSetting(DATA_PATH + "profileQuality.txt", "CHANGE");
        if (overriddenSetting != null) {
            if (overriddenSetting.equals("quality")) {
                AndroidUtils.f19388g = 0;
            } else if (overriddenSetting.equals("performance")) {
                AndroidUtils.f19388g = 1;
            } else {
                AndroidUtils.f19388g = 2;
            }
            if (overriddenSetting2 != null && overriddenSetting2.equals("1")) {
                AndroidUtils.writeGameOptions("optimal", 1);
            }
        }
        this.f20020r1 = new com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp.b();
        HashMap map = new HashMap();
        map.put("download_size", Float.valueOf((this.M / 1024.0f) / 1024.0f));
        map.put("uncompressed_size", Float.valueOf(this.P));
        map.put("user_space", Float.valueOf((AndroidUtils.GetDiskFreeSpace(AndroidUtils.RetrieveSDCardPath()) / 1024.0f) / 1024.0f));
        map.put("remaining_size", Float.valueOf(0.0f));
        map.put("download_speed", Float.valueOf(0.0f));
        map.put("time_spent", 0);
        this.f20020r1.installerStatusEvent(0, map);
        LowProfileListener.ActivateImmersiveMode(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected android.app.Dialog onCreateDialog(int r5) {
        /*
            r4 = this;
            android.app.AlertDialog$Builder r0 = r4.f19951a
            if (r0 != 0) goto L19
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r4)
            r4.f19951a = r0
            r1 = 0
            r0.setCancelable(r1)
            android.app.AlertDialog$Builder r0 = r4.f19951a
            com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$i r1 = new com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$i
            r1.<init>()
            r0.setOnKeyListener(r1)
        L19:
            if (r5 == 0) goto L77
            r0 = 1
            if (r5 == r0) goto L77
            r0 = 2
            if (r5 == r0) goto L2c
            r0 = 3
            if (r5 == r0) goto L77
            r0 = 4
            if (r5 == r0) goto L77
            r0 = 5
            if (r5 == r0) goto L2c
            goto Lb4
        L2c:
            android.app.AlertDialog$Builder r0 = r4.f19951a
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.Z0
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            android.app.AlertDialog$Builder r0 = r0.setTitle(r1)
            r1 = 17301543(0x1080027, float:2.4979364E-38)
            android.app.AlertDialog$Builder r0 = r0.setIcon(r1)
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.Y0
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            android.app.AlertDialog$Builder r0 = r0.setMessage(r1)
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.f19653m1
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$n r2 = new com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$n
            r2.<init>(r5)
            android.app.AlertDialog$Builder r0 = r0.setPositiveButton(r1, r2)
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.f19607b
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$m r2 = new com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$m
            r2.<init>(r5)
            r0.setNegativeButton(r1, r2)
            goto Lb4
        L77:
            java.lang.String r0 = r4.o()
            android.app.AlertDialog$Builder r1 = r4.f19951a
            int r2 = com.gameloft.android.ANMP.GloftGGHM.R.string.f19689v1
            java.lang.Object[] r3 = new java.lang.Object[]{r4}
            java.lang.String r2 = r4.getString(r2, r3)
            android.app.AlertDialog$Builder r1 = r1.setTitle(r2)
            android.app.AlertDialog$Builder r0 = r1.setMessage(r0)
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.f19701z
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$l r2 = new com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$l
            r2.<init>(r5)
            android.app.AlertDialog$Builder r0 = r0.setPositiveButton(r1, r2)
            int r1 = com.gameloft.android.ANMP.GloftGGHM.R.string.f19607b
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.String r1 = r4.getString(r1, r2)
            com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$j r2 = new com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller$j
            r2.<init>(r5)
            r0.setNegativeButton(r1, r2)
        Lb4:
            android.app.AlertDialog$Builder r5 = r4.f19951a
            android.app.AlertDialog r5 = r5.create()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.onCreateDialog(int):android.app.Dialog");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        HttpClient httpClient = this.f19967e0;
        if (httpClient != null) {
            httpClient.close();
            this.f19967e0 = null;
        }
        B();
        m_sInstance = null;
        mView = null;
        this.f19963d0 = null;
        if (sbStarted) {
            return;
        }
        k();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        LowProfileListener.onKeyDown(this, i10);
        if (i10 == 25 || i10 == 24 || i10 == 27) {
            return false;
        }
        c(i10);
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if ((i10 != 4 && i10 != 97) || keyEvent.getRepeatCount() != 0) {
            return (i10 == 25 || i10 == 24 || i10 == 27) ? false : true;
        }
        e();
        return true;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        bIsPaused = true;
        cancelDialog();
        B();
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i10, Dialog dialog) {
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    protected void onResume() {
        int i10 = this.f20021r2;
        if (i10 != -1) {
            goToLayout(this.f20025s2, i10);
        }
        super.onResume();
        bIsPaused = false;
        if (this.f20014q == 1 && this.f20022s && this.f19976g1 != 1) {
            if (isWifiAlive()) {
                N(12);
            }
            this.f20022s = false;
        }
        f();
        this.Q = new DecimalFormat("#,##0.00");
        d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.Y) {
            return;
        }
        this.Y = true;
        this.f19963d0 = getAssets();
        new Thread(this).start();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        B();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        int i10;
        int i11 = m_toastSize;
        if (i11 == 0 && i11 == 0) {
            m_toastSize = ((int) (getResources().getDimension(R.dimen.f19556a) / getResources().getDisplayMetrics().density)) + 25 + m_toastExtra;
        }
        int action = motionEvent.getAction();
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        defaultDisplay.getHeight();
        if (!ViewConfiguration.get(getApplicationContext()).hasPermanentMenuKey()) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                int i12 = displayMetrics.widthPixels;
                if (i12 > width) {
                    width = i12;
                }
            } catch (Exception unused) {
                width = defaultDisplay.getWidth();
            }
        }
        if (motionEvent.getX() >= m_toastSize || motionEvent.getY() >= m_toastSize) {
            if (motionEvent.getX() >= width || motionEvent.getX() <= width - m_toastSize || motionEvent.getY() >= m_toastSize) {
                statePressC = false;
                statePressB = false;
                statePressA = false;
                rightTapCount = 0;
            } else {
                leftTapCount = 0;
                if (action == 1) {
                    if (System.currentTimeMillis() - startTime < m_delayTime) {
                        boolean z10 = statePressA;
                        if (z10 && !statePressB) {
                            startTime = System.currentTimeMillis();
                            statePressB = true;
                        } else {
                            if (z10 && statePressB && statePressC) {
                                statePressC = false;
                                statePressB = false;
                                statePressA = false;
                                m_Dialog = new AlertDialog.Builder(this).setNeutralButton("Close", (DialogInterface.OnClickListener) null).create();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Configuration: " + m());
                                sb2.append("\nInstallation Path: " + DATA_PATH);
                                sb2.append("\nGEF Installation Path: " + Environment.getExternalStorageDirectory() + "/Android/obb/" + SUtils.getApplicationContext().getPackageName());
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("\nBiggest file: ");
                                if (pack_biggestFile != -1) {
                                    str = new DecimalFormat("#,##0.00").format((pack_biggestFile >> 10) / 1024.0d) + " MB";
                                } else {
                                    str = "";
                                }
                                sb3.append(str);
                                sb2.append(sb3.toString());
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("\nNumber of files: ");
                                int i13 = pack_NoFiles;
                                sb4.append(i13 != -1 ? Integer.valueOf(i13) : "");
                                sb2.append(sb4.toString());
                                m_Dialog.setMessage(sb2.toString());
                                m_Dialog.setTitle("AndroidFramework revision 6.9.6.");
                                m_Dialog.show();
                                return true;
                            }
                            statePressC = false;
                            statePressB = false;
                            statePressA = false;
                        }
                    } else {
                        statePressC = false;
                        statePressB = false;
                        statePressA = false;
                        rightTapCount = 0;
                    }
                }
            }
        } else if (action == 1) {
            if (leftTapCount == 0 || System.currentTimeMillis() - startTime < m_delayTime) {
                leftTapCount++;
                startTime = System.currentTimeMillis();
                boolean z11 = statePressA;
                if (!z11 && !statePressB && !statePressC) {
                    statePressA = true;
                } else if (z11 && statePressB && !statePressC) {
                    statePressC = true;
                } else {
                    statePressC = false;
                    statePressB = false;
                    statePressA = true;
                }
                if (leftTapCount == TAP_COUNT_MAX) {
                    leftTapCount = 0;
                    if (m_prevErrorMessage != "" && ((i10 = this.f19976g1) == 1 || i10 == 14 || i10 == 5 || i10 == 31)) {
                        StringBuilder sb5 = new StringBuilder();
                        m_Dialog = new AlertDialog.Builder(this).setNeutralButton("Close", (DialogInterface.OnClickListener) null).create();
                        sb5.append("Configuration: " + m());
                        sb5.append("\nDevice: " + Build.MANUFACTURER + " " + Build.MODEL + " " + Build.VERSION.RELEASE);
                        sb5.append("\nGame: " + getString(R.string.F1) + " 9.7.0");
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("\nError:");
                        sb6.append(m_prevErrorMessage);
                        sb5.append(sb6.toString());
                        m_Dialog.setMessage(sb5.toString());
                        m_Dialog.setTitle("AndroidFramework revision 6.9.6.");
                        m_Dialog.show();
                        return true;
                    }
                }
            } else {
                leftTapCount = 0;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        if (z10) {
            LowProfileListener.ActivateImmersiveMode(this);
        }
        this.f19985i2 = z10;
        s_isPauseGame = !z10;
        this.f19960c0 = System.currentTimeMillis();
    }

    public String ovWifiMode() {
        String overriddenSetting = SUtils.getOverriddenSetting(DATA_PATH + "qaTestingConfigs.txt", "WIFI_MODE");
        if (overriddenSetting == null) {
            overriddenSetting = SUtils.getOverriddenSetting(marketPath + "/qaTestingConfigs.txt", "WIFI_MODE");
        }
        if (overriddenSetting != null) {
            return overriddenSetting;
        }
        return null;
    }

    public void pushHashMapResource() {
        try {
            if (com.gameloft.android.ANMP.GloftGGHM.installer.e.f20134c != null) {
                return;
            }
            com.gameloft.android.ANMP.GloftGGHM.installer.e.f20134c = new HashMap();
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(sd_folder + "/d_o_w_n_l_o_a_d_e_d.txt"));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    dataInputStream.close();
                    return;
                }
                com.gameloft.android.ANMP.GloftGGHM.installer.e.f20134c.put(line, line);
            }
        } catch (Exception unused) {
        }
    }

    public void readInstallerResource() {
        this.I1 = Build.MANUFACTURER + Build.MODEL;
        pack_biggestFile = -1L;
        pack_NoFiles = 0;
        for (DownloadComponent downloadComponent : this.f20050z) {
            downloadComponent.readResources(this);
            pack_NoFiles += downloadComponent.getFilesNo();
            if (pack_biggestFile < downloadComponent.getBiggestFileSize()) {
                pack_biggestFile = downloadComponent.getBiggestFileSize();
            }
        }
    }

    public void removeWifiListener() {
        BroadcastReceiver broadcastReceiver = this.f19993k2;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
            this.f19993k2 = null;
        }
    }

    public void resetErrorPresent() {
        int i10 = 0;
        while (true) {
            int[] iArr = this.f20028t1;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        int i11;
        goToLayout(R.layout.f19594h, 14);
        this.f19976g1 = 0;
        this.f19961c1 = 0;
        this.X = 0;
        this.J1 = true;
        this.O1 = false;
        this.Q = new DecimalFormat("#,##0.00");
        G();
        while (this.f19976g1 != 21 && !sbStarted) {
            this.G1 = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bIsPaused) {
                int i12 = this.f19976g1;
                if ((i12 != 12 && i12 != 20) || (i12 == 12 && (i11 = this.f19961c1) != 7 && i11 != 5)) {
                    try {
                        Thread.sleep(50L);
                    } catch (Exception unused) {
                    }
                } else if (i12 == 12 && this.f19961c1 == 7) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused2) {
                    }
                }
            }
            update();
            if (this.f19976g1 != 12 || this.f19961c1 != 7) {
                Thread.sleep(30L);
            } else if (System.currentTimeMillis() - jCurrentTimeMillis == 0) {
                try {
                    Thread.sleep(50L);
                } catch (Exception unused3) {
                }
            } else {
                Thread.sleep(50 / (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            this.G1 = true;
        }
        if (this.X == 0 && this.J1) {
            new File(LIBS_PATH + "/libsampleSandBox.so");
            if (sNativeLibs.size() > 0) {
                Iterator<String> it = sNativeLibs.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    try {
                        i10++;
                        System.load(LIBS_PATH + it.next());
                    } catch (Exception unused4) {
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                System.loadLibrary("Gangstar4");
            }
            new File(LIBS_PATH + "/libsampleSandBox.so");
            if (getApplicationContext().getPackageManager().checkPermission("android.permission.CHANGE_WIFI_STATE", SUtils.getApplicationContext().getPackageName()) == 0) {
                if (this.f20052z1) {
                    this.f20036v1.setWifiEnabled(false);
                } else if (this.A1) {
                    this.f20036v1.setWifiEnabled(true);
                }
            }
            i(DATA_PATH);
            i(marketPath);
            Tracking.setFlag(17);
            Tracking.onLaunchGame(2);
            sbStarted = true;
            while (s_isPauseGame) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused5) {
                }
            }
        }
        if (this.X != 0 || !this.J1) {
            k();
            return;
        }
        String preferenceString = SUtils.getPreferenceString("SDFolder", "", mPreferencesName);
        if (preferenceString.equals("")) {
            L(0L);
            i(preferenceString);
            SaveDateLastUpdate(preferenceString);
        }
        l();
    }

    public void setButtonList(ArrayList<Button> arrayList) {
        this.f20009o2 = arrayList;
    }

    public void setErrorPresent(int i10, int i11) {
        this.f20028t1[i10] = i11;
    }

    public boolean unZip(String str, String str2, String str3, String str4, boolean z10) {
        String str5;
        String str6 = str4 + "/" + str3 + "/";
        try {
            ZipFile zipFile = new ZipFile(str2 + "/" + str);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            boolean z11 = false;
            while (enumerationEntries.hasMoreElements() && !this.f19971f0) {
                try {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName().endsWith(".so")) {
                        str5 = LIBS_PATH + zipEntryNextElement.getName();
                        addNativeLib(zipEntryNextElement.getName());
                    } else {
                        str5 = str6 + zipEntryNextElement.getName();
                    }
                    File file = new File(str5);
                    new File(file.getParent()).mkdirs();
                    if (file.exists() && !file.isDirectory()) {
                        if (!z10 || file.length() == zipEntryNextElement.getSize()) {
                            this.R1 = (int) (((long) this.R1) + (file.length() / 1024));
                            updateProgressBar();
                        } else {
                            file.delete();
                        }
                    }
                    if (!str5.endsWith("/")) {
                        z11 = true;
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                        byte[] bArr = new byte[16384];
                        FileOutputStream fileOutputStream = new FileOutputStream(str5);
                        if (str5.endsWith(".so")) {
                            makeLibExecutable(str5);
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 16384);
                        while (true) {
                            int i10 = bufferedInputStream.read(bArr, 0, 16384);
                            if (i10 == -1 || this.f19971f0) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i10);
                            this.R1 += i10 / 1024;
                            updateProgressBar();
                        }
                        updateProgressBar();
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        fileOutputStream.close();
                        bufferedInputStream.close();
                    }
                } catch (IOException unused) {
                    return z11;
                } catch (Exception unused2) {
                    return z11;
                }
            }
            return z11;
        } catch (IOException | Exception unused3) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0115 A[Catch: IOException | Exception -> 0x0122, IOException | Exception -> 0x0122, TRY_ENTER, TryCatch #0 {IOException | Exception -> 0x0122, blocks: (B:6:0x003a, B:7:0x0043, B:9:0x0049, B:11:0x005b, B:13:0x008b, B:16:0x00a3, B:18:0x00aa, B:20:0x00b9, B:22:0x00bf, B:24:0x00c5, B:39:0x0115, B:39:0x0115, B:41:0x0119, B:41:0x0119, B:12:0x0078), top: B:48:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean unZipCheck(java.lang.String[] r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.unZipCheck(java.lang.String[], java.lang.String, java.lang.String, java.lang.String, boolean):boolean");
    }

    public void unpackAzm(String str, String str2) {
        int i10;
        String str3 = str2;
        try {
            String str4 = str3 + "/pack.info";
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(str));
            com.gameloft.android.ANMP.GloftGGHM.installer.utils.f fVar = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.f(this);
            int i11 = dataInputStream.readInt();
            FileOutputStream fileOutputStream = new FileOutputStream(str4);
            int i12 = 0;
            while (true) {
                i10 = 32768;
                if (i12 >= i11) {
                    break;
                }
                int i13 = i11 - i12;
                if (i13 <= 32768) {
                    i10 = i13;
                }
                byte[] bArr = new byte[i10];
                dataInputStream.readFully(bArr);
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                i12 += i10;
            }
            fileOutputStream.close();
            Vector<com.gameloft.android.ANMP.GloftGGHM.installer.utils.e> vector = fVar.read(str4);
            int size = vector.size();
            com.gameloft.android.ANMP.GloftGGHM.installer.utils.a aVar = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.a(dataInputStream);
            byte[] bArr2 = new byte[32768];
            int i14 = 0;
            while (i14 < size) {
                if (this.f19971f0) {
                    return;
                }
                com.gameloft.android.ANMP.GloftGGHM.installer.utils.e eVarElementAt = vector.elementAt(i14);
                new File(str3 + "/" + eVarElementAt.getZipName());
                aVar.setMax(eVarElementAt.getZipLength());
                com.gameloft.android.ANMP.GloftGGHM.installer.utils.j jVar = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.j(aVar);
                ZipEntry nextEntry = jVar.getNextEntry();
                String str5 = str3 + "/" + eVarElementAt.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + nextEntry.getName();
                String parent = str5.endsWith("/") ? str5 : new File(str5).getParent();
                if (parent != null) {
                    File file = new File(parent);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                }
                if (str5.endsWith(".so")) {
                    str5 = LIBS_PATH + eVarElementAt.getName();
                    addNativeLib(eVarElementAt.getName());
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(str5);
                if (str5.endsWith(".so")) {
                    makeLibExecutable(str5);
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2, i10);
                int i15 = 0;
                while (true) {
                    int i16 = jVar.read(bArr2, 0, i10);
                    if (i16 <= -1) {
                        break;
                    }
                    i15 += i16;
                    bufferedOutputStream.write(bArr2, 0, i16);
                    i10 = 32768;
                }
                this.R1 += i15 / 1024;
                if (!bIsPaused) {
                    runOnUiThread(new k());
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                fileOutputStream2.close();
                jVar.closeEntry();
                aVar.skipToMax();
                aVar.resetPos();
                i14++;
                str3 = str2;
                i10 = 32768;
            }
        } catch (Exception unused) {
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public void update() {
        /*
            Method dump skipped, instruction units count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller.update():void");
    }

    public void updateProgressBar() {
        int i10;
        int i11 = this.f19976g1;
        if ((i11 == 12 || i11 == 20 || i11 == 41) && (i10 = this.f19961c1) != 5) {
            if ((i11 != 12 || i10 == 7) && !bIsPaused) {
                runOnUiThread(new r());
            }
        }
    }

    public boolean unZipCheck(String str, String str2, String str3, String str4, boolean z10) {
        String str5;
        String str6 = str4 + "/" + str3 + "/";
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(str2 + "/" + str).entries();
            boolean z11 = true;
            while (enumerationEntries.hasMoreElements()) {
                try {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName().endsWith(".so")) {
                        str5 = LIBS_PATH + zipEntryNextElement.getName();
                        addNativeLib(zipEntryNextElement.getName());
                    } else {
                        str5 = str6 + zipEntryNextElement.getName();
                    }
                    File file = new File(str5);
                    new File(file.getParent()).mkdirs();
                    if (!str5.endsWith("/")) {
                        this.R1 = (int) (((long) this.R1) + file.length());
                        boolean z12 = z10 ? !CRC.isValidChecksum(file.getAbsolutePath(), zipEntryNextElement.getCrc()) : false;
                        if (!file.isDirectory()) {
                            if (!file.exists()) {
                                z11 = false;
                            } else if (file.length() != zipEntryNextElement.getSize() || z12) {
                                file.delete();
                                z11 = false;
                            }
                        }
                        updateProgressBar();
                    }
                } catch (IOException unused) {
                    return z11;
                } catch (Exception unused2) {
                    return z11;
                }
            }
            return z11;
        } catch (IOException | Exception unused3) {
            return true;
        }
    }
}

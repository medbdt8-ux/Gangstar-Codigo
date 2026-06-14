package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.PowerManager$OnThermalStatusChangedListener;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.CrashlyticsUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.CutoutHelper;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.LowProfileListener;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.TopLayer;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.GooglePlayServicesUtils;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.JNIBridge;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.UtilsBatteryStateReceiver;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.UtilsNetworkStateReceiver;
import com.gameloft.android.ANMP.GloftGGHM.UnfoldBlocker.UnfoldBlocker;
import com.gameloft.antihack.AntihackUtils;

/* JADX INFO: loaded from: classes5.dex */
public class MainActivity extends AppCompatActivity implements SurfaceHolder.Callback {
    public static MainActivity G = null;
    private static UtilsNetworkStateReceiver H = null;
    private static UtilsBatteryStateReceiver I = null;
    private static boolean J = false;
    protected static Thread K;
    private static boolean L;
    private static boolean M;
    private static String N;
    private Point A;
    private boolean D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f19363u;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19358p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RelativeLayout f19359q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SurfaceView f19360r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t1.a f19361s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private t1.b f19362t = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f19364v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f19365w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CutoutHelper f19366x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Intent f19367y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f19368z = false;
    private boolean B = false;
    private boolean C = false;
    private String E = null;
    private g F = new g();

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            MainActivity mainActivity = MainActivity.this;
            mainActivity.f19365w = mainActivity.GetCurrentScreenOrientation();
        }
    }

    class b implements OnApplyWindowInsetsListener {
        b() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            MainActivity.this.f19366x = new CutoutHelper(windowInsetsCompat.getDisplayCutout());
            return windowInsetsCompat;
        }
    }

    class c implements PowerManager$OnThermalStatusChangedListener {
        c() {
        }

        public void onThermalStatusChanged(int i10) {
            JNIBridge.NativeOnThermalStatusChanged(i10);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.moveTaskToBack(true);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.finish();
            MainActivity.this.G();
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f19374a;

        f(boolean z10) {
            this.f19374a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.H(this.f19374a);
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f19376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Surface f19377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19379d;

        public g() {
            a();
        }

        private void a() {
            this.f19376a = false;
            this.f19377b = null;
            this.f19378c = 0;
            this.f19379d = 0;
        }

        public void RegisterUpdate(Surface surface, int i10, int i11) {
            this.f19376a = true;
            this.f19377b = surface;
            this.f19378c = i10;
            this.f19379d = i11;
        }

        public void Update() {
            if (this.f19376a) {
                JNIBridge.NativeSurfaceChanged(this.f19377b, this.f19378c, this.f19379d);
                a();
            }
        }
    }

    static {
        try {
            System.loadLibrary("Gangstar4");
            J = true;
        } catch (Throwable unused) {
            J = false;
        }
        L = false;
        M = true;
        N = "";
    }

    private void D() {
        E();
        F();
        LowProfileListener.ActivateImmersiveMode(this);
    }

    private void E() {
        this.f19361s = new t1.a();
        t1.b bVar = new t1.b();
        this.f19362t = bVar;
        bVar.StartDispatcher(this, this.f19359q);
    }

    private void F() {
        JNIBridge.NativeInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f19358p) {
            if (Build.VERSION.SDK_INT > 28) {
                Intent launchIntentForPackage = getBaseContext().getPackageManager().getLaunchIntentForPackage(getBaseContext().getPackageName());
                launchIntentForPackage.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                startActivity(launchIntentForPackage);
            } else {
                ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 900, PendingIntent.getActivity(this, 0, new Intent(getIntent()).replaceExtras((Bundle) null), 67141632));
            }
        }
        try {
            K.join(100L);
            K = null;
        } catch (Exception unused) {
        }
        Process.killProcess(Process.myPid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(boolean z10) {
        this.f19360r.setKeepScreenOn(z10);
    }

    private void I() {
        this.f19359q = new RelativeLayout(this);
        SurfaceView surfaceView = new SurfaceView(this);
        this.f19360r = surfaceView;
        surfaceView.addOnLayoutChangeListener(new a());
        this.f19360r.setEnabled(true);
        this.f19360r.setFocusable(true);
        this.f19360r.setFocusableInTouchMode(true);
        this.f19360r.getHolder().addCallback(this);
        this.f19359q.addView(this.f19360r);
        setContentView(this.f19359q);
        ViewCompat.setOnApplyWindowInsetsListener(this.f19359q, new b());
        TopLayer.SetContainer(this.f19359q);
        if (Build.VERSION.SDK_INT >= 29) {
            ((PowerManager) getSystemService("power")).addThermalStatusListener(new c());
        }
        this.f19365w = GetCurrentScreenOrientation();
    }

    public static void disableAppShortcutFlag() {
        L = false;
    }

    public static Activity getActivityContext() {
        return G;
    }

    public static String getAppShortcutMenu() {
        return N;
    }

    public static boolean isLaunchFromAppShortcuts() {
        return L;
    }

    public void ExitApplication(boolean z10) {
        this.f19358p = z10;
        runOnUiThread(new e());
    }

    public int GetCachedScreenOrientation() {
        return this.f19365w;
    }

    public int GetCurrentScreenOrientation() {
        int rotation = getWindowManager().getDefaultDisplay().getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i11 > i10) || ((rotation == 1 || rotation == 3) && i10 > i11)) {
            if (rotation != 0 && rotation != 1 && rotation != 2 && rotation == 3) {
                return 8;
            }
        } else if (rotation != 0 && rotation != 1 && rotation == 2) {
            return 8;
        }
        return 0;
    }

    public boolean IsNativeInitialized() {
        return J;
    }

    public void MinimizeApplication() {
        runOnUiThread(new d());
    }

    public void SetKeepScreenOn(boolean z10) {
        runOnUiThread(new f(z10));
    }

    public void SetOrientationLock(boolean z10) {
        if (!z10) {
            setRequestedOrientation(GetCurrentScreenOrientation());
        } else if (this.f19364v) {
            setRequestedOrientation(11);
        } else {
            setRequestedOrientation(12);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (this.f19363u) {
            this.f19362t.OnActivityResult(i10, i11, intent);
            return;
        }
        if (i10 == 100) {
            if (i11 != 1 && i11 != 1) {
                finish();
                G();
            } else {
                D();
                this.f19363u = true;
                this.F.Update();
                this.f19362t.OnActivityResult(i10, i11, intent);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Point point = new Point(configuration.screenWidthDp, configuration.screenHeightDp);
        Point point2 = this.A;
        int i10 = point2.x;
        int i11 = point2.y;
        this.A = point;
        UnfoldBlocker.ShowFoldableAlertPopup(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        EdgeToEdge.enable(this);
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        FrameworkApplication.getContext(this);
        DataSharing.Init();
        this.D = GooglePlayServicesUtils.getInstance().checkPlayServicesAndShowError(this);
        Configuration configuration = getResources().getConfiguration();
        this.A = new Point(configuration.screenWidthDp, configuration.screenHeightDp);
        Intent intent = getIntent();
        this.f19367y = intent;
        if (intent != null) {
            this.E = intent.getDataString();
        }
        this.f19368z = false;
        if (!isTaskRoot()) {
            finish();
            return;
        }
        G = this;
        getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        SetOrientationLock(true);
        this.f19363u = false;
        getWindow().addFlags(1024);
        CrashlyticsUtils.Init(getApplicationContext());
        CrashlyticsUtils.SetDeviceModel(Build.MODEL);
        AntihackUtils.Initialize(this);
        if (J) {
            H = new UtilsNetworkStateReceiver();
            I = new UtilsBatteryStateReceiver();
            I();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExitApplication(false);
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (this.f19363u && this.f19361s.OnGenericMotionEvent(motionEvent)) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        LowProfileListener.onKeyDown(this, i10);
        if (this.f19363u && this.f19361s.OnKeyDown(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f19363u && this.f19361s.OnKeyUp(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        this.f19368z = false;
        this.f19367y = intent;
        if (this.f19362t == null || intent == null) {
            return;
        }
        String dataString = intent.getDataString();
        this.E = dataString;
        this.f19362t.HandleLaunchURL(dataString);
        this.E = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.B = true;
        if (J) {
            if (this.f19363u) {
                this.f19362t.OnPause();
            }
            if (isFinishing()) {
                this.f19363u = false;
                G();
            }
            unregisterReceiver(H);
            unregisterReceiver(I);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        String str;
        super.onResume();
        this.B = false;
        UnfoldBlocker.ShowFoldableAlertPopup(getResources().getConfiguration());
        if (J) {
            if (this.f19363u) {
                this.f19362t.OnResume();
                t1.b bVar = this.f19362t;
                if (bVar != null && (str = this.E) != null) {
                    bVar.HandleLaunchURL(str);
                    this.E = null;
                }
                if (M) {
                    if (getIntent().hasExtra("shortcutAction")) {
                        L = true;
                        N = this.f19367y.getStringExtra("shortcutAction");
                    }
                    M = false;
                }
            } else if (this.D) {
                try {
                    Intent intent = new Intent();
                    intent.setClassName(getPackageName(), "com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller");
                    intent.putExtras(getIntent());
                    startActivityForResult(intent, 100);
                    if (M) {
                        if (getIntent().hasExtra("shortcutAction")) {
                            L = true;
                            N = this.f19367y.getStringExtra("shortcutAction");
                        }
                        M = false;
                    }
                } catch (Exception unused) {
                }
            }
            registerReceiver(H, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            registerReceiver(I, UtilsBatteryStateReceiver.getIntentFilter());
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f19363u && this.f19361s.OnTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        if (J) {
            JNIBridge.NotifyTrimMemory(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (J && z10) {
            LowProfileListener.ActivateImmersiveMode(this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.F.RegisterUpdate(surfaceHolder.getSurface(), i11, i12);
        if (this.f19363u) {
            this.F.Update();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.C = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.C = true;
        this.F.RegisterUpdate(null, 0, 0);
        if (this.f19363u) {
            this.F.Update();
        }
    }
}

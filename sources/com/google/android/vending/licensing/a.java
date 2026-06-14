package com.google.android.vending.licensing;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.work.WorkRequest;
import com.google.android.vending.licensing.ILicenseResultListener;
import com.google.android.vending.licensing.ILicensingService;
import com.google.android.vending.licensing.util.Base64;
import com.google.android.vending.licensing.util.Base64DecoderException;
import i3.d;
import i3.e;
import i3.g;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class a implements ServiceConnection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final SecureRandom f25944k = new SecureRandom();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ILicensingService f25945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PublicKey f25946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f25947c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f25948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f25949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f25950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f25951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f25952i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Queue f25953j = new LinkedList();

    /* JADX INFO: renamed from: com.google.android.vending.licensing.a$a, reason: collision with other inner class name */
    private class BinderC0335a extends ILicenseResultListener.Stub {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.vending.licensing.b f25954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f25955b = new RunnableC0336a();

        /* JADX INFO: renamed from: com.google.android.vending.licensing.a$a$a, reason: collision with other inner class name */
        class RunnableC0336a implements Runnable {
            RunnableC0336a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.i("LicenseChecker", "Check timed out.");
                a.this.r(BinderC0335a.this.f25954a);
                a.this.n(BinderC0335a.this.f25954a);
            }
        }

        /* JADX INFO: renamed from: com.google.android.vending.licensing.a$a$b */
        class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final /* synthetic */ int f25959b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final /* synthetic */ String f25960c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final /* synthetic */ String f25961e;

            b(int i10, String str, String str2) {
                this.f25959b = i10;
                this.f25960c = str;
                this.f25961e = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.i("LicenseChecker", "Received response.");
                if (a.this.f25952i.contains(BinderC0335a.this.f25954a)) {
                    BinderC0335a.this.d();
                    BinderC0335a.this.f25954a.verify(a.this.f25946b, this.f25959b, this.f25960c, this.f25961e);
                    a.this.n(BinderC0335a.this.f25954a);
                }
            }
        }

        public BinderC0335a(com.google.android.vending.licensing.b bVar) {
            this.f25954a = bVar;
            e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            Log.i("LicenseChecker", "Clearing timeout.");
            a.this.f25949f.removeCallbacks(this.f25955b);
        }

        private void e() {
            Log.i("LicenseChecker", "Start monitoring timeout.");
            a.this.f25949f.postDelayed(this.f25955b, WorkRequest.MIN_BACKOFF_MILLIS);
        }

        @Override // com.google.android.vending.licensing.ILicenseResultListener.Stub, com.google.android.vending.licensing.ILicenseResultListener
        public void verifyLicense(int i10, String str, String str2) {
            a.this.f25949f.post(new b(i10, str, str2));
        }
    }

    public a(Context context, g gVar, String str) {
        this.f25947c = context;
        this.f25948e = gVar;
        this.f25946b = p(str);
        String packageName = context.getPackageName();
        this.f25950g = packageName;
        this.f25951h = q(context, packageName);
        HandlerThread handlerThread = new HandlerThread("background thread");
        handlerThread.start();
        this.f25949f = new Handler(handlerThread.getLooper());
    }

    private void m() {
        if (this.f25945a != null) {
            try {
                this.f25947c.unbindService(this);
            } catch (IllegalArgumentException unused) {
                Log.e("LicenseChecker", "Unable to unbind from licensing service (already unbound)");
            }
            this.f25945a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n(b bVar) {
        this.f25952i.remove(bVar);
        if (this.f25952i.isEmpty()) {
            m();
        }
    }

    private int o() {
        return f25944k.nextInt();
    }

    private static PublicKey p(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str)));
        } catch (Base64DecoderException e10) {
            Log.e("LicenseChecker", "Could not decode from Base64.");
            throw new IllegalArgumentException(e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException(e11);
        } catch (InvalidKeySpecException e12) {
            Log.e("LicenseChecker", "Invalid key specification.");
            throw new IllegalArgumentException(e12);
        }
    }

    private static String q(Context context, String str) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(str, 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("LicenseChecker", "Package not found. could not get version code.");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r(b bVar) {
        try {
            this.f25948e.processServerResponse(291, null);
            if (this.f25948e.allowAccess()) {
                bVar.getCallback().allow(291);
            } else {
                bVar.getCallback().dontAllow(291);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void s() {
        while (true) {
            b bVar = (b) this.f25953j.poll();
            if (bVar == null) {
                return;
            }
            try {
                Log.i("LicenseChecker", "Calling checkLicense on service for " + bVar.getPackageName());
                this.f25945a.checkLicense((long) bVar.getNonce(), bVar.getPackageName(), new BinderC0335a(bVar));
                this.f25952i.add(bVar);
            } catch (RemoteException e10) {
                Log.w("LicenseChecker", "RemoteException in checkLicense call.", e10);
                r(bVar);
            }
        }
    }

    public synchronized void checkAccess(d dVar) {
        try {
            if (this.f25948e.allowAccess()) {
                Log.i("LicenseChecker", "Using cached license response");
                dVar.allow(256);
            } else {
                b bVar = new b(this.f25948e, new e(), dVar, o(), this.f25950g, this.f25951h);
                if (this.f25945a == null) {
                    Log.i("LicenseChecker", "Binding to licensing service.");
                    try {
                        try {
                            if (this.f25947c.bindService(new Intent(new String(Base64.decode("Y29tLmFuZHJvaWQudmVuZGluZy5saWNlbnNpbmcuSUxpY2Vuc2luZ1NlcnZpY2U="))).setPackage("com.android.vending"), this, 1)) {
                                this.f25953j.offer(bVar);
                            } else {
                                Log.e("LicenseChecker", "Could not bind to service.");
                                r(bVar);
                            }
                        } catch (Base64DecoderException e10) {
                            e10.printStackTrace();
                        }
                    } catch (SecurityException unused) {
                        dVar.applicationError(6);
                    }
                } else {
                    this.f25953j.offer(bVar);
                    s();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onDestroy() {
        m();
        this.f25949f.getLooper().quit();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f25945a = ILicensingService.Stub.asInterface(iBinder);
        s();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceDisconnected(ComponentName componentName) {
        Log.w("LicenseChecker", "Service unexpectedly disconnected.");
        this.f25945a = null;
    }
}

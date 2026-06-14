package com.ironsource;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: renamed from: com.ironsource.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3388a extends Thread {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f36290l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final InterfaceC3406b f36291m = new C0427a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final InterfaceC3672q9 f36292n = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36296d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3406b f36293a = f36291m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3672q9 f36294b = f36292n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f36295c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f36297e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f36298f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36299g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile int f36300h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36301i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36302j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f36303k = new c();

    /* JADX INFO: renamed from: com.ironsource.a$a, reason: collision with other inner class name */
    class C0427a implements InterfaceC3406b {
        C0427a() {
        }

        @Override // com.ironsource.InterfaceC3406b
        public void a() {
        }

        @Override // com.ironsource.InterfaceC3406b
        public void b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.a$b */
    class b implements InterfaceC3672q9 {
        b() {
        }

        @Override // com.ironsource.InterfaceC3672q9
        public void a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.a$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3388a c3388a = C3388a.this;
            c3388a.f36300h = (c3388a.f36300h + 1) % Integer.MAX_VALUE;
        }
    }

    public C3388a(int i10) {
        this.f36296d = i10;
    }

    public C3388a c() {
        this.f36297e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i10 = -1;
        while (!isInterrupted() && this.f36302j < this.f36301i) {
            int i11 = this.f36300h;
            this.f36295c.post(this.f36303k);
            try {
                Thread.sleep(this.f36296d);
                if (this.f36300h != i11) {
                    this.f36302j = 0;
                } else if (this.f36299g || !Debug.isDebuggerConnected()) {
                    this.f36302j++;
                    this.f36293a.a();
                    String str = C3633o4.f38559l;
                    if (str != null && !str.trim().isEmpty()) {
                        new M5(C3633o4.f38559l, String.valueOf(System.currentTimeMillis()), "ANR").a();
                    }
                } else {
                    if (this.f36300h != i10) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i10 = this.f36300h;
                }
            } catch (InterruptedException e10) {
                this.f36294b.a(e10);
                return;
            }
        }
        if (this.f36302j >= this.f36301i) {
            this.f36293a.b();
        }
    }

    public void a(int i10) {
        this.f36301i = i10;
    }

    public int b() {
        return this.f36301i;
    }

    public int a() {
        return this.f36302j;
    }

    public C3388a b(boolean z10) {
        this.f36298f = z10;
        return this;
    }

    public C3388a a(InterfaceC3406b interfaceC3406b) {
        if (interfaceC3406b == null) {
            this.f36293a = f36291m;
        } else {
            this.f36293a = interfaceC3406b;
        }
        return this;
    }

    public C3388a a(InterfaceC3672q9 interfaceC3672q9) {
        if (interfaceC3672q9 == null) {
            this.f36294b = f36292n;
        } else {
            this.f36294b = interfaceC3672q9;
        }
        return this;
    }

    public C3388a a(String str) {
        if (str == null) {
            str = "";
        }
        this.f36297e = str;
        return this;
    }

    public C3388a a(boolean z10) {
        this.f36299g = z10;
        return this;
    }

    private String a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    str = str + stackTraceElement.toString() + ";\n";
                }
            }
        }
        return str;
    }
}

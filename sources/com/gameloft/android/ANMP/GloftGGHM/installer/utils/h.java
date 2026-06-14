package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import androidx.media3.common.C;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f20269c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FileOutputStream f20270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HttpClient f20271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f20277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f20278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f20280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DataInputStream f20281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Vector f20282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f20283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f20285t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f20286u;

    public h(String str, String str2, Vector<e> vector, long j10) {
        this.f20267a = 3000;
        this.f20268b = 32768;
        this.f20269c = null;
        this.f20270e = null;
        this.f20271f = null;
        this.f20274i = false;
        this.f20275j = 0L;
        this.f20276k = 0L;
        this.f20280o = null;
        this.f20284s = 0;
        this.f20285t = 0;
        this.f20286u = false;
        this.f20277l = str;
        this.f20278m = str2;
        this.f20279n = 0;
        this.f20282q = vector;
        this.f20272g = false;
        this.f20273h = false;
        this.f20283r = j10;
    }

    private FileOutputStream a(String str) {
        try {
            File file = new File(str);
            String parent = str.endsWith("/") ? str : file.getParent();
            if (parent != null) {
                File file2 = new File(parent);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                File file3 = new File(parent + "/.nomedia");
                if (!file3.exists()) {
                    file3.createNewFile();
                }
            }
            if (str.endsWith("/")) {
                return null;
            }
            return new FileOutputStream(file, true);
        } catch (Exception unused) {
            GameInstaller.addErrorNumber(564);
            return null;
        }
    }

    public void ResetProgress() {
        this.f20276k = 0L;
        this.f20275j = 0L;
    }

    public String getDataLink() {
        return this.f20277l;
    }

    public String getOutputPath() {
        return this.f20278m;
    }

    public Vector<e> getRequiredResources() {
        return this.f20282q;
    }

    public long getSize() {
        return this.f20275j + this.f20276k;
    }

    public void initialize(String str, long j10) throws Exception {
        try {
            HttpClient httpClient = new HttpClient();
            this.f20271f = httpClient;
            InputStream inputStream = null;
            try {
                inputStream = str == "" ? httpClient.getInputStream(this.f20277l, j10, 0L) : httpClient.getInputStream(str, j10, 0L);
            } catch (SocketTimeoutException unused) {
                this.f20271f.incrementConnectionTimeout();
                GameInstaller.addErrorNumber(561);
            } catch (Exception unused2) {
                GameInstaller.addErrorNumber(560);
            }
            if (inputStream == null) {
                this.f20271f.close();
                try {
                    Thread.sleep(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } catch (Exception unused3) {
                }
            }
            if (inputStream == null) {
                throw new Exception();
            }
            this.f20281p = new DataInputStream(inputStream);
            this.f20280o = new byte[32768];
        } catch (SocketTimeoutException unused4) {
            GameInstaller.addErrorNumber(561);
            this.f20271f.incrementConnectionTimeout();
            this.f20274i = true;
        } catch (Exception unused5) {
            this.f20274i = true;
            GameInstaller.addErrorNumber(560);
            throw new Exception();
        }
    }

    public boolean isDownloadFailed() {
        return this.f20274i;
    }

    public boolean isFinished() {
        return this.f20272g;
    }

    public boolean isUncompleted() {
        return !this.f20272g && this.f20273h;
    }

    public void retryDownload() {
        this.f20272g = false;
        this.f20273h = false;
        this.f20274i = false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Thread.currentThread();
        this.f20269c = Thread.currentThread();
        this.f20275j = 0L;
        this.f20276k = 0L;
        try {
        } catch (SocketTimeoutException unused) {
            GameInstaller.addErrorNumber(TTAdConstant.STYLE_SIZE_RADIO_9_16);
            this.f20271f.incrementConnectionTimeout();
            this.f20274i = true;
        } catch (Exception unused2) {
            GameInstaller.addErrorNumber(563);
            this.f20274i = true;
            this.f20280o = null;
            HttpClient httpClient = this.f20271f;
            if (httpClient != null) {
                httpClient.close();
                this.f20271f = null;
            }
        }
        if (!this.f20272g && !this.f20274i && !this.f20273h) {
            while (this.f20269c != null && this.f20279n < this.f20282q.size()) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused3) {
                }
                e eVar = (e) this.f20282q.elementAt(this.f20279n);
                String str = eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + eVar.getName();
                if (str.endsWith(".so")) {
                    this.f20278m = GameInstaller.LIBS_PATH;
                    GameInstaller.addNativeLib(eVar.getName());
                }
                String str2 = this.f20278m + "/" + str;
                File file = new File(str2.replace("//", "/"));
                initialize("", file.exists() ? file.length() : 0L);
                this.f20270e = a(str2);
                if (str2.endsWith(".so")) {
                    new File(this.f20278m).createNewFile();
                    GameInstaller.makeLibExecutable(this.f20278m);
                }
                while (true) {
                    int i10 = this.f20281p.read(this.f20280o, 0, 32768);
                    if (i10 > -1) {
                        this.f20270e.write(this.f20280o, 0, i10);
                        this.f20276k += (long) i10;
                        if (this.f20269c == null) {
                            this.f20272g = false;
                            this.f20273h = true;
                            break;
                        }
                    }
                }
                this.f20275j += this.f20276k;
                this.f20276k = 0L;
                this.f20279n++;
            }
            this.f20270e.close();
            this.f20281p.close();
            this.f20280o = null;
            if (this.f20269c != null) {
                this.f20272g = true;
            }
            HttpClient httpClient2 = this.f20271f;
            if (httpClient2 != null) {
                httpClient2.close();
                this.f20271f = null;
            }
            this.f20286u = true;
        }
    }

    public void stopThread() {
        this.f20269c = null;
        this.f20272g = false;
        this.f20273h = true;
    }

    public void update() {
    }

    public h(h hVar) {
        this.f20267a = 3000;
        this.f20268b = 32768;
        this.f20269c = null;
        this.f20270e = null;
        this.f20271f = null;
        this.f20272g = false;
        this.f20273h = false;
        this.f20274i = false;
        this.f20275j = 0L;
        this.f20276k = 0L;
        this.f20277l = "";
        this.f20278m = "";
        this.f20279n = 0;
        this.f20280o = null;
        this.f20282q = null;
        this.f20283r = 0L;
        this.f20284s = 0;
        this.f20285t = 0;
        this.f20286u = false;
        this.f20277l = hVar.getDataLink();
        this.f20278m = hVar.getOutputPath();
        this.f20279n = hVar.f20279n;
        this.f20282q = hVar.f20282q;
        this.f20272g = false;
        this.f20273h = false;
    }
}

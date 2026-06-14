package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import androidx.media3.common.C;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.gameloft.android.ANMP.GloftGGHM.installer.Utils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.Vector;
import java.util.zip.DataFormatException;
import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes5.dex */
public class Section extends Thread {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Object f20176x = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Object f20177y = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20180c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread f20181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RandomAccessFile f20182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HttpClient f20183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f20191o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f20192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Vector f20194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private j f20195s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ZipEntry f20196t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f20197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.gameloft.android.ANMP.GloftGGHM.installer.utils.a f20198v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f20199w;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (Section.f20177y) {
                try {
                    Section.this.f20198v.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    public Section(boolean z10, String str, String str2, Vector<e> vector, long j10, int i10) {
        this.f20178a = 3;
        this.f20179b = 3000;
        this.f20180c = 32768;
        this.f20181e = null;
        this.f20182f = null;
        this.f20183g = null;
        this.f20186j = 0L;
        this.f20187k = 0L;
        this.f20190n = 0;
        this.f20197u = null;
        this.f20192p = str;
        this.f20193q = str2;
        this.f20188l = j10;
        this.f20189m = i10;
        this.f20194r = vector;
        this.f20191o = 0;
        this.f20184h = false;
        this.f20185i = false;
        this.f20199w = z10;
    }

    private RandomAccessFile a(String str, int i10) {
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
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            if (i10 > 0) {
                if (!file.exists()) {
                    long j10 = ((long) i10) * 2097152;
                    if (randomAccessFile.length() < j10) {
                        randomAccessFile.setLength(j10);
                    }
                }
                randomAccessFile.seek(((long) (i10 - 1)) * 2097152);
            }
            return randomAccessFile;
        } catch (Exception unused) {
            GameInstaller.addErrorNumber(564);
            return null;
        }
    }

    public String getDataLink() {
        return this.f20192p;
    }

    public int getFilesCompleted() {
        return this.f20190n;
    }

    public long getGlobalOffset() {
        return this.f20188l;
    }

    public String getOutputPath() {
        return this.f20193q;
    }

    public Vector<e> getRequiredResources() {
        return this.f20194r;
    }

    public int getRetriesCount() {
        return this.f20191o;
    }

    public int getSectionsID() {
        return this.f20189m;
    }

    public long getSize() {
        return this.f20186j + this.f20187k;
    }

    public boolean hasRetriesLeft() {
        return this.f20191o < 3;
    }

    public void initialize() throws Exception {
        try {
            this.f20183g = new HttpClient();
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStream2 = this.f20190n < this.f20194r.size() ? this.f20183g.getInputStream(this.f20192p, ((e) this.f20194r.get(this.f20190n)).getOffset(), this.f20188l, 0L) : null;
                    try {
                        this.f20186j = ((e) this.f20194r.get(this.f20190n)).getOffset() - ((e) this.f20194r.get(0)).getOffset();
                        inputStream = inputStream2;
                    } catch (SocketTimeoutException unused) {
                        inputStream = inputStream2;
                        this.f20183g.incrementConnectionTimeout();
                        GameInstaller.addErrorNumber(561);
                    }
                } catch (Exception unused2) {
                    GameInstaller.addErrorNumber(560);
                }
            } catch (SocketTimeoutException unused3) {
            }
            if (inputStream == null) {
                this.f20183g.close();
                try {
                    Thread.sleep(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } catch (Exception unused4) {
                }
            }
            if (inputStream == null) {
                throw new Exception();
            }
            this.f20198v = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.a(inputStream);
            this.f20197u = new byte[32768];
        } catch (SocketTimeoutException unused5) {
            GameInstaller.addErrorNumber(561);
            this.f20183g.incrementConnectionTimeout();
        } catch (Exception unused6) {
            GameInstaller.addErrorNumber(560);
            throw new Exception();
        }
    }

    public boolean isFinished() {
        return this.f20184h;
    }

    public boolean isUncompleted() {
        return !this.f20184h && this.f20185i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i10;
        Thread threadCurrentThread = Thread.currentThread();
        this.f20181e = Thread.currentThread();
        try {
            initialize();
        } catch (SocketTimeoutException unused) {
            GameInstaller.addErrorNumber(TTAdConstant.STYLE_SIZE_RADIO_9_16);
            this.f20183g.incrementConnectionTimeout();
            this.f20185i = true;
        } catch (Exception unused2) {
            GameInstaller.addErrorNumber(563);
            this.f20185i = true;
            this.f20197u = null;
            HttpClient httpClient = this.f20183g;
            if (httpClient != null) {
                httpClient.close();
                this.f20183g = null;
            }
            this.f20186j += this.f20187k;
        }
        if (this.f20184h) {
            return;
        }
        while (this.f20181e == threadCurrentThread && this.f20194r.size() > this.f20190n) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused3) {
            }
            e eVar = (e) this.f20194r.get(this.f20190n);
            this.f20198v.setMax(eVar.getZipLength());
            j jVar = new j(this.f20198v);
            this.f20195s = jVar;
            ZipEntry nextEntry = jVar.getNextEntry();
            this.f20196t = nextEntry;
            if (nextEntry == null) {
                GameInstaller.addErrorNumber(570);
                throw new DataFormatException("m_zipEntry = null");
            }
            String strSubstring = eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + eVar.getName();
            if (strSubstring.contains(".split_")) {
                i10 = Integer.parseInt(strSubstring.substring(strSubstring.lastIndexOf("_") + 1));
                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(46));
            } else {
                i10 = 0;
            }
            String str = this.f20193q + "/" + strSubstring;
            if (strSubstring.endsWith(".so")) {
                String name = eVar.getName();
                if (eVar.getName().contains(".split_")) {
                    name = name.substring(0, name.lastIndexOf(46));
                }
                String str2 = GameInstaller.LIBS_PATH + name;
                GameInstaller.addNativeLib(name);
                str = str2;
            }
            synchronized (f20176x) {
                this.f20182f = a(str, i10);
            }
            if (strSubstring.endsWith(".so")) {
                new File(str).createNewFile();
                GameInstaller.makeLibExecutable(str);
            }
            if (this.f20182f == null) {
                this.f20195s.closeEntry();
                ZipEntry nextEntry2 = this.f20195s.getNextEntry();
                this.f20196t = nextEntry2;
                if (nextEntry2 == null) {
                    GameInstaller.addErrorNumber(570);
                    throw new DataFormatException("m_zipEntry = null");
                }
            } else {
                while (true) {
                    int i11 = this.f20195s.read(this.f20197u, 0, 32768);
                    if (i11 <= -1) {
                        break;
                    }
                    this.f20182f.write(this.f20197u, 0, i11);
                    this.f20187k = this.f20195s.getBytesRead();
                }
                this.f20186j += this.f20187k;
                this.f20187k = 0L;
                if (eVar.getName().contains(".split_") && (eVar.getUnsplittedLength() / 2097152) + 1 == i10) {
                    this.f20182f.setLength(eVar.getUnsplittedLength());
                }
                Utils.markAsSaved(this.f20199w, (e) this.f20194r.get(this.f20190n));
                this.f20190n++;
                this.f20182f.close();
                this.f20195s.closeEntry();
                this.f20198v.skipToMax();
                this.f20198v.resetPos();
            }
        }
        new Thread(new a()).start();
        this.f20195s = null;
        this.f20197u = null;
        this.f20184h = true;
        if (this.f20183g != null) {
            try {
                Thread.sleep(50L);
            } catch (Exception unused4) {
            }
            synchronized (f20177y) {
                this.f20183g.close();
                this.f20183g = null;
            }
        }
        this.f20185i = true;
    }

    public void stopThread() {
        this.f20181e = null;
        this.f20184h = false;
        this.f20185i = true;
    }

    public Section(boolean z10, Section section) {
        this.f20178a = 3;
        this.f20179b = 3000;
        this.f20180c = 32768;
        this.f20181e = null;
        this.f20182f = null;
        this.f20183g = null;
        this.f20184h = false;
        this.f20185i = false;
        this.f20186j = 0L;
        this.f20187k = 0L;
        this.f20188l = 0L;
        this.f20189m = 0;
        this.f20190n = 0;
        this.f20191o = 0;
        this.f20192p = "";
        this.f20193q = "";
        this.f20194r = null;
        this.f20197u = null;
        this.f20199w = false;
        this.f20192p = section.getDataLink();
        this.f20193q = section.getOutputPath();
        this.f20188l = section.getGlobalOffset();
        this.f20189m = section.getSectionsID();
        this.f20194r = section.getRequiredResources();
        this.f20191o = section.getRetriesCount() + 1;
        this.f20190n = section.getFilesCompleted();
        this.f20184h = false;
        this.f20185i = false;
        this.f20186j = section.getSize();
        this.f20199w = z10;
    }
}

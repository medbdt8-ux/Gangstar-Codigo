package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import android.content.Context;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.gameloft.android.ANMP.GloftGGHM.installer.Utils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadComponent {
    long A;
    long B;
    boolean C;
    int D;
    boolean E;
    boolean F;
    i G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f20141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f20142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f20145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f20149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set f20150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f20151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f20152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Vector f20153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HttpClient f20154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HttpClient f20155r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f20156s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private h f20157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.gameloft.android.ANMP.GloftGGHM.installer.utils.b f20158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f20159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f20160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f20161x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f20162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    long f20163z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HttpURLConnection f20164a;

        a(HttpURLConnection httpURLConnection) {
            this.f20164a = httpURLConnection;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20164a.disconnect();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DataInputStream f20166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HttpURLConnection f20167b;

        b(DataInputStream dataInputStream, HttpURLConnection httpURLConnection) {
            this.f20166a = dataInputStream;
            this.f20167b = httpURLConnection;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20166a.close();
                this.f20167b.disconnect();
            } catch (Exception unused) {
            }
        }
    }

    public DownloadComponent(boolean z10, String str, String str2) {
        this.f20138a = 32768;
        this.f20139b = "";
        this.f20140c = "";
        this.f20141d = -1L;
        this.f20142e = "";
        this.f20143f = "";
        this.f20144g = "";
        this.f20145h = null;
        this.f20146i = "";
        this.f20147j = false;
        this.f20148k = false;
        this.f20149l = "";
        this.f20151n = -1L;
        this.f20152o = 0;
        this.f20153p = new Vector();
        this.f20159v = 0L;
        this.f20160w = 0L;
        this.f20161x = 0L;
        this.f20162y = 0L;
        this.f20163z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = false;
        this.D = 1;
        this.E = false;
        this.G = null;
        this.f20143f = str;
        this.f20139b = str2;
        this.F = z10;
        if (z10) {
            return;
        }
        this.f20149l = GameInstaller.SaveFolder + "/pack" + this.f20139b + ".info";
    }

    private boolean a() {
        try {
            HttpClient httpClient = this.f20154q;
            if (httpClient == null) {
                this.f20154q = new HttpClient();
            } else {
                httpClient.close();
            }
            return this.f20154q.getInputStream(this.f20143f) != null;
        } catch (FileNotFoundException | Exception unused) {
            return false;
        } catch (SocketTimeoutException unused2) {
            this.f20154q.incrementConnectionTimeout();
            return false;
        }
    }

    private DataInputStream b(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.connect();
            return new DataInputStream(httpURLConnection.getInputStream());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean c(com.gameloft.android.ANMP.GloftGGHM.installer.utils.e r18, boolean r19, boolean r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.installer.utils.DownloadComponent.c(com.gameloft.android.ANMP.GloftGGHM.installer.utils.e, boolean, boolean, java.lang.String):boolean");
    }

    private int d(String str, int i10) {
        int zipLength = 0;
        i iVar = null;
        for (e eVar : this.f20150m) {
            if (iVar == null) {
                iVar = new i(GameInstaller.DATA_PATH + eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + str);
            }
            if (!Utils.getSplitName(eVar.getName()).equals(str)) {
                break;
            }
            if (iVar.isChecksumOK(eVar.getChecksum())) {
                this.f20163z += (long) eVar.getZipLength();
                Utils.markAsSaved(this.F, eVar);
            } else {
                this.f20153p.add(eVar);
                this.f20159v += eVar.getLength();
                this.A += (long) eVar.getZipLength();
                if (eVar.getZipLength() > zipLength) {
                    zipLength = eVar.getZipLength();
                }
            }
        }
        iVar.close();
        return zipLength;
    }

    public static boolean goodSize(boolean z10, e eVar) {
        String str = eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + eVar.getName();
        String strSubstring = str.substring(0, str.lastIndexOf(46));
        boolean zEndsWith = strSubstring.endsWith(".so");
        if (!z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zEndsWith ? GameInstaller.LIBS_PATH : GameInstaller.DATA_PATH);
            sb2.append(strSubstring);
            strSubstring = sb2.toString();
        }
        File file = new File(strSubstring);
        if (file.exists()) {
            return ((int) ((file.length() + 2097151) / 2097152)) == Utils.getSplitNumber(eVar.getName()) ? file.length() % 2097152 == eVar.getLength() : file.length() >= ((long) (Utils.getSplitNumber(eVar.getName()) * 2097152));
        }
        return false;
    }

    public void StartDownload(String str) {
        Vector vector = this.f20153p;
        if (vector == null || vector.size() <= 0) {
            h hVar = this.f20157t;
            if (hVar != null) {
                hVar.ResetProgress();
                return;
            }
            return;
        }
        if (this.f20140c.contains(".amz") || this.f20140c.contains(".jar")) {
            com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
            if (bVar == null) {
                this.f20158u = new com.gameloft.android.ANMP.GloftGGHM.installer.utils.b(this.F, this.f20145h, str, this.f20153p, this.f20156s + 4, this.A);
            } else {
                bVar.retryDownload(this.f20153p);
            }
            this.f20158u.start();
            return;
        }
        h hVar2 = this.f20157t;
        if (hVar2 == null) {
            h hVar3 = new h(this.f20143f, str, this.f20153p, this.B);
            this.f20157t = hVar3;
            hVar3.start();
        } else if (hVar2.f20286u) {
            h hVar4 = new h(this.f20143f, str, this.f20153p, this.B);
            this.f20157t = hVar4;
            hVar4.start();
        }
    }

    public void StopDownload() {
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            bVar.stopDownload();
            return;
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            hVar.stopThread();
        }
    }

    public void Update() {
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            bVar.update();
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            hVar.update();
        }
    }

    public void UpdateVersion() {
        this.f20147j = true;
    }

    public void cancelDownload() {
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            bVar.f20218f = true;
            return;
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            hVar.stopThread();
        }
    }

    public boolean fixedPath() {
        return this.E;
    }

    public long getBiggestFileSize() {
        return this.f20151n;
    }

    public long getDownloadedSize() {
        return this.f20163z;
    }

    public long getDownloadedSizeForDownloader() {
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            return bVar.getDownloadedSize();
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            return hVar.getSize();
        }
        return 0L;
    }

    public int getFilesNo() {
        return this.f20152o;
    }

    public int getInfoFileLength() {
        Set set = this.f20150m;
        if (set == null) {
            return 0;
        }
        return set.size();
    }

    public String getInfoFilename() {
        return this.f20149l;
    }

    public long getMBRequired() {
        return this.f20160w;
    }

    public long getMBRequiredJustArhive() {
        return this.f20161x;
    }

    public String getName() {
        return this.f20139b;
    }

    public long getRealRequiredSize() {
        return this.A;
    }

    public int getRequiredResourcesSize() {
        return this.f20153p.size();
    }

    public boolean getRequiredResourcesValues(boolean z10) throws IOException {
        long j10;
        if (this.f20140c.equals("")) {
            if (this.f20154q == null && !a()) {
                return false;
            }
            try {
                if (this.f20145h == null) {
                    this.f20145h = this.f20154q.GetRedirectedUrl(this.f20143f);
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f20145h.replace(" ", "%20")).openConnection();
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.connect();
                try {
                    j10 = Long.parseLong(httpURLConnection.getHeaderField("Content-Length"));
                } catch (Exception unused) {
                    j10 = -1;
                }
                new Thread(new a(httpURLConnection)).start();
                if (j10 > 0) {
                    this.f20140c = this.f20145h.substring(this.f20145h.lastIndexOf(47) + 1);
                    this.f20141d = j10;
                    if (j10 <= 0) {
                        return false;
                    }
                } else {
                    int i10 = this.D;
                    if (i10 == 1) {
                        return false;
                    }
                    if (i10 == 0) {
                        return true;
                    }
                }
            } catch (IOException unused2) {
                return false;
            }
        }
        try {
            File file = new File(this.f20149l);
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(this.f20149l);
            if (!this.f20140c.contains(".amz") && !this.f20140c.contains(".jar")) {
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
                    dataOutputStream.writeUTF(".\\");
                    dataOutputStream.writeInt(1);
                    dataOutputStream.writeInt(0);
                    dataOutputStream.writeInt((int) this.f20141d);
                    dataOutputStream.writeLong(0L);
                    dataOutputStream.writeUTF(this.f20140c);
                    dataOutputStream.writeInt((int) this.f20141d);
                    dataOutputStream.writeUTF(this.f20140c + ".zip");
                    dataOutputStream.close();
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                return true;
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(this.f20143f).openConnection();
            DataInputStream dataInputStreamB = b(httpURLConnection2);
            if (dataInputStreamB == null) {
                return false;
            }
            this.f20156s = dataInputStreamB.readInt();
            int i11 = 0;
            while (true) {
                int i12 = this.f20156s;
                if (i11 >= i12) {
                    fileOutputStream.close();
                    new Thread(new b(dataInputStreamB, httpURLConnection2)).start();
                    return true;
                }
                int i13 = i12 - i11;
                if (i13 > 32768) {
                    i13 = 32768;
                }
                byte[] bArr = new byte[i13];
                dataInputStreamB.readFully(bArr);
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                i11 += i13;
            }
        } catch (IOException | Exception unused4) {
            return false;
        }
    }

    public String getServerUrl() {
        return this.f20143f;
    }

    public ArrayList<String> getSoFiles() {
        if (this.f20150m == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.f20150m.iterator();
        while (it.hasNext()) {
            String name = ((e) it.next()).getName();
            if (name.contains(".split_")) {
                name = name.substring(0, name.lastIndexOf(46));
            }
            if (name.endsWith(".so") && !arrayList.contains(name)) {
                arrayList.add(name);
            }
        }
        return arrayList;
    }

    public long getTotalSize() {
        return this.f20162y;
    }

    public String getVersion() {
        return this.f20146i;
    }

    public int getVersionInt() {
        try {
            return Integer.parseInt(this.f20146i);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public void handleRequestForNewVersion() {
        if (this.f20146i.equals("")) {
            this.f20146i = Integer.toString(this.f20155r.getHeaderInt("x-gl-version", -1));
            this.f20148k = this.f20155r.getHeaderBoolean("x-gl-generic", true);
            this.f20155r.close();
            this.f20155r = null;
        }
    }

    public boolean haveFile(e eVar) {
        Set set = this.f20150m;
        if (set != null) {
            return set.contains(eVar);
        }
        return false;
    }

    public boolean isDownloadCompleted() {
        if (this.C) {
            return true;
        }
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            return bVar.f20217e;
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            return hVar.isFinished();
        }
        return true;
    }

    public boolean isDownloadFailed() {
        com.gameloft.android.ANMP.GloftGGHM.installer.utils.b bVar = this.f20158u;
        if (bVar != null) {
            return bVar.f20218f;
        }
        h hVar = this.f20157t;
        if (hVar != null) {
            return hVar.isDownloadFailed();
        }
        return false;
    }

    public boolean isGenericBuild() {
        return this.f20148k;
    }

    public boolean isVersionUpdated() {
        return this.f20147j;
    }

    public void readResources(Context context) {
        try {
            f fVar = new f(context);
            this.f20150m = new LinkedHashSet(fVar.read(this.f20149l));
            this.f20151n = fVar.getBiggestSize();
            this.f20152o = this.f20150m.size();
        } catch (IOException unused) {
        }
    }

    public boolean requestForNewVersion() {
        String str;
        if (!this.f20146i.equals("")) {
            return true;
        }
        try {
            if (this.f20144g.equals("")) {
                str = this.f20143f + "&head=1";
            } else {
                str = this.f20144g + "&head=1";
            }
            HttpClient httpClient = this.f20155r;
            if (httpClient == null) {
                this.f20155r = new HttpClient();
            } else {
                httpClient.close();
            }
            this.f20155r.getInputStream(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void setFixedPath(boolean z10) {
        this.E = z10;
    }

    public void setImportance(int i10) {
        this.D = i10;
    }

    public void setRequestDataVersionUrl(String str) {
        this.f20144g = str;
    }

    public void setServerFileName(String str) {
        this.f20140c = str;
    }

    public void setServerFileSize(long j10) {
        this.f20141d = j10;
    }

    public void setServerUrl(String str) {
        this.f20143f = str;
    }

    public void setVersion(String str) {
        this.f20146i = str;
    }

    public int validateFiles(boolean z10, GameInstaller gameInstaller) {
        int i10;
        int iD;
        boolean z11 = false;
        if (this.f20150m == null) {
            return this.D == 0 ? 0 : 1;
        }
        this.f20153p.clear();
        this.f20159v = 0L;
        this.f20163z = 0L;
        this.A = 0L;
        int zipLength = 0;
        int i11 = 0;
        String splitName = "";
        int i12 = -1;
        for (e eVar : this.f20150m) {
            if (c(eVar, z10, z11, splitName)) {
                this.f20153p.add(eVar);
                this.f20159v += eVar.getLength();
                this.A += (long) eVar.getZipLength();
                if (eVar.getZipLength() > zipLength) {
                    zipLength = eVar.getZipLength();
                }
                long j10 = this.f20163z;
                long j11 = this.B;
                this.f20163z = j10 + j11;
                this.f20159v -= j11;
                this.A -= j11;
            } else if (Utils.getSplitName(eVar.getName()).equals(splitName) || (Utils.hasBeenDownloaded(eVar, false) && goodSize(this.F, eVar))) {
                this.f20163z += (long) eVar.getZipLength();
            } else {
                if (splitName != "" && (iD = d(splitName, i12)) > zipLength) {
                    zipLength = iD;
                }
                if (eVar.getName().contains(".split_")) {
                    splitName = Utils.getSplitName(eVar.getName());
                    i12 = i11;
                } else {
                    splitName = "";
                    i12 = -1;
                }
                this.f20163z += this.B;
            }
            if (gameInstaller != null) {
                gameInstaller.R1++;
                gameInstaller.updateProgressBar();
            }
            i11++;
            z11 = false;
        }
        Utils.requestResetDownloadedFile(this.F);
        this.G = null;
        this.f20162y = this.A + this.f20163z;
        long j12 = this.f20159v;
        this.f20161x = (int) ((j12 >> 20) + 1);
        this.f20160w = (int) ((j12 >> 20) + 1);
        this.C = false;
        if (j12 == 0) {
            i10 = 1;
            this.C = true;
        } else {
            i10 = 1;
        }
        if (this.f20153p.size() > 0) {
            return i10;
        }
        return 0;
    }

    public DownloadComponent(boolean z10, String str, String str2, String str3, String str4) {
        this.f20138a = 32768;
        this.f20139b = "";
        this.f20140c = "";
        this.f20141d = -1L;
        this.f20142e = "";
        this.f20143f = "";
        this.f20144g = "";
        this.f20145h = null;
        this.f20146i = "";
        this.f20147j = false;
        this.f20148k = false;
        this.f20149l = "";
        this.f20151n = -1L;
        this.f20152o = 0;
        this.f20153p = new Vector();
        this.f20159v = 0L;
        this.f20160w = 0L;
        this.f20161x = 0L;
        this.f20162y = 0L;
        this.f20163z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = false;
        this.D = 1;
        this.E = false;
        this.G = null;
        this.f20143f = str;
        this.f20139b = str2;
        this.f20146i = str3;
        this.f20142e = str4;
        this.F = z10;
        if (z10) {
            return;
        }
        this.f20149l = GameInstaller.SaveFolder + "/pack" + this.f20139b + ".info";
    }

    public DownloadComponent(boolean z10, String str, String str2, String str3, String str4, long j10, boolean z11) {
        this.f20138a = 32768;
        this.f20139b = "";
        this.f20140c = "";
        this.f20141d = -1L;
        this.f20142e = "";
        this.f20143f = "";
        this.f20144g = "";
        this.f20145h = null;
        this.f20146i = "";
        this.f20147j = false;
        this.f20148k = false;
        this.f20149l = "";
        this.f20151n = -1L;
        this.f20152o = 0;
        this.f20153p = new Vector();
        this.f20159v = 0L;
        this.f20160w = 0L;
        this.f20161x = 0L;
        this.f20162y = 0L;
        this.f20163z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = false;
        this.D = 1;
        this.G = null;
        this.f20143f = str;
        this.f20139b = str2;
        this.f20146i = str3;
        this.f20140c = str4;
        this.f20141d = j10;
        this.E = z11;
        this.F = z10;
        if (z10) {
            return;
        }
        this.f20149l = GameInstaller.SaveFolder + "/pack" + this.f20139b + ".info";
    }
}

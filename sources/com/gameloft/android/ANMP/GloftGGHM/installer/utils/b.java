package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f20212m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList f20219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Vector f20220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20221i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20222j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f20223k = 1048576;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f20224l;

    public b(boolean z10, String str, String str2, Vector<e> vector, int i10, long j10) {
        this.f20216d = i10;
        this.f20220h = vector;
        this.f20213a = str;
        this.f20214b = str2;
        this.f20215c = j10;
        this.f20224l = z10;
        try {
            initialize();
        } catch (Exception unused) {
            GameInstaller.addErrorNumber(551);
            this.f20218f = true;
        }
    }

    public int getDownloadedFiles() {
        int filesCompleted = 0;
        for (int i10 = 0; i10 < this.f20221i; i10++) {
            filesCompleted += ((Section) this.f20219g.get(i10)).getFilesCompleted();
        }
        return filesCompleted;
    }

    public long getDownloadedSize() {
        long size = 0;
        for (int i10 = 0; i10 < this.f20221i; i10++) {
            size += ((Section) this.f20219g.get(i10)).getSize();
        }
        return size;
    }

    public String getOutputFileName() {
        return this.f20214b + "/joinedFile.zip";
    }

    public void initialize() throws Exception {
        Vector vector = this.f20220h;
        if (vector == null || vector.size() <= 0) {
            throw new Exception();
        }
        setFileForDownload();
        this.f20217e = false;
        f20212m = false;
    }

    public void pause() {
        f20212m = true;
    }

    public void resume() {
        f20212m = false;
    }

    public void retryDownload(Vector<e> vector) {
        this.f20220h = vector;
        this.f20218f = false;
        try {
            initialize();
        } catch (Exception unused) {
            GameInstaller.addErrorNumber(552);
            this.f20218f = true;
        }
    }

    public void setFileForDownload() {
        this.f20222j = 0;
        long j10 = this.f20215c / 5;
        if (ServiceProvider.HTTP_CACHE_DISK_SIZE < j10) {
            j10 = 20971520;
        }
        splitSections(j10);
    }

    public void setGlobalOffset(int i10) {
        this.f20216d = i10;
    }

    public void splitSections(long j10) {
        this.f20219g = new ArrayList();
        this.f20221i = 0;
        if (this.f20220h.size() == 0) {
            return;
        }
        Vector vector = new Vector();
        int id2 = ((e) this.f20220h.get(0)).getID();
        int zipLength = ((e) this.f20220h.get(0)).getZipLength();
        vector.add((e) this.f20220h.get(0));
        Vector vector2 = vector;
        for (int i10 = 1; i10 < this.f20220h.size(); i10++) {
            if (id2 + 1 != ((e) this.f20220h.get(i10)).getID() || zipLength >= j10) {
                this.f20219g.add(new Section(this.f20224l, this.f20213a, this.f20214b, vector2, this.f20216d, this.f20219g.size()));
                this.f20221i++;
                Vector vector3 = new Vector();
                vector3.add((e) this.f20220h.get(i10));
                zipLength = ((e) this.f20220h.get(i10)).getZipLength();
                vector2 = vector3;
            } else {
                vector2.add((e) this.f20220h.get(i10));
                zipLength += ((e) this.f20220h.get(i10)).getZipLength();
            }
            id2 = ((e) this.f20220h.get(i10)).getID();
        }
        this.f20219g.add(new Section(this.f20224l, this.f20213a, this.f20214b, vector2, this.f20216d, this.f20219g.size()));
        this.f20221i++;
        for (int i11 = 0; i11 < this.f20221i; i11++) {
            for (int i12 = 0; i12 < ((Section) this.f20219g.get(i11)).getRequiredResources().size(); i12++) {
            }
        }
    }

    public void start() {
        if (this.f20218f) {
            return;
        }
        try {
            int i10 = this.f20221i;
            if (i10 >= 5) {
                i10 = 5;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                ((Section) this.f20219g.get(i11)).start();
                this.f20222j++;
            }
        } catch (Exception unused) {
            GameInstaller.addErrorNumber(553);
            this.f20218f = true;
        }
    }

    public void stopDownload() {
        for (int i10 = 0; i10 < this.f20219g.size(); i10++) {
            try {
                if (this.f20219g.get(i10) != null) {
                    ((Section) this.f20219g.get(i10)).stopThread();
                }
            } catch (Exception unused) {
                GameInstaller.addErrorNumber(554);
                this.f20218f = true;
                return;
            }
        }
    }

    public void update() {
        int i10;
        if (this.f20218f) {
            stopDownload();
            return;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = this.f20221i;
            if (i11 >= i10) {
                break;
            }
            if (((Section) this.f20219g.get(i11)).isUncompleted()) {
                if (((Section) this.f20219g.get(i11)).hasRetriesLeft()) {
                    ((Section) this.f20219g.get(i11)).stopThread();
                    this.f20219g.set(i11, new Section(this.f20224l, (Section) this.f20219g.get(i11)));
                    ((Section) this.f20219g.get(i11)).start();
                } else {
                    i12++;
                }
            } else if (((Section) this.f20219g.get(i11)).isFinished()) {
                i13++;
            }
            i11++;
        }
        if (i12 > 0 && i12 + i13 == i10) {
            this.f20218f = true;
            stopDownload();
            return;
        }
        int i14 = this.f20222j;
        int i15 = i12 + i13;
        if (i14 - i15 < 5 && i14 < i10) {
            ((Section) this.f20219g.get(i14)).start();
            this.f20222j++;
        }
        if (i15 < this.f20221i) {
            return;
        }
        this.f20217e = true;
    }
}

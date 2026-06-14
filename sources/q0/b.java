package q0;

import android.text.TextUtils;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bykv.vk.openvk.qdl.qdl.ud.mml.ud;
import com.bykv.vk.openvk.qdl.qdl.ud.qdl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b implements o0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f81650a = "video_reward_full";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f81651b = "video_brand";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f81652c = "video_splash";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f81653d = "video_default";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f81654e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f81655f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f81656g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f81657h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f81658i = null;

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            long jLastModified = file2.lastModified() - file.lastModified();
            if (jLastModified == 0) {
                return 0;
            }
            return jLastModified < 0 ? -1 : 1;
        }
    }

    private List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o0.a(new File(qdl()).listFiles(), qdl.lnr()));
        arrayList.add(new o0.a(new File(ud()).listFiles(), qdl.ud()));
        arrayList.add(new o0.a(new File(mzz()).listFiles(), qdl.mml()));
        arrayList.add(new o0.a(new File(lnr()).listFiles(), qdl.mzz()));
        return arrayList;
    }

    private static void b(File[] fileArr, int i10, Set set) {
        if (i10 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i10) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new a());
                    while (i10 < listAsList.size()) {
                        File file = (File) listAsList.get(i10);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i10)).delete();
                        }
                        i10++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private Set c() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.qdl.qdl.ud.qdl.qdl qdlVar : com.bykv.vk.openvk.qdl.qdl.ud.qdl.qdl.f11589f.values()) {
            if (qdlVar != null && qdlVar.qdl() != null) {
                lnr lnrVarQdl = qdlVar.qdl();
                hashSet.add(ud.ud(lnrVarQdl.mzz(), lnrVarQdl.yt()).getAbsolutePath());
                hashSet.add(ud.lnr(lnrVarQdl.mzz(), lnrVarQdl.yt()).getAbsolutePath());
            }
        }
        for (r0.b bVar : com.bykv.vk.openvk.qdl.qdl.ud.qdl.ud.lnr.f11594a.values()) {
            if (bVar != null && bVar.qdl() != null) {
                lnr lnrVarQdl2 = bVar.qdl();
                hashSet.add(ud.ud(lnrVarQdl2.mzz(), lnrVarQdl2.yt()).getAbsolutePath());
                hashSet.add(ud.lnr(lnrVarQdl2.mzz(), lnrVarQdl2.yt()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    @Override // o0.b
    public String lnr() {
        if (this.f81658i == null) {
            this.f81658i = this.f81654e + File.separator + this.f81653d;
            File file = new File(this.f81658i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f81658i;
    }

    @Override // o0.b
    public synchronized void mml() {
        try {
            Set setC = null;
            for (o0.a aVar : a()) {
                File[] fileArrQdl = aVar.qdl();
                if (fileArrQdl != null && fileArrQdl.length >= aVar.ud()) {
                    if (setC == null) {
                        setC = c();
                    }
                    int iUd = aVar.ud() - 2;
                    if (iUd < 0) {
                        iUd = 0;
                    }
                    b(aVar.qdl(), iUd, setC);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String mzz() {
        if (this.f81656g == null) {
            this.f81656g = this.f81654e + File.separator + this.f81651b;
            File file = new File(this.f81656g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f81656g;
    }

    @Override // o0.b
    public void qdl(String str) {
        this.f81654e = str;
    }

    @Override // o0.b
    public String ud() {
        if (this.f81657h == null) {
            this.f81657h = this.f81654e + File.separator + this.f81652c;
            File file = new File(this.f81657h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f81657h;
    }

    @Override // o0.b
    public String qdl() {
        if (this.f81655f == null) {
            this.f81655f = this.f81654e + File.separator + this.f81650a;
            File file = new File(this.f81655f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f81655f;
    }

    @Override // o0.b
    public long ud(lnr lnrVar) {
        if (TextUtils.isEmpty(lnrVar.mzz()) || TextUtils.isEmpty(lnrVar.yt())) {
            return 0L;
        }
        return ud.qdl(lnrVar.mzz(), lnrVar.yt());
    }

    @Override // o0.b
    public boolean qdl(lnr lnrVar) {
        if (TextUtils.isEmpty(lnrVar.mzz()) || TextUtils.isEmpty(lnrVar.yt())) {
            return false;
        }
        return new File(lnrVar.mzz(), lnrVar.yt()).exists();
    }
}

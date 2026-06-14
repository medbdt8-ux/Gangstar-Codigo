package com.bykv.vk.openvk.preload.geckox.e;

import com.bykv.vk.openvk.preload.geckox.e.a.c;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile File f11426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Long f11427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.preload.geckox.e.a.a f11428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f11429f = new AtomicBoolean(false);

    a(String str, String str2) {
        this.f11424a = str;
        this.f11425b = str2;
    }

    private synchronized com.bykv.vk.openvk.preload.geckox.e.a.a d(String str) throws Exception {
        if (this.f11428e != null) {
            return this.f11428e;
        }
        File fileE = e(str);
        if (fileE == null) {
            throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
        }
        File file = new File(fileE, "res.macv");
        File file2 = new File(fileE, "res");
        if (file2.exists() && file2.isDirectory()) {
            this.f11428e = new c(fileE);
        } else {
            if (!file.exists() || !file.isFile()) {
                throw new RuntimeException("can not find res, dir:" + fileE.getAbsolutePath());
            }
            this.f11428e = new com.bykv.vk.openvk.preload.geckox.e.a.b(fileE);
        }
        return this.f11428e;
    }

    private synchronized File e(String str) throws Exception {
        if (this.f11426c != null) {
            return this.f11426c;
        }
        if (this.f11427d != null && this.f11427d.longValue() == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11424a);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(str2);
        sb2.append("select.lock");
        com.bykv.vk.openvk.preload.geckox.f.b bVarA = com.bykv.vk.openvk.preload.geckox.f.b.a(sb2.toString());
        try {
            if (this.f11427d == null) {
                this.f11427d = g.a(new File(this.f11424a, str));
            }
            if (this.f11427d == null) {
                this.f11427d = -1L;
                bVarA.a();
                return null;
            }
            File file = new File(this.f11424a, str2 + str + str2 + this.f11427d + str2 + "using.lock");
            this.f11426c = file.getParentFile();
            com.bykv.vk.openvk.preload.geckox.f.c.a(file.getAbsolutePath());
            File file2 = this.f11426c;
            bVarA.a();
            return file2;
        } catch (Throwable th) {
            bVarA.a();
            throw th;
        }
    }

    final InputStream a(String str) throws Exception {
        return d(this.f11425b).a(a(this.f11425b, str));
    }

    final boolean b(String str) throws Exception {
        return d(this.f11425b).b(a(this.f11425b, str));
    }

    public final int c(String str) {
        try {
            File file = new File(e(str), "res");
            if (!file.exists() || !file.isDirectory()) {
                return 0;
            }
            int length = file.listFiles().length;
            if (length > 0) {
                return length - 1;
            }
            return 0;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    private static String a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    final String b() {
        return this.f11425b;
    }

    final Long a() {
        return this.f11427d;
    }

    final void c() throws Exception {
        if (this.f11429f.getAndSet(true)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11424a);
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.f11425b);
        sb2.append(str);
        sb2.append("select.lock");
        com.bykv.vk.openvk.preload.geckox.f.b bVarA = com.bykv.vk.openvk.preload.geckox.f.b.a(sb2.toString());
        GeckoLogger.d("gecko-file-lock", "channel version loader clean");
        try {
            if (this.f11426c == null) {
                return;
            }
            com.bykv.vk.openvk.preload.geckox.f.c.b(this.f11426c.getAbsolutePath() + str + "using.lock");
            bVarA.a();
            com.bykv.vk.openvk.preload.geckox.a.c.a(this.f11424a + str + this.f11425b);
        } finally {
            bVarA.a();
        }
    }
}

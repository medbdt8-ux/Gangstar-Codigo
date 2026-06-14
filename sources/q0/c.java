package q0;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bytedance.sdk.component.ud.qdl.bjy;
import com.bytedance.sdk.component.ud.qdl.fs;
import com.bytedance.sdk.component.ud.qdl.rdp;
import com.bytedance.sdk.component.ud.qdl.rq;
import com.bytedance.sdk.component.ud.qdl.ud;
import com.bytedance.sdk.component.utils.aaj;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements q0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f81661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f81662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f81663e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RandomAccessFile f81668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final lnr f81669k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f81659a = -2147483648L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f81660b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile long f81664f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile int f81665g = -100;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f81666h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f81667i = false;

    class a implements com.bytedance.sdk.component.ud.qdl.lnr {
        a() {
        }

        @Override // com.bytedance.sdk.component.ud.qdl.lnr
        public void qdl(ud udVar, IOException iOException) {
            c.this.j(30000, iOException.getMessage());
        }

        @Override // com.bytedance.sdk.component.ud.qdl.lnr
        public void qdl(ud udVar, rdp rdpVar) throws IOException {
            bjy bjyVarMo;
            boolean z10;
            boolean z11;
            long length;
            long j10;
            if (rdpVar == null) {
                c.this.j(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, "response is empty");
                return;
            }
            InputStream inputStreamLnr = null;
            try {
                c.this.f81667i = rdpVar.mml();
                if (c.this.f81667i) {
                    bjyVarMo = rdpVar.mo();
                    try {
                        if (c.this.f81667i && bjyVarMo != null) {
                            c.this.f81659a = bjyVarMo.qdl() + c.this.f81663e;
                            inputStreamLnr = bjyVarMo.lnr();
                        }
                        if (inputStreamLnr == null) {
                            c.this.j(Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, "input_stream is empty");
                            if (inputStreamLnr != null) {
                                try {
                                    inputStreamLnr.close();
                                } catch (Throwable unused) {
                                    return;
                                }
                            }
                            if (z11) {
                                if (length == j10) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        byte[] bArr = new byte[8192];
                        long j11 = c.this.f81663e;
                        long j12 = 0;
                        loop0: while (true) {
                            int i10 = 0;
                            do {
                                int i11 = inputStreamLnr.read(bArr, i10, 8192 - i10);
                                if (i11 == -1) {
                                    break loop0;
                                }
                                i10 += i11;
                                j12 += (long) i11;
                                z10 = j12 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j12 == c.this.f81659a - c.this.f81663e;
                                long unused2 = c.this.f81659a;
                                long unused3 = c.this.f81663e;
                                c.this.f81669k.yt();
                                c.this.f81669k.jtx();
                            } while (!z10);
                            synchronized (c.this.f81660b) {
                                com.bykv.vk.openvk.qdl.qdl.ud.mml.ud.qdl(c.this.f81668j, bArr, Long.valueOf(j11).intValue(), i10, c.this.f81669k.yt());
                            }
                            j11 += (long) i10;
                        }
                        long unused4 = c.this.f81663e;
                        long unused5 = c.this.f81659a;
                        long unused6 = c.this.f81659a;
                        long unused7 = c.this.f81663e;
                        c.this.f81669k.jtx();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            c.this.j(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, th.getMessage());
                            if (inputStreamLnr != null) {
                                try {
                                    inputStreamLnr.close();
                                } catch (Throwable unused8) {
                                    return;
                                }
                            }
                            if (bjyVarMo != null) {
                                bjyVarMo.close();
                            }
                            rdpVar.close();
                            if (c.this.f81667i && c.this.f81661c.length() == c.this.f81659a) {
                                c.this.f();
                                return;
                            }
                            return;
                        } finally {
                            if (inputStreamLnr != null) {
                                try {
                                    inputStreamLnr.close();
                                } catch (Throwable unused9) {
                                }
                            }
                            if (bjyVarMo != null) {
                                bjyVarMo.close();
                            }
                            rdpVar.close();
                            if (c.this.f81667i && c.this.f81661c.length() == c.this.f81659a) {
                                c.this.f();
                            }
                        }
                    }
                } else {
                    c.this.j(rdpVar.lnr(), rdpVar.mzz());
                    bjyVarMo = null;
                }
                if (inputStreamLnr != null) {
                    try {
                        inputStreamLnr.close();
                    } catch (Throwable unused10) {
                        return;
                    }
                }
                if (bjyVarMo != null) {
                    bjyVarMo.close();
                }
                rdpVar.close();
                if (c.this.f81667i && c.this.f81661c.length() == c.this.f81659a) {
                    c.this.f();
                }
            } catch (Throwable th2) {
                th = th2;
                bjyVarMo = null;
            }
        }
    }

    public c(Context context, lnr lnrVar) {
        this.f81663e = 0L;
        this.f81668j = null;
        this.f81669k = lnrVar;
        try {
            this.f81661c = com.bykv.vk.openvk.qdl.qdl.ud.mml.ud.ud(lnrVar.mzz(), lnrVar.yt());
            this.f81662d = com.bykv.vk.openvk.qdl.qdl.ud.mml.ud.lnr(lnrVar.mzz(), lnrVar.yt());
            if (d()) {
                this.f81668j = new RandomAccessFile(this.f81662d, "r");
            } else {
                this.f81668j = new RandomAccessFile(this.f81661c, "rw");
            }
            if (d()) {
                return;
            }
            this.f81663e = this.f81661c.length();
            qdl();
        } catch (Throwable unused) {
            lnrVar.jtx();
        }
    }

    private boolean d() {
        return this.f81662d.exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (this.f81660b) {
            if (d()) {
                this.f81669k.jtx();
                this.f81669k.yt();
                return;
            }
            try {
            } finally {
            }
            if (!this.f81661c.renameTo(this.f81662d)) {
                throw new IOException("Error renaming file " + this.f81661c + " to " + this.f81662d + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.f81668j;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f81668j = new RandomAccessFile(this.f81662d, "rw");
            this.f81669k.yt();
            this.f81669k.jtx();
        }
    }

    private long g() {
        return d() ? this.f81662d.length() : this.f81661c.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i10, String str) {
        JSONObject jSONObjectLnr;
        this.f81667i = false;
        this.f81665g = i10;
        this.f81659a = this.f81664f;
        aaj.ud("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i10), " ", str);
        lnr lnrVar = this.f81669k;
        if (lnrVar == null || !lnrVar.qdl() || (jSONObjectLnr = this.f81669k.lnr()) == null) {
            return;
        }
        try {
            jSONObjectLnr.put("error_real_code", i10);
            jSONObjectLnr.put("error_real_msg", str);
        } catch (Throwable th) {
            aaj.qdl("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // q0.a
    public long lnr() throws IOException {
        if (d()) {
            this.f81659a = this.f81662d.length();
        } else {
            synchronized (this.f81660b) {
                int i10 = 0;
                while (this.f81659a == -2147483648L) {
                    try {
                        i10 += 15;
                        try {
                            this.f81660b.wait(5L);
                            if (i10 > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.f81659a;
    }

    public void qdl() {
        rq.qdl qdlVarUd = com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mml() != null ? com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mml().ud() : new rq.qdl("v_cache");
        long jExc = this.f81669k.exc();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qdlVarUd.qdl(jExc, timeUnit).ud(this.f81669k.aaj(), timeUnit).lnr(this.f81669k.jyq(), timeUnit);
        rq rqVarQdl = qdlVarUd.qdl();
        this.f81669k.yt();
        rqVarQdl.qdl(new fs.qdl().qdl("RANGE", "bytes=" + this.f81663e + "-").ud(this.f81669k.jtx()).qdl().qdl("videoLoadWhenPlaying").qdl(9).ud()).qdl(new a());
    }

    @Override // q0.a
    public void ud() {
        try {
            if (!this.f81666h) {
                this.f81668j.close();
            }
            File file = this.f81661c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f81662d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.f81666h = true;
    }

    @Override // q0.a
    public int qdl(long j10, byte[] bArr, int i10, int i11) throws IOException {
        try {
            if (j10 == this.f81659a) {
                return -1;
            }
            int i12 = 0;
            int i13 = 0;
            while (!this.f81666h) {
                synchronized (this.f81660b) {
                    try {
                        if (j10 < g()) {
                            this.f81668j.seek(j10);
                            i13 = this.f81668j.read(bArr, i10, i11);
                        } else {
                            i12 += 33;
                            this.f81660b.wait(33L);
                        }
                    } finally {
                    }
                }
                if (i13 > 0) {
                    return i13;
                }
                lnr lnrVar = this.f81669k;
                if (lnrVar != null && lnrVar.qdl() && this.f81665g != -100 && (!this.f81667i || this.f81659a == this.f81664f)) {
                    throw new IOException();
                }
                if (i12 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }
}

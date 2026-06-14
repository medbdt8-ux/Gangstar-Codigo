package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.exoplayer2.util.p;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.c f17922c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f17926g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Cipher f17923d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SecretKeySpec f17924e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17920a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f17921b = new SparseArray();

    public i(File file) {
        this.f17922c = new com.fyber.inneractive.sdk.player.exoplayer2.util.c(new File(file, CachedContentIndex.FILE_NAME));
    }

    public final void a() {
        LinkedList linkedList = new LinkedList();
        for (h hVar : this.f17920a.values()) {
            if (hVar.f17918c.isEmpty()) {
                linkedList.add(hVar.f17917b);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            h hVar2 = (h) this.f17920a.remove((String) it.next());
            if (hVar2 != null) {
                if (!hVar2.f17918c.isEmpty()) {
                    throw new IllegalStateException();
                }
                this.f17921b.remove(hVar2.f17916a);
                this.f17925f = true;
            }
        }
    }

    public final void b() throws Throwable {
        DataOutputStream dataOutputStream;
        IOException e10;
        Throwable th;
        if (!this.f17925f) {
            return;
        }
        DataOutputStream dataOutputStream2 = null;
        try {
            com.fyber.inneractive.sdk.player.exoplayer2.util.b bVarB = this.f17922c.b();
            p pVar = this.f17926g;
            if (pVar == null) {
                this.f17926g = new p(bVarB);
            } else {
                pVar.a(bVarB);
            }
            dataOutputStream = new DataOutputStream(this.f17926g);
            try {
                dataOutputStream.writeInt(1);
                dataOutputStream.writeInt(this.f17923d != null ? 1 : 0);
                if (this.f17923d != null) {
                    byte[] bArr = new byte[16];
                    new Random().nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.f17923d.init(1, this.f17924e, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream2 = new DataOutputStream(new CipherOutputStream(this.f17926g, this.f17923d));
                    } catch (InvalidAlgorithmParameterException e11) {
                        e = e11;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e12) {
                        e = e12;
                        throw new IllegalStateException(e);
                    }
                } else {
                    dataOutputStream2 = dataOutputStream;
                }
                dataOutputStream2.writeInt(this.f17920a.size());
                int i10 = 0;
                for (h hVar : this.f17920a.values()) {
                    dataOutputStream2.writeInt(hVar.f17916a);
                    dataOutputStream2.writeUTF(hVar.f17917b);
                    dataOutputStream2.writeLong(hVar.f17919d);
                    int iHashCode = (hVar.f17917b.hashCode() + (hVar.f17916a * 31)) * 31;
                    long j10 = hVar.f17919d;
                    i10 += iHashCode + ((int) (j10 ^ (j10 >>> 32)));
                }
                dataOutputStream2.writeInt(i10);
                com.fyber.inneractive.sdk.player.exoplayer2.util.c cVar = this.f17922c;
                cVar.getClass();
                dataOutputStream2.close();
                cVar.f18035b.delete();
                int i11 = z.f18094a;
                this.f17925f = false;
            } catch (IOException e13) {
                e10 = e13;
                try {
                    throw new a(e10);
                } catch (Throwable th2) {
                    DataOutputStream dataOutputStream3 = dataOutputStream;
                    th = th2;
                    dataOutputStream2 = dataOutputStream3;
                    Throwable th3 = th;
                    dataOutputStream = dataOutputStream2;
                    th = th3;
                    z.a(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                z.a(dataOutputStream);
                throw th;
            }
        } catch (IOException e14) {
            dataOutputStream = dataOutputStream2;
            e10 = e14;
        } catch (Throwable th5) {
            th = th5;
            Throwable th32 = th;
            dataOutputStream = dataOutputStream2;
            th = th32;
            z.a(dataOutputStream);
            throw th;
        }
    }

    public final h a(String str, long j10) {
        SparseArray sparseArray = this.f17921b;
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i10 < size && i10 == sparseArray.keyAt(i10)) {
                i10++;
            }
            iKeyAt = i10;
        }
        h hVar = new h(iKeyAt, str, j10);
        this.f17920a.put(str, hVar);
        this.f17921b.put(iKeyAt, str);
        this.f17925f = true;
        return hVar;
    }
}

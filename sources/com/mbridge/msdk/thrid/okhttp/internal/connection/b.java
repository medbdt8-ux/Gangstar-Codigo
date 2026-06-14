package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<j> f45101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45102b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45104d;

    public b(List<j> list) {
        this.f45101a = list;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i10 = this.f45102b; i10 < this.f45101a.size(); i10++) {
            if (this.f45101a.get(i10).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public j a(SSLSocket sSLSocket) throws IOException {
        j jVar;
        int i10 = this.f45102b;
        int size = this.f45101a.size();
        while (true) {
            if (i10 >= size) {
                jVar = null;
                break;
            }
            jVar = this.f45101a.get(i10);
            if (jVar.a(sSLSocket)) {
                this.f45102b = i10 + 1;
                break;
            }
            i10++;
        }
        if (jVar != null) {
            this.f45103c = b(sSLSocket);
            com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(jVar, sSLSocket, this.f45104d);
            return jVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f45104d + ", modes=" + this.f45101a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean a(IOException iOException) {
        this.f45104d = true;
        if (!this.f45103c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z10 = iOException instanceof SSLHandshakeException;
        if ((z10 && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z10 || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
    }
}

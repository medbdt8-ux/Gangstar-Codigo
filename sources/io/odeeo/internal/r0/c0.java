package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public final class c0 extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f74607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f74608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Uri f74609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public DatagramSocket f74610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public MulticastSocket f74611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public InetAddress f74612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74614m;

    public static final class a extends j {
        public a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public c0() {
        this(2000);
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() {
        this.f74609h = null;
        MulticastSocket multicastSocket = this.f74611j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) io.odeeo.internal.s0.a.checkNotNull(this.f74612k));
            } catch (IOException unused) {
            }
            this.f74611j = null;
        }
        DatagramSocket datagramSocket = this.f74610i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f74610i = null;
        }
        this.f74612k = null;
        this.f74614m = 0;
        if (this.f74613l) {
            this.f74613l = false;
            a();
        }
    }

    public int getLocalPort() {
        DatagramSocket datagramSocket = this.f74610i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74609h;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws a {
        Uri uri = mVar.f74640a;
        this.f74609h = uri;
        String str = (String) io.odeeo.internal.s0.a.checkNotNull(uri.getHost());
        int port = this.f74609h.getPort();
        a(mVar);
        try {
            this.f74612k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f74612k, port);
            if (this.f74612k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f74611j = multicastSocket;
                multicastSocket.joinGroup(this.f74612k);
                this.f74610i = this.f74611j;
            } else {
                this.f74610i = new DatagramSocket(inetSocketAddress);
            }
            this.f74610i.setSoTimeout(this.f74606e);
            this.f74613l = true;
            b(mVar);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, 2006);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f74614m == 0) {
            try {
                ((DatagramSocket) io.odeeo.internal.s0.a.checkNotNull(this.f74610i)).receive(this.f74608g);
                int length = this.f74608g.getLength();
                this.f74614m = length;
                a(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f74608g.getLength();
        int i12 = this.f74614m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f74607f, length2 - i12, bArr, i10, iMin);
        this.f74614m -= iMin;
        return iMin;
    }

    public c0(int i10) {
        this(i10, 8000);
    }

    public c0(int i10, int i11) {
        super(true);
        this.f74606e = i11;
        byte[] bArr = new byte[i10];
        this.f74607f = bArr;
        this.f74608g = new DatagramPacket(bArr, 0, i10);
    }
}

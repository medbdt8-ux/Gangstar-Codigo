package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class UdpDataSource extends f3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f25021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f25022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f25023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f25024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f25025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f25026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25028m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() {
        this.f25023h = null;
        MulticastSocket multicastSocket = this.f25025j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.checkNotNull(this.f25026k));
            } catch (IOException unused) {
            }
            this.f25025j = null;
        }
        DatagramSocket datagramSocket = this.f25024i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f25024i = null;
        }
        this.f25026k = null;
        this.f25028m = 0;
        if (this.f25027l) {
            this.f25027l = false;
            b();
        }
    }

    public int getLocalPort() {
        DatagramSocket datagramSocket = this.f25024i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f25023h;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f24931a;
        this.f25023h = uri;
        String str = (String) Assertions.checkNotNull(uri.getHost());
        int port = this.f25023h.getPort();
        c(dataSpec);
        try {
            this.f25026k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f25026k, port);
            if (this.f25026k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f25025j = multicastSocket;
                multicastSocket.joinGroup(this.f25026k);
                this.f25024i = this.f25025j;
            } else {
                this.f25024i = new DatagramSocket(inetSocketAddress);
            }
            this.f25024i.setSoTimeout(this.f25020e);
            this.f25027l = true;
            d(dataSpec);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSourceException(e11, 2006);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws UdpDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f25028m == 0) {
            try {
                ((DatagramSocket) Assertions.checkNotNull(this.f25024i)).receive(this.f25022g);
                int length = this.f25022g.getLength();
                this.f25028m = length;
                a(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = this.f25022g.getLength();
        int i12 = this.f25028m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f25021f, length2 - i12, bArr, i10, iMin);
        this.f25028m -= iMin;
        return iMin;
    }

    public UdpDataSource(int i10) {
        this(i10, 8000);
    }

    public UdpDataSource(int i10, int i11) {
        super(true);
        this.f25020e = i11;
        byte[] bArr = new byte[i10];
        this.f25021f = bArr;
        this.f25022g = new DatagramPacket(bArr, 0, i10);
    }
}

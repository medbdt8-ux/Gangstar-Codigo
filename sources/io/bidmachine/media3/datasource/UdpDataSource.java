package io.bidmachine.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class UdpDataSource extends p7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f58292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f58293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f58294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f58295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f58296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f58297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f58298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f58299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f58300m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() {
        this.f58295h = null;
        MulticastSocket multicastSocket = this.f58297j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.checkNotNull(this.f58298k));
            } catch (IOException unused) {
            }
            this.f58297j = null;
        }
        DatagramSocket datagramSocket = this.f58296i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f58296i = null;
        }
        this.f58298k = null;
        this.f58300m = 0;
        if (this.f58299l) {
            this.f58299l = false;
            b();
        }
    }

    public int getLocalPort() {
        DatagramSocket datagramSocket = this.f58296i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f58295h;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f58256a;
        this.f58295h = uri;
        String str = (String) Assertions.checkNotNull(uri.getHost());
        int port = this.f58295h.getPort();
        c(dataSpec);
        try {
            this.f58298k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f58298k, port);
            if (this.f58298k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f58297j = multicastSocket;
                multicastSocket.joinGroup(this.f58298k);
                this.f58296i = this.f58297j;
            } else {
                this.f58296i = new DatagramSocket(inetSocketAddress);
            }
            this.f58296i.setSoTimeout(this.f58292e);
            this.f58299l = true;
            d(dataSpec);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSourceException(e11, 2006);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws UdpDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f58300m == 0) {
            try {
                ((DatagramSocket) Assertions.checkNotNull(this.f58296i)).receive(this.f58294g);
                int length = this.f58294g.getLength();
                this.f58300m = length;
                a(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = this.f58294g.getLength();
        int i12 = this.f58300m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f58293f, length2 - i12, bArr, i10, iMin);
        this.f58300m -= iMin;
        return iMin;
    }

    public UdpDataSource(int i10) {
        this(i10, 8000);
    }

    public UdpDataSource(int i10, int i11) {
        super(true);
        this.f58292e = i11;
        byte[] bArr = new byte[i10];
        this.f58293f = bArr;
        this.f58294g = new DatagramPacket(bArr, 0, i10);
    }
}

package io.bidmachine.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes9.dex */
public final class SntpClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f61083a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f61084b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f61085c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f61086d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f61087e = "time.android.com";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f61088f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f61089g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f61090h = -9223372036854775807L;

    public interface b {
        void onInitializationFailed(IOException iOException);

        void onInitialized();
    }

    private static final class c implements Loader.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f61091a;

        public c(@Nullable b bVar) {
            this.f61091a = bVar;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCanceled(Loader.e eVar, long j10, long j11, boolean z10) {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public void onLoadCompleted(Loader.e eVar, long j10, long j11) {
            if (this.f61091a != null) {
                if (SntpClient.isInitialized()) {
                    this.f61091a.onInitialized();
                } else {
                    this.f61091a.onInitializationFailed(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public Loader.c onLoadError(Loader.e eVar, long j10, long j11, IOException iOException, int i10) {
            b bVar = this.f61091a;
            if (bVar != null) {
                bVar.onInitializationFailed(iOException);
            }
            return Loader.f61030f;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
        public /* bridge */ /* synthetic */ void onLoadStarted(Loader.e eVar, long j10, long j11, int i10) {
            super.onLoadStarted(eVar, j10, j11, i10);
        }
    }

    private static final class d implements Loader.e {
        private d() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void cancelLoad() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void load() throws IOException {
            synchronized (SntpClient.f61083a) {
                synchronized (SntpClient.f61084b) {
                    if (SntpClient.f61085c) {
                        return;
                    }
                    long jI = SntpClient.i();
                    synchronized (SntpClient.f61084b) {
                        long unused = SntpClient.f61090h = SystemClock.elapsedRealtime();
                        long unused2 = SntpClient.f61086d = jI;
                        boolean unused3 = SntpClient.f61085c = true;
                    }
                }
            }
        }
    }

    public static long getElapsedRealtimeOffsetMs() {
        long j10;
        synchronized (f61084b) {
            try {
                j10 = f61085c ? f61086d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static long getMaxElapsedTimeUntilUpdateMs() {
        long j10;
        synchronized (f61084b) {
            j10 = f61089g;
        }
        return j10;
    }

    public static String getNtpHost() {
        String str;
        synchronized (f61084b) {
            str = f61087e;
        }
        return str;
    }

    public static int getTimeoutMs() {
        int i10;
        synchronized (f61084b) {
            i10 = f61088f;
        }
        return i10;
    }

    private static void h(byte b10, byte b11, int i10, long j10) throws IOException {
        if (b10 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b11));
        }
        if (i10 != 0 && i10 <= 15) {
            if (j10 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long i() {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(getTimeoutMs());
            InetAddress[] allByName = InetAddress.getAllByName(getNtpHost());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i10], Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                l(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j10 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                    byte b10 = bArr[0];
                    int i12 = bArr[1] & 255;
                    long jK = k(bArr, 24);
                    long jK2 = k(bArr, 32);
                    long jK3 = k(bArr, 40);
                    h((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i12, jK3);
                    long j11 = (j10 + (((jK2 - jK) + (jK3 - j10)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j11;
                } catch (SocketTimeoutException e10) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e10;
                    } else {
                        socketTimeoutException.addSuppressed(e10);
                    }
                    int i13 = i11 + 1;
                    if (i11 >= 10) {
                        throw ((SocketTimeoutException) Assertions.checkNotNull(socketTimeoutException));
                    }
                    i10++;
                    i11 = i13;
                }
            }
            throw ((SocketTimeoutException) Assertions.checkNotNull(socketTimeoutException));
        } finally {
        }
    }

    public static void initialize(@Nullable Loader loader, @Nullable b bVar) {
        if (isInitialized()) {
            if (bVar != null) {
                bVar.onInitialized();
            }
        } else {
            if (loader == null) {
                loader = new Loader("SntpClient");
            }
            loader.startLoading(new d(), new c(bVar), 1);
        }
    }

    public static boolean isInitialized() {
        boolean z10;
        synchronized (f61084b) {
            try {
                if (f61090h != -9223372036854775807L && f61089g != -9223372036854775807L) {
                    f61085c = f61085c && SystemClock.elapsedRealtime() - f61090h < f61089g;
                }
                z10 = f61085c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    private static long j(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & 127) + 128;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    private static long k(byte[] bArr, int i10) {
        long j10 = j(bArr, i10);
        long j11 = j(bArr, i10 + 4);
        if (j10 == 0 && j11 == 0) {
            return 0L;
        }
        return ((j10 - 2208988800L) * 1000) + ((j11 * 1000) / 4294967296L);
    }

    private static void l(byte[] bArr, int i10, long j10) {
        if (j10 == 0) {
            Arrays.fill(bArr, i10, i10 + 8, (byte) 0);
            return;
        }
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        bArr[i10] = (byte) (r2 >> 24);
        bArr[i10 + 1] = (byte) (r2 >> 16);
        bArr[i10 + 2] = (byte) (r2 >> 8);
        bArr[i10 + 3] = (byte) (j11 + 2208988800L);
        long j13 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j13 >> 24);
        bArr[i10 + 5] = (byte) (j13 >> 16);
        bArr[i10 + 6] = (byte) (j13 >> 8);
        bArr[i10 + 7] = (byte) (Math.random() * 255.0d);
    }

    public static void setMaxElapsedTimeUntilUpdateMs(long j10) {
        synchronized (f61084b) {
            f61089g = j10;
        }
    }

    public static void setNtpHost(String str) {
        synchronized (f61084b) {
            try {
                if (!f61087e.equals(str)) {
                    f61087e = str;
                    f61085c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setTimeoutMs(int i10) {
        synchronized (f61084b) {
            try {
                if (f61088f != i10) {
                    f61088f = i10;
                    f61085c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class SntpClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f25278a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f25279b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f25280c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f25281d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f25282e = "time.android.com";

    public interface b {
        void onInitialized();
    }

    private static final class c implements Loader.b {
        public c(@Nullable b bVar) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        public void onLoadCanceled(Loader.e eVar, long j10, long j11, boolean z10) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        public void onLoadCompleted(Loader.e eVar, long j10, long j11) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        public Loader.c onLoadError(Loader.e eVar, long j10, long j11, IOException iOException, int i10) {
            return Loader.f24990f;
        }
    }

    private static final class d implements Loader.e {
        private d() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void load() throws IOException {
            synchronized (SntpClient.f25278a) {
                synchronized (SntpClient.f25279b) {
                    if (SntpClient.f25280c) {
                        return;
                    }
                    long jH = SntpClient.h();
                    synchronized (SntpClient.f25279b) {
                        long unused = SntpClient.f25281d = jH;
                        boolean unused2 = SntpClient.f25280c = true;
                    }
                }
            }
        }
    }

    private static void g(byte b10, byte b11, int i10, long j10) throws IOException {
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

    public static long getElapsedRealtimeOffsetMs() {
        long j10;
        synchronized (f25279b) {
            try {
                j10 = f25280c ? f25281d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static String getNtpHost() {
        String str;
        synchronized (f25279b) {
            str = f25282e;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long h() throws UnknownHostException {
        InetAddress byName = InetAddress.getByName(getNtpHost());
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            bArr[0] = 27;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            k(bArr, 40, jCurrentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long j10 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
            byte b10 = bArr[0];
            int i10 = bArr[1] & 255;
            long j11 = j(bArr, 24);
            long j12 = j(bArr, 32);
            long j13 = j(bArr, 40);
            g((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i10, j13);
            long j14 = (j10 + (((j12 - j11) + (j13 - j10)) / 2)) - jElapsedRealtime2;
            datagramSocket.close();
            return j14;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static long i(byte[] bArr, int i10) {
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
        synchronized (f25279b) {
            z10 = f25280c;
        }
        return z10;
    }

    private static long j(byte[] bArr, int i10) {
        long jI = i(bArr, i10);
        long jI2 = i(bArr, i10 + 4);
        if (jI == 0 && jI2 == 0) {
            return 0L;
        }
        return ((jI - 2208988800L) * 1000) + ((jI2 * 1000) / 4294967296L);
    }

    private static void k(byte[] bArr, int i10, long j10) {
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

    public static void setNtpHost(String str) {
        synchronized (f25279b) {
            try {
                if (!f25282e.equals(str)) {
                    f25282e = str;
                    f25280c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package com.tiktok.appevents;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
public class TTIdentifierFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v5.b f53639a = new v5.b(TTIdentifierFactory.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    private static class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BlockingQueue f53640a;

        private b() {
            this.f53640a = new ArrayBlockingQueue(1);
        }

        public IBinder getBinder() throws IllegalStateException {
            try {
                return (IBinder) this.f53640a.take();
            } catch (InterruptedException unused) {
                throw new IllegalStateException("Exception trying to retrieve GMS connection");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws IllegalStateException {
            try {
                this.f53640a.put(iBinder);
            } catch (InterruptedException unused) {
                throw new IllegalStateException("Exception trying to parse GMS connection");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f53641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f53642b;

        public String getAdId() {
            return this.f53641a;
        }

        public boolean isAdTrackingEnabled() {
            return this.f53642b;
        }

        private c(String str, boolean z10) {
            this.f53641a = str;
            this.f53642b = z10;
        }
    }

    private static class d implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f53643a;

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f53643a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f53643a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f53643a;
        }

        private d(IBinder iBinder) {
            this.f53643a = iBinder;
        }
    }

    public static c getGoogleAdIdInfo(Context context) {
        String str = "";
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            f53639a.info("Google play service not installed", new Object[0]);
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        b bVar = new b();
        boolean z10 = true;
        try {
            try {
                if (!context.bindService(intent, bVar, 1)) {
                    f53639a.info("Failed to detect google play identifier service on this phone", new Object[0]);
                    return new c(str, z10);
                }
                d dVar = new d(bVar.getBinder());
                String strC = dVar.c();
                boolean zD = dVar.d();
                return TextUtils.isEmpty(strC) ? new c(str, zD) : new c(strC, zD);
            } catch (Exception e10) {
                f53639a.error(e10, "remote exception", new Object[0]);
                context.unbindService(bVar);
                return new c(str, z10);
            }
        } finally {
            context.unbindService(bVar);
        }
    }
}

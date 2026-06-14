package gadsme.support;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import gadsme.bind.Support;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class AdvertisingId {
    public static void requestAdvertisingId(final Support.Func3<String, Integer, String, Void> func3) {
        final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: gadsme.support.AdvertisingId.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(Support.getContext());
                    final String id2 = advertisingIdInfo.getId();
                    final int i10 = advertisingIdInfo.isLimitAdTrackingEnabled() ? 2 : 3;
                    Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.AdvertisingId.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.getAndSet(true)) {
                                return;
                            }
                            func3.run(id2, Integer.valueOf(i10), null);
                        }
                    });
                } catch (Exception e10) {
                    final String string = e10.toString();
                    Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.AdvertisingId.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.getAndSet(true)) {
                                return;
                            }
                            func3.run(null, 0, string);
                        }
                    });
                }
                executorServiceNewSingleThreadExecutor.shutdown();
            }
        });
        Support.getUIThreadHandler().postDelayed(new Runnable() { // from class: gadsme.support.AdvertisingId.2
            @Override // java.lang.Runnable
            public void run() {
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                func3.run(null, 0, null);
            }
        }, 15000L);
    }
}

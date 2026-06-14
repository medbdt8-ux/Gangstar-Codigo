package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class CallableC3767w3 implements Callable<A3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdData f39716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC3801y3 f39717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC3784x3 f39718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final NetworkSettings f39719f;

    /* JADX INFO: renamed from: com.ironsource.w3$a */
    class a implements BiddingDataCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3531i5 f39720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BlockingQueue f39721b;

        a(C3531i5 c3531i5, BlockingQueue blockingQueue) {
            this.f39720a = c3531i5;
            this.f39721b = blockingQueue;
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onFailure(@NotNull String str) {
            this.f39721b.add(new A3(CallableC3767w3.this.d(), CallableC3767w3.this.c(), null, C3531i5.a(this.f39720a), str));
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onSuccess(@NotNull Map<String, Object> map) {
            this.f39721b.add(new A3(CallableC3767w3.this.d(), CallableC3767w3.this.c(), map, C3531i5.a(this.f39720a), null));
        }
    }

    public CallableC3767w3(int i10, String str, AdData adData, InterfaceC3801y3 interfaceC3801y3, InterfaceC3784x3 interfaceC3784x3, NetworkSettings networkSettings) {
        this.f39714a = i10;
        this.f39715b = str;
        this.f39716c = adData;
        this.f39717d = interfaceC3801y3;
        this.f39718e = interfaceC3784x3;
        this.f39719f = networkSettings;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public A3 call() throws Exception {
        C3531i5 c3531i5 = new C3531i5();
        IronLog.INTERNAL.verbose(c() + " fetching bidding data");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        try {
            b().collectBiddingData(this.f39716c, ContextProvider.getInstance().getActiveContext(), new a(c3531i5, arrayBlockingQueue));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            String str = "Exception while calling collectBiddingData - " + e10.getMessage();
            IronLog.INTERNAL.error(str);
            InterfaceC3784x3 interfaceC3784x3 = this.f39718e;
            if (interfaceC3784x3 != null) {
                interfaceC3784x3.a(str);
            }
        } catch (NoClassDefFoundError e11) {
            C3633o4.d().a(e11);
            String str2 = "Error while calling collectBiddingData - " + e11.getMessage();
            IronLog.INTERNAL.error(str2);
            InterfaceC3784x3 interfaceC3784x32 = this.f39718e;
            if (interfaceC3784x32 != null) {
                interfaceC3784x32.a(str2);
            }
        }
        InterfaceC3784x3 interfaceC3784x33 = this.f39718e;
        if (interfaceC3784x33 != null) {
            interfaceC3784x33.a(this.f39719f);
        }
        return (A3) arrayBlockingQueue.take();
    }

    public InterfaceC3801y3 b() {
        return this.f39717d;
    }

    public String c() {
        return this.f39715b;
    }

    public int d() {
        return this.f39714a;
    }
}

package net.kidoz.rtb;

import com.kpadplayer.sdk.rtb.KPBid;
import com.kpadplayer.sdk.rtb.KPBidLoader;
import com.kpadplayer.sdk.rtb.KPBidManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import net.kidoz.sdk.Kidoz;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozBidLoader extends KPBidLoader {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final f instance$delegate = g.lazy(LazyThreadSafetyMode.f77504a, (a) new a() { // from class: net.kidoz.rtb.KidozBidLoader$Companion$instance$2
        @Override // oc.a
        @NotNull
        public final KidozBidLoader invoke() {
            return new KidozBidLoader(null);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final KidozBidLoader getInstance() {
            return (KidozBidLoader) KidozBidLoader.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ KidozBidLoader(l lVar) {
        this();
    }

    @Override // com.kpadplayer.sdk.rtb.KPBidLoader
    @NotNull
    protected KPBid getNewBidInstance(@NotNull KPBidManager bidManager) {
        Intrinsics.checkNotNullParameter(bidManager, "bidManager");
        return new KidozBid(bidManager);
    }

    private KidozBidLoader() {
        super(Kidoz.Companion.getApiManager());
    }
}

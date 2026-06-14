package io.bidmachine.nativead;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachineAd;
import io.bidmachine.ContextProvider;
import io.bidmachine.ImageData;
import io.bidmachine.NetworkAdapter;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BidMachineAd implements o, h {
    public a(@NonNull Context context) {
        super(context, AdsType.Native);
    }

    private boolean c() {
        if (getLoadedAdObject() != null) {
            return true;
        }
        log("not loaded, please load ads first");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.BidMachineAd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f createAdObject(ContextProvider contextProvider, p pVar, NetworkAdapter networkAdapter, b9.b bVar, AdProcessCallback adProcessCallback) {
        aa.l lVarCreateNativeAd = networkAdapter.createNativeAd();
        if (lVarCreateNativeAd == null) {
            return null;
        }
        return new f(contextProvider, adProcessCallback, pVar, bVar, lVarCreateNativeAd);
    }

    @Nullable
    public o getAdData() {
        return (o) getLoadedAdObject();
    }

    @Override // io.bidmachine.nativead.o
    @Nullable
    public String getCallToAction() {
        if (c()) {
            return ((f) getLoadedAdObject()).getCallToAction();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.o
    @Nullable
    public String getDescription() {
        if (c()) {
            return ((f) getLoadedAdObject()).getDescription();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.o
    @Nullable
    public ImageData getIcon() {
        if (c()) {
            return ((f) getLoadedAdObject()).getIcon();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.o
    @Nullable
    public ImageData getMainImage() {
        if (c()) {
            return ((f) getLoadedAdObject()).getMainImage();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.h
    @Nullable
    public View getProviderView(@NonNull Context context) {
        if (c()) {
            return ((f) getLoadedAdObject()).getProviderView(context);
        }
        return null;
    }

    @Override // io.bidmachine.nativead.o
    public float getRating() {
        if (c()) {
            return ((f) getLoadedAdObject()).getRating();
        }
        return -1.0f;
    }

    @Override // io.bidmachine.nativead.o
    @Nullable
    public String getTitle() {
        if (c()) {
            return ((f) getLoadedAdObject()).getTitle();
        }
        return null;
    }

    @Override // io.bidmachine.nativead.o
    public boolean hasVideo() {
        return c() && ((f) getLoadedAdObject()).hasVideo();
    }

    @Override // io.bidmachine.BidMachineAd
    public boolean isDuplicateShowDisabled() {
        return false;
    }

    @Override // io.bidmachine.nativead.h
    public boolean isViewRegistered() {
        return c() && ((f) getLoadedAdObject()).isViewRegistered();
    }

    @Override // io.bidmachine.nativead.h
    public void registerView(@NonNull ViewGroup viewGroup, @Nullable View view, @Nullable io.bidmachine.nativead.view.p pVar, @Nullable Set<View> set) {
        f fVar = (f) prepareShow();
        if (fVar == null) {
            return;
        }
        fVar.s(viewGroup, view, pVar, set, this.rendererConfiguration);
    }

    @Override // io.bidmachine.nativead.h
    public void unregisterView() {
        if (c()) {
            ((f) getLoadedAdObject()).unregisterView();
        }
    }
}

package io.bidmachine.iab.vast.processor;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import f7.d;
import io.bidmachine.iab.vast.VastUrlProcessorRegistry;
import io.bidmachine.iab.vast.tags.AdContentTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VastAd f56991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f56992c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f56990a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56993d = true;

    List a() {
        return this.f56990a;
    }

    void b(d dVar) {
        this.f56992c = dVar;
    }

    void c(VastAd vastAd) {
        this.f56991b = vastAd;
    }

    void d(AdContentTag adContentTag, d dVar) {
        b(dVar);
        Bundle bundle = new Bundle();
        bundle.putInt("params_error_code", dVar.getCode());
        List<String> errorUrlList = adContentTag.getErrorUrlList();
        if (errorUrlList == null || errorUrlList.isEmpty()) {
            return;
        }
        Iterator<String> it = errorUrlList.iterator();
        while (it.hasNext()) {
            String strProcessUrl = VastUrlProcessorRegistry.processUrl(it.next(), bundle);
            if (!TextUtils.isEmpty(strProcessUrl)) {
                this.f56990a.add(strProcessUrl);
            }
        }
    }

    void e(boolean z10) {
        this.f56993d = z10;
    }

    boolean f() {
        return this.f56993d;
    }

    @Nullable
    public VastAd getVastAd() {
        return this.f56991b;
    }

    @Nullable
    public d getVastSpecError() {
        return this.f56992c;
    }

    public boolean hasVastAd() {
        return this.f56991b != null;
    }
}

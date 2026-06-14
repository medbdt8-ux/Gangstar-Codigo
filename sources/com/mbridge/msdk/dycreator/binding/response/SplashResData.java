package com.mbridge.msdk.dycreator.binding.response;

import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

/* JADX INFO: loaded from: classes7.dex */
public class SplashResData extends BaseRespData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f41887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EAction f41888b;

    public a getBaseViewData() {
        return this.f41887a;
    }

    public EAction geteAction() {
        return this.f41888b;
    }

    public void setBaseViewData(a aVar) {
        this.f41887a = aVar;
    }

    public void seteAction(EAction eAction) {
        this.f41888b = eAction;
    }
}

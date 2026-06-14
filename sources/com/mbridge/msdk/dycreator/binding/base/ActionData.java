package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

/* JADX INFO: loaded from: classes7.dex */
public class ActionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f41884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EAction f41885b;

    public a getBaseViewData() {
        return this.f41884a;
    }

    public EAction geteAction() {
        return this.f41885b;
    }

    public void setBaseViewData(a aVar) {
        this.f41884a = aVar;
    }

    public void seteAction(EAction eAction) {
        this.f41885b = eAction;
    }
}

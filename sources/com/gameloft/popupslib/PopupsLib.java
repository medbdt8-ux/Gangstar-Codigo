package com.gameloft.popupslib;

import android.app.Activity;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class PopupsLib {
    public static void Initialize(Activity activity, ViewGroup viewGroup) {
        PopUpsBridgeClass.InitBridgeLibrary(activity, viewGroup);
        TopLayer.SetContainer(viewGroup);
        Utils.Initialize(activity);
    }
}

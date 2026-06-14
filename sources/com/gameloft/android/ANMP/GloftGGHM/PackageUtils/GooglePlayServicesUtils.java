package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.google.android.gms.common.GoogleApiAvailability;

/* JADX INFO: loaded from: classes5.dex */
public class GooglePlayServicesUtils {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static GooglePlayServicesUtils f19430b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GoogleApiAvailability f19431a = GoogleApiAvailability.getInstance();

    class a implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f19432a;

        a(Activity activity) {
            this.f19432a = activity;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.f19432a.finish();
        }
    }

    private GooglePlayServicesUtils() {
    }

    private void a(Activity activity, int i10) {
        this.f19431a.showErrorNotification(activity, i10);
        Dialog errorDialog = this.f19431a.getErrorDialog(activity, i10, 1);
        errorDialog.setCanceledOnTouchOutside(false);
        errorDialog.setOnDismissListener(new a(activity));
        errorDialog.show();
    }

    public static GooglePlayServicesUtils getInstance() {
        if (f19430b == null) {
            f19430b = new GooglePlayServicesUtils();
        }
        return f19430b;
    }

    public boolean checkPlayServicesAndShowError(Activity activity) {
        int iIsGooglePlayServicesAvailable = this.f19431a.isGooglePlayServicesAvailable(activity);
        if (iIsGooglePlayServicesAvailable == 0) {
            return true;
        }
        a(activity, iIsGooglePlayServicesAvailable);
        return false;
    }
}

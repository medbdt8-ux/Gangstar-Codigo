package com.gameloft.popupslib;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class PopUpsManager {
    private static PopUpsManager s_singletonInstance;
    private Activity activity;
    private ViewGroup parentLayout;
    private ProgressDialog progressDialog;
    private int popUpsViewWidth = 0;
    private int popUpsViewHeight = 0;
    private PopUpsViewComponent popUpsView = null;

    public enum PopUpsError {
        E_UNDEFINED(-1),
        E_SUCCESSFUL(0),
        E_FILE_NOT_VALID(1),
        E_FILE_DOWNLONDING(2),
        E_FILE_DOWNLOND_FAILED(3),
        E_BRIDGE_CLASS_NEVER_INIT(4),
        E_UNZIP_FAILED(5),
        E_FAILED_TO_CREATE_WEBVIEW(6);

        private final int m_Value;

        PopUpsError(int i10) {
            this.m_Value = i10;
        }

        public int getValue() {
            return this.m_Value;
        }
    }

    public enum ViewState {
        E_VS_UNDEFINED(-1),
        E_VS_NOT_DOWNLOAD(0),
        E_VS_INVISIBLE(1),
        E_VS_VISIBLE(2);

        private final int m_Value;

        ViewState(int i10) {
            this.m_Value = i10;
        }

        public int getValue() {
            return this.m_Value;
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f20457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20458b;

        a(boolean z10, String str) {
            this.f20457a = z10;
            this.f20458b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f20457a) {
                    if (PopUpsManager.this.progressDialog != null) {
                        PopUpsManager.this.progressDialog.dismiss();
                        PopUpsManager.this.progressDialog = new ProgressDialog(PopUpsManager.this.activity);
                        PopUpsManager.this.progressDialog.setCancelable(false);
                        PopUpsManager.this.progressDialog.setProgressStyle(0);
                        PopUpsManager.this.progressDialog.setMessage(this.f20458b);
                        PopUpsManager.this.progressDialog.show();
                    } else if (PopUpsManager.this.progressDialog != null) {
                        PopUpsManager.this.progressDialog.hide();
                        PopUpsManager.this.progressDialog = null;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private PopUpsManager() {
    }

    public static PopUpsManager GetInstance() {
        if (s_singletonInstance == null) {
            s_singletonInstance = new PopUpsManager();
        }
        return s_singletonInstance;
    }

    public static boolean IsPopupShow() {
        PopUpsManager popUpsManager = s_singletonInstance;
        return popUpsManager != null && popUpsManager.getPopUpsViewState() == ViewState.E_VS_VISIBLE.getValue();
    }

    public static boolean handleBackKey() {
        PopUpsManager popUpsManager = s_singletonInstance;
        if (popUpsManager != null) {
            return popUpsManager.onBackPressed();
        }
        return false;
    }

    private boolean onBackPressed() {
        PopUpsViewComponent popUpsViewComponent = this.popUpsView;
        if (popUpsViewComponent != null) {
            return popUpsViewComponent.onBackPressed().booleanValue();
        }
        return false;
    }

    public void CallJavascript(String str) {
        PopUpsViewComponent popUpsViewComponent = this.popUpsView;
        if (popUpsViewComponent != null) {
            popUpsViewComponent.CallJavascript(str);
        }
    }

    public void EvaluateJavascript(String str, long j10) {
        PopUpsViewComponent popUpsViewComponent = this.popUpsView;
        if (popUpsViewComponent != null) {
            popUpsViewComponent.EvaluateJavascript(str, j10);
        }
    }

    public Activity GetParentActivity() {
        return this.activity;
    }

    public ViewGroup GetParentLayout() {
        return this.parentLayout;
    }

    public int GetPopUpsViewHeight() {
        return this.popUpsViewHeight;
    }

    public int GetPopUpsViewWidth() {
        return this.popUpsViewWidth;
    }

    public void HideComponent() {
        getPopUpsView().HideComponent();
    }

    public void OnControllerEvent(int i10, double d10) {
        this.popUpsView.OnControllerEvent(i10, d10);
    }

    public void OnDestroy() {
        PopUpsViewComponent popUpsViewComponent = this.popUpsView;
        if (popUpsViewComponent == null) {
            return;
        }
        if (this.activity == null) {
            Utils.LogDebug("[PopUpsManager][OnDestroy] PopUpsManager attempted a destroy on a null activity (possible double destroy?)", new Object[0]);
            return;
        }
        popUpsViewComponent.OnDestroy();
        ShowProgressDialogue("", false);
        this.popUpsView = null;
        this.parentLayout = null;
        this.activity = null;
    }

    public void OnDownloadState(int i10) {
        PopUpsBridgeClass.OnDownloadState(i10);
    }

    public void OnErrorMessage(int i10) {
        PopUpsBridgeClass.OnErrorMessage(i10);
    }

    public void OnPause() {
        this.popUpsView.OnPause();
    }

    public void OnResume() {
        this.popUpsView.OnResume();
    }

    public void OnViewState(int i10) {
        PopUpsBridgeClass.OnViewState(i10);
    }

    public void OpenBrowser(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Utils.LogDebug("[PopUpsManager][OpenBrowser] url: %s", str);
        try {
            this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            Utils.LogDebug("[PopUpsManager][OpenBrowser] failed", new Object[0]);
        }
    }

    public void SetBackgroundColor(int i10, int i11, int i12, int i13) {
        this.popUpsView.SetBackgroundColor(i10, i11, i12, i13);
    }

    public void SetComponentSize(int i10, int i11) {
        this.popUpsViewWidth = i10;
        this.popUpsViewHeight = i11;
    }

    public void SetParent(Activity activity, ViewGroup viewGroup) {
        if (activity == null || viewGroup == null) {
            OnErrorMessage(PopUpsError.E_UNDEFINED.getValue());
        } else {
            this.activity = activity;
            this.parentLayout = viewGroup;
        }
    }

    public PopUpsError ShowComponent(boolean z10, String str) {
        PopUpsError popUpsError = PopUpsError.E_UNDEFINED;
        if (getPopUpsView() != null) {
            Utils.LogDebug("[PopUpsManager][ShowComponent] calling getPopUpsView().ShowComponent()", new Object[0]);
            return getPopUpsView().ShowComponent(z10, str);
        }
        Utils.LogDebug("[PopUpsManager][ShowComponent] error: null == getPopUpsView()", new Object[0]);
        PopUpsError popUpsError2 = PopUpsError.E_FAILED_TO_CREATE_WEBVIEW;
        OnErrorMessage(popUpsError2.getValue());
        return popUpsError2;
    }

    public void ShowProgressDialogue(String str, boolean z10) {
        this.activity.runOnUiThread(new a(z10, str));
    }

    public PopUpsViewComponent getPopUpsView() {
        return this.popUpsView;
    }

    public int getPopUpsViewState() {
        return getPopUpsView() != null ? getPopUpsView().getPopUpsViewState() : ViewState.E_VS_UNDEFINED.getValue();
    }

    public boolean initPopUpsView() {
        this.popUpsView = new PopUpsViewComponent(this);
        return true;
    }

    public void onScreenSizeChanged() {
        PopUpsBridgeClass.nativeOnScreenSizeChanged();
    }

    public void setPopUpsViewPositionSettings(int i10, int i11, int i12, int i13) {
        if (this.popUpsView != null) {
            getPopUpsView().setPositionSettings(i10, i11, i12, i13);
        }
    }
}

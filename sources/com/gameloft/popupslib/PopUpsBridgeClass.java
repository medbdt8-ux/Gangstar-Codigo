package com.gameloft.popupslib;

import android.app.Activity;
import android.os.Looper;
import android.view.ViewGroup;
import com.gameloft.popupslib.PopUpsManager;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes5.dex */
public class PopUpsBridgeClass {
    static Activity sActivity;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PopUpsManager.GetInstance().OnDestroy();
            } catch (Exception unused) {
            }
        }
    }

    class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20456a;

        b(String str) {
            this.f20456a = str;
        }

        @Override // java.util.concurrent.Callable
        public PopUpsManager.PopUpsError call() throws Exception {
            Utils.LogDebug("PopUpsAndroid", "ShowPopUpsView FutureTask<PopUpsManager.PopUpsError> start");
            return PopUpsManager.GetInstance().ShowComponent(true, this.f20456a);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PopUpsManager.GetInstance().HideComponent();
            } catch (Exception unused) {
            }
        }
    }

    public static void CallJavascript(String str) {
        Utils.LogDebug("[PopUpsBridgeClass][CallJavascript] query: %s", str);
        PopUpsManager.GetInstance().CallJavascript(str);
    }

    public static void DestroyPopUps() {
        sActivity.runOnUiThread(new a());
    }

    public static void EvaluateJavascript(String str, long j10) {
        Utils.LogDebug("[PopUpsBridgeClass][EvaluateJavascript] query: %s", str);
        PopUpsManager.GetInstance().EvaluateJavascript(str, j10);
    }

    public static void HidePopUpsView() {
        Activity activity = sActivity;
        if (activity != null) {
            activity.runOnUiThread(new c());
        }
    }

    public static void InitBridgeLibrary(Activity activity, ViewGroup viewGroup) {
        Utils.LogDebug("[PopUpsBridgeClass][InitBridgeLibrary] start", new Object[0]);
        PopUpsManager.GetInstance().SetParent(activity, viewGroup);
        sActivity = activity;
        Utils.LogDebug("[PopUpsBridgeClass][InitBridgeLibrary] end", new Object[0]);
    }

    public static boolean InitPopUps() {
        Utils.LogDebug("[PopUpsBridgeClass][InitPopUps] start", new Object[0]);
        boolean zInitPopUpsView = PopUpsManager.GetInstance().initPopUpsView();
        Utils.LogDebug("[PopUpsBridgeClass][InitPopUps] end", new Object[0]);
        return zInitPopUpsView;
    }

    public static void OnAssetTracking(String str) {
        nativeOnAssetTracking(str);
    }

    public static void OnControllerEvent(int i10, double d10) {
        Utils.LogDebug("[PopUpsBridgeClass][OnControllerEvent] controllerEvent: %d value: %f", Integer.valueOf(i10), Double.valueOf(d10));
        PopUpsManager.GetInstance().OnControllerEvent(i10, d10);
    }

    public static void OnDownloadState(int i10) {
        nativeOnDownloadState(i10);
    }

    public static void OnErrorMessage(int i10) {
        nativeOnErrorMessage(i10);
    }

    public static void OnJavaScriptEvaluation(String str, long j10) {
        nativeOnJavaScriptEvaluation(str, j10);
    }

    public static void OnViewState(int i10) {
        nativeOnViewState(i10);
    }

    public static void OpenBrowser(String str) {
        Utils.LogInfo("[PopUpsBridgeClass][OpenBrowser] url: %s", str);
        PopUpsManager.GetInstance().OpenBrowser(str);
    }

    public static int PopUpsViewState() {
        return PopUpsManager.GetInstance().getPopUpsViewState();
    }

    public static void SetBackgroundColor(int i10, int i11, int i12, int i13) {
        PopUpsManager.GetInstance().SetBackgroundColor(i10, i11, i12, i13);
    }

    public static void SetPopUpsViewSize(int i10, int i11, int i12, int i13) {
        PopUpsManager.GetInstance().setPopUpsViewPositionSettings(i10, i11, i12, i13);
    }

    public static int ShowPopUpsView(String str) {
        PopUpsManager.PopUpsError popUpsErrorShowComponent;
        Utils.LogDebug("[PopUpsBridgeClass][ShowPopUpsView] start", new Object[0]);
        PopUpsManager.PopUpsError popUpsError = PopUpsManager.PopUpsError.E_UNDEFINED;
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                popUpsErrorShowComponent = PopUpsManager.GetInstance().ShowComponent(true, str);
            } else {
                FutureTask futureTask = new FutureTask(new b(str));
                sActivity.runOnUiThread(futureTask);
                popUpsErrorShowComponent = (PopUpsManager.PopUpsError) futureTask.get();
            }
            popUpsError = popUpsErrorShowComponent;
        } catch (Exception unused) {
            Utils.LogDebug("[PopUpsBridgeClass][ShowPopUpsView] throws Exception", new Object[0]);
        }
        return popUpsError.getValue();
    }

    static native void nativeOnAssetTracking(String str);

    static native void nativeOnDownloadState(int i10);

    static native void nativeOnErrorMessage(int i10);

    static native void nativeOnJavaScriptEvaluation(String str, long j10);

    static native void nativeOnScreenSizeChanged();

    static native void nativeOnViewState(int i10);

    public static void onScreenSizeChanged() {
        PopUpsManager.GetInstance().onScreenSizeChanged();
    }
}

package t1;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u1.b f82594a = new u1.b();

    public void HandleLaunchURL(String str) {
        AndroidUtils.HandleLaunchURL(str);
    }

    public void OnActivityResult(int i10, int i11, Intent intent) {
        this.f82594a.onActivityResult(i10, i11, intent);
    }

    public void OnPause() {
        AndroidUtils.onPreNativePause();
        this.f82594a.onPreNativePause();
        AndroidUtils.onPause();
        this.f82594a.onPostNativePause();
        AndroidUtils.onPostNativePause();
    }

    public void OnResume() {
        AndroidUtils.onPreNativeResume();
        this.f82594a.onPreNativeResume();
        AndroidUtils.onResume();
        this.f82594a.onPostNativeResume();
        AndroidUtils.onPostNativeResume();
    }

    public void StartDispatcher(Activity activity, ViewGroup viewGroup) {
        AndroidUtils.SetActivityRef(activity);
        this.f82594a.LoadPlugins(activity, viewGroup);
    }
}

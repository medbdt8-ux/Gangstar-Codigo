package u1;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    boolean onActivityResult(int i10, int i11, Intent intent);

    void onPluginStart(Activity activity, ViewGroup viewGroup);

    void onPostNativePause();

    void onPostNativeResume();

    void onPreNativePause();

    void onPreNativeResume();
}

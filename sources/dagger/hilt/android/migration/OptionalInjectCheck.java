package dagger.hilt.android.migration;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import coil.intercept.a;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class OptionalInjectCheck {
    private static boolean a(Object obj) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkArgument(false, "'%s' is not an optionally injected android entry point. Check that you have annotated the class with both @AndroidEntryPoint and @OptionalInject.", obj.getClass());
        a.a(obj);
        throw null;
    }

    public static boolean wasInjectedByHilt(@NonNull ComponentActivity componentActivity) {
        return a(componentActivity);
    }

    public static boolean wasInjectedByHilt(@NonNull BroadcastReceiver broadcastReceiver) {
        return a(broadcastReceiver);
    }

    public static boolean wasInjectedByHilt(@NonNull Fragment fragment) {
        return a(fragment);
    }

    public static boolean wasInjectedByHilt(@NonNull Service service) {
        return a(service);
    }

    public static boolean wasInjectedByHilt(@NonNull View view) {
        return a(view);
    }
}

package dagger.hilt.android.internal.managers;

import android.content.ComponentCallbacks2;
import android.content.Context;
import dagger.hilt.android.internal.Contexts;
import dagger.hilt.internal.Preconditions;
import q6.b;

/* JADX INFO: loaded from: classes8.dex */
public final class BroadcastReceiverComponentManager {
    public static Object generatedComponent(Context context) {
        ComponentCallbacks2 application = Contexts.getApplication(context.getApplicationContext());
        Preconditions.checkArgument(application instanceof b, "Hilt BroadcastReceiver must be attached to an @AndroidEntryPoint Application. Found: %s", application.getClass());
        return ((b) application).generatedComponent();
    }
}

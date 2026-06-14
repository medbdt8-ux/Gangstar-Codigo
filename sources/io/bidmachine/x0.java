package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f65073a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f65074b;

    class a implements OnSuccessListener {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        @UiThread
        public void onSuccess(AppSetIdInfo appSetIdInfo) {
            if (appSetIdInfo.getScope() == 2) {
                x0.this.f65074b = appSetIdInfo.getId();
            }
        }
    }

    x0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Context context) {
        AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new a());
    }

    @Nullable
    public String getIfv() {
        return this.f65074b;
    }

    public void updateIfv(@NonNull final Context context) {
        if (this.f65073a.compareAndSet(false, true)) {
            CommonBackgroundTaskManager.get().execute(new j7.a() { // from class: io.bidmachine.w0
                @Override // j7.a, ea.a
                public final void onRun() {
                    this.f65057a.c(context);
                }
            });
        }
    }
}

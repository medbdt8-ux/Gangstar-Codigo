package com.audiomob.sdk.utility;

import android.content.Context;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdClientCallback;
import com.audiomob.sdk.managers.exceptions.AudiomobNullPointerException;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobAdvertisingIdClient extends Thread {

    @NotNull
    private final List<IAdvertisingIdClientCallback> advertisingIdClientCallback;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private String audiomobException;

    @NotNull
    private final Context context;

    @NotNull
    private final String notFound;

    @NotNull
    private String unExpectedError;

    public AudiomobAdvertisingIdClient(@NotNull Context context, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.context = context;
        this.amDebug = amDebug;
        this.notFound = "NOT_FOUND";
        this.audiomobException = "Audiomob Exception Manager:";
        this.unExpectedError = "An unexpected error occurred:";
        this.advertisingIdClientCallback = new ArrayList();
    }

    private final String getIdThread(Context context) {
        try {
            String id2 = AdvertisingIdClient.getAdvertisingIdInfo(context).getId();
            return id2 == null ? this.notFound : id2;
        } catch (Exception unused) {
            return this.notFound;
        }
    }

    private final void notifyCallbacks(String str) {
        Iterator<T> it = this.advertisingIdClientCallback.iterator();
        while (it.hasNext()) {
            ((IAdvertisingIdClientCallback) it.next()).onAdvertisingIdRetrieve(str);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    notifyCallbacks(getIdThread(this.context));
                } catch (AudiomobNullPointerException e10) {
                    notifyCallbacks("");
                    this.amDebug.log(this.audiomobException + ' ' + e10.getMessage());
                }
            } catch (Exception e11) {
                notifyCallbacks("");
                this.amDebug.log(this.unExpectedError + ' ' + e11.getMessage());
            }
        } finally {
            interrupt();
        }
    }

    public final void subscribeAdvertisingIdClient(@NotNull IAdvertisingIdClientCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.advertisingIdClientCallback.add(observer);
    }
}

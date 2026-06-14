package io.odeeo.sdk.displaybanner.listener;

import io.odeeo.internal.a1.c;
import io.odeeo.sdk.displaybanner.listener.DisplayListenerStore;

/* JADX INFO: loaded from: classes10.dex */
public final class DisplayListenerStore_Base_Factory implements c<DisplayListenerStore.Base> {

    public static final class InstanceHolder {
        private static final DisplayListenerStore_Base_Factory INSTANCE = new DisplayListenerStore_Base_Factory();

        private InstanceHolder() {
        }
    }

    public static DisplayListenerStore_Base_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DisplayListenerStore.Base newInstance() {
        return new DisplayListenerStore.Base();
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public DisplayListenerStore.Base get() {
        return newInstance();
    }
}

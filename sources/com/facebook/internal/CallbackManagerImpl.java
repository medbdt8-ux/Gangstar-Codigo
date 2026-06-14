package com.facebook.internal;

import android.content.Intent;
import com.facebook.CallbackManager;
import com.facebook.FacebookSdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class CallbackManagerImpl implements CallbackManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Map<Integer, Callback> staticCallbacks = new HashMap();

    @NotNull
    private final Map<Integer, Callback> callbacks = new HashMap();

    public interface Callback {
        boolean onActivityResult(int i10, @Nullable Intent intent);
    }

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final synchronized Callback getStaticCallback(int i10) {
            return (Callback) CallbackManagerImpl.staticCallbacks.get(Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean runStaticCallback(int i10, int i11, Intent intent) {
            Callback staticCallback = getStaticCallback(i10);
            if (staticCallback == null) {
                return false;
            }
            return staticCallback.onActivityResult(i11, intent);
        }

        public final synchronized void registerStaticCallback(int i10, @NotNull Callback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (CallbackManagerImpl.staticCallbacks.containsKey(Integer.valueOf(i10))) {
                return;
            }
            CallbackManagerImpl.staticCallbacks.put(Integer.valueOf(i10), callback);
        }

        private Companion() {
        }
    }

    public enum RequestCodeOffset {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8),
        GamingFriendFinder(9),
        GamingGroupIntegration(10),
        Referral(11),
        GamingContextCreate(12),
        GamingContextSwitch(13),
        GamingContextChoose(14),
        TournamentShareDialog(15),
        TournamentJoinDialog(16);

        private final int offset;

        RequestCodeOffset(int i10) {
            this.offset = i10;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static RequestCodeOffset[] valuesCustom() {
            RequestCodeOffset[] requestCodeOffsetArrValuesCustom = values();
            return (RequestCodeOffset[]) Arrays.copyOf(requestCodeOffsetArrValuesCustom, requestCodeOffsetArrValuesCustom.length);
        }

        public final int toRequestCode() {
            return FacebookSdk.getCallbackRequestCodeOffset() + this.offset;
        }
    }

    public static final synchronized void registerStaticCallback(int i10, @NotNull Callback callback) {
        Companion.registerStaticCallback(i10, callback);
    }

    @Override // com.facebook.CallbackManager
    public boolean onActivityResult(int i10, int i11, @Nullable Intent intent) {
        Callback callback = this.callbacks.get(Integer.valueOf(i10));
        return callback == null ? Companion.runStaticCallback(i10, i11, intent) : callback.onActivityResult(i11, intent);
    }

    public final void registerCallback(int i10, @NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.put(Integer.valueOf(i10), callback);
    }

    public final void unregisterCallback(int i10) {
        this.callbacks.remove(Integer.valueOf(i10));
    }
}

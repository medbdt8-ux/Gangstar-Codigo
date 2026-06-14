package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface SessionDatastore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f30233a = Companion.f30234a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f30234a = new Companion();

        private Companion() {
        }

        @NotNull
        public final SessionDatastore getInstance() {
            Object obj = FirebaseKt.getApp(Firebase.f28461a).get(SessionDatastore.class);
            Intrinsics.checkNotNullExpressionValue(obj, "Firebase.app[SessionDatastore::class.java]");
            return (SessionDatastore) obj;
        }
    }

    @Nullable
    String getCurrentSessionId();

    void updateSessionId(@NotNull String str);
}

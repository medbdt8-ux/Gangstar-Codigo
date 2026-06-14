package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.sessions.settings.SettingsProvider;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalOverrideSettings implements SettingsProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Companion f30313b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f30314a;

    private static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public LocalOverrideSettings(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f30314a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    @Nullable
    public Double getSamplingRate() {
        if (this.f30314a.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(this.f30314a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    @Nullable
    public Boolean getSessionEnabled() {
        if (this.f30314a.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(this.f30314a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    @Nullable
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774, reason: not valid java name */
    public Duration mo4798getSessionRestartTimeoutFghU774() {
        if (this.f30314a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return Duration.m8696boximpl(DurationKt.toDuration(this.f30314a.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.f78321e));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public boolean isSettingsStale() {
        return SettingsProvider.DefaultImpls.isSettingsStale(this);
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    @Nullable
    public Object updateSettings(@NotNull c<? super m> cVar) {
        return SettingsProvider.DefaultImpls.updateSettings(this, cVar);
    }
}

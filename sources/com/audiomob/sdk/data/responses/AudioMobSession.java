package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioMobSession {

    @SerializedName("configuration")
    @NotNull
    private final SessionConfiguration configuration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f10349id;

    public AudioMobSession(@NotNull String id2, @NotNull SessionConfiguration configuration) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f10349id = id2;
        this.configuration = configuration;
    }

    public static /* synthetic */ AudioMobSession copy$default(AudioMobSession audioMobSession, String str, SessionConfiguration sessionConfiguration, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = audioMobSession.f10349id;
        }
        if ((i10 & 2) != 0) {
            sessionConfiguration = audioMobSession.configuration;
        }
        return audioMobSession.copy(str, sessionConfiguration);
    }

    @NotNull
    public final String component1() {
        return this.f10349id;
    }

    @NotNull
    public final SessionConfiguration component2() {
        return this.configuration;
    }

    @NotNull
    public final AudioMobSession copy(@NotNull String id2, @NotNull SessionConfiguration configuration) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new AudioMobSession(id2, configuration);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioMobSession)) {
            return false;
        }
        AudioMobSession audioMobSession = (AudioMobSession) obj;
        return Intrinsics.areEqual(this.f10349id, audioMobSession.f10349id) && Intrinsics.areEqual(this.configuration, audioMobSession.configuration);
    }

    @NotNull
    public final SessionConfiguration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final String getId() {
        return this.f10349id;
    }

    public int hashCode() {
        return (this.f10349id.hashCode() * 31) + this.configuration.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudioMobSession(id=" + this.f10349id + ", configuration=" + this.configuration + ')';
    }
}

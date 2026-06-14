package com.google.firebase.sessions;

import com.google.firebase.encoders.annotations.Encodable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Encodable
public final class SessionEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventType f30254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionInfo f30255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ApplicationInfo f30256c;

    public SessionEvent(@NotNull EventType eventType, @NotNull SessionInfo sessionData, @NotNull ApplicationInfo applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f30254a = eventType;
        this.f30255b = sessionData;
        this.f30256c = applicationInfo;
    }

    public static /* synthetic */ SessionEvent copy$default(SessionEvent sessionEvent, EventType eventType, SessionInfo sessionInfo, ApplicationInfo applicationInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eventType = sessionEvent.f30254a;
        }
        if ((i10 & 2) != 0) {
            sessionInfo = sessionEvent.f30255b;
        }
        if ((i10 & 4) != 0) {
            applicationInfo = sessionEvent.f30256c;
        }
        return sessionEvent.copy(eventType, sessionInfo, applicationInfo);
    }

    @NotNull
    public final EventType component1() {
        return this.f30254a;
    }

    @NotNull
    public final SessionInfo component2() {
        return this.f30255b;
    }

    @NotNull
    public final ApplicationInfo component3() {
        return this.f30256c;
    }

    @NotNull
    public final SessionEvent copy(@NotNull EventType eventType, @NotNull SessionInfo sessionData, @NotNull ApplicationInfo applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        return new SessionEvent(eventType, sessionData, applicationInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionEvent)) {
            return false;
        }
        SessionEvent sessionEvent = (SessionEvent) obj;
        return this.f30254a == sessionEvent.f30254a && Intrinsics.areEqual(this.f30255b, sessionEvent.f30255b) && Intrinsics.areEqual(this.f30256c, sessionEvent.f30256c);
    }

    @NotNull
    public final ApplicationInfo getApplicationInfo() {
        return this.f30256c;
    }

    @NotNull
    public final EventType getEventType() {
        return this.f30254a;
    }

    @NotNull
    public final SessionInfo getSessionData() {
        return this.f30255b;
    }

    public int hashCode() {
        return (((this.f30254a.hashCode() * 31) + this.f30255b.hashCode()) * 31) + this.f30256c.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionEvent(eventType=" + this.f30254a + ", sessionData=" + this.f30255b + ", applicationInfo=" + this.f30256c + ')';
    }
}

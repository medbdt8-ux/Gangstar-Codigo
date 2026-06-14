package com.google.firebase.sessions;

import android.util.Log;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.firebase.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class EventGDTLogger implements EventGDTLoggerInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f30207b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f30208a;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public EventGDTLogger(@NotNull Provider<y1.c> transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f30208a = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] b(SessionEvent sessionEvent) {
        String strEncode = SessionEvents.f30257a.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(sessionEvent);
        Intrinsics.checkNotNullExpressionValue(strEncode, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        Log.d("EventGDTLogger", "Session Event Type: " + sessionEvent.getEventType().name());
        byte[] bytes = strEncode.getBytes(kotlin.text.c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.EventGDTLoggerInterface
    public void log(@NotNull SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((y1.c) this.f30208a.get()).getTransport("FIREBASE_APPQUALITY_SESSION", SessionEvent.class, Encoding.of("json"), new y1.a() { // from class: com.google.firebase.sessions.a
            @Override // y1.a
            public final Object apply(Object obj) {
                return this.f30303a.b((SessionEvent) obj);
            }
        }).send(Event.ofData(sessionEvent));
    }
}

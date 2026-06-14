package com.google.firebase.sessions;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.google.firebase.sessions.SessionGenerator;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionLifecycleService extends Service {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f30290e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HandlerThread f30291a = new HandlerThread("FirebaseSessions_HandlerThread");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MessageHandler f30292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Messenger f30293c;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public static final class MessageHandler extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f30294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f30295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f30296c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageHandler(@NotNull Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f30296c = new ArrayList();
        }

        private final void a() {
            Log.d("SessionLifecycleService", "Broadcasting new session");
            SessionFirelogPublisher.f30259a.getInstance().logSession(SessionGenerator.f30268f.getInstance().getCurrentSession());
            for (Messenger it : new ArrayList(this.f30296c)) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                f(it);
            }
        }

        private final void b(Message message) {
            Log.d("SessionLifecycleService", "Activity backgrounding at " + message.getWhen());
            this.f30295b = message.getWhen();
        }

        private final void c(Message message) {
            this.f30296c.add(message.replyTo);
            Messenger messenger = message.replyTo;
            Intrinsics.checkNotNullExpressionValue(messenger, "msg.replyTo");
            f(messenger);
            Log.d("SessionLifecycleService", "Client " + message.replyTo + " bound at " + message.getWhen() + ". Clients: " + this.f30296c.size());
        }

        private final void d(Message message) {
            Log.d("SessionLifecycleService", "Activity foregrounding at " + message.getWhen() + '.');
            if (!this.f30294a) {
                Log.d("SessionLifecycleService", "Cold start detected.");
                this.f30294a = true;
                g();
            } else if (e(message.getWhen())) {
                Log.d("SessionLifecycleService", "Session too long in background. Creating new session.");
                g();
            }
            this.f30295b = message.getWhen();
        }

        private final boolean e(long j10) {
            return j10 - this.f30295b > Duration.m8709getInWholeMillisecondsimpl(SessionsSettings.f30331c.getInstance().m4799getSessionRestartTimeoutUwyO8pc());
        }

        private final void f(Messenger messenger) {
            if (this.f30294a) {
                h(messenger, SessionGenerator.f30268f.getInstance().getCurrentSession().getSessionId());
                return;
            }
            String currentSessionId = SessionDatastore.f30233a.getInstance().getCurrentSessionId();
            Log.d("SessionLifecycleService", "App has not yet foregrounded. Using previously stored session.");
            if (currentSessionId != null) {
                h(messenger, currentSessionId);
            }
        }

        private final void g() {
            SessionGenerator.Companion companion = SessionGenerator.f30268f;
            companion.getInstance().generateNewSession();
            Log.d("SessionLifecycleService", "Generated new session.");
            a();
            SessionDatastore.f30233a.getInstance().updateSessionId(companion.getInstance().getCurrentSession().getSessionId());
        }

        private final void h(Messenger messenger, String str) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message messageObtain = Message.obtain(null, 3, 0, 0);
                messageObtain.setData(bundle);
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
                Log.d("SessionLifecycleService", "Removing dead client from list: " + messenger);
                this.f30296c.remove(messenger);
            } catch (Exception e10) {
                Log.w("SessionLifecycleService", "Unable to push new session to " + messenger + '.', e10);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.f30295b > msg.getWhen()) {
                Log.d("SessionLifecycleService", "Ignoring old message from " + msg.getWhen() + " which is older than " + this.f30295b + '.');
                return;
            }
            int i10 = msg.what;
            if (i10 == 1) {
                d(msg);
                return;
            }
            if (i10 == 2) {
                b(msg);
                return;
            }
            if (i10 == 4) {
                c(msg);
                return;
            }
            Log.w("SessionLifecycleService", "Received unexpected event from the SessionLifecycleClient: " + msg);
            super.handleMessage(msg);
        }
    }

    private final Messenger a(Intent intent) {
        return Build.VERSION.SDK_INT >= 33 ? (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class) : (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
    }

    @NotNull
    public final HandlerThread getHandlerThread$com_google_firebase_firebase_sessions() {
        return this.f30291a;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        if (intent == null) {
            Log.d("SessionLifecycleService", "Service bound with null intent. Ignoring.");
            return null;
        }
        Log.d("SessionLifecycleService", "Service bound to new client on process " + intent.getAction());
        Messenger messengerA = a(intent);
        if (messengerA != null) {
            Message messageObtain = Message.obtain(null, 4, 0, 0);
            messageObtain.replyTo = messengerA;
            MessageHandler messageHandler = this.f30292b;
            if (messageHandler != null) {
                messageHandler.sendMessage(messageObtain);
            }
        }
        Messenger messenger = this.f30293c;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f30291a.start();
        Looper looper = this.f30291a.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.looper");
        this.f30292b = new MessageHandler(looper);
        this.f30293c = new Messenger(this.f30292b);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f30291a.quit();
    }
}

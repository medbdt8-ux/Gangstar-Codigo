package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Store f29883n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static ScheduledExecutorService f29885p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseApp f29886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseInstanceIdInternal f29887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f29888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GmsRpc f29889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RequestDeduplicator f29890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AutoInit f29891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f29892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f29893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Task f29894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Metadata f29895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f29897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f29882m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static Provider f29884o = new Provider() { // from class: com.google.firebase.messaging.n
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return FirebaseMessaging.L();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class AutoInit {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Subscriber f29898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f29899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EventHandler f29900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f29901d;

        AutoInit(Subscriber subscriber) {
            this.f29898a = subscriber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Event event) {
            if (c()) {
                FirebaseMessaging.this.R();
            }
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context applicationContext = FirebaseMessaging.this.f29886a.getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = applicationContext.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f29899b) {
                    return;
                }
                Boolean boolE = e();
                this.f29901d = boolE;
                if (boolE == null) {
                    EventHandler eventHandler = new EventHandler() { // from class: com.google.firebase.messaging.x
                        @Override // com.google.firebase.events.EventHandler
                        public final void handle(Event event) {
                            this.f30118a.d(event);
                        }
                    };
                    this.f29900c = eventHandler;
                    this.f29898a.subscribe(DataCollectionDefaultChange.class, eventHandler);
                }
                this.f29899b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f29901d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f29886a.isDataCollectionDefaultEnabled();
        }

        synchronized void f(boolean z10) {
            try {
                b();
                EventHandler eventHandler = this.f29900c;
                if (eventHandler != null) {
                    this.f29898a.unsubscribe(DataCollectionDefaultChange.class, eventHandler);
                    this.f29900c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.f29886a.getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z10);
                editorEdit.apply();
                if (z10) {
                    FirebaseMessaging.this.R();
                }
                this.f29901d = Boolean.valueOf(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider3, Subscriber subscriber) {
        this(firebaseApp, firebaseInstanceIdInternal, provider, provider2, firebaseInstallationsApi, provider3, subscriber, new Metadata(firebaseApp.getApplicationContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task A(String str, Store.Token token, String str2) {
        t(this.f29888c).saveToken(u(), str, str2, this.f29895j.a());
        if (token == null || !str2.equals(token.f29967a)) {
            G(str2);
        }
        return Tasks.forResult(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task B(final String str, final Store.Token token) {
        return this.f29889d.g().onSuccessTask(this.f29893h, new SuccessContinuation() { // from class: com.google.firebase.messaging.l
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f30046a.A(str, token, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(TaskCompletionSource taskCompletionSource) {
        try {
            this.f29887b.deleteToken(Metadata.c(this.f29886a), "FCM");
            taskCompletionSource.setResult(null);
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(TaskCompletionSource taskCompletionSource) {
        try {
            Tasks.await(this.f29889d.c());
            t(this.f29888c).deleteToken(u(), Metadata.c(this.f29886a));
            taskCompletionSource.setResult(null);
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(q());
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(CloudMessage cloudMessage) {
        if (cloudMessage != null) {
            MessagingAnalytics.logNotificationReceived(cloudMessage.getIntent());
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        if (isAutoInitEnabled()) {
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(TopicsSubscriber topicsSubscriber) {
        if (isAutoInitEnabled()) {
            topicsSubscriber.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Void r32) {
        ProxyNotificationPreferences.g(this.f29888c, this.f29889d, P());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y1.c L() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task M(String str, TopicsSubscriber topicsSubscriber) {
        return topicsSubscriber.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task N(String str, TopicsSubscriber topicsSubscriber) {
        return topicsSubscriber.u(str);
    }

    private boolean P() {
        ProxyNotificationInitializer.c(this.f29888c);
        if (!ProxyNotificationInitializer.d(this.f29888c)) {
            return false;
        }
        if (this.f29886a.get(AnalyticsConnector.class) != null) {
            return true;
        }
        return MessagingAnalytics.a() && f29884o != null;
    }

    private synchronized void Q() {
        if (!this.f29896k) {
            S(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f29887b;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.getToken();
        } else if (T(v())) {
            Q();
        }
    }

    @NonNull
    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @Nullable
    public static y1.c getTransportFactory() {
        return (y1.c) f29884o.get();
    }

    private static synchronized Store t(Context context) {
        try {
            if (f29883n == null) {
                f29883n = new Store(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f29883n;
    }

    private String u() {
        return FirebaseApp.DEFAULT_APP_NAME.equals(this.f29886a.getName()) ? "" : this.f29886a.getPersistenceKey();
    }

    private void w() {
        this.f29889d.f().addOnSuccessListener(this.f29892g, new OnSuccessListener() { // from class: com.google.firebase.messaging.m
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f30050a.F((CloudMessage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void J() {
        ProxyNotificationInitializer.c(this.f29888c);
        ProxyNotificationPreferences.g(this.f29888c, this.f29889d, P());
        if (P()) {
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void G(String str) {
        if (FirebaseApp.DEFAULT_APP_NAME.equals(this.f29886a.getName())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f29886a.getName());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new FcmBroadcastProcessor(this.f29888c).process(intent);
        }
    }

    synchronized void O(boolean z10) {
        this.f29896k = z10;
    }

    synchronized void S(long j10) {
        r(new SyncTask(this, Math.min(Math.max(30L, 2 * j10), f29882m)), j10);
        this.f29896k = true;
    }

    boolean T(Store.Token token) {
        return token == null || token.b(this.f29895j.a());
    }

    @NonNull
    public Task<Void> deleteToken() {
        if (this.f29887b != null) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f29892g.execute(new Runnable() { // from class: com.google.firebase.messaging.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30107a.C(taskCompletionSource);
                }
            });
            return taskCompletionSource.getTask();
        }
        if (v() == null) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        FcmExecutors.e().execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f30114a.D(taskCompletionSource2);
            }
        });
        return taskCompletionSource2.getTask();
    }

    @NonNull
    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return MessagingAnalytics.a();
    }

    @NonNull
    public Task<String> getToken() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f29887b;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.getTokenTask();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f29892g.execute(new Runnable() { // from class: com.google.firebase.messaging.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f30053a.E(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public boolean isAutoInitEnabled() {
        return this.f29891f.c();
    }

    public boolean isNotificationDelegationEnabled() {
        return ProxyNotificationInitializer.d(this.f29888c);
    }

    String q() throws IOException {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f29887b;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) Tasks.await(firebaseInstanceIdInternal.getTokenTask());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final Store.Token tokenV = v();
        if (!T(tokenV)) {
            return tokenV.f29967a;
        }
        final String strC = Metadata.c(this.f29886a);
        try {
            return (String) Tasks.await(this.f29890e.b(strC, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.s
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final Task start() {
                    return this.f30104a.B(strC, tokenV);
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    void r(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f29885p == null) {
                    f29885p = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                f29885p.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context s() {
        return this.f29888c;
    }

    @Deprecated
    public void send(@NonNull RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.getTo())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(MBridgeConstans.DYNAMIC_VIEW_WX_APP, PendingIntent.getBroadcast(this.f29888c, 0, intent2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL));
        intent.setPackage("com.google.android.gms");
        remoteMessage.d(intent);
        this.f29888c.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z10) {
        this.f29891f.f(z10);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z10) {
        MessagingAnalytics.x(z10);
        ProxyNotificationPreferences.g(this.f29888c, this.f29889d, P());
    }

    @NonNull
    public Task<Void> setNotificationDelegationEnabled(boolean z10) {
        return ProxyNotificationInitializer.f(this.f29892g, this.f29888c, z10).addOnSuccessListener(new androidx.media3.exoplayer.offline.a(), new OnSuccessListener() { // from class: com.google.firebase.messaging.o
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f30052a.K((Void) obj);
            }
        });
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task<Void> subscribeToTopic(@NonNull final String str) {
        return this.f29894i.onSuccessTask(new SuccessContinuation() { // from class: com.google.firebase.messaging.i
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return FirebaseMessaging.M(str, (TopicsSubscriber) obj);
            }
        });
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public Task<Void> unsubscribeFromTopic(@NonNull final String str) {
        return this.f29894i.onSuccessTask(new SuccessContinuation() { // from class: com.google.firebase.messaging.q
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return FirebaseMessaging.N(str, (TopicsSubscriber) obj);
            }
        });
    }

    Store.Token v() {
        return t(this.f29888c).getToken(u(), Metadata.c(this.f29886a));
    }

    boolean z() {
        return this.f29895j.g();
    }

    @NonNull
    @Keep
    static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) firebaseApp.get(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider3, Subscriber subscriber, Metadata metadata) {
        this(firebaseApp, firebaseInstanceIdInternal, provider3, subscriber, metadata, new GmsRpc(firebaseApp, metadata, provider, provider2, firebaseInstallationsApi), FcmExecutors.f(), FcmExecutors.c(), FcmExecutors.b());
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Subscriber subscriber, Metadata metadata, GmsRpc gmsRpc, Executor executor, Executor executor2, Executor executor3) {
        this.f29896k = false;
        f29884o = provider;
        this.f29886a = firebaseApp;
        this.f29887b = firebaseInstanceIdInternal;
        this.f29891f = new AutoInit(subscriber);
        Context applicationContext = firebaseApp.getApplicationContext();
        this.f29888c = applicationContext;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.f29897l = fcmLifecycleCallbacks;
        this.f29895j = metadata;
        this.f29889d = gmsRpc;
        this.f29890e = new RequestDeduplicator(executor);
        this.f29892g = executor2;
        this.f29893h = executor3;
        Context applicationContext2 = firebaseApp.getApplicationContext();
        if (applicationContext2 instanceof Application) {
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Log.w("FirebaseMessaging", "Context " + applicationContext2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.addNewTokenListener(new FirebaseInstanceIdInternal.NewTokenListener() { // from class: com.google.firebase.messaging.v
                @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
                public final void onNewToken(String str) {
                    this.f30116a.G(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f30117a.H();
            }
        });
        Task taskF = TopicsSubscriber.f(this, metadata, gmsRpc, applicationContext, FcmExecutors.g());
        this.f29894i = taskF;
        taskF.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.j
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f30042a.I((TopicsSubscriber) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f30044a.J();
            }
        });
    }
}

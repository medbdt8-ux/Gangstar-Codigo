package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f29711m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f29712n = new ThreadFactory() { // from class: com.google.firebase.installations.FirebaseInstallations.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f29725a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f29725a.getAndIncrement())));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseApp f29713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseInstallationServiceClient f29714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PersistedInstallation f29715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Utils f29716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f29717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RandomFidGenerator f29718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f29719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f29720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f29721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f29722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f29723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f29724l;

    /* JADX INFO: renamed from: com.google.firebase.installations.FirebaseInstallations$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f29728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f29729b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f29729b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29729b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29729b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f29728a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29728a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    FirebaseInstallations(final FirebaseApp firebaseApp, Provider provider, ExecutorService executorService, Executor executor) {
        this(executorService, executor, firebaseApp, new FirebaseInstallationServiceClient(firebaseApp.getApplicationContext(), provider), new PersistedInstallation(firebaseApp), Utils.getInstance(), new Lazy(new Provider() { // from class: com.google.firebase.installations.a
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return FirebaseInstallations.y(firebaseApp);
            }
        }), new RandomFidGenerator());
    }

    private String A(PersistedInstallationEntry persistedInstallationEntry) {
        if ((!this.f29713a.getName().equals("CHIME_ANDROID_SDK") && !this.f29713a.isDefaultApp()) || !persistedInstallationEntry.shouldAttemptMigration()) {
            return this.f29718f.createRandomFid();
        }
        String iid = q().readIid();
        return TextUtils.isEmpty(iid) ? this.f29718f.createRandomFid() : iid;
    }

    private PersistedInstallationEntry B(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        InstallationResponse installationResponseCreateFirebaseInstallation = this.f29714b.createFirebaseInstallation(n(), persistedInstallationEntry.getFirebaseInstallationId(), t(), o(), (persistedInstallationEntry.getFirebaseInstallationId() == null || persistedInstallationEntry.getFirebaseInstallationId().length() != 11) ? null : q().readToken());
        int i10 = AnonymousClass3.f29728a[installationResponseCreateFirebaseInstallation.getResponseCode().ordinal()];
        if (i10 == 1) {
            return persistedInstallationEntry.withRegisteredFid(installationResponseCreateFirebaseInstallation.getFid(), installationResponseCreateFirebaseInstallation.getRefreshToken(), this.f29716d.currentTimeInSecs(), installationResponseCreateFirebaseInstallation.getAuthToken().getToken(), installationResponseCreateFirebaseInstallation.getAuthToken().getTokenExpirationTimestamp());
        }
        if (i10 == 2) {
            return persistedInstallationEntry.withFisError("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    private void C(Exception exc) {
        synchronized (this.f29719g) {
            try {
                Iterator it = this.f29724l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).onException(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void D(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (this.f29719g) {
            try {
                Iterator it = this.f29724l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).onStateReached(persistedInstallationEntry)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void E(String str) {
        this.f29722j = str;
    }

    private synchronized void F(PersistedInstallationEntry persistedInstallationEntry, PersistedInstallationEntry persistedInstallationEntry2) {
        if (this.f29723k.size() != 0 && !TextUtils.equals(persistedInstallationEntry.getFirebaseInstallationId(), persistedInstallationEntry2.getFirebaseInstallationId())) {
            Iterator it = this.f29723k.iterator();
            while (it.hasNext()) {
                ((FidListener) it.next()).onFidChanged(persistedInstallationEntry2.getFirebaseInstallationId());
            }
        }
    }

    private Task g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i(new GetAuthTokenListener(this.f29716d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @NonNull
    public static FirebaseInstallations getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    private Task h() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        i(new GetIdListener(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private void i(StateListener stateListener) {
        synchronized (this.f29719g) {
            this.f29724l.add(stateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void j() throws FirebaseInstallationsException {
        E(null);
        PersistedInstallationEntry persistedInstallationEntryR = r();
        if (persistedInstallationEntryR.isRegistered()) {
            this.f29714b.deleteFirebaseInstallation(n(), persistedInstallationEntryR.getFirebaseInstallationId(), t(), persistedInstallationEntryR.getRefreshToken());
        }
        u(persistedInstallationEntryR.withNoGeneratedFid());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void v(boolean z10) {
        PersistedInstallationEntry persistedInstallationEntryB;
        PersistedInstallationEntry persistedInstallationEntryR = r();
        try {
            if (persistedInstallationEntryR.isErrored() || persistedInstallationEntryR.isUnregistered()) {
                persistedInstallationEntryB = B(persistedInstallationEntryR);
            } else {
                if (!z10 && !this.f29716d.isAuthTokenExpired(persistedInstallationEntryR)) {
                    return;
                }
                persistedInstallationEntryB = m(persistedInstallationEntryR);
            }
            u(persistedInstallationEntryB);
            F(persistedInstallationEntryR, persistedInstallationEntryB);
            if (persistedInstallationEntryB.isRegistered()) {
                E(persistedInstallationEntryB.getFirebaseInstallationId());
            }
            if (persistedInstallationEntryB.isErrored()) {
                C(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (persistedInstallationEntryB.isNotGenerated()) {
                C(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                D(persistedInstallationEntryB);
            }
        } catch (FirebaseInstallationsException e10) {
            C(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void x(final boolean z10) {
        PersistedInstallationEntry persistedInstallationEntryS = s();
        if (z10) {
            persistedInstallationEntryS = persistedInstallationEntryS.withClearedAuthToken();
        }
        D(persistedInstallationEntryS);
        this.f29721i.execute(new Runnable() { // from class: com.google.firebase.installations.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f29748a.v(z10);
            }
        });
    }

    private PersistedInstallationEntry m(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        TokenResult tokenResultGenerateAuthToken = this.f29714b.generateAuthToken(n(), persistedInstallationEntry.getFirebaseInstallationId(), t(), persistedInstallationEntry.getRefreshToken());
        int i10 = AnonymousClass3.f29729b[tokenResultGenerateAuthToken.getResponseCode().ordinal()];
        if (i10 == 1) {
            return persistedInstallationEntry.withAuthToken(tokenResultGenerateAuthToken.getToken(), tokenResultGenerateAuthToken.getTokenExpirationTimestamp(), this.f29716d.currentTimeInSecs());
        }
        if (i10 == 2) {
            return persistedInstallationEntry.withFisError("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        E(null);
        return persistedInstallationEntry.withNoGeneratedFid();
    }

    private synchronized String p() {
        return this.f29722j;
    }

    private IidStore q() {
        return (IidStore) this.f29717e.get();
    }

    /* JADX WARN: Finally extract failed */
    private PersistedInstallationEntry r() {
        PersistedInstallationEntry persistedInstallationEntryValue;
        synchronized (f29711m) {
            try {
                CrossProcessLock crossProcessLockA = CrossProcessLock.a(this.f29713a.getApplicationContext(), "generatefid.lock");
                try {
                    persistedInstallationEntryValue = this.f29715c.readPersistedInstallationEntryValue();
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryValue;
    }

    /* JADX WARN: Finally extract failed */
    private PersistedInstallationEntry s() {
        PersistedInstallationEntry persistedInstallationEntryValue;
        synchronized (f29711m) {
            try {
                CrossProcessLock crossProcessLockA = CrossProcessLock.a(this.f29713a.getApplicationContext(), "generatefid.lock");
                try {
                    persistedInstallationEntryValue = this.f29715c.readPersistedInstallationEntryValue();
                    if (persistedInstallationEntryValue.isNotGenerated()) {
                        persistedInstallationEntryValue = this.f29715c.insertOrUpdatePersistedInstallationEntry(persistedInstallationEntryValue.withUnregisteredFid(A(persistedInstallationEntryValue)));
                    }
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryValue;
    }

    /* JADX WARN: Finally extract failed */
    private void u(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (f29711m) {
            try {
                CrossProcessLock crossProcessLockA = CrossProcessLock.a(this.f29713a.getApplicationContext(), "generatefid.lock");
                try {
                    this.f29715c.insertOrUpdatePersistedInstallationEntry(persistedInstallationEntry);
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                } catch (Throwable th) {
                    if (crossProcessLockA != null) {
                        crossProcessLockA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        x(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IidStore y(FirebaseApp firebaseApp) {
        return new IidStore(firebaseApp);
    }

    private void z() {
        Preconditions.checkNotEmpty(o(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(n(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.b(o()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Utils.a(n()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<Void> delete() {
        return Tasks.call(this.f29720h, new Callable() { // from class: com.google.firebase.installations.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f29745a.j();
            }
        });
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<String> getId() {
        z();
        String strP = p();
        if (strP != null) {
            return Tasks.forResult(strP);
        }
        Task<String> taskH = h();
        this.f29720h.execute(new Runnable() { // from class: com.google.firebase.installations.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f29744a.w();
            }
        });
        return taskH;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<InstallationTokenResult> getToken(final boolean z10) {
        z();
        Task<InstallationTokenResult> taskG = g();
        this.f29720h.execute(new Runnable() { // from class: com.google.firebase.installations.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f29746a.x(z10);
            }
        });
        return taskG;
    }

    String n() {
        return this.f29713a.getOptions().getApiKey();
    }

    String o() {
        return this.f29713a.getOptions().getApplicationId();
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public synchronized FidListenerHandle registerFidListener(@NonNull final FidListener fidListener) {
        this.f29723k.add(fidListener);
        return new FidListenerHandle() { // from class: com.google.firebase.installations.FirebaseInstallations.2
            @Override // com.google.firebase.installations.internal.FidListenerHandle
            public void unregister() {
                synchronized (FirebaseInstallations.this) {
                    FirebaseInstallations.this.f29723k.remove(fidListener);
                }
            }
        };
    }

    String t() {
        return this.f29713a.getOptions().getProjectId();
    }

    @NonNull
    public static FirebaseInstallations getInstance(@NonNull FirebaseApp firebaseApp) {
        Preconditions.checkArgument(firebaseApp != null, "Null is not a valid value of FirebaseApp.");
        return (FirebaseInstallations) firebaseApp.get(FirebaseInstallationsApi.class);
    }

    FirebaseInstallations(ExecutorService executorService, Executor executor, FirebaseApp firebaseApp, FirebaseInstallationServiceClient firebaseInstallationServiceClient, PersistedInstallation persistedInstallation, Utils utils, Lazy lazy, RandomFidGenerator randomFidGenerator) {
        this.f29719g = new Object();
        this.f29723k = new HashSet();
        this.f29724l = new ArrayList();
        this.f29713a = firebaseApp;
        this.f29714b = firebaseInstallationServiceClient;
        this.f29715c = persistedInstallation;
        this.f29716d = utils;
        this.f29717e = lazy;
        this.f29718f = randomFidGenerator;
        this.f29720h = executorService;
        this.f29721i = executor;
    }
}

package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class UserMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MetaDataStore f29011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CrashlyticsWorkers f29012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SerializeableKeysMap f29014d = new SerializeableKeysMap(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SerializeableKeysMap f29015e = new SerializeableKeysMap(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RolloutAssignmentList f29016f = new RolloutAssignmentList(128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicMarkableReference f29017g = new AtomicMarkableReference(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    class SerializeableKeysMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference f29018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference f29019b = new AtomicReference(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f29020c;

        public SerializeableKeysMap(boolean z10) {
            this.f29020c = z10;
            this.f29018a = new AtomicMarkableReference(new KeysMap(64, z10 ? 8192 : 1024), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() throws Throwable {
            this.f29019b.set(null);
            d();
        }

        private void c() {
            Runnable runnable = new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.d
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f29029a.b();
                }
            };
            if (androidx.compose.animation.core.a.a(this.f29019b, null, runnable)) {
                UserMetadata.this.f29012b.f28946b.submit(runnable);
            }
        }

        private void d() throws Throwable {
            Map<String, String> keys;
            synchronized (this) {
                try {
                    if (this.f29018a.isMarked()) {
                        keys = ((KeysMap) this.f29018a.getReference()).getKeys();
                        AtomicMarkableReference atomicMarkableReference = this.f29018a;
                        atomicMarkableReference.set((KeysMap) atomicMarkableReference.getReference(), false);
                    } else {
                        keys = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (keys != null) {
                UserMetadata.this.f29011a.writeKeyData(UserMetadata.this.f29013c, keys, this.f29020c);
            }
        }

        public Map<String, String> getKeys() {
            return ((KeysMap) this.f29018a.getReference()).getKeys();
        }

        public boolean setKey(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((KeysMap) this.f29018a.getReference()).setKey(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f29018a;
                    atomicMarkableReference.set((KeysMap) atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void setKeys(Map<String, String> map) {
            synchronized (this) {
                ((KeysMap) this.f29018a.getReference()).setKeys(map);
                AtomicMarkableReference atomicMarkableReference = this.f29018a;
                atomicMarkableReference.set((KeysMap) atomicMarkableReference.getReference(), true);
            }
            c();
        }
    }

    public UserMetadata(String str, FileStore fileStore, CrashlyticsWorkers crashlyticsWorkers) {
        this.f29013c = str;
        this.f29011a = new MetaDataStore(fileStore);
        this.f29012b = crashlyticsWorkers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, Map map, List list) throws Throwable {
        if (getUserId() != null) {
            this.f29011a.writeUserData(str, getUserId());
        }
        if (!map.isEmpty()) {
            this.f29011a.writeKeyData(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        this.f29011a.writeRolloutState(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(List list) throws Throwable {
        this.f29011a.writeRolloutState(this.f29013c, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() throws Throwable {
        boolean z10;
        String userId;
        synchronized (this.f29017g) {
            try {
                z10 = false;
                if (this.f29017g.isMarked()) {
                    userId = getUserId();
                    this.f29017g.set(userId, false);
                    z10 = true;
                } else {
                    userId = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f29011a.writeUserData(this.f29013c, userId);
        }
    }

    public static UserMetadata loadFromExistingSession(String str, FileStore fileStore, CrashlyticsWorkers crashlyticsWorkers) {
        MetaDataStore metaDataStore = new MetaDataStore(fileStore);
        UserMetadata userMetadata = new UserMetadata(str, fileStore, crashlyticsWorkers);
        ((KeysMap) userMetadata.f29014d.f29018a.getReference()).setKeys(metaDataStore.e(str, false));
        ((KeysMap) userMetadata.f29015e.f29018a.getReference()).setKeys(metaDataStore.e(str, true));
        userMetadata.f29017g.set(metaDataStore.readUserId(str), false);
        userMetadata.f29016f.updateRolloutAssignmentList(metaDataStore.readRolloutsState(str));
        return userMetadata;
    }

    @Nullable
    public static String readUserId(String str, FileStore fileStore) {
        return new MetaDataStore(fileStore).readUserId(str);
    }

    public Map<String, String> getCustomKeys() {
        return this.f29014d.getKeys();
    }

    public Map<String, String> getInternalKeys() {
        return this.f29015e.getKeys();
    }

    public List<CrashlyticsReport.Session.Event.RolloutAssignment> getRolloutsState() {
        return this.f29016f.getReportRolloutsState();
    }

    @Nullable
    public String getUserId() {
        return (String) this.f29017g.getReference();
    }

    public boolean setCustomKey(String str, String str2) {
        return this.f29014d.setKey(str, str2);
    }

    public void setCustomKeys(Map<String, String> map) {
        this.f29014d.setKeys(map);
    }

    public boolean setInternalKey(String str, String str2) {
        return this.f29015e.setKey(str, str2);
    }

    public void setNewSession(final String str) {
        synchronized (this.f29013c) {
            this.f29013c = str;
            final Map<String, String> keys = this.f29014d.getKeys();
            final List<RolloutAssignment> rolloutAssignmentList = this.f29016f.getRolloutAssignmentList();
            this.f29012b.f28946b.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.b
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f29024a.g(str, keys, rolloutAssignmentList);
                }
            });
        }
    }

    public void setUserId(String str) {
        String strSanitizeString = KeysMap.sanitizeString(str, 1024);
        synchronized (this.f29017g) {
            try {
                if (CommonUtils.nullSafeEquals(strSanitizeString, (String) this.f29017g.getReference())) {
                    return;
                }
                this.f29017g.set(strSanitizeString, true);
                this.f29012b.f28946b.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.c
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f29028a.i();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean updateRolloutsState(List<RolloutAssignment> list) {
        synchronized (this.f29016f) {
            try {
                if (!this.f29016f.updateRolloutAssignmentList(list)) {
                    return false;
                }
                final List<RolloutAssignment> rolloutAssignmentList = this.f29016f.getRolloutAssignmentList();
                this.f29012b.f28946b.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.metadata.a
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f29022a.h(rolloutAssignmentList);
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

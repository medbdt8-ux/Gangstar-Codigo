package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.NetworkRequestCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.m;
import oc.l;

/* JADX INFO: loaded from: classes3.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(@NonNull HashMap<String, ArrayList<Data>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.recursiveFetchHashMap(map, true, new l() { // from class: androidx.work.impl.model.b
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return this.f4590a.lambda$__fetchRelationshipWorkProgressAsandroidxWorkData$1((HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i10, it.next());
            i10++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<Data> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.getBlob(0)));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(@NonNull HashMap<String, ArrayList<String>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.recursiveFetchHashMap(map, true, new l() { // from class: androidx.work.impl.model.a
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return this.f4589a.lambda$__fetchRelationshipWorkTagAsjavaLangString$0((HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i10, it.next());
            i10++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(cursorQuery.getString(0));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m lambda$__fetchRelationshipWorkProgressAsandroidxWorkData$1(HashMap map) {
        __fetchRelationshipWorkProgressAsandroidxWorkData(map);
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m lambda$__fetchRelationshipWorkTagAsjavaLangString$0(HashMap map) {
        __fetchRelationshipWorkTagAsjavaLangString(map);
        return m.f77947a;
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j11;
        int i15;
        int i16;
        NetworkType networkTypeIntToNetworkType;
        int i17;
        NetworkRequestCompat networkRequest$work_runtime_release;
        int i18;
        boolean z10;
        int i19;
        boolean z11;
        int i20;
        boolean z12;
        int i21;
        long j12;
        int i22;
        int i23;
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, supportSQLiteQuery, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
            int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
            int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
            int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
            int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
            int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
            int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
            int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
            int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
            int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
            int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
            int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
            int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
            int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
            int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
            int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
            int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
            int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
            int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
            int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
            int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
            int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
            int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
            HashMap<String, ArrayList<String>> map = new HashMap<>();
            int i24 = columnIndex13;
            HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
            while (cursorQuery.moveToNext()) {
                int i25 = columnIndex12;
                String string = cursorQuery.getString(columnIndex);
                if (map.containsKey(string)) {
                    i23 = columnIndex11;
                } else {
                    i23 = columnIndex11;
                    map.put(string, new ArrayList<>());
                }
                String string2 = cursorQuery.getString(columnIndex);
                if (!map2.containsKey(string2)) {
                    map2.put(string2, new ArrayList<>());
                }
                columnIndex12 = i25;
                columnIndex11 = i23;
            }
            int i26 = columnIndex11;
            int i27 = columnIndex12;
            cursorQuery.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(map);
            __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                String string3 = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                Data dataFromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                long j13 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                long j14 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                long j15 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                boolean z13 = false;
                int i28 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                long j16 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                if (columnIndex10 == -1) {
                    i10 = i26;
                    j10 = 0;
                } else {
                    j10 = cursorQuery.getLong(columnIndex10);
                    i10 = i26;
                }
                if (i10 == -1) {
                    i26 = i10;
                    i12 = i27;
                    i11 = 0;
                } else {
                    i11 = cursorQuery.getInt(i10);
                    i26 = i10;
                    i12 = i27;
                }
                if (i12 == -1) {
                    i27 = i12;
                    i14 = i24;
                    i13 = 0;
                } else {
                    i13 = cursorQuery.getInt(i12);
                    i27 = i12;
                    i14 = i24;
                }
                if (i14 == -1) {
                    i24 = i14;
                    j11 = 0;
                } else {
                    j11 = cursorQuery.getLong(i14);
                    i24 = i14;
                }
                int i29 = columnIndex14;
                if (i29 == -1) {
                    columnIndex14 = i29;
                    i16 = columnIndex15;
                    i15 = 0;
                } else {
                    i15 = cursorQuery.getInt(i29);
                    columnIndex14 = i29;
                    i16 = columnIndex15;
                }
                if (i16 == -1) {
                    columnIndex15 = i16;
                    i17 = columnIndex16;
                    networkTypeIntToNetworkType = null;
                } else {
                    networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i16));
                    columnIndex15 = i16;
                    i17 = columnIndex16;
                }
                if (i17 == -1) {
                    columnIndex16 = i17;
                    i18 = columnIndex17;
                    networkRequest$work_runtime_release = null;
                } else {
                    networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i17));
                    columnIndex16 = i17;
                    i18 = columnIndex17;
                }
                if (i18 == -1) {
                    columnIndex17 = i18;
                    i19 = columnIndex18;
                    z10 = false;
                } else {
                    z10 = cursorQuery.getInt(i18) != 0;
                    columnIndex17 = i18;
                    i19 = columnIndex18;
                }
                if (i19 == -1) {
                    columnIndex18 = i19;
                    i20 = columnIndex19;
                    z11 = false;
                } else {
                    z11 = cursorQuery.getInt(i19) != 0;
                    columnIndex18 = i19;
                    i20 = columnIndex19;
                }
                if (i20 == -1) {
                    columnIndex19 = i20;
                    i21 = columnIndex20;
                    z12 = false;
                } else {
                    z12 = cursorQuery.getInt(i20) != 0;
                    columnIndex19 = i20;
                    i21 = columnIndex20;
                }
                if (i21 != -1 && cursorQuery.getInt(i21) != 0) {
                    z13 = true;
                }
                columnIndex20 = i21;
                int i30 = columnIndex21;
                boolean z14 = z13;
                if (i30 == -1) {
                    columnIndex21 = i30;
                    i22 = columnIndex22;
                    j12 = 0;
                } else {
                    j12 = cursorQuery.getLong(i30);
                    columnIndex21 = i30;
                    i22 = columnIndex22;
                }
                long j17 = i22 != -1 ? cursorQuery.getLong(i22) : 0L;
                columnIndex22 = i22;
                int i31 = columnIndex23;
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j13, j14, j15, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z10, z11, z12, z14, j12, j17, i31 == -1 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i31))), i28, backoffPolicyIntToBackoffPolicy, j16, j10, i11, i13, j11, i15, map.get(cursorQuery.getString(columnIndex)), map2.get(cursorQuery.getString(columnIndex))));
                columnIndex23 = i31;
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public kotlinx.coroutines.flow.e getWorkInfoPojosFlow(final SupportSQLiteQuery supportSQLiteQuery) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            @Override // java.util.concurrent.Callable
            @NonNull
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                long j10;
                int i10;
                int i11;
                int i12;
                int i13;
                int i14;
                long j11;
                int i15;
                int i16;
                int i17;
                NetworkType networkTypeIntToNetworkType;
                int i18;
                NetworkRequestCompat networkRequest$work_runtime_release;
                int i19;
                boolean z10;
                int i20;
                boolean z11;
                int i21;
                boolean z12;
                int i22;
                long j12;
                int i23;
                int i24;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
                    int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i25 = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i26 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (map.containsKey(string)) {
                            i24 = columnIndex11;
                        } else {
                            i24 = columnIndex11;
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i26;
                        columnIndex11 = i24;
                    }
                    int i27 = columnIndex11;
                    int i28 = columnIndex12;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        Data dataFromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                        long j13 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j14 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j15 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                        boolean z13 = false;
                        int i29 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j16 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                        if (columnIndex10 == -1) {
                            i10 = i27;
                            j10 = 0;
                        } else {
                            j10 = cursorQuery.getLong(columnIndex10);
                            i10 = i27;
                        }
                        if (i10 == -1) {
                            i27 = i10;
                            i12 = i28;
                            i11 = 0;
                        } else {
                            i11 = cursorQuery.getInt(i10);
                            i27 = i10;
                            i12 = i28;
                        }
                        if (i12 == -1) {
                            i28 = i12;
                            i14 = i25;
                            i13 = 0;
                        } else {
                            i13 = cursorQuery.getInt(i12);
                            i28 = i12;
                            i14 = i25;
                        }
                        if (i14 == -1) {
                            i25 = i14;
                            i15 = columnIndex14;
                            j11 = 0;
                        } else {
                            j11 = cursorQuery.getLong(i14);
                            i25 = i14;
                            i15 = columnIndex14;
                        }
                        if (i15 == -1) {
                            columnIndex14 = i15;
                            i17 = columnIndex15;
                            i16 = 0;
                        } else {
                            i16 = cursorQuery.getInt(i15);
                            columnIndex14 = i15;
                            i17 = columnIndex15;
                        }
                        if (i17 == -1) {
                            columnIndex15 = i17;
                            i18 = columnIndex16;
                            networkTypeIntToNetworkType = null;
                        } else {
                            networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i17));
                            columnIndex15 = i17;
                            i18 = columnIndex16;
                        }
                        if (i18 == -1) {
                            columnIndex16 = i18;
                            i19 = columnIndex17;
                            networkRequest$work_runtime_release = null;
                        } else {
                            networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i18));
                            columnIndex16 = i18;
                            i19 = columnIndex17;
                        }
                        if (i19 == -1) {
                            columnIndex17 = i19;
                            i20 = columnIndex18;
                            z10 = false;
                        } else {
                            z10 = cursorQuery.getInt(i19) != 0;
                            columnIndex17 = i19;
                            i20 = columnIndex18;
                        }
                        if (i20 == -1) {
                            columnIndex18 = i20;
                            i21 = columnIndex19;
                            z11 = false;
                        } else {
                            z11 = cursorQuery.getInt(i20) != 0;
                            columnIndex18 = i20;
                            i21 = columnIndex19;
                        }
                        if (i21 == -1) {
                            columnIndex19 = i21;
                            i22 = columnIndex20;
                            z12 = false;
                        } else {
                            z12 = cursorQuery.getInt(i21) != 0;
                            columnIndex19 = i21;
                            i22 = columnIndex20;
                        }
                        if (i22 != -1 && cursorQuery.getInt(i22) != 0) {
                            z13 = true;
                        }
                        columnIndex20 = i22;
                        int i30 = columnIndex21;
                        boolean z14 = z13;
                        if (i30 == -1) {
                            columnIndex21 = i30;
                            i23 = columnIndex22;
                            j12 = 0;
                        } else {
                            j12 = cursorQuery.getLong(i30);
                            columnIndex21 = i30;
                            i23 = columnIndex22;
                        }
                        long j17 = i23 != -1 ? cursorQuery.getLong(i23) : 0L;
                        columnIndex22 = i23;
                        int i31 = columnIndex23;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j13, j14, j15, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z10, z11, z12, z14, j12, j17, i31 == -1 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i31))), i29, backoffPolicyIntToBackoffPolicy, j16, j10, i11, i13, j11, i16, (ArrayList) map.get(cursorQuery.getString(columnIndex)), (ArrayList) map2.get(cursorQuery.getString(columnIndex))));
                        columnIndex23 = i31;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            @Override // java.util.concurrent.Callable
            @Nullable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                long j10;
                int i10;
                int i11;
                int i12;
                int i13;
                int i14;
                long j11;
                int i15;
                int i16;
                int i17;
                NetworkType networkTypeIntToNetworkType;
                int i18;
                NetworkRequestCompat networkRequest$work_runtime_release;
                int i19;
                boolean z10;
                int i20;
                boolean z11;
                int i21;
                boolean z12;
                int i22;
                long j12;
                int i23;
                int i24;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
                    int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i25 = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i26 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (map.containsKey(string)) {
                            i24 = columnIndex11;
                        } else {
                            i24 = columnIndex11;
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i26;
                        columnIndex11 = i24;
                    }
                    int i27 = columnIndex11;
                    int i28 = columnIndex12;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        Data dataFromByteArray = columnIndex3 == -1 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                        long j13 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j14 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j15 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                        boolean z13 = false;
                        int i29 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j16 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                        if (columnIndex10 == -1) {
                            i10 = i27;
                            j10 = 0;
                        } else {
                            j10 = cursorQuery.getLong(columnIndex10);
                            i10 = i27;
                        }
                        if (i10 == -1) {
                            i27 = i10;
                            i12 = i28;
                            i11 = 0;
                        } else {
                            i11 = cursorQuery.getInt(i10);
                            i27 = i10;
                            i12 = i28;
                        }
                        if (i12 == -1) {
                            i28 = i12;
                            i14 = i25;
                            i13 = 0;
                        } else {
                            i13 = cursorQuery.getInt(i12);
                            i28 = i12;
                            i14 = i25;
                        }
                        if (i14 == -1) {
                            i25 = i14;
                            i15 = columnIndex14;
                            j11 = 0;
                        } else {
                            j11 = cursorQuery.getLong(i14);
                            i25 = i14;
                            i15 = columnIndex14;
                        }
                        if (i15 == -1) {
                            columnIndex14 = i15;
                            i17 = columnIndex15;
                            i16 = 0;
                        } else {
                            i16 = cursorQuery.getInt(i15);
                            columnIndex14 = i15;
                            i17 = columnIndex15;
                        }
                        if (i17 == -1) {
                            columnIndex15 = i17;
                            i18 = columnIndex16;
                            networkTypeIntToNetworkType = null;
                        } else {
                            networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i17));
                            columnIndex15 = i17;
                            i18 = columnIndex16;
                        }
                        if (i18 == -1) {
                            columnIndex16 = i18;
                            i19 = columnIndex17;
                            networkRequest$work_runtime_release = null;
                        } else {
                            networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i18));
                            columnIndex16 = i18;
                            i19 = columnIndex17;
                        }
                        if (i19 == -1) {
                            columnIndex17 = i19;
                            i20 = columnIndex18;
                            z10 = false;
                        } else {
                            z10 = cursorQuery.getInt(i19) != 0;
                            columnIndex17 = i19;
                            i20 = columnIndex18;
                        }
                        if (i20 == -1) {
                            columnIndex18 = i20;
                            i21 = columnIndex19;
                            z11 = false;
                        } else {
                            z11 = cursorQuery.getInt(i20) != 0;
                            columnIndex18 = i20;
                            i21 = columnIndex19;
                        }
                        if (i21 == -1) {
                            columnIndex19 = i21;
                            i22 = columnIndex20;
                            z12 = false;
                        } else {
                            z12 = cursorQuery.getInt(i21) != 0;
                            columnIndex19 = i21;
                            i22 = columnIndex20;
                        }
                        if (i22 != -1 && cursorQuery.getInt(i22) != 0) {
                            z13 = true;
                        }
                        columnIndex20 = i22;
                        int i30 = columnIndex21;
                        boolean z14 = z13;
                        if (i30 == -1) {
                            columnIndex21 = i30;
                            i23 = columnIndex22;
                            j12 = 0;
                        } else {
                            j12 = cursorQuery.getLong(i30);
                            columnIndex21 = i30;
                            i23 = columnIndex22;
                        }
                        long j17 = i23 != -1 ? cursorQuery.getLong(i23) : 0L;
                        columnIndex22 = i23;
                        int i31 = columnIndex23;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j13, j14, j15, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z10, z11, z12, z14, j12, j17, i31 == -1 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i31))), i29, backoffPolicyIntToBackoffPolicy, j16, j10, i11, i13, j11, i16, (ArrayList) map.get(cursorQuery.getString(columnIndex)), (ArrayList) map2.get(cursorQuery.getString(columnIndex))));
                        columnIndex23 = i31;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        });
    }
}

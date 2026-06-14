package io.bidmachine.analytics.internal.a;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Lambda;
import oc.l;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC4010a {

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$a, reason: collision with other inner class name */
    static final class C0795a extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0795a f55886a = new C0795a();

        C0795a() {
            super(1);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Object obj) {
            return "?";
        }
    }

    public static final String a(List list, String str) {
        if (list == null) {
            return null;
        }
        return str + " (" + b0.joinToString$default(list, ",", null, null, 0, null, C0795a.f55886a, 30, null) + ')';
    }

    public static /* synthetic */ void a(List list, SQLiteDatabase sQLiteDatabase, int i10, l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 100;
        }
        a(list, sQLiteDatabase, i10, lVar);
    }

    public static final void a(List list, SQLiteDatabase sQLiteDatabase, int i10, l lVar) {
        if (list == null) {
            lVar.invoke(null);
            return;
        }
        sQLiteDatabase.beginTransaction();
        try {
            Iterator it = b0.chunked(list, i10).iterator();
            while (it.hasNext()) {
                lVar.invoke((List) it.next());
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    public static final String[] a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}

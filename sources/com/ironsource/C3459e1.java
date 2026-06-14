package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3459e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f36987b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36988c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3559k0 f36989a;

    /* JADX INFO: renamed from: com.ironsource.e1$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e1$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return kotlin.comparisons.a.compareValues(Integer.valueOf(((LevelPlayAdSize) t11).getWidth()), Integer.valueOf(((LevelPlayAdSize) t10).getWidth()));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e1$c */
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f36990a;

        public c(Comparator comparator) {
            this.f36990a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f36990a.compare(t10, t11);
            return iCompare != 0 ? iCompare : kotlin.comparisons.a.compareValues(Integer.valueOf(((LevelPlayAdSize) t11).getHeight()), Integer.valueOf(((LevelPlayAdSize) t10).getHeight()));
        }
    }

    public C3459e1(@NotNull C3559k0 adSizeTools) {
        Intrinsics.checkNotNullParameter(adSizeTools, "adSizeTools");
        this.f36989a = adSizeTools;
    }

    @Nullable
    public final LevelPlayAdSize a(@NotNull Context context, @Nullable Integer num) {
        int i10;
        LevelPlayAdSize levelPlayAdSizeCreateCustomSize;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.f36989a.d()) {
            IronLog.API.error(C3559k0.a(this.f36989a, "The SDK must be successfully initialized to create an Adaptive Ad Size", (String) null, 2, (Object) null));
            return null;
        }
        Integer numB = this.f36989a.b(context);
        if (numB == null) {
            IronLog.API.error(C3559k0.a(this.f36989a, "Error getting max current orientation banner height", (String) null, 2, (Object) null));
            return null;
        }
        int iIntValue = numB.intValue();
        int iA = a(num, context);
        int iA2 = this.f36989a.a(iA);
        List<LevelPlayAdSize> listA = a();
        for (LevelPlayAdSize levelPlayAdSize : a(listA, iIntValue, iA)) {
            if (levelPlayAdSize.getWidth() <= iA && (levelPlayAdSize.getHeight() <= iA2 || iA2 == -1)) {
                iA2 = Math.max(iA2, levelPlayAdSize.getHeight());
                break;
            }
        }
        levelPlayAdSize = null;
        if (levelPlayAdSize == null) {
            int height = ((LevelPlayAdSize) kotlin.collections.b0.last((List) listA)).getHeight();
            i10 = height;
            levelPlayAdSizeCreateCustomSize = LevelPlayAdSize.Companion.createCustomSize(iA, height);
        } else {
            i10 = iA2;
            levelPlayAdSizeCreateCustomSize = levelPlayAdSize;
        }
        IronLog.INTERNAL.info(C3559k0.a(this.f36989a, "Adaptive: " + iA + "x" + i10 + " Fallback: " + levelPlayAdSizeCreateCustomSize, (String) null, 2, (Object) null));
        return new LevelPlayAdSize(iA, i10, "CUSTOM", true, levelPlayAdSizeCreateCustomSize);
    }

    private final int a(Integer num, Context context) {
        if (num != null && num.intValue() < 0) {
            IronLog.API.info(C3559k0.a(this.f36989a, "Width is invalid, screen width will be used", (String) null, 2, (Object) null));
            return C3412b5.f36740a.b(context);
        }
        if (num == null) {
            return C3412b5.f36740a.b(context);
        }
        return num.intValue();
    }

    private final List<LevelPlayAdSize> a() {
        return kotlin.collections.b0.sortedWith(this.f36989a.b(), new c(new b()));
    }

    private final List<LevelPlayAdSize> a(List<LevelPlayAdSize> list, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
            if (levelPlayAdSize.getHeight() <= i10 && levelPlayAdSize.getWidth() <= i11) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

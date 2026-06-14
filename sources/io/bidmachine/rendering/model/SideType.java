package io.bidmachine.rendering.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum SideType implements j {
    Left("left"),
    Top(ViewHierarchyConstants.DIMENSION_TOP_KEY),
    Right("right"),
    Bottom("bottom");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64668b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64674a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final SideType get(@Nullable String str) {
            return (SideType) UtilsKt.find(SideType.values(), str);
        }

        private a() {
        }
    }

    SideType(String str) {
        this.f64674a = str;
    }

    @Nullable
    public static final SideType get(@Nullable String str) {
        return f64668b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64674a;
    }
}

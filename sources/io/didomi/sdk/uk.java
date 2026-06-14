package io.didomi.sdk;

import android.content.SharedPreferences;
import androidx.annotation.CallSuper;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface uk {

    public static final class a {
        public static boolean a(@NotNull uk ukVar, @NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            return false;
        }

        @NotNull
        public static kotlinx.coroutines.flow.u b(@NotNull uk ukVar) {
            return ukVar.d();
        }

        public static boolean c(@NotNull uk ukVar) {
            return ((Boolean) ukVar.h().getValue()).booleanValue();
        }

        public static boolean d(@NotNull uk ukVar) {
            return ((Boolean) ukVar.d().getValue()).booleanValue();
        }

        public static void e(@NotNull uk ukVar) {
            ukVar.h().setValue(Boolean.FALSE);
        }

        public static void f(@NotNull uk ukVar) {
            ukVar.d().setValue(Boolean.FALSE);
        }

        @CallSuper
        public static void a(@NotNull uk ukVar, @NotNull FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ukVar.h().setValue(Boolean.TRUE);
        }

        @NotNull
        public static kotlinx.coroutines.flow.u a(@NotNull uk ukVar) {
            return ukVar.h();
        }

        @CallSuper
        public static void a(@NotNull uk ukVar, @NotNull FragmentActivity activity, @NotNull ke subScreenType) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
            ukVar.d().setValue(Boolean.TRUE);
        }
    }

    @CallSuper
    void a(@NotNull FragmentActivity fragmentActivity);

    @CallSuper
    void a(@NotNull FragmentActivity fragmentActivity, @NotNull ke keVar);

    boolean a();

    boolean a(@NotNull SharedPreferences sharedPreferences);

    void b();

    @NotNull
    kotlinx.coroutines.flow.u c();

    @NotNull
    kotlinx.coroutines.flow.m d();

    void e();

    @NotNull
    kotlinx.coroutines.flow.u f();

    boolean g();

    @NotNull
    kotlinx.coroutines.flow.m h();
}

package io.didomi.sdk;

import androidx.annotation.VisibleForTesting;
import io.didomi.sdk.events.IntegrationErrorEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d7 f65572a;

    public dd(@NotNull d7 eventsRepository) {
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        this.f65572a = eventsRepository;
    }

    @Nullable
    public Object a(@NotNull String sdkName, @NotNull String className, @NotNull Class<?>[] interfaces, @NotNull InvocationHandler invocationHandler) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(interfaces, "interfaces");
        Intrinsics.checkNotNullParameter(invocationHandler, "invocationHandler");
        try {
            Class<?> clsA = a(sdkName, className);
            if (clsA == null) {
                return null;
            }
            return Proxy.newProxyInstance(clsA.getClassLoader(), interfaces, invocationHandler);
        } catch (IllegalArgumentException e10) {
            a(sdkName, "Wrong argument for " + className + ": " + e10.getMessage(), e10);
            return null;
        }
    }

    @Nullable
    public Class<?> a(@NotNull String sdkName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e10) {
            a(sdkName, className + " not found", e10);
            return null;
        }
    }

    public boolean a(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Nullable
    public Constructor<?> a(@NotNull String sdkName, @NotNull String className, @NotNull Class<?>... parameterTypes) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Class<?> clsA = a(sdkName, className);
        if (clsA == null) {
            return null;
        }
        try {
            return clsA.getDeclaredConstructor((Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException e10) {
            a(sdkName, "Method not found for " + className, e10);
            return null;
        } catch (SecurityException e11) {
            a(sdkName, "Unable to access required constructor for " + className + ": " + e11.getMessage(), e11);
            return null;
        }
    }

    @Nullable
    public Object a(@NotNull String sdkName, @NotNull String className, @NotNull String fieldName) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class<?> clsA = a(sdkName, className);
        if (clsA == null) {
            return null;
        }
        try {
            Field declaredField = clsA.getDeclaredField(fieldName);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (NoSuchFieldException e10) {
            a(sdkName, fieldName + " not found for " + className, e10);
            return null;
        } catch (SecurityException e11) {
            a(sdkName, "Unable to access required field for " + className + ": " + e11.getMessage(), e11);
            return null;
        }
    }

    @Nullable
    public Method a(@NotNull String sdkName, @NotNull String className, @NotNull String methodName, @NotNull Class<?>... parameterTypes) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Class<?> clsA = a(sdkName, className);
        if (clsA == null) {
            return null;
        }
        try {
            return clsA.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException e10) {
            a(sdkName, methodName + " not found for " + className, e10);
            return null;
        } catch (SecurityException e11) {
            a(sdkName, "Unable to access required constructor for " + className, e11);
            return null;
        }
    }

    @VisibleForTesting
    public void a(@NotNull String sdkName, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w("Error while updating " + sdkName + ": " + message, th);
        this.f65572a.c(new IntegrationErrorEvent(sdkName, message));
    }
}

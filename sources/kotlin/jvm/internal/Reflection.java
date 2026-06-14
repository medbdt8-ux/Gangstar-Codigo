package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes10.dex */
public class Reflection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f77908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KClass[] f77909b;

    static {
        p pVar = null;
        try {
            pVar = (p) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (pVar == null) {
            pVar = new p();
        }
        f77908a = pVar;
        f77909b = new KClass[0];
    }

    public static KClass createKotlinClass(Class cls) {
        return f77908a.createKotlinClass(cls);
    }

    public static KFunction function(FunctionReference functionReference) {
        return f77908a.function(functionReference);
    }

    public static KClass getOrCreateKotlinClass(Class cls) {
        return f77908a.getOrCreateKotlinClass(cls);
    }

    public static KClass[] getOrCreateKotlinClasses(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return f77909b;
        }
        KClass[] kClassArr = new KClass[length];
        for (int i10 = 0; i10 < length; i10++) {
            kClassArr[i10] = getOrCreateKotlinClass(clsArr[i10]);
        }
        return kClassArr;
    }

    public static KDeclarationContainer getOrCreateKotlinPackage(Class cls) {
        return f77908a.getOrCreateKotlinPackage(cls, "");
    }

    public static KType mutableCollectionType(KType kType) {
        return f77908a.mutableCollectionType(kType);
    }

    public static KMutableProperty0 mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return f77908a.mutableProperty0(mutablePropertyReference0);
    }

    public static KMutableProperty1 mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return f77908a.mutableProperty1(mutablePropertyReference1);
    }

    public static KMutableProperty2 mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return f77908a.mutableProperty2(mutablePropertyReference2);
    }

    public static KType nothingType(KType kType) {
        return f77908a.nothingType(kType);
    }

    public static KType nullableTypeOf(KClassifier kClassifier) {
        return f77908a.typeOf(kClassifier, Collections.emptyList(), true);
    }

    public static KType platformType(KType kType, KType kType2) {
        return f77908a.platformType(kType, kType2);
    }

    public static KProperty0 property0(PropertyReference0 propertyReference0) {
        return f77908a.property0(propertyReference0);
    }

    public static KProperty1 property1(PropertyReference1 propertyReference1) {
        return f77908a.property1(propertyReference1);
    }

    public static KProperty2 property2(PropertyReference2 propertyReference2) {
        return f77908a.property2(propertyReference2);
    }

    public static String renderLambdaToString(Lambda lambda) {
        return f77908a.renderLambdaToString(lambda);
    }

    public static void setUpperBounds(KTypeParameter kTypeParameter, KType kType) {
        f77908a.setUpperBounds(kTypeParameter, Collections.singletonList(kType));
    }

    public static KType typeOf(KClassifier kClassifier) {
        return f77908a.typeOf(kClassifier, Collections.emptyList(), false);
    }

    public static KTypeParameter typeParameter(Object obj, String str, KVariance kVariance, boolean z10) {
        return f77908a.typeParameter(obj, str, kVariance, z10);
    }

    public static KClass createKotlinClass(Class cls, String str) {
        return f77908a.createKotlinClass(cls, str);
    }

    public static KClass getOrCreateKotlinClass(Class cls, String str) {
        return f77908a.getOrCreateKotlinClass(cls, str);
    }

    public static KDeclarationContainer getOrCreateKotlinPackage(Class cls, String str) {
        return f77908a.getOrCreateKotlinPackage(cls, str);
    }

    public static KType nullableTypeOf(Class cls) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), true);
    }

    public static String renderLambdaToString(n nVar) {
        return f77908a.renderLambdaToString(nVar);
    }

    public static void setUpperBounds(KTypeParameter kTypeParameter, KType... kTypeArr) {
        f77908a.setUpperBounds(kTypeParameter, kotlin.collections.n.toList(kTypeArr));
    }

    public static KType typeOf(Class cls) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), false);
    }

    public static KType nullableTypeOf(Class cls, KTypeProjection kTypeProjection) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(kTypeProjection), true);
    }

    public static KType typeOf(Class cls, KTypeProjection kTypeProjection) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(kTypeProjection), false);
    }

    public static KType nullableTypeOf(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(kTypeProjection, kTypeProjection2), true);
    }

    public static KType typeOf(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(kTypeProjection, kTypeProjection2), false);
    }

    public static KType nullableTypeOf(Class cls, KTypeProjection... kTypeProjectionArr) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), kotlin.collections.n.toList(kTypeProjectionArr), true);
    }

    public static KType typeOf(Class cls, KTypeProjection... kTypeProjectionArr) {
        return f77908a.typeOf(getOrCreateKotlinClass(cls), kotlin.collections.n.toList(kTypeProjectionArr), false);
    }
}

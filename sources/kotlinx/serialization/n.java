package kotlinx.serialization;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface n {
    Class with() default KSerializer.class;
}

package star.fourthjose.supernova.misc;

import java.lang.reflect.Constructor;

public class ModelFactory {
    public static <T> T createModel(Class<T> modelClass, Object... params) {
        try {
            for (Constructor<?> constructor : modelClass.getConstructors()) {
                if (constructor.getParameterCount() == params.length) {
                    return modelClass.cast(constructor.newInstance(params));
                }
            }
            throw new IllegalArgumentException("Constructor matching parameters wasn't found");
        } catch (Exception e) {
            throw new RuntimeException("Error creating model for " + modelClass.getName(), e);
        }
    }
}

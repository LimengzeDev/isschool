package org.mockito.cglib.transform.impl;

import java.util.Map;
import org.mockito.asm.Type;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.transform.ClassEmitterTransformer;

public class AddPropertyTransformer extends ClassEmitterTransformer {
    private final String[] names;
    private final Type[] types;

    public AddPropertyTransformer(Map map) {
        int size = map.size();
        this.names = (String[]) map.keySet().toArray(new String[size]);
        this.types = new Type[size];
        for (int i = 0; i < size; i++) {
            this.types[i] = (Type) map.get(this.names[i]);
        }
    }

    public AddPropertyTransformer(String[] strArr, Type[] typeArr) {
        this.names = strArr;
        this.types = typeArr;
    }

    @Override // org.mockito.cglib.core.ClassEmitter
    public void end_class() {
        if (!TypeUtils.isAbstract(getAccess())) {
            EmitUtils.add_properties(this, this.names, this.types);
        }
        super.end_class();
    }
}
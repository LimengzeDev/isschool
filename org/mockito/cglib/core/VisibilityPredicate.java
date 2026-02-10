package org.mockito.cglib.core;

import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import org.mockito.asm.Type;

public class VisibilityPredicate implements Predicate {
    private String pkg;
    private boolean protectedOk;

    public VisibilityPredicate(Class cls, boolean z) {
        this.protectedOk = z;
        this.pkg = TypeUtils.getPackageName(Type.getType(cls));
    }

    @Override // org.mockito.cglib.core.Predicate
    public boolean evaluate(Object obj) {
        int modifiers = obj instanceof Member ? ((Member) obj).getModifiers() : ((Integer) obj).intValue();
        if (Modifier.isPrivate(modifiers)) {
            return false;
        }
        if (Modifier.isPublic(modifiers)) {
            return true;
        }
        if (Modifier.isProtected(modifiers)) {
            return this.protectedOk;
        }
        return this.pkg.equals(TypeUtils.getPackageName(Type.getType(((Member) obj).getDeclaringClass())));
    }
}
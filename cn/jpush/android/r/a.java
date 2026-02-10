package cn.jpush.android.r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Point;
import android.view.View;
import cn.jpush.android.helper.Logger;

public class a {

    /* renamed from: cn.jpush.android.r.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface InterfaceC0031a {
        void a();
    }

    public static void a(View view, Point point, long j, final InterfaceC0031a interfaceC0031a) {
        if (view == null) {
            Logger.w("InAppAnimator", "[slideOutOfView] view is null");
        } else {
            view.animate().translationX(point.x).translationY(point.y).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.r.a.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    try {
                        InterfaceC0031a interfaceC0031a2 = InterfaceC0031a.this;
                        if (interfaceC0031a2 != null) {
                            interfaceC0031a2.a();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public static void a(final View view, Point point, final Point point2, final long j, final InterfaceC0031a interfaceC0031a) {
        if (view == null) {
            Logger.w("InAppAnimator", "[slideIntoView] view is null");
            return;
        }
        view.setAlpha(0.0f);
        view.animate().translationX(point.x).translationY(point.y).setDuration(10L).setListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.r.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                try {
                    view.animate().translationX(point2.x).translationY(point2.y).alpha(1.0f).setDuration(j).setListener(null);
                    InterfaceC0031a interfaceC0031a2 = interfaceC0031a;
                    if (interfaceC0031a2 != null) {
                        interfaceC0031a2.a();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
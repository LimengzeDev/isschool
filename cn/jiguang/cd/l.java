package cn.jiguang.cd;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class l {
    private final k a;

    public l(k kVar) {
        this.a = kVar;
    }

    private cn.jiguang.ce.g a(boolean z, StackTraceElement[] stackTraceElementArr, Thread thread) {
        cn.jiguang.ce.g gVar = new cn.jiguang.ce.g();
        gVar.a(thread.getName());
        gVar.a(Integer.valueOf(thread.getPriority()));
        gVar.a(Long.valueOf(thread.getId()));
        gVar.c(Boolean.valueOf(thread.isDaemon()));
        gVar.b(thread.getState().name());
        gVar.a(Boolean.valueOf(z));
        gVar.b(Boolean.valueOf(cn.jiguang.cj.a.a(thread)));
        cn.jiguang.ce.f fVar = new cn.jiguang.ce.f(this.a.a(stackTraceElementArr));
        fVar.a(true);
        gVar.a(fVar);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<cn.jiguang.ce.g> a(List<Long> list) {
        return a(Thread.getAllStackTraces(), list);
    }

    List<cn.jiguang.ce.g> a(Map<Thread, StackTraceElement[]> map, List<Long> list) {
        Thread currentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(currentThread)) {
            map.put(currentThread, currentThread.getStackTrace());
        }
        for (Map.Entry<Thread, StackTraceElement[]> entry : map.entrySet()) {
            Thread key = entry.getKey();
            arrayList.add(a(key == currentThread || (list != null && list.contains(Long.valueOf(key.getId()))), entry.getValue(), entry.getKey()));
        }
        return arrayList;
    }
}
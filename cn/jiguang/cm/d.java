package cn.jiguang.cm;

import cn.jiguang.bk.f;
import cn.jiguang.bk.g;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class d {
    private static final HashMap<String, ExecutorService> a = new HashMap<>();
    private static final HashMap<String, String> b;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        b = hashMap;
        hashMap.put("SDK_INIT", "ic");
        hashMap.put("SDK_SERVICE_INIT", "mn");
        hashMap.put("TCP_CONN_TASK", "tc");
        hashMap.put("UPLOAD_REPORT", "rp");
        hashMap.put("ONCE_TASK", "oc");
        hashMap.put("SCHEDULE_TASK", "sc");
        hashMap.put("MAJOR_TASK", "mj");
        hashMap.put("NORMAL_TASK", "nr");
        hashMap.put("FUTURE_TASK", "fr");
        hashMap.put("DELAY_TASK", "dl");
    }

    public static void a(String str) {
        try {
            a(c(str));
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("SDKWorker_XExecutor", "shutdown executor " + str + "error: " + th);
        }
    }

    public static void a(String str, Runnable runnable) {
        a(str, runnable, 0, true);
    }

    public static void a(String str, Runnable runnable, int i) {
        a(str, runnable, i, true);
    }

    public static void a(String str, Runnable runnable, int i, boolean z) {
        if (z) {
            try {
                if (f.a() || g.a()) {
                    return;
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.l("SDKWorker_XExecutor", "execute failed, try again e:" + th);
                return;
            }
        }
        ExecutorService c = c(str);
        if (c != null) {
            if (i <= 0 || !(c instanceof ScheduledExecutorService)) {
                c.execute(runnable);
            } else {
                ((ScheduledExecutorService) c).schedule(runnable, i, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static void a(String str, Runnable runnable, boolean z) {
        a(str, runnable, 0, z);
    }

    private static void a(ExecutorService executorService) {
        if (executorService == null) {
            return;
        }
        try {
            executorService.shutdown();
            if (executorService.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
                return;
            }
            executorService.shutdownNow();
            if (executorService.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
                return;
            }
            cn.jiguang.bq.d.a("SDKWorker_XExecutor", "executor did not terminate");
        } catch (InterruptedException unused) {
            executorService.shutdownNow();
            cn.jiguang.bq.d.a("SDKWorker_XExecutor", "current thread is interrupted by self");
            Thread.currentThread().interrupt();
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("SDKWorker_XExecutor", "shutDown e:" + th);
        }
    }

    public static boolean b(String str) {
        try {
            ExecutorService c = c(str);
            if (c == null || c.isShutdown()) {
                return false;
            }
            return !c.isTerminated();
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("SDKWorker_XExecutor", "check executor " + str + " isAlive error: " + th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r5 != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ExecutorService c(String str) {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        ThreadPoolExecutor threadPoolExecutor3;
        ThreadPoolExecutor threadPoolExecutor4;
        HashMap<String, String> hashMap = b;
        String str2 = str;
        if (hashMap.get(str2) == null) {
            str2 = "NORMAL_TASK";
        }
        String str3 = hashMap.get(str2);
        HashMap<String, ExecutorService> hashMap2 = a;
        ExecutorService executorService = hashMap2.get(str2);
        if (executorService == null || executorService.isShutdown()) {
            synchronized (d.class) {
                ExecutorService executorService2 = hashMap2.get(str2);
                if (executorService2 != null) {
                    boolean isShutdown = executorService2.isShutdown();
                    threadPoolExecutor4 = executorService2;
                }
                char c = 65535;
                int i = 3;
                switch (str2.hashCode()) {
                    case -1642909390:
                        if (str2.equals("UPLOAD_REPORT")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1155811197:
                        if (str2.equals("ONCE_TASK")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1132229919:
                        if (str2.equals("DELAY_TASK")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -96658502:
                        if (str2.equals("TCP_CONN_TASK")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 183091307:
                        if (str2.equals("MAJOR_TASK")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 528640557:
                        if (str2.equals("SCHEDULE_TASK")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 1082250773:
                        if (str2.equals("SDK_INIT")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1350548607:
                        if (str2.equals("SDK_SERVICE_INIT")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1677919873:
                        if (str2.equals("FUTURE_TASK")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1921363421:
                        if (str2.equals("NORMAL_TASK")) {
                            c = '\t';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new c(str3));
                        i = 1;
                        threadPoolExecutor2 = threadPoolExecutor3;
                        break;
                    case 4:
                    case 5:
                        ThreadPoolExecutor threadPoolExecutor5 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                        ThreadPoolExecutor threadPoolExecutor6 = threadPoolExecutor5;
                        threadPoolExecutor = threadPoolExecutor5;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        threadPoolExecutor3 = threadPoolExecutor;
                        i = 1;
                        threadPoolExecutor2 = threadPoolExecutor3;
                        break;
                    case 6:
                        ThreadPoolExecutor threadPoolExecutor7 = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new c(str3));
                        ThreadPoolExecutor threadPoolExecutor8 = threadPoolExecutor7;
                        threadPoolExecutor = threadPoolExecutor7;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        threadPoolExecutor3 = threadPoolExecutor;
                        i = 1;
                        threadPoolExecutor2 = threadPoolExecutor3;
                        break;
                    case 7:
                        ThreadPoolExecutor threadPoolExecutor9 = new ThreadPoolExecutor(3, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(5), new c(str3));
                        ThreadPoolExecutor threadPoolExecutor10 = threadPoolExecutor9;
                        threadPoolExecutor9.allowCoreThreadTimeOut(true);
                        threadPoolExecutor2 = threadPoolExecutor9;
                        break;
                    case '\b':
                        threadPoolExecutor3 = Executors.newScheduledThreadPool(1, new c(str3));
                        i = 1;
                        threadPoolExecutor2 = threadPoolExecutor3;
                        break;
                    default:
                        threadPoolExecutor3 = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(2), new c(str3));
                        i = 1;
                        threadPoolExecutor2 = threadPoolExecutor3;
                        break;
                }
                threadPoolExecutor2.setRejectedExecutionHandler(new a(str3, i));
                hashMap2.put(str2, threadPoolExecutor2);
                threadPoolExecutor4 = threadPoolExecutor2;
            }
            return threadPoolExecutor4;
        }
        return executorService;
    }
}
package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.firebase.iid.zzq;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;

public class FirebaseMessagingService extends com.google.firebase.iid.zzb {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzag(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(bundle.getString("google.c.a.e"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzq(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    @Override // com.google.firebase.iid.zzb
    public void handleIntent(Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            action = "";
        }
        action.hashCode();
        if (action.equals("com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            if (zzag(intent.getExtras())) {
                zzd.zzi(this, intent);
            }
        } else if (!action.equals("com.google.android.c2dm.intent.RECEIVE")) {
            String valueOf = String.valueOf(intent.getAction());
            Log.d("FirebaseMessaging", valueOf.length() != 0 ? "Unknown intent action: ".concat(valueOf) : new String("Unknown intent action: "));
        } else {
            String stringExtra = intent.getStringExtra(RemoteMessageConst.MSGTYPE);
            if (stringExtra == null) {
                stringExtra = "gcm";
            }
            stringExtra.hashCode();
            char c = 65535;
            switch (stringExtra.hashCode()) {
                case -2062414158:
                    if (stringExtra.equals("deleted_messages")) {
                        c = 0;
                        break;
                    }
                    break;
                case 102161:
                    if (stringExtra.equals("gcm")) {
                        c = 1;
                        break;
                    }
                    break;
                case 814694033:
                    if (stringExtra.equals("send_error")) {
                        c = 2;
                        break;
                    }
                    break;
                case 814800675:
                    if (stringExtra.equals("send_event")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    onDeletedMessages();
                    return;
                case 1:
                    if (zzag(intent.getExtras())) {
                        zzd.zzg(this, intent);
                    }
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    extras.remove("androidx.contentpager.content.wakelockid");
                    if (zza.zzad(extras)) {
                        if (zza.zzeq(this).zzs(extras)) {
                            return;
                        }
                        if (zzag(extras)) {
                            zzd.zzj(this, intent);
                        }
                    }
                    onMessageReceived(new RemoteMessage(extras));
                    return;
                case 2:
                    String stringExtra2 = intent.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent.getStringExtra("message_id");
                    }
                    onSendError(stringExtra2, new SendException(intent.getStringExtra("error")));
                    return;
                case 3:
                    onMessageSent(intent.getStringExtra("google.message_id"));
                    return;
                default:
                    String valueOf2 = String.valueOf(stringExtra);
                    Log.w("FirebaseMessaging", valueOf2.length() != 0 ? "Received message with unknown type: ".concat(valueOf2) : new String("Received message with unknown type: "));
                    return;
            }
        }
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    public void onMessageSent(String str) {
    }

    public void onSendError(String str, Exception exc) {
    }

    @Override // com.google.firebase.iid.zzb
    protected final Intent zzn(Intent intent) {
        return zzq.zzbys().zzbyt();
    }

    @Override // com.google.firebase.iid.zzb
    public final boolean zzo(Intent intent) {
        if ("com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
            if (pendingIntent != null) {
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException unused) {
                    Log.e("FirebaseMessaging", "Notification pending intent canceled");
                }
            }
            if (zzag(intent.getExtras())) {
                zzd.zzh(this, intent);
                return true;
            }
            return true;
        }
        return false;
    }
}
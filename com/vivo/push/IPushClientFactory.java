package com.vivo.push;

import android.content.Intent;

public interface IPushClientFactory {
    com.vivo.push.g.aa createReceiveTask(v vVar);

    v createReceiverCommand(Intent intent);

    s createTask(v vVar);
}
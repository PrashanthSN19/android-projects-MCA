package com.example.mysms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;

public class SendSMSRECEIVE extends BroadcastReceiver
{
    public void onReceive(Context c, Intent i)
    {
        for (Object o : (Object[]) i.getExtras().get("pdus"))

            SmsManager.getDefault().sendTextMessage
                    ("+918496840447",
                    null, "Hello Students",
                    null, null);
    }
}

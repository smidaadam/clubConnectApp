package tn.clubconnect.app.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import tn.clubconnect.app.R;

public class NotificationHelper {

    private static final String CHANNEL_ID = "clubconnect_notifications";

    public static void createNotificationChannel(Context context) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "ClubConnect Notifications",
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            channel.setDescription("Notifications about event registrations");

            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }
    }

    public static void showRegistrationNotification(
            Context context,
            String eventName
    ) {

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, CHANNEL_ID)
                        .setSmallIcon(R.drawable.ic_launcher_foreground)
                        .setContentTitle("Registration Successful!")
                        .setContentText("You registered for: " + eventName)
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setAutoCancel(true);

        NotificationManagerCompat.from(context).notify(
                (int) System.currentTimeMillis(),
                builder.build()
        );
    }
}
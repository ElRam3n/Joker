package co.edu.unipiloto.joke

import android.app.IntentService
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import androidx.core.app.NotificationCompat

class DelayedMessageService : IntentService("DelayedMessageService") {

    companion object {
        const val EXTRA_MESSAGE = "message"
        const val NOTIFICATION_ID = 5453
    }

    override fun onHandleIntent(intent: Intent?) {
        // Esperar 10 segundos
        synchronized(this) {
            try {
                Thread.sleep(10000)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }

        // Obtener el texto del intent
        val text = intent?.getStringExtra(EXTRA_MESSAGE)
        if (text != null) {
            showText(text)
        }
    }

    private fun showText(text: String) {


        val builder = NotificationCompat.Builder(this, "default")
            .setSmallIcon(android.R.drawable.sym_def_app_icon)
            .setContentTitle(getString(R.string.question))
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setVibrate(longArrayOf(0, 1000))
            .setAutoCancel(true)


        val actionIntent = Intent(this, MainActivity::class.java)
        val actionPendingIntent = PendingIntent.getActivity(
            this, 0, actionIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // 3. Agregar pending intent al builder
        builder.setContentIntent(actionPendingIntent)

        // 4. Emitir la notificación
        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID, builder.build())
    }
}
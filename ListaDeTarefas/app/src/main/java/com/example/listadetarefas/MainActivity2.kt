package com.example.listadetarefas

import android.content.Intent
import android.media.AudioDeviceInfo
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.media.RingtoneManager
import android.provider.Settings

class MainActivity2 : AppCompatActivity() {
    private lateinit var audioHelper: AudioHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        audioHelper = AudioHelper(this)

        val isSpeakerAvailable = audioHelper.audioOutputAvailable(
            AudioDeviceInfo.TYPE_BUILTIN_SPEAKER)
        val isBluetoothHeadsetConnected = audioHelper.audioOutputAvailable(
            AudioDeviceInfo.TYPE_BLUETOOTH_A2DP)

        audioHelper.registerAudioCallback()


        if (!isBluetoothHeadsetConnected) {
            val intent = with(Intent(Settings.ACTION_BLUETOOTH_SETTINGS)) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)

                putExtra("EXTRA_CONNECTION_ONLY", true)
                putExtra("EXTRA_CLOSE_ON_CONNECT", true)
                putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1)
            }
            startActivity(intent)
        }

        if (isSpeakerAvailable || isBluetoothHeadsetConnected) {
            val notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

            val ringtone = RingtoneManager.getRingtone(this, notification)
            ringtone.play()
        }
    }

}
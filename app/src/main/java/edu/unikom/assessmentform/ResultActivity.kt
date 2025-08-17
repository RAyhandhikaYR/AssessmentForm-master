package edu.unikom.assessmentform

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import edu.unikom.assessmentform.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.fabInfoDeveloper.setOnClickListener {
            showDeveloperInfo()
        }

        // Ambil data dari Intent dengan default "-"
        val nim = intent.getStringExtra("nim") ?: "-"
        val nama = intent.getStringExtra("nama") ?: "-"
        val semester = intent.getStringExtra("semester") ?: "-"
        val device = intent.getStringExtra("device") ?: "-"
        val osDevice = intent.getStringExtra("osDevice") ?: "-"
        val deployment = intent.getStringExtra("deployment") ?: "-"
        val merkHp = intent.getStringExtra("merkHp") ?: "-"
        val internetUsage = intent.getStringExtra("internetUsage") ?: "-"
        val androidStudioInstall = intent.getStringExtra("androidStudioInstall") ?: "-"
        val versiOS = intent.getStringExtra("versiOS") ?: "-"
        val ram = intent.getStringExtra("ram") ?: "-"
        val cpu = intent.getStringExtra("cpu") ?: "-"
        val osHp = intent.getStringExtra("osHp") ?: "-"
        val ukuranHp = intent.getStringExtra("ukuranHp") ?: "-"
        val versiStudio = intent.getStringExtra("versiStudio") ?: "-"

        // Set data ke TextView dengan format yang jelas dan mudah dibaca
        binding.tvNim.text = "NIM: $nim"
        binding.tvNama.text = "Nama: $nama"
        binding.tvSemester.text = "Semester: $semester"
        binding.tvDeviceCoding.text = "Device Coding: $device"
        binding.tvOsDevice.text = "OS Device: $osDevice"
        binding.tvDeployment.text = "Deployment: $deployment"
        binding.tvMerkHp.text = "Merk HP: $merkHp"
        binding.tvInternetUsage.text = "Penggunaan Internet: $internetUsage"
        binding.tvInstallStudio.text = "Install Android Studio: $androidStudioInstall"
        binding.tvVersiOS.text = "Versi OS: $versiOS"
        binding.tvRam.text = "RAM: $ram"
        binding.tvCpu.text = "CPU: $cpu"
        binding.tvOsHp.text = "OS HP: $osHp"
        binding.tvUkuranHp.text = "Ukuran HP: $ukuranHp"
        binding.tvVersiStudio.text = "Versi Studio: $versiStudio"
    }

    private fun showDeveloperInfo() {
        val dialog = BottomSheetDialog(this)
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_developer_info, null)
        dialog.setContentView(view)

        // Set background transparan agar rounded corners terlihat
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // Isi data developer dari strings.xml
        view.findViewById<TextView>(R.id.tvCreatedBy).text = getString(R.string.created_by)
        view.findViewById<TextView>(R.id.tvNamaPengembang).text = getString(R.string.nama_pengembang)
        view.findViewById<TextView>(R.id.tvNimPengembang).text = getString(R.string.nim_pengembang)
        view.findViewById<TextView>(R.id.tvEmailLabel).text = getString(R.string.txt_email)
        view.findViewById<TextView>(R.id.tvEmailPengembang).text = getString(R.string.email_pengembang)
        view.findViewById<TextView>(R.id.tvInstagramLabel).text = getString(R.string.instagram)
        view.findViewById<TextView>(R.id.tvInstagramPengembang).text = getString(R.string.instagram_pengembang)

        dialog.show()
    }
}



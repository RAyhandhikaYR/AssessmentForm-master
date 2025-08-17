package edu.unikom.assessmentform

//NIM : 10122905
//Nama : Rayhandhika Yusuf Rafiansyah
//Kelas : IF13

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import edu.unikom.assessmentform.databinding.ActivityMainBinding
import edu.unikom.assessmentform.adapter.CardDropdownAdapter
import android.view.View
import android.widget.ListView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.content.ContextCompat
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.R as MaterialR


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val semesterOptions = listOf(
        "Semester I", "Semester II", "Semester III", "Semester IV",
        "Semester V", "Semester VI", "Semester VII", "Semester VIII",
        "Semester IX", "Semester X", "Semester XI", "Semester XII"
    )
    private val deviceOptions = listOf("PC Desktop", "Laptop", "Tidak Punya")
    private val osDeviceOptions = listOf("Windows", "Linux", "Mac OS")
    private val deploymentOptions = listOf("Emulator", "Device Kabel", "Device Wifi", "Tidak Bisa Deploy")
    private val merkHpOptions = listOf(
        "Samsung", "Xiaomi", "Oppo", "Vivo", "Realme", "Apple", "Asus",
        "Sony", "Huawei", "Nokia", "Honor", "Infinix", "iqoo", "Redmi", "Pixel"
    )
    private val internetUsageOptions = listOf("Tethering HP Sendiri", "Wifi Sendiri", "Wifi Nebeng", "Tidak Punya")
    private val androidStudioInstallOptions = listOf("Sudah", "Belum", "Tidak Bisa")

    private var selectedPositions = mutableMapOf<String, Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupDropdown(binding.drpSemester, "Pilih Semester", semesterOptions)
        setupDropdown(binding.drpDevice, "Device yang digunakan untuk coding", deviceOptions)
        setupDropdown(binding.drpOsDevice, "OS dari Device yang digunakan", osDeviceOptions)
        setupDropdown(binding.drpDeployment, "Deployment", deploymentOptions)
        setupDropdown(binding.drpMerkHp, "Merk HP", merkHpOptions)
        setupDropdown(binding.drpInternet, "Penggunaan Internet Ketika Ngoding?", internetUsageOptions)
        setupDropdown(binding.drpInstall, "Sudah install Android Studio?", androidStudioInstallOptions)

        binding.btnSubmit.setOnClickListener {
            submitData()
        }

        // Tambahkan TextWatcher untuk semua input
        listOf(
            binding.edtNim, binding.edtNama, binding.edtVersiOS,
            binding.edtRam, binding.edtCpu, binding.edtOsHp,
            binding.edtUkuranHp, binding.edtVersiStudio,
            binding.drpSemester, binding.drpDevice, binding.drpOsDevice,
            binding.drpDeployment, binding.drpMerkHp, binding.drpInternet,
            binding.drpInstall
        ).forEach { input ->
            input.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) = checkFormValidity()
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })
        }

        // Cek awal
        checkFormValidity()
    }

    private fun setupDropdown(
        editText: com.google.android.material.textfield.TextInputEditText,
        title: String,
        options: List<String>
    ) {
        editText.setOnClickListener {
            showDropdownBottomSheet(title, options) { selectedItem, position ->
                editText.setText(selectedItem)
                selectedPositions[title] = position
                checkFormValidity()
            }
        }
    }

    private fun showDropdownBottomSheet(
        title: String,
        options: List<String>,
        onItemSelected: (String, Int) -> Unit
    ) {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.dialog_dropdown, null)

        val txtTitle = view.findViewById<TextView>(R.id.txtTitle)
        txtTitle.text = title

        val listView = view.findViewById<ListView>(R.id.listViewDropdown)
        val adapter = CardDropdownAdapter(this, options)

        val selectedPos = selectedPositions[title] ?: -1
        adapter.setSelectedPosition(selectedPos)

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            adapter.setSelectedPosition(position)
            onItemSelected(options[position], position)
            bottomSheetDialog.dismiss()
        }

        bottomSheetDialog.setContentView(view)
        bottomSheetDialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val bottomSheet = bottomSheetDialog.findViewById<View>(MaterialR.id.design_bottom_sheet)
        bottomSheet?.background = ContextCompat.getDrawable(this, R.drawable.bg_bottom_sheet_rounded)
        bottomSheet?.let { ViewCompat.setElevation(it, 0f) }
        bottomSheet?.let {
            val behavior = BottomSheetBehavior.from(it)
            behavior.peekHeight = BottomSheetBehavior.PEEK_HEIGHT_AUTO
            behavior.isFitToContents = true
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
        }

        bottomSheetDialog.show()
    }

    private fun checkFormValidity() {
        val inputs = listOf(
            binding.edtNim.text.toString(),
            binding.edtNama.text.toString(),
            binding.edtVersiOS.text.toString(),
            binding.edtRam.text.toString(),
            binding.edtCpu.text.toString(),
            binding.edtOsHp.text.toString(),
            binding.edtUkuranHp.text.toString(),
            binding.edtVersiStudio.text.toString(),
            binding.drpSemester.text.toString(),
            binding.drpDevice.text.toString(),
            binding.drpOsDevice.text.toString(),
            binding.drpDeployment.text.toString(),
            binding.drpMerkHp.text.toString(),
            binding.drpInternet.text.toString(),
            binding.drpInstall.text.toString()
        )

        val isValid = inputs.all { it.isNotBlank() }

        binding.btnSubmit.isEnabled = isValid
        binding.btnSubmit.setBackgroundColor(
            ContextCompat.getColor(
                this,
                if (isValid) R.color.colorPrimary else android.R.color.darker_gray
            )
        )
    }

    private fun submitData() {
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("nim", binding.edtNim.text.toString())
            putExtra("nama", binding.edtNama.text.toString())
            putExtra("versiOS", binding.edtVersiOS.text.toString())
            putExtra("ram", binding.edtRam.text.toString())
            putExtra("cpu", binding.edtCpu.text.toString())
            putExtra("osHp", binding.edtOsHp.text.toString())
            putExtra("ukuranHp", binding.edtUkuranHp.text.toString())
            putExtra("versiStudio", binding.edtVersiStudio.text.toString())

            putExtra("semester", binding.drpSemester.text.toString())
            putExtra("device", binding.drpDevice.text.toString())
            putExtra("osDevice", binding.drpOsDevice.text.toString())
            putExtra("deployment", binding.drpDeployment.text.toString())
            putExtra("merkHp", binding.drpMerkHp.text.toString())
            putExtra("internetUsage", binding.drpInternet.text.toString())
            putExtra("androidStudioInstall", binding.drpInstall.text.toString())
        }
        startActivity(intent)
    }
}

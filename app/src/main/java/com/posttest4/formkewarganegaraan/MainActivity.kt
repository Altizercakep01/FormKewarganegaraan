package com.posttest4.formkewarganegaraan

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.posttest4.formkewarganegaraan.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var wargaDao: WargaDao
    private lateinit var wargaAdapter: WargaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wargaDao = AppDatabase.getDatabase(this).wargaDao()

        wargaAdapter = WargaAdapter(emptyList())
        binding.rvDaftarWarga.layoutManager = LinearLayoutManager(this)
        binding.rvDaftarWarga.adapter = wargaAdapter

        observeWargaData()

        binding.btnSimpanData.setOnClickListener { simpanData() }
        binding.btnResetData.setOnClickListener { konfirmasiResetData() }
    }

    private fun simpanData() {
        val namaLengkap = binding.etNamaLengkap.text.toString().trim()
        val nik = binding.etNIK.text.toString().trim()
        val jalan = binding.etJalan.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRT.text.toString().trim()
        val rw = binding.etRW.text.toString().trim()

        val selectedGenderId = binding.rgJenisKelamin.checkedRadioButtonId
        val jenisKelamin = if (selectedGenderId != -1) {
            findViewById<RadioButton>(selectedGenderId).text.toString()
        } else {
            ""
        }

        val statusPernikahan = binding.spStatusPernikahan.selectedItem.toString()

        if (namaLengkap.isEmpty() || nik.isEmpty() || jalan.isEmpty() || kabupaten.isEmpty() ||
            kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || jenisKelamin.isEmpty()) {

            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val newWarga = Warga(
            namaLengkap = namaLengkap,
            nik = nik,
            jalan = jalan,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = statusPernikahan
        )

        lifecycleScope.launch {
            try {
                wargaDao.insert(newWarga)
                Toast.makeText(this@MainActivity, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                clearForm()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Gagal menyimpan data: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun konfirmasiResetData() {
        AlertDialog.Builder(this)
            .setTitle("Reset Data")
            .setMessage("Apakah Anda yakin ingin menghapus SEMUA data warga?")
            .setPositiveButton("Ya, Hapus") { dialog, which ->
                resetData()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun resetData() {
        lifecycleScope.launch {
            try {
                wargaDao.deleteAll()
                Toast.makeText(this@MainActivity, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Gagal mereset data: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun clearForm() {
        binding.etNamaLengkap.text.clear()
        binding.etNIK.text.clear()
        binding.etJalan.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRT.text.clear()
        binding.etRW.text.clear()
        binding.rgJenisKelamin.check(R.id.rbLakiLaki)
        binding.spStatusPernikahan.setSelection(0)
    }
    private fun observeWargaData() {
        lifecycleScope.launch {
            wargaDao.getAllWarga().collectLatest { wargaList ->
                wargaAdapter.setData(wargaList)
                updateEmptyView(wargaList.isEmpty())
            }
        }
    }

    private fun updateEmptyView(isEmpty: Boolean) {
        if (isEmpty) {
            binding.tvDaftarEmpty.visibility = View.VISIBLE
            binding.rvDaftarWarga.visibility = View.GONE
        } else {
            binding.tvDaftarEmpty.visibility = View.GONE
            binding.rvDaftarWarga.visibility = View.VISIBLE
        }
    }
}
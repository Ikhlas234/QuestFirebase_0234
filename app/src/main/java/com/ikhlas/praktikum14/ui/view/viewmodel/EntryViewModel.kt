package com.ikhlas.praktikum14.ui.view.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ikhlas.praktikum14.modeldata.DetailSiswa
import com.ikhlas.praktikum14.modeldata.UIStateSiswa
import com.ikhlas.praktikum14.modeldata.toDataSiswa
import com.ikhlas.praktikum14.repositori.RepositorySiswa

class EntryViewModel(private val repositorySiswa: RepositorySiswa): ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    fun updateUiState(detailSiswa: DetailSiswa) {
        val valid = detailSiswa.nama.isNotBlank() &&
                detailSiswa.alamat.isNotBlank() &&
                detailSiswa.telpon.isNotBlank()
        println("DEBUG_SISWA: updateUiState: $detailSiswa, isEntryValid=$valid")
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = valid
        )
    }

    fun updateNama(nama: String) {
        val current = uiStateSiswa.detailSiswa
        val updated = current.copy(nama = nama)
        updateUiState(updated)
    }

    fun updateAlamat(alamat: String) {
        val current = uiStateSiswa.detailSiswa
        val updated = current.copy(alamat = alamat)
        updateUiState(updated)
    }

    fun updateTelpon(telpon: String) {
        val current = uiStateSiswa.detailSiswa
        val updated = current.copy(telpon = telpon)
        updateUiState(updated)
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa(): Boolean {
        println("DEBUG_SISWA: addSiswa called, isEntryValid=${uiStateSiswa.isEntryValid}, detail=${uiStateSiswa.detailSiswa}")
        return if (uiStateSiswa.isEntryValid) {
            try {
                repositorySiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
                println("DEBUG_SISWA: postDataSiswa success")
                true
            } catch (e: Exception) {
                println("DEBUG_SISWA: postDataSiswa failed: ${e.message}")
                e.printStackTrace()
                false
            }
        } else {
            println("DEBUG_SISWA: addSiswa rejected because isEntryValid is false")
            false
        }
    }
}

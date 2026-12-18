package com.example.myfirebase.repositori

import com.example.myfirebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun updateSiswa(siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    private fun DocumentSnapshot.toSiswa(): Siswa = Siswa(
        id = getLong("id") ?: 0L,
        nama = getString("nama") ?: "",
        alamat = getString("alamat") ?: "",
        telpon = getString("telpon") ?: ""
    )

    private fun Siswa.toMap(): Map<String, Any> = hashMapOf(
        "id" to id,
        "nama" to nama,
        "alamat" to alamat,
        "telpon" to telpon
    )

    override suspend fun getDataSiswa(): List<Siswa> {
        return collection.get().await().documents
            .map { it.toSiswa() }
            .sortedBy { it.nama.lowercase() }
    }

    override suspend fun getSiswaById(id: Long): Siswa? {
        val doc = collection.document(id.toString()).get().await()
        return if (doc.exists()) doc.toSiswa() else null
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        // id 0 berarti data baru -> buat id unik, dipakai juga sebagai id dokumen
        val newId = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
        val data = siswa.copy(id = newId)
        collection.document(newId.toString()).set(data.toMap()).await()
    }

    override suspend fun updateSiswa(siswa: Siswa) {
        collection.document(siswa.id.toString()).set(siswa.toMap()).await()
    }

    override suspend fun deleteSiswa(id: Long) {
        collection.document(id.toString()).delete().await()
    }
}

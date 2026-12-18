# QuestFirebase_0025

Aplikasi Android **Data Siswa** (Kotlin + Jetpack Compose + Firebase Firestore) dengan fitur CRUD:
daftar siswa, tambah, detail, edit, dan hapus.

## Arsitektur
- `modeldata/` — `Siswa`, `DetailSiswa`, `UIStateSiswa`
- `repositori/` — `RepositorySiswa` + `FirebaseRepositorySiswa` (Firestore, koleksi `siswa`), `ContainerApp`, `AplikasiDataSiswa`
- `viewmodel/` — `HomeViewModel`, `EntryViewModel`, `DetailViewModel`, `EditViewModel`, `PenyediaViewModel`
- `view/` — layar Compose (`HalamanHome/Entry/Detail/Edit`), `SiswaTopAppBar`
- `view/route/` — destinasi navigasi, `view/controllNavigasi/PetaNavigasi.kt` — NavHost

## Cara menjalankan
1. Buat project di [Firebase Console](https://console.firebase.google.com), tambahkan aplikasi Android dengan package `com.example.myfirebase`.
2. Aktifkan **Cloud Firestore** (mode test untuk pengembangan).
3. Unduh `google-services.json` dan letakkan di folder `app/`.
4. Buka folder ini di Android Studio, Sync Gradle, lalu Run.

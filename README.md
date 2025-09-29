# PeduliDonasi - Aplikasi Donasi Bencana

Aplikasi Android untuk donasi bencana dengan integrasi Midtrans payment gateway.

## Fitur Aplikasi

### 🏠 Beranda Peduli Donasi
- Menampilkan informasi bencana terkini dari BMKG
- Peta interaktif lokasi bencana
- Daftar kampanye donasi yang sedang berjalan
- Ringkasan saldo donasi pengguna

### 📋 Detail Bencana
- Informasi detail tentang bencana tertentu (lokasi, skala, dampak)
- Kebutuhan mendesak
- Tombol donasi yang menonjol

### 💰 Formulir Donasi
- Pilihan jumlah donasi
- Opsi untuk menambahkan pesan
- Pilihan metode pembayaran melalui Midtrans Sandbox:
  - Bank Transfer (BCA, BNI, BRI, Mandiri)
  - E-Wallet (GoPay, OVO, DANA)
  - QRIS

### 📊 Riwayat Donasi
- Daftar riwayat donasi yang telah dilakukan
- Detail transaksi lengkap
- Status pembayaran real-time

## Teknologi yang Digunakan

### Android App
- **Language**: Java
- **UI Framework**: Material Design
- **Payment Gateway**: Midtrans SDK
- **Network**: Retrofit, OkHttp
- **Maps**: Google Maps API
- **Image Loading**: Glide

### Backend API
- **Framework**: Laravel 10
- **Database**: MySQL
- **Payment Gateway**: Midtrans PHP SDK
- **API**: RESTful API

## Struktur Proyek

```
PeduliDonasi/
├── app/                          # Android Application
│   ├── src/main/java/com/example/iniprojectpbp/
│   │   ├── MainActivity.java     # Splash screen
│   │   ├── HomeActivity.java     # Beranda utama
│   │   ├── DetailBencanaActivity.java    # Detail bencana
│   │   ├── FormDonasiActivity.java       # Form donasi
│   │   ├── RiwayatDonasiActivity.java    # Riwayat donasi
│   │   ├── DetailDonasiActivity.java     # Detail donasi
│   │   ├── Gempa.java           # Model data gempa
│   │   ├── Donasi.java          # Model data donasi
│   │   ├── Kampanye.java        # Model data kampanye
│   │   ├── ApiService.java      # Interface API
│   │   ├── ApiClient.java       # Client API
│   │   └── Adapters/            # RecyclerView adapters
│   └── src/main/res/
│       ├── layout/              # Layout files
│       ├── drawable/            # Drawable resources
│       └── values/              # Colors, strings, etc.
└── backend-api/laravel/         # Laravel Backend
    ├── app/Http/Controllers/    # API Controllers
    ├── app/Models/              # Eloquent Models
    ├── database/migrations/     # Database migrations
    ├── routes/api.php           # API routes
    └── config/                  # Configuration files
```

## Instalasi dan Setup

### Android App

1. **Clone repository**
   ```bash
   git clone <repository-url>
   cd PeduliDonasi
   ```

2. **Buka project di Android Studio**
   - Import project sebagai Android project
   - Tunggu sync dependencies selesai

3. **Konfigurasi API URL**
   - Edit `ApiClient.java`
   - Ganti `BASE_URL` dengan URL API backend Anda

4. **Konfigurasi Midtrans**
   - Edit `FormDonasiActivity.java`
   - Ganti `client key` dengan client key Midtrans Anda

5. **Build dan Run**
   - Build project
   - Install di device/emulator

### Backend API (Laravel)

1. **Setup Laravel**
   ```bash
   cd backend-api/laravel
   composer install
   cp .env.example .env
   php artisan key:generate
   ```

2. **Konfigurasi Database**
   - Edit `.env` file
   - Set database credentials
   ```env
   DB_CONNECTION=mysql
   DB_HOST=127.0.0.1
   DB_PORT=3306
   DB_DATABASE=pedulidonasi
   DB_USERNAME=root
   DB_PASSWORD=your_password
   ```

3. **Konfigurasi Midtrans**
   - Edit `.env` file
   ```env
   MIDTRANS_SERVER_KEY=SB-Mid-server-xxxxxxxx
   MIDTRANS_CLIENT_KEY=SB-Mid-client-xxxxxxxx
   MIDTRANS_IS_PRODUCTION=false
   ```

4. **Setup Database**
   ```bash
   php artisan migrate
   php artisan db:seed --class=KampanyeSeeder
   ```

5. **Jalankan Server**
   ```bash
   php artisan serve
   ```

## Konfigurasi Midtrans

### 1. Daftar Akun Midtrans
- Kunjungi [Midtrans](https://midtrans.com/)
- Daftar akun merchant
- Dapatkan Server Key dan Client Key

### 2. Konfigurasi Android
```java
// Di FormDonasiActivity.java
SdkUIFlowBuilder.init()
    .setClientKey("SB-Mid-client-xxxxxxxx") // Ganti dengan client key Anda
    .setContext(this)
    .setMerchantBaseUrl("https://your-api-domain.com/")
    .enableLog(true)
    .setColorTheme(new CustomColorTheme("#FFE51255", "#B61516", "#FFE51255"))
    .buildSDK();
```

### 3. Konfigurasi Backend
```env
# Di .env Laravel
MIDTRANS_SERVER_KEY=SB-Mid-server-xxxxxxxx
MIDTRANS_CLIENT_KEY=SB-Mid-client-xxxxxxxx
MIDTRANS_IS_PRODUCTION=false
```

### 4. Setup Webhook
- Di Midtrans Dashboard, set webhook URL ke:
  `https://your-api-domain.com/api/midtrans/notification`

## API Documentation

### Endpoints

#### Kampanye
- `GET /api/kampanye` - Daftar kampanye aktif
- `GET /api/kampanye/{id}` - Detail kampanye

#### Donasi
- `POST /api/donasi/create` - Buat transaksi donasi
- `GET /api/donasi/riwayat/{userId}` - Riwayat donasi user
- `GET /api/donasi/status/{orderId}` - Status transaksi

#### User
- `GET /api/user/saldo/{userId}` - Saldo donasi user

### Request/Response Examples

#### Create Donation
```json
POST /api/donasi/create
{
    "kampanye_id": "1",
    "user_id": "user123",
    "jumlah": 100000,
    "pesan": "Semoga bermanfaat",
    "metode_pembayaran": "bank_transfer"
}

Response:
{
    "success": true,
    "message": "Transaksi berhasil dibuat",
    "order_id": "PD16409952001234",
    "token": "snap_token_here",
    "data": { ... }
}
```

## Testing

### Android Testing
- Unit tests untuk business logic
- UI tests untuk user interactions
- Integration tests untuk API calls

### Backend Testing
```bash
php artisan test
```

## Deployment

### Android App
1. Build release APK
2. Sign dengan keystore
3. Upload ke Google Play Store

### Backend API
1. Deploy ke server (Heroku, DigitalOcean, dll)
2. Set environment variables
3. Setup SSL certificate
4. Configure domain dan webhook

## Troubleshooting

### Common Issues

1. **Midtrans Integration Error**
   - Pastikan client key dan server key benar
   - Check network connectivity
   - Verify webhook URL

2. **API Connection Error**
   - Check API URL di `ApiClient.java`
   - Verify backend server running
   - Check network permissions di AndroidManifest.xml

3. **Database Error**
   - Run migrations: `php artisan migrate`
   - Check database credentials
   - Verify database exists

## Contributing

1. Fork repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## License

This project is licensed under the MIT License.

## Contact

For questions or support, please contact:
- Email: support@pedulidonasi.com
- Website: https://pedulidonasi.com

## Acknowledgments

- BMKG for earthquake data API
- Midtrans for payment gateway
- Laravel community for excellent documentation
- Material Design for UI components

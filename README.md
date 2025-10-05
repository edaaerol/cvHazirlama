# 📄 Java PDF CV Creator (cvHazirla)

Bu proje, **Apache PDFBox** kütüphanesini kullanarak otomatik olarak profesyonel bir **özgeçmiş (CV)** PDF dosyası oluşturur.  
Kullanıcı bilgileri, iletişim bilgileri, iş deneyimleri, eğitim geçmişi ve yetenekler PDF üzerinde biçimlendirilmiş şekilde yazdırılır.

---

## 🚀 Özellikler

- PDF dosyasına yazı, başlık, çizgi ve resim ekleme  
- Türkçe karakter desteği (Arial fontu ile)  
- Yerel bir profil fotoğrafını otomatik olarak PDF'e ekleme  
- Temel CV formatı (İletişim bilgileri, özet, deneyim, eğitim, yetenekler)  
- `PDFBox` ile dinamik sayfa içeriği oluşturma  

---

## 🧰 Kullanılan Teknolojiler

- **Java 17+**
- **Apache PDFBox 2.x**
- **TrueType Font (Arial.ttf)**
- **Local File IO (image ekleme için)**

---

## 📦 Gereksinimler

Bu projeyi çalıştırmadan önce aşağıdaki gereksinimlerin sağlandığından emin ol:

1. **Java JDK 17** veya üzeri yüklü olmalı  
2. **Apache PDFBox** kütüphanesi projeye eklenmeli  
   - Eğer Maven kullanıyorsan, `pom.xml` dosyasına şu bağımlılığı ekle:

```xml
<dependency>
    <groupId>org.apache.pdfbox</groupId>
    <artifactId>pdfbox</artifactId>
    <version>2.0.30</version>
</dependency>
```

3. `C:/Windows/Fonts/arial.ttf` ve `arialbd.ttf` dosyaları sisteminde bulunmalı  
4. Fotoğraf eklemek istiyorsan aşağıdaki dosyalardan biri bulunmalı:
   - `images/cvImage.png`
   - `src/images/cvImage.png`
   - `cvImage.png`

---

## 🖥️ Kullanım

Projeyi derleyip çalıştırmak için:

```bash
javac cvHazirla.java
java cvHazirla
```

Başarılı çalıştırma sonrası terminalde şu mesajı göreceksin:

```
Ozgecmis basariyla olusturuldu: ozgecmis.pdf
```

Aynı dizinde `ozgecmis.pdf` dosyası oluşur.

---

## 🖼️ Örnek Çıktı

PDF içeriği şu bölümlerden oluşur:

- **Başlık ve İsim**
- **İletişim Bilgileri**
- **Özet**
- **İş Deneyimi**
- **Eğitim**
- **Yetenekler**

---

## 📁 Proje Yapısı

```
📦 cvHazirla
 ┣ 📜 cvHazirla.java
 ┣ 📁 images/
 ┃   ┗ 🖼️ cvImage.png
 ┗ 📄 ozgecmis.pdf (oluşturulan dosya)
```

---

## ✍️ Yazar

**Eda Erol**  
📧 [edaeroll39@gmail.com](mail:edaeroll39@gmail.com)  
🌐 [GitHub Profili](https://github.com/edaaerol)

---

## ⚖️ Lisans

Bu proje **MIT Lisansı** altında sunulmaktadır.  
İstediğin gibi kullanabilir, düzenleyebilir ve paylaşabilirsin.

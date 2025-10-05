import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.IOException;
import java.io.File;

public class cvHazirla {

    public static void main(String[] args) {
        try {
            createCV();
            System.out.println("Ozgecmis basariyla olusturuldu: ozgecmis.pdf");
        } catch (IOException e) {
            System.err.println("Hata: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createCV() throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        // Turkce karakter destegi icin sistem fontunu yukle
        PDType0Font font = PDType0Font.load(document, new File("C:/Windows/Fonts/arial.ttf"));
        PDType0Font fontBold = PDType0Font.load(document, new File("C:/Windows/Fonts/arialbd.ttf"));

        PDPageContentStream contentStream = new PDPageContentStream(document, page);

        float margin = 50;
        float yPosition = page.getMediaBox().getHeight() - margin;
        float lineHeight = 15;

        // Fotograf ekle (Yerel dosyadan)
        try {
            // images klasorununden cvImage.png dosyasini yukle
            File imageFile = new File("images/cvImage.png");

            // Dosya yoksa alternatif yolları dene
            if (!imageFile.exists()) {
                imageFile = new File("cvImage.png");
            }
            if (!imageFile.exists()) {
                imageFile = new File("src/images/cvImage.png");
            }

            if (imageFile.exists()) {
                PDImageXObject image = PDImageXObject.createFromFile(imageFile.getAbsolutePath(), document);

                float imageWidth = 80;
                float imageHeight = 80;
                float imageX = page.getMediaBox().getWidth() - margin - imageWidth;
                float imageY = yPosition - imageHeight;

                contentStream.drawImage(image, imageX, imageY, imageWidth, imageHeight);
            } else {
                System.out.println("Fotograf bulunamadi. PDF fotograf olmadan olusturuluyor.");
            }
        } catch (Exception e) {
            System.out.println("Fotograf yuklenemedi: " + e.getMessage());
        }

        // Baslik - Isim
        contentStream.beginText();
        contentStream.setFont(fontBold, 24);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("EDA EROL");
        contentStream.endText();
        yPosition -= 30;

        // Iletisim Bilgileri
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Email: edaeroll39@gmail.com");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("GitHup: https://github.com/edaaerol");
        contentStream.endText();
        yPosition -= lineHeight;


        contentStream.beginText();
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Telefon: +90 555 555 00 55");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Adres: Kirklareli, Turkiye");
        contentStream.endText();
        yPosition -= lineHeight + 10;

        // Cizgi
        contentStream.setLineWidth(1f);
        contentStream.moveTo(margin, yPosition);
        contentStream.lineTo(page.getMediaBox().getWidth() - margin, yPosition);
        contentStream.stroke();
        yPosition -= 20;

        // Ozet
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("ÖZET");
        contentStream.endText();
        yPosition -= lineHeight + 5;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("8 yillik deneyime sahip yazilim muhendisi.");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Java, Python ve web teknolojilerinde uzman. ");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Takim calismasina yatkin, problem cozme becerisi yuksek ve profesyonel.");
        contentStream.endText();
        yPosition -= lineHeight + 15;

        // Is Deneyimi
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("İŞ DENEYİMİ");
        contentStream.endText();
        yPosition -= lineHeight + 10;

        // Is 1
        contentStream.beginText();
        contentStream.setFont(fontBold, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Yazılım Geliştirme Uzmanı");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Microsoft - (2023 – Devam Ediyor)");
        contentStream.endText();
        yPosition -= lineHeight + 3;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- .NET ve C# ile kurumsal uygulama geliştirme");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Azure üzerinde mikro servis projeleri");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Agile ekiplerinde kod inceleme ve mentorluk");
        contentStream.endText();
        yPosition -= lineHeight + 10;

        // Is 2
        contentStream.beginText();
        contentStream.setFont(fontBold, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("iOS Uygulama Geliştirici");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Apple - (2021 – 2023)");
        contentStream.endText();
        yPosition -= lineHeight + 3;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Swift ile mobil uygulama backend API gelistirme");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Swift ile mobil uygulama geliştirme ve App Store yayınlama");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- UI/UX ekibiyle modern arayüz tasarımı");
        contentStream.endText();
        yPosition -= lineHeight + 10;

        // Is 3
        contentStream.beginText();
        contentStream.setFont(fontBold, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Yazılım Mühendisi");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("ASELSAN - (2019 - 2021) ");
        contentStream.endText();
        yPosition -= lineHeight + 3;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Savunma projelerinde C/C++ ile gömülü yazılım geliştirme");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Donanım-yazılım entegrasyonu ve performans optimizasyonu");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin + 10, yPosition);
        contentStream.showText("- Güvenlik standartlarına uygun test ve hata ayıklama");
        contentStream.endText();
        yPosition -= lineHeight + 15;

        // Egitim
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("EĞİTİM");
        contentStream.endText();
        yPosition -= lineHeight + 10;

        contentStream.beginText();
        contentStream.setFont(fontBold, 11);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Yazılım Mühendisliği, Lisans");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Kırklareli Üniversitesi | 2015 - 2019");
        contentStream.endText();
        yPosition -= lineHeight + 15;

        // Yetenekler
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("YETENEKLER");
        contentStream.endText();
        yPosition -= lineHeight + 5;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Programlama Dilleri: C, C++, C#, Swift, Objective-C, Java");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Araçlar & Teknolojiler: Git, Jira, Confluence, Firebase, CloudKit");
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.setFont(font, 10);
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Metodolojiler ve Çalışma Biçimleri:" +
                "Agile / Scrum proje yönetimi" +
                "Kod inceleme (Code Review) süreçleri" );
        contentStream.endText();
        yPosition -= lineHeight;

        contentStream.beginText();
        contentStream.newLineAtOffset(margin, yPosition);
        contentStream.showText("Platformlar: iOS Development, .NET Framework, Azure Cloud");
        contentStream.endText();

        contentStream.close();

        document.save("ozgecmis.pdf");
        document.close();
    }
}
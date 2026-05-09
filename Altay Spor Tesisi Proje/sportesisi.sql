-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Anamakine: 127.0.0.1
-- Üretim Zamanı: 30 Ara 2024, 19:58:13
-- Sunucu sürümü: 10.4.32-MariaDB
-- PHP Sürümü: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Veritabanı: `sportesisi`
--

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `basketbolantrenorleri`
--

CREATE TABLE `basketbolantrenorleri` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `telefonNo` text NOT NULL,
  `antrenorCV` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `basketbolantrenorleri`
--

INSERT INTO `basketbolantrenorleri` (`id`, `ad`, `soyad`, `mail`, `telefonNo`, `antrenorCV`) VALUES
(1, 'Ece ', 'Uzel', 'eceuzel@gmail.com', '0507 357 5673', 'Ece Uzel\r\n\r\nIs Deneyimi: \r\nBasketbol Antrenoru, Efes Pilsen Spor Kulubu\r\nMart 2019 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Lig ve turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nBasketbol Antrenoru, Efes Pilsen Spor Kulubu\r\nMayis 2015 - Subat 2018\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(2, 'Murat', 'Alperen', 'muratalperen@gmail.com', '0533 576 8732', 'Murat Alperen\r\n\r\nIs Deneyimi: \r\nBasketbol Antrenoru, Efes Pilsen Spor Kulubu\r\nMart 2019 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Lig ve turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nBasketbol Antrenoru, Efes Pilsen Spor Kulubu\r\nMayis 2015 - Subat 2018\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `futbolantrenorleri`
--

CREATE TABLE `futbolantrenorleri` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `telefonNo` text NOT NULL,
  `antrenorCV` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `futbolantrenorleri`
--

INSERT INTO `futbolantrenorleri` (`id`, `ad`, `soyad`, `mail`, `telefonNo`, `antrenorCV`) VALUES
(1, 'Talha', 'Gurun', 'talhagurun@gmail.com', '0535 597 1111', 'Talha Gurun\r\n\r\nIs Deneyimi: \r\nFutbol Antrenoru, Galatasaray Spor Klubu\r\nMart 2023 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Lig ve turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nFutbol Antrnoru, Galatasaray Spor Klubu\r\nMayis 2021 - Subat 2023\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(2, 'Bugra', 'Gurun', 'bugragurun@gmail.com', '0537 597 1513', 'Bugra Gurun\r\n\r\nIs Deneyimi: \r\nFutbol Antrenoru, Galatasaray Spor Klubu\r\nMart 2023 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Lig ve turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nFutbol Antrnoru, Galatasaray Spor Klubu\r\nMayis 2021 - Subat 2023\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(4, 'Zeynep', 'Kalay', 'zeynepkly@gmail.com', '0576 456 6587', 'Zeynep Kalay\r\n\r\nIs Deneyimi: \r\nFutbol Antrenoru, Galatasaray Spor Klubu\r\nMart 2023 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Lig ve turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nFutbol Antrnoru, Galatasaray Spor Klubu\r\nMayis 2021 - Subat 2023\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `kartingantrenorleri`
--

CREATE TABLE `kartingantrenorleri` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `telefonNo` text NOT NULL,
  `antrenorCV` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `kartingantrenorleri`
--

INSERT INTO `kartingantrenorleri` (`id`, `ad`, `soyad`, `mail`, `telefonNo`, `antrenorCV`) VALUES
(1, 'Samet', 'Yerseven', 'sametyrsvn@gmail.com', '0507 382 6422', 'Samet Yerseven\r\n\r\nIs Deneyimi: \r\nKarting Antrenoru, TOSFED\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nKarting Antrenoru, TOSFED\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(2, 'Sadik Emin', 'Kaymaz', 'eminkymaz@gmail.com', '0545 675 2534', 'Sadik Emin Kaymaz\r\n\r\nIs Deneyimi: \r\nKarting Antrenoru, TOSFED\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nKarting Antrenoru, TOSFED\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(3, 'Nehir', 'Ay', 'nehiray5@gmail.com', '0534 634 3424', 'Nehir Ay\r\n\r\nIs Deneyimi: \r\nKarting Antrenoru, TOSFED\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nKarting Antrenoru, TOSFED\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `propaket`
--

CREATE TABLE `propaket` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `kayitTarihi` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `propaket`
--

INSERT INTO `propaket` (`id`, `ad`, `soyad`, `mail`, `kayitTarihi`) VALUES
(1, 'Ece', 'Atasoy', 'eceatasoy@gmail.com', '11.05.2024'),
(2, 'Ozgur', 'Cevik', 'ozgurcvk@gmail.com', '17.08.2024'),
(3, 'Edis', 'Aymak', 'edisaymak@gmail.com', '19.04.2024'),
(4, 'Ayca', 'Anli', 'aycaanli17@gmail.com', '01.12.2024'),
(5, 'Osman', 'Polat', 'osmanplt5@gmail.com', '29.12.2024');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `standartpaket`
--

CREATE TABLE `standartpaket` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `kayitTarihi` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `standartpaket`
--

INSERT INTO `standartpaket` (`id`, `ad`, `soyad`, `mail`, `kayitTarihi`) VALUES
(1, 'Zehra', 'Ayca', 'zehraayc@gmail.com', '15.05.2023'),
(2, 'Dilek', 'Malaz', 'dilekmlz5@gmail.com', '05.07.2024'),
(3, 'Mustafa', 'Halak', 'mustafahalak@gmail.com', '09.11.2024'),
(4, 'Yaren', 'Baskurt', 'yarenbaskrt@gmail.com', '11.12.2023'),
(5, 'Vesile Su', 'Akyol', 'vesileakyl@gmail.com', '04.03.2024'),
(7, 'Kubra ', 'Aslan', 'kubrasln@gmail.com', '14.11.2024');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `temelpaket`
--

CREATE TABLE `temelpaket` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `kayitTarihi` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `temelpaket`
--

INSERT INTO `temelpaket` (`id`, `ad`, `soyad`, `mail`, `kayitTarihi`) VALUES
(1, 'Deniz', 'Yalcin', 'deniz_yalcin@gmail.com', '17.07.2024'),
(2, 'Enes', 'Cevik', 'enescvk@gmail.com', '15.11.2024'),
(3, 'Buse Nur', 'Alaylar', 'busealy7@gmail.com', '29.09.2023'),
(4, 'Serkan', 'Oztok', 'serkanoztok@gmail.com', '23.01.2024'),
(5, 'Mazhar', 'Yalinay', 'mazharyalin_3@gmail.com', '27.11.2024');

-- --------------------------------------------------------

--
-- Tablo için tablo yapısı `yuzmeantrenorleri`
--

CREATE TABLE `yuzmeantrenorleri` (
  `id` int(11) NOT NULL,
  `ad` text NOT NULL,
  `soyad` text NOT NULL,
  `mail` text NOT NULL,
  `telefonNo` text NOT NULL,
  `antrenorCV` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_turkish_ci;

--
-- Tablo döküm verisi `yuzmeantrenorleri`
--

INSERT INTO `yuzmeantrenorleri` (`id`, `ad`, `soyad`, `mail`, `telefonNo`, `antrenorCV`) VALUES
(1, 'Ece ', 'Kilinc', 'ecekilinc@gmail.com', '0535 976 2365', 'Ece Kilinc\r\n\r\nIs Deneyimi: \r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(2, 'Asli Ebrar', 'Doruk', 'aslıedoruk@gmail.com', '0546 573 4526', 'Asli Ebrar Doruk\r\n\r\nIs Deneyimi: \r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi'),
(3, 'Atakan', 'Oguz', 'atakanoguz@gmail.com', '0545 843 2254', 'Atakan Oguz\r\n\r\nIs Deneyimi: \r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMart 2021 - Gunumuz\r\n-Bireysel ve takim performansini arttirmak icin egitim programlari ve tatbikatlar gelistirdi\r\n-Turnuva oyunlarinda basari elde etmek icin antrenorler,egitmenler ve oyunculardan \r\nolusan ekibi yonetti ve yonlendirdi\r\n\r\nYuzme Antrenoru, Turkiye Yuzme Federasyonu\r\nMayis 2011 - Subat 2021\r\n-Hedeflere ulasildigindan emin olmak icin bireysel ve ekip performansini gelistirdi ve izledi\r\n-Hem kolej hem de profesyonel takimlara icin oyunculari degerlendirdi ve ise aldi\r\n-Iyilestirme alanlarini belirlemek icin ekip ve bireysel performansini izledi\r\n\r\nEgitim:\r\nSporda Performans ve Motivasyon Yonetimi Lisansustu Programi\r\n-Celal Bayar Universitesi 2017-2021\r\n\r\nBeceriler:\r\n-Kocluk Deneyimi\r\n-Iletisim Becerileri\r\n-Motivasyon Becerileri\r\n-Taktiksel Bilgi');

--
-- Dökümü yapılmış tablolar için indeksler
--

--
-- Tablo için indeksler `basketbolantrenorleri`
--
ALTER TABLE `basketbolantrenorleri`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `futbolantrenorleri`
--
ALTER TABLE `futbolantrenorleri`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `kartingantrenorleri`
--
ALTER TABLE `kartingantrenorleri`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `propaket`
--
ALTER TABLE `propaket`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `standartpaket`
--
ALTER TABLE `standartpaket`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `temelpaket`
--
ALTER TABLE `temelpaket`
  ADD PRIMARY KEY (`id`);

--
-- Tablo için indeksler `yuzmeantrenorleri`
--
ALTER TABLE `yuzmeantrenorleri`
  ADD PRIMARY KEY (`id`);

--
-- Dökümü yapılmış tablolar için AUTO_INCREMENT değeri
--

--
-- Tablo için AUTO_INCREMENT değeri `basketbolantrenorleri`
--
ALTER TABLE `basketbolantrenorleri`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Tablo için AUTO_INCREMENT değeri `futbolantrenorleri`
--
ALTER TABLE `futbolantrenorleri`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Tablo için AUTO_INCREMENT değeri `kartingantrenorleri`
--
ALTER TABLE `kartingantrenorleri`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Tablo için AUTO_INCREMENT değeri `propaket`
--
ALTER TABLE `propaket`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- Tablo için AUTO_INCREMENT değeri `standartpaket`
--
ALTER TABLE `standartpaket`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- Tablo için AUTO_INCREMENT değeri `temelpaket`
--
ALTER TABLE `temelpaket`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- Tablo için AUTO_INCREMENT değeri `yuzmeantrenorleri`
--
ALTER TABLE `yuzmeantrenorleri`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

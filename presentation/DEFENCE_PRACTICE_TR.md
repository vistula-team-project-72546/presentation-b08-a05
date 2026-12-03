# Bağımsız savunma provası

Her soruya kodu açarak, kendi cümlelerinle cevap ver. Önce cevaba bakmadan dene.

1. Controller, service ve repository neden ayrı? Bir görev eklerken çağrı sırasını göster.
2. Primary key ile foreign key arasındaki farkı kategoriler ve görevler üzerinden anlat.
3. `LEFT JOIN` yerine `INNER JOIN` yazarsan boş kategorilerin istatistikleri nasıl değişir?
4. Boş kategoride neden `COUNT(t.id)` sıfır, `COUNT(*)` bir sonuç verebilir?
5. `?` parametreleri SQL birleştirmeye göre hangi sorunu önler?
6. Eski sürümle güncelleme neden 409 döner? SQL'de bunu yapan koşulu göster.
7. Toplu taşımanın ikinci elemanı yoksa ilk elemanın değişikliği neden geri alınır?
8. `@Transactional` her metoda yazılırsa her durumda çalışır mı? Proxy ve dış çağrıyı açıkla.
9. Veritabanına `priority` eklemek için hangi dosyaları değiştirirsin? Neden V1'i değiştirmek yerine V2 eklersin?
10. Bir indeks var diye neden her sorgu onu kullanmaz? EXPLAIN çıktısında ne ararsın?
11. API 400, 404 ve 409 durumları için birer gerçek istek göster.
12. Bu uygulama neden özel kullanıcı verileri için henüz hazır değil?

Beklenen kavramlar: açık sorumluluklar, PK/FK, null eşleşme, parametre bağlama, sürüm koşulu, atomik transaction, varsayılan Read Committed, yeni migration, query planner, doğrulanmış HTTP davranışı, authentication/authorization eksikliği.

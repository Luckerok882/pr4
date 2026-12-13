# Практична робота. Багатопотокова система обробки замовлень

Виконав: студент групи ІПЗ 31, Хроненко Денис

Модулі:
- shop.storage - товари (Product, Electronics, Clothing), замовлення Order<T extends Product> і сховище замовлень
- shop.concurrency - пул потоків на Thread з чергою (synchronized, wait/notifyAll), доступний тільки для shop.processing
- shop.processing - обробка замовлень у кількох потоках, обробники через лямбди і посилання на методи
- shop.app - головний клас, генерація товарів через JavaFaker

Запуск: `mvn install`, потім запустити dut.shop.app.Main з модуля shop-app.

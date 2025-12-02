Feature: Click Button Test

  Scenario: Kullanıcı Click Me butonuna tıklar ve mesajı görür
    Given kullanıcı Elements sayfasındadır
    When Buttons menüsüne gider
    And Click Me butonuna tıklar
    Then doğru bilgilendirme mesajını görmelidir

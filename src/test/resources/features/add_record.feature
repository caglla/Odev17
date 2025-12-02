Feature: Add and Edit Record in Web Tables

  Scenario: Kullanıcı yeni kayıt ekler ve düzenler
    Given kullanıcı WebTables sayfasındadır
    When yeni bir kayıt ekler
    And eklenen kaydı düzenler
    Then kaydın değiştiğini doğrular

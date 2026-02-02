ZADANIE 1:

Napisz program w języku Java, który po uruchomieniu poprosi użytkownika o podanie ścieżki

pliku tekstowego zawierającego informacje na temat kursów walut. Następnie program wczyta

dane z pliku, przetworzy je i wyświetli informacje na temat waluty, której kurs jest najwyższy.

WYMAGANIA:

Kod zawierający rozwiązanie musi spełniać co najmniej jedno rzucenie i przechwycenie wyjątku,

przy czym oba te elementy nie mogą znaleźć się w ramach jednej metody.

W rozwiązaniu należy wykorzystać strukturę danych przechowującą obiekty w formie

uporządkowanej (np. lista, tablica, mapa).

Program musi korzystać z co najmniej jednej klasy, która nie zawiera metody "main" i opisuje

obiekt (parametry, konstruktor, metody).

Należy zaimplementować odczyt danych z pliku tekstowego.

DANE:

Plik tekstowy "currencies.txt" zawiera informacje o kursach walut w formacie:

USD|3.76

EUR|4.45

GBP|5.32

JPY|0.034

CAD|2.87



ZADANIE 2:

Napisz program w języku Java, który po uruchomieniu poprosi użytkownika o podanie ścieżki

pliku tekstowego zawierającego informacje na temat książek w bibliotece. Następnie program

wczyta dane z pliku, przetworzy je i wyświetli informacje na temat książki, która ma największą

liczbę stron.

WYMAGANIA:

Kod zawierający rozwiązanie musi spełniać co najmniej jedno rzucenie i przechwycenie wyjątku,

przy czym oba te elementy nie mogą znaleźć się w ramach jednej metody.

W rozwiązaniu należy wykorzystać strukturę danych przechowującą obiekty w formie

uporządkowanej (np. lista, tablica, mapa).

Program musi korzystać z co najmniej jednej klasy, która nie zawiera metody "main" i opisuje

obiekt (parametry, konstruktor, metody).

Należy zaimplementować odczyt danych z pliku tekstowego.

DANE:

Plik tekstowy "books.txt" zawiera informacje o książkach w formacie:

ISBN123|Przykładowa Książka|Autor XYZ|250

ISBN456|Inna Książka|Autor ABC|350

ISBN789|Książka Testowa|Autor DEF|200

ISBN012|Książka Przykładowa|Autor GHI|400





ZADANIE 3:

Napisz program w języku Java, który będzie symulował prosty system zarządzania

zamówieniami w restauracji. Program powinien umożliwiać dodawanie zamówień, wyświetlanie

listy zamówień oraz obliczanie całkowitej wartości zamówienia.

WYMAGANIA:

Utwórz klasę Order, która reprezentuje zamówienie. Klasa powinna zawierać:

\- Pole orderNumber przechowujące numer zamówienia (typu int).

\- Listę (lub inną odpowiednią strukturę danych) items przechowującą przedmioty

zamówienia (np. dania).

\- Metodę addItem(Item item), która dodaje przedmiot do zamówienia.

\- Metodę getTotalValue(), która oblicza i zwraca całkowitą wartość zamówienia (sumę cen

wszystkich przedmiotów).

Utwórz klasę Item, która reprezentuje przedmiot zamówienia (np. danie). Klasa powinna

zawierać:

\- Pole name przechowujące nazwę przedmiotu (typu String).

\- Pole price przechowujące cenę przedmiotu (typu double).

\- Metody dostępowe (gettery i settery) do pól name i price.

W klasie OrderProcessor, która zawiera metodę main, napisz kod umożliwiający interakcję z

użytkownikiem. Program powinien:

\- Po uruchomieniu wyświetlać menu z opcjami: dodawanie zamówienia, wyświetlanie listy

zamówień i zakończenie programu.

\- W przypadku wyboru dodania zamówienia, prosić użytkownika o podanie numeru

zamówienia, a następnie o nazwę i cenę przedmiotu do dodania. Dodany przedmiot

powinien być przypisany do odpowiedniego zamówienia.

\- W przypadku wyboru wyświetlenia listy zamówień, program powinien wyświetlić

informacje o wszystkich zamówieniach, wraz z ich numerami i całkowitą wartością.

\- Program powinien umożliwiać wielokrotne dodawanie zamówień i wyświetlanie listy, aż

do zakończenia działania programu.





ZADANIE 4:

Napisz program w języku Java, który będzie symulował prosty system zarządzania kontami

użytkowników. Program powinien umożliwiać dodawanie nowych użytkowników, wyświetlanie

informacji o użytkownikach oraz zapisywanie/odczytywanie danych z pliku.

WYMAGANIA:

Utwórz klasę User, która reprezentuje użytkownika. Klasa powinna zawierać:

\- Pole username przechowujące nazwę użytkownika (typu String).

\- Pole email przechowujące adres e-mail użytkownika (typu String).

\- Metody dostępowe (gettery i settery) do pól username i email.

Utwórz klasę UserManager, która będzie zarządzała użytkownikami. Klasa powinna zawierać:

\- Pole users przechowujące listę użytkowników (typu List<User>).

\- Metodę addUser(User user), która dodaje użytkownika do listy.

\- Metodę displayUsers(), która wyświetla informacje o wszystkich użytkownikach.

\- Metodę saveToFile(String fileName), która zapisuje dane użytkowników do pliku

tekstowego.

\- Metodę loadFromFile(String fileName), która odczytuje dane użytkowników z pliku

tekstowego i dodaje je do listy.

W klasie UserProcessor, która zawiera metodę main, napisz kod umożliwiający interakcję z

użytkownikiem. Program powinien:

\- Po uruchomieniu wyświetlać menu z opcjami: dodawanie użytkownika, wyświetlanie

użytkowników, zapisywanie danych do pliku, odczytywanie danych z pliku i zakończenie

programu.

\- W przypadku wyboru dodania użytkownika, prosić użytkownika o podanie nazwy

użytkownika i adresu e-mail, a następnie tworzyć obiekt klasy User i dodawać go do

UserManager.

\- W przypadku wyboru wyświetlenia użytkowników, program powinien wywołać metodę

displayUsers z UserManager, która wyświetli informacje o wszystkich użytkownikach.

\- W przypadku wyboru zapisu danych do pliku, program powinien prosić użytkownika o

podanie nazwy pliku i wywołać metodę saveToFile z UserManager, która zapisze dane

użytkowników do wskazanego pliku.

\- W przypadku wyboru odczytu danych z pliku, program powinien prosić użytkownika o

podanie nazwy pliku i wywołać metodę loadFromFile z UserManager, która odczyta

dane z pliku i doda je do listy użytkowników.

\- Program powinien umożliwiać wielokrotne dodawanie użytkowników, wyświetlanie,

zapisywanie i odczytywanie danych, aż do zakończenia działania programu.

ZADANIE 5:

Napisz program w języku Java, który będzie symulował prosty system zarządzania notatkami.

Program powinien umożliwiać tworzenie nowych notatek, wyświetlanie istniejących notatek oraz

usuwanie notatek.

WYMAGANIA:

Utwórz klasę Note, która reprezentuje notatkę. Klasa powinna zawierać:

\- Pole title przechowujące tytuł notatki (typu String).

\- Pole content przechowujące treść notatki (typu String).

\- Metody dostępowe (gettery i settery) do pól title i content.

Utwórz klasę NoteManager, która będzie zarządzała notatkami. Klasa powinna zawierać:

\- Pole notes przechowujące listę notatek (typu List<Note>).

\- Metodę createNote(String title, String content), która tworzy nową notatkę i dodaje ją do

listy.

\- Metodę displayNotes(), która wyświetla tytuły wszystkich istniejących notatek.

\- Metodę deleteNoteByTitle(String title), która usuwa notatkę o podanym tytule z listy.

W klasie NoteProcessor, która zawiera metodę main, napisz kod umożliwiający interakcję z

użytkownikiem. Program powinien:

\- Po uruchomieniu wyświetlać menu z opcjami: tworzenie notatki, wyświetlanie notatek,

usuwanie notatki i zakończenie programu.

\- W przypadku wyboru tworzenia notatki, prosić użytkownika o podanie tytułu i treści

notatki, a następnie tworzyć notatkę za pomocą NoteManager.

\- W przypadku wyboru wyświetlania notatek, program powinien wywołać metodę

displayNotes z NoteManager, która wyświetli tytuły wszystkich notatek.

\- W przypadku wyboru usuwania notatki, program powinien prosić użytkownika o podanie

tytułu notatki do usunięcia i wywołać metodę deleteNoteByTitle z NoteManager, która

usunie notatkę z listy.

\- Program powinien umożliwiać wielokrotne tworzenie, wyświetlanie i usuwanie notatek,

aż do zakończenia działania programu.


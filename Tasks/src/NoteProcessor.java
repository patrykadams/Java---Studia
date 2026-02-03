import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Note {
private String title;
private String content;
public Note(String title, String content) {
this.title = title;
this.content = content;
}
public String getTitle() {
return title;
}
public void setTitle(String title) {
this.title = title;
}
public String getContent() {
return content;
}
public void setContent(String content) {
this.content = content;
}
}
class NoteManager {
private List<Note> notes;
public NoteManager() {
this.notes = new ArrayList<>();
}
public void createNote(String title, String content) {
Note note = new Note(title, content);
notes.add(note);
}
public void displayNotes() {
if (notes.isEmpty()) {
System.out.println("Brak notatek.");
} else {
for (Note note : notes) {
System.out.println("Tytuł: " + note.getTitle());
System.out.println("Treść: " + note.getContent());
System.out.println();
}
}
}
public void deleteNoteByTitle(String title) {
Note noteToRemove = null;
for (Note note : notes) {
if (note.getTitle().equals(title)) {
noteToRemove = note;
break;
}
}
if (noteToRemove != null) {
notes.remove(noteToRemove);
System.out.println("Notatka usunięta.");
} else {
System.out.println("Notatka o podanym tytule nie została znaleziona.");
}
}
}
public class NoteProcessor {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
NoteManager noteManager = new NoteManager();
while (true) {
System.out.println("1. Utwórz notatkę");
System.out.println("2. Wyświetl notatki");
System.out.println("3. Usuń notatkę");
System.out.println("4. Zakończ");
int choice = scanner.nextInt();
scanner.nextLine(); // Pobranie znaku nowej linii po wybraniu opcji
switch (choice) {
case 1:
System.out.println("Podaj tytuł notatki:");
String title = scanner.nextLine();
System.out.println("Podaj treść notatki:");
String content = scanner.nextLine();
noteManager.createNote(title, content);
break;
case 2:
noteManager.displayNotes();
break;
case 3:
System.out.println("Podaj tytuł notatki do usunięcia:");
String deleteTitle = scanner.nextLine();
noteManager.deleteNoteByTitle(deleteTitle);
break;
case 4:
System.out.println("Program zakończony.");
return;
default:
System.out.println("Nieprawidłowy wybór. Wybierz ponownie.");
break;
}
}
}
}
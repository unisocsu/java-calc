# java-calc – מחשבון בסיסי בג'אווה

תרגיל/פרויקט לימוד בסיסי בג'אווה: קלט של שני מספרים שלמים והדפסת התוצאה.

## מה הקוד עושה

`calc.java`:

1. מבקש מהמשתמש להזין את המספר הראשון (`הזן את המספר הראשון`).
2. מבקש את המספר השני (`הזן את המספר השני`).
3. מחשב את `number1 % number2` (שארית החילוק) ומדפיס את התוצאה.

## בנייה

ה-workflow `.github/workflows/build.yml` (ענף `nain`) רץ בכל push:

1. מקמפל את `calc.java` עם JDK 17
2. יוצר `calc.jar` עם `jar cfe calc.jar calc calc.class`
3. מעלה את ה-JAR כ-Artifact בשם `runnable-jar`

## הרצה מקומית

```bash
javac calc.java
java calc
```

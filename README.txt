RGR №1 Refactored Maven Project

Проект перероблено з урахуванням прикладів викладача:
- код розділено на окремі класи;
- додано інтерфейс Evaluatable;
- додано класи Function та Derivative;
- логіку меню винесено в ConsoleMenu;
- побудову графіка винесено в GraphFrame та GraphPanel;
- обчислення формули винесено в ExpressionParser.

Як запустити в IntelliJ IDEA:
1. Розпакувати архів.
2. Відкрити папку RGR1_Refactored_Maven_Project через IntelliJ IDEA.
3. Дочекатися завантаження Maven.
4. Відкрити src/main/java/ua/rgr1/Main.java.
5. Натиснути Run.

Як запустити через консоль:
mvn clean compile
mvn exec:java

Приклади формул:
x^2
x^2+2*x+1
sin(x)
cos(x)
sqrt(x)
log(x)
exp(x)

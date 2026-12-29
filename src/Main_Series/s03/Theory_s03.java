package Main_Series.s03;

public class Theory_s03 {
    public static void main(String[] args) {
    }
}

/*
S03 — Instructions if et switch / Expressions
Теория 1. Условные конструкции — if / else
Условные конструкции позволяют программе выбирать, какие инструкции выполнять, в зависимости от условия (condition).

    1. Простое условие — if
        if (age >= 18) {
            System.out.println("Adult");
        }


Если условие истинно (true), выполняется блок кода. Если ложно (false), блок пропускается.

    2. Условие с альтернативой — if / else
        if (age >= 18) {
            System.out.println("Adult");
        } else {
            System.out.println("Minor");
        }


Выполняется только одна из двух ветвей.

    3. Несколько вариантов — if / else if / else
        if (note >= 5) {
            System.out.println("Excellent");
        } else if (note >= 4) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }


Условия проверяются сверху вниз. Как только одно из них истинно, остальные ветви уже не проверяются.
Теория 2. Операторы сравнения — opérateurs de comparaison

                        | Оператор |	    Значение        |
                        |----------|------------------------|
                        |    ==	   |     равно              |
                        |    !=	   |     не равно           |
                        |    >	   |     больше             |
                        |    <	   |     меньше             |
                        |    >=	   |     больше или равно   |
                        |    <=	   |     меньше или равно   |

Результатом сравнения всегда является boolean: true или false.
Теория 3. Логические операторы — opérateurs logiques

                        | Оператор | Значение |         Пример        |
                        |----------|----------|-----------------------|
                        |    &&    | И (ET)   | age >= 18 && age < 65 |
                        |    ||    | ИЛИ (OU) | age < 18 || age >= 65 |
                        |    !     | НЕ (NON) | !isAdult              |

Важно: && требует, чтобы оба условия были истинными, а || — чтобы истинным было хотя бы одно.
 */

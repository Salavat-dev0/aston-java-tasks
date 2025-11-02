package homework3;

class LegacyRectangle {

    /**
     * Рисует прямоугольник в консоли
     */
    public void draw(int x1, int y1, int x2, int y2) {
        System.out.println("LegacyRectangle: draw(" + x1 + ", " + y1 + ", " + x2 + ", " + y2 + ")");

        // Создаем "холст" с отступами
        int max_x = x2 + 10;
        int max_y = y2 + 10;
        char[][] canvas = new char[max_x][max_y];

        // Заполняем пробелами
        for (int i = 0; i < max_x; i++) {
            for (int j = 0; j < max_y; j++) {
                canvas[i][j] = '.';
            }
        }

        // Рисуем прямоугольник
        for (int i = y1; i <= y2; i++) {
            for (int j = x1; j <= x2; j++) {
                canvas[i][j] = '■';
            }
        }

        // Выводим результат
        for (int i = 0; i < max_x; i++) {
            for (int j = 0; j < max_y; j++) {
                System.out.print(canvas[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// Интерфейс
interface Shape {
    void draw(int x, int y, int width, int height);
}

// Адаптер
class RectangleAdapter implements Shape {
    private LegacyRectangle legacyRectangle;

    public RectangleAdapter(LegacyRectangle legacyRectangle) {
        this.legacyRectangle = legacyRectangle;
    }

    @Override
    public void draw(int x, int y, int width, int height) {
        int x2 = x + width;
        int y2 = y + height;
        legacyRectangle.draw(x, y, x2, y2);
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        LegacyRectangle legacyRectangle = new LegacyRectangle();
        Shape shape = new RectangleAdapter(legacyRectangle);

        shape.draw(10, 10, 10, 10);
    }
}

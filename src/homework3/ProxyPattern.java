package homework3;

// Интерфейс
interface Image {
    void display();
}

// Реальный класс
class RealImage implements Image {
    private final String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading file " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

// Прокси
class ProxyImage implements Image {
    private RealImage realImage;
    private final String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}

public class ProxyPattern {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("proxy1.jpg");
        Image image2 = new RealImage("proxy2.jpg");

        // Изображение загружено и отображается
        image1.display();
        // Изображение уже загружено, только отображается
        image1.display();

        image2.display();
    }
}

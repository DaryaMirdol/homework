package homework;

// 1. КЛАСС "ТОВАР"

class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String country;
    private double price;
    private boolean isReserved;

    public Product(String name, String productionDate, String manufacturer,
                   String country, double price, boolean isReserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void displayInfo() {
        System.out.println("");
        System.out.println("Название товара: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + country);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Забронирован: " + (isReserved ? "Да" : "Нет"));
        System.out.println("");
    }
}


// 2. КЛАСС "ПАРК" С ВНУТРЕННИМ КЛАССОМ "АТТРАКЦИОН"
class Park {
    private String parkName;

    public Park(String parkName) {
        this.parkName = parkName;
    }

    public class Attraction {
        private String attractionName;
        private String openingTime;
        private String closingTime;
        private double ticketPrice;

        public Attraction(String attractionName, String openingTime,
                          String closingTime, double ticketPrice) {
            this.attractionName = attractionName;
            this.openingTime = openingTime;
            this.closingTime = closingTime;
            this.ticketPrice = ticketPrice;
        }

        public void displayInfo() {
            System.out.println("");
            System.out.println("Аттракцион: " + attractionName);
            System.out.println("Время работы: с " + openingTime + " до " + closingTime);
            System.out.println("Стоимость билета: " + ticketPrice + " руб.");
            System.out.println("Парк: " + parkName);
            System.out.println("");
        }
    }
}

// 3. ГЛАВНЫЙ КЛАСС ДЛЯ ЗАПУСКА

public class MainClass {
    public static void main(String[] args) {
        System.out.println("ЗАДАНИЕ 1, 2: Товары, массивы");

        Product[] products = new Product[5];

        products[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);

        products[1] = new Product("iPhone 17 Pro", "15.03.2025",
                "Apple Inc.", "USA", 9999, false);

        products[2] = new Product("Xiaomi Mi 15", "20.01.2025",
                "Xiaomi", "China", 4599, true);

        products[3] = new Product("Google Pixel 10", "10.04.2025",
                "Google", "USA", 7899, false);

        products[4] = new Product("Nothing Phone 3", "05.05.2025",
                "Nothing", "UK", 3499, true);

        for (int i = 0; i < products.length; i++) {
            products[i].displayInfo();
        }

        System.out.println("\nЗАДАНИЕ 3: Парк и атракционы");

        Park dreamland = new Park("Парк мечты");

        Park.Attraction[] attractions = new Park.Attraction[3];

        attractions[0] = dreamland.new Attraction("Американские горки",
                "10:00", "21:00", 15.50);

        attractions[1] = dreamland.new Attraction("Колесо обозрения",
                "09:30", "23:00", 10.00);

        attractions[2] = dreamland.new Attraction("Дом страха",
                "11:00", "20:00", 12.75);


for (int i = 0; i < attractions.length; i++) {
            attractions[i].displayInfo();
        }
    }
}
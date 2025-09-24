public class Main {
    public static void main(String[] args) {
        try {
            Airport airport = new Airport("Шереметьево", -5000, 1000, 10);

            // Вывод информации
            System.out.println("=== ИНФОРМАЦИЯ ОБ АЭРОПОРТЕ ===");
            System.out.println("Аэропорт: " + airport.getAirportName());
            System.out.println("Стоимость билета: " + airport.getTicketPrice() + " руб.");
            System.out.println("Общее количество мест: " + airport.getTotalSeats());
            System.out.println("Проданные билеты: " + airport.getSoldTickets());
            System.out.println("Общий доход: " + airport.calculateTotalRevenue() + " руб.");

            System.out.println("\nПРОВЕРКА РАБОТЫ МЕТОДА");
            System.out.println("Результат calculateTotalRevenue(): " + airport.calculateTotalRevenue() + " руб.");
            System.out.println("Ожидаемый результат (350 * 5000): " + (350 * 5000) + " руб.");

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в данных: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Непредвиденная ошибка: " + e.getMessage());
        }
    }
}
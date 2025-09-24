class Airport {

    private String airportName;
    private double ticketPrice;
    private int totalSeats;
    private int soldTickets;

    public Airport(String airportName, double ticketPrice, int totalSeats, int soldTickets) {
        setAirportName(airportName);
        setTicketPrice(ticketPrice);
        setTotalSeats(totalSeats);
        setSoldTickets(soldTickets);
    }


    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        if (airportName == null || airportName.trim().isEmpty()) {
            throw new IllegalArgumentException("Название аэропорта не может быть пустым");
        }
        this.airportName = airportName.trim();
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice < 0) {
            throw new IllegalArgumentException("Стоимость билета не может быть отрицательной");
        }
        this.ticketPrice = ticketPrice;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Общее число мест должно быть положительным");
        }
        this.totalSeats = totalSeats;
    }

    public int getSoldTickets() {
        return soldTickets;
    }

    public void setSoldTickets(int soldTickets) {
        if (soldTickets < 0) {
            throw new IllegalArgumentException("Число проданных билетов не может быть отрицательным");
        }
        if (soldTickets > totalSeats) {
            throw new IllegalArgumentException("Число проданных билетов не может превышать общее число мест");
        }
        this.soldTickets = soldTickets;
    }

    public double calculateTotalRevenue() {
        return soldTickets * ticketPrice;
    }
}

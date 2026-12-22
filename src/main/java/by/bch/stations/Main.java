package by.bch.stations;

public class Main {
    public static void main(String[] args) {
        System.out.println(Config.getInstance().getDivisionName());

        StationRegistry registry = new StationRegistry();
        registry.subscribe(station -> System.out.println("????? ???????: " + station.getName()));
        registry.add(StationFactory.create(StationType.SORTING, "????-???????????"));
        registry.add(StationFactory.create(StationType.PASSENGER, "?????-????????????"));
        registry.add(StationFactory.create(StationType.FREIGHT, "????????"));

        ReportPrinter printer = new ReportPrinter();
        System.out.println("=== TEXT ===");
        System.out.print(printer.print(registry.getStations(), "text"));
        System.out.println("=== XML ===");
        System.out.print(printer.print(registry.getStations(), "xml"));

        System.out.println(new StationDescriber().describe(registry.getStations().get(0)));
        System.out.println("?????????: " + new TariffCalculator(new DiscountTariff()).calculate(15));
    }
}

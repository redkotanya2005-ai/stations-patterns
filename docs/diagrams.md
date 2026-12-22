# UML-????????? (Mermaid)

> ??????? ? ?????????????? ? PNG ????? ?? https://mermaid.live (???????? ???? ????).

## 1. Factory ? StationFactory
```mermaid
classDiagram
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }
    class Station {
        -String name
        -StationType type
        -int tracks
        +getName() String
        +getType() StationType
        +getTracks() int
    }
    class StationFactory {
        +create(type: StationType, name: String) Station
    }
    StationFactory ..> Station : creates
    StationFactory ..> StationType : uses
    Station --> StationType
```

## 2. Observer ? StationRegistry / StationListener
```mermaid
classDiagram
    class StationListener {
        <<interface>>
        +stationAdded(station: Station) void
    }
    class StationRegistry {
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(listener: StationListener) void
        +add(station: Station) void
        +getStations() List~Station~
    }
    class Station {
        -String name
        -StationType type
        -int tracks
    }
    StationRegistry o--> StationListener : notifies
    StationRegistry o--> Station : stores
```

## 3. Strategy ? ??????
```mermaid
classDiagram
    class TariffStrategy {
        <<interface>>
        +cost(wagons: int) double
    }
    class StandardTariff {
        +cost(wagons: int) double
    }
    class DiscountTariff {
        +cost(wagons: int) double
    }
    class TariffCalculator {
        -TariffStrategy strategy
        +setStrategy(strategy: TariffStrategy) void
        +calculate(wagons: int) double
    }
    TariffStrategy <|.. StandardTariff
    TariffStrategy <|.. DiscountTariff
    TariffCalculator --> TariffStrategy : delegates
```

## 4. Strategy ? ReportPrinter (????? ????????????, ??????? 5)
```mermaid
classDiagram
    class ReportFormat {
        <<interface>>
        +format(stations: List~Station~) String
    }
    class TextFormat {
        +format(stations: List~Station~) String
    }
    class CsvFormat {
        +format(stations: List~Station~) String
    }
    class HtmlFormat {
        +format(stations: List~Station~) String
    }
    class XmlFormat {
        +format(stations: List~Station~) String
    }
    class ReportPrinter {
        -Map~String, ReportFormat~ formats
        +print(stations: List~Station~, format: String) String
    }
    ReportFormat <|.. TextFormat
    ReportFormat <|.. CsvFormat
    ReportFormat <|.. HtmlFormat
    ReportFormat <|.. XmlFormat
    ReportPrinter o--> ReportFormat : selects by key
```

## 5. StationDescriber (????? ????????????)
```mermaid
classDiagram
    class StationDescriber {
        -Map~StationType, Function~ handlers
        +describe(station: Station) String
    }
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }
    class Station
    StationDescriber ..> StationType : key
    StationDescriber ..> Station : describes
```

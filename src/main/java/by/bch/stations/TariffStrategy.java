package by.bch.stations;

/** Общий способ рассчитать стоимость. */
public interface TariffStrategy {
    double cost(int wagons);
}

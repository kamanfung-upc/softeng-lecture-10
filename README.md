# Observer Pattern - Weather Station

## 1. Class diagram

![Class diagram](docs/class-diagram.drawio.png)

## 2. Participants of the Observer pattern

| Participant | Class | Responsibility |
|---|---|---|
| Subject | `WeatherStation` | Keeps the list of observers with `subscribe` and `unsubscribe`, and notifies all of them in `setMeasurements`. |
| ConcreteSubject | `WeatherStation` | Stores the temperature, the humidity and the pressure. |
| Observer | `WeatherObserver` | Interface with the `update` method that the subject calls. |
| ConcreteObserver | `CurrentConditionsDisplay`, `TemperatureAlert`, `TemperatureStatistics` | Implement `update` and decide what to do with the values. In the two given classes, `update` only calls the original method, which has not changed. |

## 3. Loose coupling and new observers

- `WeatherStation` only depends on the `WeatherObserver` interface and never mentions the concrete observers,  only `Main` creates them and subscribes them.
- The station calls the same `update` on every observer and each observer decides what to do with the values.
- To add a new observer, it is enough to write a class that implements `WeatherObserver` and to subscribe it in `Main`, without changing `WeatherStation`. `TemperatureStatistics` was added in this way.

## 4. How to run

```
javac -d out src/*.java
java -cp out Main
```

`Main` runs the manual tests of the statement and then prints a new generated measurement every second until it is stopped with Ctrl + C.

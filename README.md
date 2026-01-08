# GoodPlaces

Java/JavaFX desktop application built for the ADS course. It supports an organization that monitors multiple contexts (e.g., rooms in a building) through sensors and provides:

- authentication for managers and technicians with explicit authorization rules;
- creation of characteristics and their units/reference ranges;
- collection of readings with validation of context/characteristic selections;
- alert broadcasting whenever values fall outside the reference range using an observer chain (`Contexto` → `CaracteristicaContexto` → subscribed users).

The domain layer is completely decoupled from the presentation layer. JavaFX controllers (`src/controller`) orchestrate each use case through the application object `domain.GoodPlaces`.

## Requirements

- JDK 17+ with the JavaFX SDK available on the `PATH` or configured in your IDE.
- Gradle/Maven *(optional)* – the original project launches via `startup/StartUp`, so it runs as long as your classpath includes `src/`.

## Running the application

1. Import `GoodPlaces_alunos` in your IDE and mark `src` as a source folder.
2. Make sure JavaFX modules (`javafx.controls`, `javafx.fxml`) are available in the
   Run/Debug configuration.
3. Launch either `startup.StartUp` or `view.MainView`.
4. Sign in with one of the preloaded users from `domain.CatalogoUtilizadores`
   (e.g., `Tecnico1/123`, `Tecnico2/abc`, `Gestor1/123`, `Gestor2/abc`).

After logging in as a technician you can execute the “Register Reading” use case, where `RegisterReadingController` retrieves contexts via `IRecolherDadosHandler`, validates the selected characteristic and records measurements that may trigger alerts through `CaracteristicaContexto.registarLeitura`.

## Configuration

The `configuracao.properties` file defines which alert adapter is used (default: `SysOutAlertaAdapter`).

## Project structure

```
src/
├── controller/          # JavaFX controllers (MVC)
├── domain/              # Catalogues, handlers, domain models and observers
├── services/            # Utility services (session handling)
├── startup/             # Console/GUI launchers
└── view/                # FXML, CSS and view helpers
```
